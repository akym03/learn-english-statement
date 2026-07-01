package com.jquants.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class DailyQuote {

    @JsonProperty("Code")
    private String code;

    @JsonProperty("Date")
    private String date;

    @JsonProperty("Open")
    private Double open;

    @JsonProperty("High")
    private Double high;

    @JsonProperty("Low")
    private Double low;

    @JsonProperty("Close")
    private Double close;

    @JsonProperty("Volume")
    private Double volume;

    @JsonProperty("TurnoverValue")
    private Double turnoverValue;

    @JsonProperty("AdjustmentFactor")
    private Double adjustmentFactor;

    @JsonProperty("AdjustmentOpen")
    private Double adjustmentOpen;

    @JsonProperty("AdjustmentHigh")
    private Double adjustmentHigh;

    @JsonProperty("AdjustmentLow")
    private Double adjustmentLow;

    @JsonProperty("AdjustmentClose")
    private Double adjustmentClose;

    @JsonProperty("AdjustmentVolume")
    private Double adjustmentVolume;
}
