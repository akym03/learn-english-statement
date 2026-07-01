package com.jquants.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class ListedInfo {

    @JsonProperty("Date")
    private String date;

    @JsonProperty("Code")
    private String code;

    @JsonProperty("CompanyName")
    private String companyName;

    @JsonProperty("CompanyNameEnglish")
    private String companyNameEnglish;

    @JsonProperty("Sector17Code")
    private String sector17Code;

    @JsonProperty("Sector17CodeName")
    private String sector17CodeName;

    @JsonProperty("Sector33Code")
    private String sector33Code;

    @JsonProperty("Sector33CodeName")
    private String sector33CodeName;

    @JsonProperty("ScaleCategory")
    private String scaleCategory;

    @JsonProperty("MarketCode")
    private String marketCode;

    @JsonProperty("MarketCodeName")
    private String marketCodeName;
}
