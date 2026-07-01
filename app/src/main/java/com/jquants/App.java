package com.jquants;

import com.jquants.api.JQuantsClient;
import com.jquants.model.DailyQuote;
import com.jquants.model.ListedInfo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class App {

    private static final Logger log = LoggerFactory.getLogger(App.class);

    public static void main(String[] args) throws Exception {
        String email = System.getenv("JQUANTS_EMAIL");
        String password = System.getenv("JQUANTS_PASSWORD");
        String refreshToken = System.getenv("JQUANTS_REFRESH_TOKEN");

        if (email == null && refreshToken == null) {
            System.err.println("Set JQUANTS_EMAIL + JQUANTS_PASSWORD, or JQUANTS_REFRESH_TOKEN");
            System.exit(1);
        }

        JQuantsClient client = new JQuantsClient();

        if (refreshToken == null) {
            refreshToken = client.getRefreshToken(email, password);
            log.info("Refresh token: {}", refreshToken);
        }
        client.authenticate(refreshToken);

        // Example: fetch Toyota (7203) daily quotes for one month
        String code     = args.length > 0 ? args[0] : "7203";
        String dateFrom = args.length > 1 ? args[1] : "20240101";
        String dateTo   = args.length > 2 ? args[2] : "20240131";

        List<ListedInfo> info = client.getListedInfo(code);
        info.forEach(i -> log.info("Company: {} ({})", i.getCompanyName(), i.getCode()));

        List<DailyQuote> quotes = client.getDailyQuotes(code, dateFrom, dateTo);
        log.info("Fetched {} quotes for {}", quotes.size(), code);
        quotes.forEach(q -> log.info("{} O:{} H:{} L:{} C:{} V:{}",
                q.getDate(), q.getOpen(), q.getHigh(), q.getLow(), q.getClose(), q.getVolume()));
    }
}
