package com.oplus.aiunit.vision;

import java.util.Locale;

/* loaded from: classes8.dex */
public class nwo {
    public static String a() {
        Locale locale = jf8.a().getResources().getConfiguration().getLocales().get(0);
        return ("zh".equalsIgnoreCase(locale.getLanguage()) && "CN".equalsIgnoreCase(locale.getCountry())) ? "相册" : "Photos";
    }

    public static String b() {
        Locale locale = jf8.a().getResources().getConfiguration().getLocales().get(0);
        return ("zh".equalsIgnoreCase(locale.getLanguage()) && "CN".equalsIgnoreCase(locale.getCountry())) ? "时钟" : "Clock";
    }
}
