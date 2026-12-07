package oi;

import android.content.Context;
import android.text.TextUtils;
import com.heytap.health.base.oplus.RegionUtils;
import com.oplus.aiunit.vision.bra;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fd9;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.nl0;
import com.oplus.aiunit.vision.tg0;
import com.oplus.aiunit.vision.uy6;
import com.oplus.aiunit.vision.v9k;

/* loaded from: classes8.dex */
public class b {
    public static final String a;
    public static final String b;
    public static final String c;
    public static final String d;
    public static final String e;
    public static String f;
    public static String g;
    public static String h;
    public static String i;
    public static String j;
    public static String k;
    public static String l;
    public static String m;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[RegionUtils.AccountRegion.values().length];
            a = iArr;
            try {
                iArr[RegionUtils.AccountRegion.IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[RegionUtils.AccountRegion.EU.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[RegionUtils.AccountRegion.US.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: oi.b$b, reason: collision with other inner class name */
    public static class C0645b {
        public static final String a() {
            return b.d() + "bracelet-tips/userguide.html";
        }

        public static String b() {
            return b.d() + "statement/index.html?contentType=1";
        }

        public static String c() {
            return b.d() + "statement/index.html?contentType=0";
        }

        public static String d() {
            return b.d() + "machin-protocol/index.html?contentType=1";
        }

        public static String e() {
            return b.d() + "weekly/health-weekly.html";
        }
    }

    static {
        StringBuilder sb = new StringBuilder();
        Context contextA = v9k.a();
        String str = tg0.p;
        sb.append(uy6.a(contextA, str));
        sb.append("/sporthealth/");
        a = sb.toString();
        b = uy6.a(v9k.a(), tg0.r) + "/sporthealth/";
        c = uy6.a(v9k.a(), tg0.w);
        d = uy6.a(v9k.a(), str) + "/h5/";
        e = uy6.a(v9k.a(), tg0.q);
        f = "https://esa-reg-sg.myoppo.com";
        g = "https://esa-reg-in.myoas.com";
        h = "https://esa-reg-eup.myoppo.com";
        i = "https://esa-reg-us.myoppo.com";
        j = "https://id.heytap.com/information/us-server-offline?source=ohealth";
        k = "https://accounts.oneplus.com/information/oneplus-oversea-us-server-offline?source=ohealth";
        l = "https://id.heytap.com/v3/user-center/account-deletion/apply?source=com.heytap.health.international";
        m = "https://accounts.oneplus.com/v3/user-center/account-deletion/apply?source=com.heytap.health.international";
    }

    public static String a() {
        if (!ml0.s()) {
            return e;
        }
        RegionUtils.AccountRegion accountRegionB = nl0.b(v9k.a());
        int i2 = a.a[accountRegionB.ordinal()];
        String str = i2 != 1 ? i2 != 2 ? "https://sport-ai-sg.heytapmobile.com/sporthealth/" : "https://sport-ai-fr.heytapmobile.com/sporthealth/" : "https://sport-ai-in.heytapmobile.com/sporthealth/";
        f2b.c("HealthUrls", "getAiApiPath | url=" + str + " accountRegion=" + accountRegionB);
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String b() {
        String str;
        RegionUtils.AccountRegion accountRegionB = nl0.b(v9k.a());
        if (!ml0.s()) {
            str = accountRegionB == RegionUtils.AccountRegion.EU ? b : a;
        } else if (accountRegionB != RegionUtils.AccountRegion.SG) {
            if (accountRegionB == RegionUtils.AccountRegion.IN) {
                str = "https://india-sport.health.heytapmobile.com/sporthealth/";
            } else if (accountRegionB != RegionUtils.AccountRegion.VN) {
                str = accountRegionB == RegionUtils.AccountRegion.EU ? "https://eu-sport.health.heytapmobile.com/health/" : accountRegionB == RegionUtils.AccountRegion.US ? "https://sport-health-us.heytapmobile.com/health/" : "https://aps-sport.health.heytapmobile.com/sporthealth/";
            }
        }
        f2b.c("HealthUrls", "getApiPath | url=" + str + " accountRegion=" + accountRegionB);
        return str;
    }

    public static String c() {
        return d() + "statement/index.html?newPrivacyStatement=true&appPackName=com.heytap.health.international&contentType=13&osType=1&langCode=" + bra.d().replace("_", "-");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String d() {
        String str;
        RegionUtils.AccountRegion accountRegionB = nl0.b(v9k.a());
        if (!ml0.s()) {
            str = d;
        } else if (accountRegionB != RegionUtils.AccountRegion.SG) {
            if (accountRegionB == RegionUtils.AccountRegion.IN) {
                str = "https://india-sport.health.heytapmobile.com/h5/";
            } else if (accountRegionB != RegionUtils.AccountRegion.VN) {
                str = accountRegionB == RegionUtils.AccountRegion.EU ? "https://eu-sport.health.heytapmobile.com/h5/" : accountRegionB == RegionUtils.AccountRegion.US ? "https://us-health.heytap.com/h5/" : "https://aps-sport.health.heytapmobile.com/h5/";
            }
        }
        f2b.c("HeathUrls", "getH5Path | url=" + str + " accountRegion=" + accountRegionB);
        return str;
    }

    public static String e() {
        RegionUtils.AccountRegion accountRegionB = nl0.b(v9k.a());
        String str = (accountRegionB == RegionUtils.AccountRegion.SG || accountRegionB == RegionUtils.AccountRegion.VN) ? "https://ilogkit-service-sg.allawnos.com/phone/problem/feedback/report" : accountRegionB == RegionUtils.AccountRegion.IN ? "https://ilogkit-service-in.allawnos.com/phone/problem/feedback/report" : "";
        f2b.c("HealthUrls", "getLogKitPath | url=" + str + " accountRegion=" + accountRegionB);
        return str;
    }

    public static String f() {
        RegionUtils.AccountRegion accountRegionB = nl0.b(v9k.a());
        String str = (accountRegionB == RegionUtils.AccountRegion.SG || accountRegionB == RegionUtils.AccountRegion.VN) ? "https://ostorage-ocloud-sg.allawnos.com" : accountRegionB == RegionUtils.AccountRegion.IN ? "https://ostorage-ocloud-in.allawnos.com" : "";
        f2b.c("HealthUrls", "getOCloudPath | url=" + str + " accountRegion=" + accountRegionB);
        return str;
    }

    public static String g() {
        return d() + "statement/index.html?appPackName=com.heytap.health.international&osType=1&contentType=12&langCode=" + bra.d().replace("_", "-") + "&newPrivacyStatement=true&appVersion=" + ml0.h();
    }

    public static String h(RegionUtils.AccountRegion accountRegion) {
        int i2 = a.a[accountRegion.ordinal()];
        String str = i2 != 1 ? i2 != 2 ? i2 != 3 ? f : i : h : g;
        f2b.c("WarrantCardApi", "getHost | url=" + fd9.a(str) + " region=" + accountRegion);
        return str;
    }

    public static String i(String str) {
        if (TextUtils.isEmpty(str)) {
            return h(nl0.b(v9k.a()));
        }
        String upperCase = str.toUpperCase();
        RegionUtils.AccountRegion accountRegion = (TextUtils.equals(upperCase, "EU") || TextUtils.equals(upperCase, "EUEX")) ? RegionUtils.AccountRegion.EU : TextUtils.equals(upperCase, "IN") ? RegionUtils.AccountRegion.IN : TextUtils.equals(upperCase, "US") ? RegionUtils.AccountRegion.US : RegionUtils.AccountRegion.SG;
        String strH = h(accountRegion);
        f2b.c("WarrantCardApi", "getHost | url=" + fd9.a(strH) + " deviceRegion=" + upperCase + " region=" + accountRegion);
        return strH;
    }

    public static boolean j() {
        RegionUtils.AccountRegion accountRegionB = nl0.b(v9k.a());
        return (accountRegionB == RegionUtils.AccountRegion.IN || accountRegionB == RegionUtils.AccountRegion.SG || accountRegionB == RegionUtils.AccountRegion.VN) ? false : true;
    }
}
