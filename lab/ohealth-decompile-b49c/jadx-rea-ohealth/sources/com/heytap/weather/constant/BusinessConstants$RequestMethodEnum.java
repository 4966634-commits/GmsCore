package com.heytap.weather.constant;

/* loaded from: classes7.dex */
public enum BusinessConstants$RequestMethodEnum {
    LOCATION("location"),
    SEARCH("search"),
    WEATHERDATA("weatherData"),
    CHINACITY("chinaCityInfo"),
    HOTCITY("hotcity"),
    KEYCONVERT("keyConvert"),
    HOTCITY_V0("hotcityV0");

    private String value;

    BusinessConstants$RequestMethodEnum(String str) {
        this.value = str;
    }

    public String getValue() {
        return this.value;
    }
}
