package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.Locale;

/* loaded from: classes2.dex */
public class zqa {
    public static Locale a = new Locale("zh", "HK");

    public static boolean a(Locale locale, Locale locale2) {
        return locale != null && locale2 != null && TextUtils.equals(locale.getCountry(), locale2.getCountry()) && TextUtils.equals(locale.getLanguage(), locale2.getLanguage());
    }

    public static String b(Context context, String str, String str2, String str3) {
        Locale locale = new Locale(str2, str3);
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        configuration.setLocale(locale);
        return context.createConfigurationContext(configuration).getResources().getString(context.getResources().getIdentifier(str, TypedValues.Custom.S_STRING, context.getApplicationContext().getPackageName()));
    }

    public static Locale c(Context context) {
        if (context == null) {
            hnp.g("LanguageUtil", "[getLocaleForFourLang] context = null and return.");
            return Locale.ENGLISH;
        }
        Locale locale = context.getResources().getConfiguration().locale;
        return (a(locale, Locale.CHINA) || a(locale, Locale.TAIWAN) || a(locale, a)) ? locale : Locale.ENGLISH;
    }

    public static String d(String str) {
        try {
            Context contextA = jf8.a();
            Locale localeC = c(contextA);
            return b(contextA, str, localeC.getLanguage(), localeC.getCountry());
        } catch (Exception e) {
            hnp.g("LanguageUtil", "[getStringForFourLang] getException " + e.getMessage());
            return "";
        }
    }

    public static String e(String str) {
        try {
            Context contextA = jf8.a();
            Locale locale = contextA.getResources().getConfiguration().locale;
            return b(contextA, str, locale.getLanguage(), locale.getCountry());
        } catch (Exception e) {
            hnp.g("LanguageUtil", "[getStringForFourLang] getException " + e.getMessage());
            return "";
        }
    }
}
