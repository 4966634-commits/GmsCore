package com.heytap.weather;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.f2b;

@Keep
/* loaded from: classes7.dex */
public enum Hosts {
    VIETNAM("VN", "https://weather-server-vn.allawnos.com"),
    RUSSIA("RU", "https://weather-server-ru.allawnos.com"),
    EU("EU", "https://weather-server-eu.allawnos.com"),
    KAZAKHSTAN("KZ", "https://weather-server-kz.allawnos.com"),
    INDIA("IN", "https://weather-server-in.allawnos.com"),
    SINGAPORE("SG", "https://weather-server-sg.allawnos.com"),
    AMERICA("US", "https://weather-server-us.allawnos.com");

    private final String host;
    private final String region;

    Hosts(String str, String str2) {
        this.region = str;
        this.host = str2;
    }

    public static String getHostByRegion(Boolean bool, String str) {
        for (Hosts hosts : values()) {
            if (hosts.region.equals(str)) {
                String host = hosts.getHost();
                f2b.c("HtWeather_WeatherSyncApp", "[getHostByRegion] --> hit, host=" + hosts.getRegion());
                return host;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("[getHostByRegion] --> host=");
        Hosts hosts2 = SINGAPORE;
        sb.append(hosts2.getRegion());
        f2b.c("HtWeather_WeatherSyncApp", sb.toString());
        return hosts2.getHost();
    }

    public String getHost() {
        return this.host;
    }

    public String getRegion() {
        return this.region;
    }
}
