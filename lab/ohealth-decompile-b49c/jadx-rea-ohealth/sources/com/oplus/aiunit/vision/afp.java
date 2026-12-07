package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import androidx.annotation.NonNull;
import com.heytap.health.base.permission.PermissionsUtil;
import com.oplus.weatherservicesdk.model.WatchAttendCity;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/* loaded from: classes7.dex */
public class afp {
    public static final String a = uy6.a(jf8.a(), tg0.i).substring(0, 32);
    public static List<String> b;
    public static final HashSet<String> c;

    static {
        HashSet<String> hashSet = new HashSet<>();
        c = hashSet;
        hashSet.add("id");
        hashSet.add("th");
        hashSet.add("vi");
        hashSet.add("ru");
        hashSet.add("tr");
        hashSet.add("it");
        hashSet.add("fr");
        hashSet.add("nl");
        hashSet.add("de");
        hashSet.add("ja");
        hashSet.add("pt");
        hashSet.add("pl");
        hashSet.add("hi");
        hashSet.add("ms");
        hashSet.add("fi");
        hashSet.add("sv");
        hashSet.add("uk");
        hashSet.add("ro");
        hashSet.add("el");
        hashSet.add("da");
        hashSet.add("cs");
        hashSet.add("sk");
    }

    public static boolean a() {
        return l();
    }

    public static boolean b() {
        return k();
    }

    public static void c(List<WatchAttendCity> list, List<String> list2) {
        list2.clear();
        Iterator<WatchAttendCity> it = list.iterator();
        while (it.hasNext()) {
            list2.add(it.next().cityCode);
        }
    }

    @NonNull
    public static String d() {
        String lowerCase;
        String lowerCase2;
        lowerCase = Locale.getDefault().getLanguage().toLowerCase();
        lowerCase2 = Locale.getDefault().getCountry().toLowerCase();
        lowerCase.getClass();
        switch (lowerCase) {
            case "as":
            case "km":
            case "kn":
            case "lo":
            case "ml":
            case "mr":
            case "or":
            case "pa":
            case "ta":
            case "te":
                return "en";
            case "bo":
            case "ug":
                return "zh-cn";
            case "in":
                return "id";
            case "nb":
                return "no";
            case "zh":
                return "tw".equalsIgnoreCase(lowerCase2) ? "zh-tw" : "hk".equalsIgnoreCase(lowerCase2) ? "zh-hk" : "sg".equalsIgnoreCase(lowerCase2) ? "zh-sg" : "cn".equalsIgnoreCase(lowerCase2) ? "zh-cn" : "zh";
            case "fil":
                return "tl";
            default:
                return lowerCase;
        }
    }

    public static String e() {
        return hnh.l().t(f(hnh.l().t("user_ssoid")));
    }

    public static String f(String str) {
        return "KEY_DEFAULT_LOCATION_KEY" + str;
    }

    public static int g() {
        if (!wrc.f(jf8.a())) {
            return 1;
        }
        if (l()) {
            return !f0b.a(jf8.a()) ? 3 : 0;
        }
        return 2;
    }

    public static String[] h(Integer[] numArr) {
        int length = numArr.length;
        String[] strArr = new String[length];
        for (int i = 0; i < length; i++) {
            strArr[i] = jf8.a().getResources().getString(numArr[i].intValue());
        }
        return strArr;
    }

    public static String i() {
        return ecp.a(lo4.managerApi.getCurrActiveMac()).s5() ? j() : d();
    }

    public static String j() {
        String lowerCase = Locale.getDefault().getLanguage().toLowerCase();
        String lowerCase2 = Locale.getDefault().getCountry().toLowerCase();
        return "zh".equals(lowerCase) ? "tw".equalsIgnoreCase(lowerCase2) ? "zh-tw" : "hk".equalsIgnoreCase(lowerCase2) ? "zh-hk" : "sg".equalsIgnoreCase(lowerCase2) ? "zh-sg" : "zh-cn" : "es".equals(lowerCase) ? "es".equals(lowerCase2) ? "es-ES" : "es-US" : c.contains(lowerCase) ? lowerCase : "en";
    }

    public static boolean k() {
        Context contextA = jf8.a();
        return PermissionsUtil.b(contextA, "android.permission.ACCESS_FINE_LOCATION") || PermissionsUtil.b(contextA, "android.permission.ACCESS_COARSE_LOCATION");
    }

    public static boolean l() {
        return PermissionsUtil.b(jf8.a(), "android.permission.ACCESS_BACKGROUND_LOCATION");
    }

    public static synchronized boolean m(List<WatchAttendCity> list) {
        if (list == null) {
            f2b.c("HtWeather_WeatherUtils", "checkCityChange: watchAttendCities == null");
            return false;
        }
        LinkedList linkedList = new LinkedList();
        c(list, linkedList);
        if (b == null) {
            b = new LinkedList();
            f2b.c("HtWeather_WeatherUtils", "checkCityChange: mCityIds == null");
            b = linkedList;
            return false;
        }
        f2b.c("HtWeather_WeatherUtils", "currCityIds:" + linkedList + "    preCityIds" + b);
        if (linkedList.size() != b.size()) {
            f2b.c("HtWeather_WeatherUtils", "checkCityChange: watchAttendCities.size() != mCityIds.size()");
            b = linkedList;
            return true;
        }
        Iterator it = linkedList.iterator();
        Iterator<String> it2 = b.iterator();
        while (it.hasNext()) {
            if (!Objects.equals((String) it.next(), it2.next())) {
                b = linkedList;
                return true;
            }
        }
        return false;
    }

    public static boolean n() {
        int i;
        try {
            i = jf8.a().getPackageManager().getPackageInfo("com.coloros.weather.service", 0).versionCode;
        } catch (Exception e) {
            f2b.g("HtWeather_WeatherUtils", "catch exception = " + e.getMessage());
            i = 0;
        }
        return i >= 8000000;
    }

    public static boolean o(Context context, ContentObserver contentObserver) {
        boolean z = false;
        try {
            context.getContentResolver().registerContentObserver(Uri.parse("content://com.coloros.weather.service.provider.data/attent_city"), false, contentObserver);
            if (xim.o() >= 16) {
                z = true;
            }
        } catch (Exception unused) {
            f2b.g("HtWeather_WeatherUtils", "registerContentObserver failed. Because weather service does not exists!");
        }
        f2b.o("HtWeather_WeatherUtils", "isLinkeWeather-->isLinkage:" + z);
        return z;
    }

    public static boolean p() {
        return n() || !xim.E();
    }

    public static void q(String str) {
        hnh.l().B(f(hnh.l().t("user_ssoid")), str);
    }
}
