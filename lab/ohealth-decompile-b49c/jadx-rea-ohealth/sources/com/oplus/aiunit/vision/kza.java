package com.oplus.aiunit.vision;

import android.os.LocaleList;
import android.text.TextUtils;
import java.util.Locale;

/* loaded from: classes8.dex */
public class kza {
    public static final Locale a = Locale.ENGLISH;

    public static String a() {
        Locale locale = a;
        LocaleList locales = jf8.a().getResources().getConfiguration().getLocales();
        if (locales != null && locales.size() > 0) {
            locale = locales.get(0);
        }
        f2b.c("JsLocale", "onFetchLocale---language: " + locale.getLanguage() + "-" + locale.getCountry());
        return locale.getLanguage() + "-" + locale.getCountry();
    }

    public static boolean b() {
        Locale locale = a;
        LocaleList locales = jf8.a().getResources().getConfiguration().getLocales();
        if (!locales.isEmpty()) {
            locale = locales.get(0);
        }
        return TextUtils.equals(locale.getLanguage(), "zh");
    }
}
