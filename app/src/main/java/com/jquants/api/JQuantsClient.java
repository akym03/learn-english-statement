package com.jquants.api;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jquants.model.DailyQuote;
import com.jquants.model.ListedInfo;
import okhttp3.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.util.List;

public class JQuantsClient {

    private static final Logger log = LoggerFactory.getLogger(JQuantsClient.class);
    private static final String BASE_URL = "https://api.jquants.com/v1";
    private static final MediaType JSON = MediaType.get("application/json");

    private final OkHttpClient http;
    private final ObjectMapper mapper;
    private String idToken;

    public JQuantsClient() {
        this.http = new OkHttpClient();
        this.mapper = new ObjectMapper();
    }

    // Step 1: email/password -> refresh token
    public String getRefreshToken(String email, String password) throws IOException {
        String body = mapper.writeValueAsString(new AuthRequest(email, password));
        Request request = new Request.Builder()
                .url(BASE_URL + "/token/auth_user")
                .post(RequestBody.create(body, JSON))
                .build();

        try (Response response = http.newCall(request).execute()) {
            String json = requireBody(response);
            return mapper.readTree(json).get("refreshToken").asText();
        }
    }

    // Step 2: refresh token -> ID token (expires in 24h)
    public void authenticate(String refreshToken) throws IOException {
        HttpUrl url = HttpUrl.parse(BASE_URL + "/token/auth_refresh")
                .newBuilder()
                .addQueryParameter("refreshtoken", refreshToken)
                .build();

        Request request = new Request.Builder()
                .url(url)
                .post(RequestBody.create("", JSON))
                .build();

        try (Response response = http.newCall(request).execute()) {
            String json = requireBody(response);
            this.idToken = mapper.readTree(json).get("idToken").asText();
            log.info("Authenticated successfully");
        }
    }

    public List<ListedInfo> getListedInfo(String code) throws IOException {
        HttpUrl.Builder urlBuilder = HttpUrl.parse(BASE_URL + "/listed/info").newBuilder();
        if (code != null && !code.isBlank()) {
            urlBuilder.addQueryParameter("code", code);
        }

        Request request = authorizedGet(urlBuilder.build());
        try (Response response = http.newCall(request).execute()) {
            String json = requireBody(response);
            JsonNode info = mapper.readTree(json).get("info");
            return mapper.convertValue(info, new TypeReference<>() {});
        }
    }

    public List<DailyQuote> getDailyQuotes(String code, String dateFrom, String dateTo) throws IOException {
        HttpUrl url = HttpUrl.parse(BASE_URL + "/prices/daily_quotes")
                .newBuilder()
                .addQueryParameter("code", code)
                .addQueryParameter("dateFrom", dateFrom)
                .addQueryParameter("dateTo", dateTo)
                .build();

        Request request = authorizedGet(url);
        try (Response response = http.newCall(request).execute()) {
            String json = requireBody(response);
            JsonNode quotes = mapper.readTree(json).get("daily_quotes");
            return mapper.convertValue(quotes, new TypeReference<>() {});
        }
    }

    private Request authorizedGet(HttpUrl url) {
        if (idToken == null) throw new IllegalStateException("Not authenticated. Call authenticate() first.");
        return new Request.Builder()
                .url(url)
                .addHeader("Authorization", "Bearer " + idToken)
                .get()
                .build();
    }

    private String requireBody(Response response) throws IOException {
        if (!response.isSuccessful()) {
            throw new IOException("HTTP " + response.code() + " " + response.message());
        }
        ResponseBody body = response.body();
        if (body == null) throw new IOException("Empty response body");
        return body.string();
    }

    private record AuthRequest(String mailaddress, String password) {}
}
