package com.jquants;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jquants.model.DailyQuote;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AppTest {

    @Test
    void dailyQuoteDeserializes() throws Exception {
        String json = """
                {
                  "Code": "72030",
                  "Date": "2024-01-04",
                  "Open": 2500.0,
                  "High": 2550.0,
                  "Low": 2490.0,
                  "Close": 2530.0,
                  "Volume": 1000000.0
                }
                """;
        DailyQuote quote = new ObjectMapper().readValue(json, DailyQuote.class);
        assertEquals("72030", quote.getCode());
        assertEquals(2530.0, quote.getClose());
    }
}
