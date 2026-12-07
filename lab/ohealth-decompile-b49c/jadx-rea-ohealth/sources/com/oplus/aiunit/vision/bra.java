package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.health.base.i18n.LanguageService;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.Locale;

/* loaded from: classes8.dex */
public class bra {
    public static String a() {
        Locale localeF = f();
        f2b.c("LanguageUtils", "[getLocale] language: " + localeF.getLanguage() + "_" + localeF.getCountry());
        return localeF.getLanguage() + "_" + localeF.getCountry();
    }

    public static String b() {
        Locale localeF = f();
        f2b.c("LanguageUtils", "[getLocale] language: " + localeF.getLanguage() + "-" + localeF.getCountry());
        return localeF.getLanguage() + "-" + localeF.getCountry();
    }

    public static String c() {
        Locale localeF = f();
        f2b.c("LanguageUtils", "localeLanguage : " + localeF.getLanguage());
        return localeF.getLanguage();
    }

    public static String d() {
        if (!i1f.c()) {
            return g();
        }
        LanguageService languageService = (LanguageService) u1.c().g(LanguageService.class);
        return languageService == null ? a() : languageService.Q();
    }

    public static String e() {
        return a();
    }

    public static Locale f() {
        Locale locale = jf8.a().getResources().getConfiguration().getLocales().get(0);
        return locale == null ? Locale.getDefault() : locale;
    }

    public static String g() {
        String strA = a();
        return (i1f.c() || Arrays.asList("zh_CN", "zh_TW", "en_US", "zh_HK").contains(strA)) ? strA : "en_US";
    }

    @Deprecated
    public static boolean h() {
        return "ar".equals(c());
    }

    @Deprecated
    public static boolean i() {
        return Locale.CHINA.getLanguage().equals(c());
    }

    @Deprecated
    public static boolean j() {
        return Locale.ENGLISH.getLanguage().equals(c());
    }

    @Deprecated
    public static boolean k(String str) {
        String strC = c();
        f2b.u("LanguageUtils", "isTagLanguage locale：" + strC);
        return str.equals(strC);
    }

    @Deprecated
    public static boolean l() {
        return "ug".equals(c());
    }

    public static String m() {
        return b();
    }

    public static String n() {
        String strC = c();
        return TextUtils.isEmpty(strC) ? Locale.CHINA.getLanguage() : strC;
    }

    public static String o(String str, double d) {
        return new DecimalFormat(str).format(d);
    }
}
