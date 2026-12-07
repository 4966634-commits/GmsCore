package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.heytap.health.base.constant.LaunchConstant;
import com.heytap.health.base.oplus.RegionUtils;
import com.heytap.sporthealth.blib.Consistents;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public class dxg {

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[RegionUtils.AccountRegion.values().length];
            a = iArr;
            try {
                iArr[RegionUtils.AccountRegion.CN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[RegionUtils.AccountRegion.EU.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[RegionUtils.AccountRegion.IN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[RegionUtils.AccountRegion.SG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[RegionUtils.AccountRegion.VN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static class b {
        public static void a() {
            RegionUtils.AccountRegion accountRegionB = nl0.b(jf8.a());
            if (accountRegionB == RegionUtils.AccountRegion.SG || accountRegionB == RegionUtils.AccountRegion.IN) {
                boolean zH = hnh.m("ActiviateReporter").h("90104", false);
                f2b.c("DCSSDK-V2_ReportUtil", "ActiviateReporter hasReport=" + zH);
                if (zH) {
                    return;
                }
                hnh.m("ActiviateReporter").D("90104", true);
                dxg.h("90104", "google_play");
            }
        }
    }

    public static String a() {
        int i = a.a[RegionUtils.a(nl0.a(jf8.a())).ordinal()];
        if (i == 1) {
            return "CN";
        }
        if (i == 2) {
            return "EU";
        }
        if (i == 3) {
            return "IN";
        }
        if (i == 4 || i == 5) {
            return "SG";
        }
        return null;
    }

    public static void b() throws PackageManager.NameNotFoundException {
        boolean zD = d();
        f2b.o("DCSSDK-V2_ReportUtil", "refreshApkBuildInfo needUpload=" + zD);
        if (zD) {
            if (qqc.a) {
                f2b.o("DCSSDK-V2_ReportUtil", "NearxTrackUtil.sHasInit=true");
                return;
            }
            Context contextA = jf8.a();
            m7l.g(contextA);
            qqc.b();
            qqc.d("openid = " + m7l.d(contextA));
            if (m7l.h()) {
                return;
            }
            String strG = xim.g();
            qqc.d("setCustomClientId = " + strG);
            qqc.n(strG);
        }
    }

    public static String c(Map<String, Object> map) {
        StringBuilder sb = new StringBuilder();
        sb.append("map = { ");
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (entry != null) {
                sb.append(entry.getKey());
                sb.append(" : ");
                sb.append(entry.getValue());
            }
        }
        sb.append(" }");
        return sb.toString();
    }

    public static boolean d() {
        boolean z = false;
        boolean zH = hnh.m(LaunchConstant.OOBE_NAME).h(LaunchConstant.IS_AGREE_PROTOCOL, false);
        if (!zH) {
            f2b.o("DCSSDK-V2_ReportUtil", "needUpload:  isProtocolGrant is " + zH);
            return false;
        }
        boolean z2 = hnh.l().p("key_user_experience_plan", 0) != 0;
        boolean zC = au9.b().c();
        boolean zG = hnh.m(LaunchConstant.OOBE_NAME).g(LaunchConstant.IS_HAVE_INTERNET);
        boolean zD = nl0.d();
        RegionUtils.AccountRegion accountRegionB = nl0.b(jf8.a());
        if ((accountRegionB == RegionUtils.AccountRegion.SG || accountRegionB == RegionUtils.AccountRegion.IN) && zG && zC && z2 && zH) {
            z = true;
        }
        f2b.o("DCSSDK-V2_ReportUtil", "needUpload | isLogin=" + zC + " hasNetwork=" + zG + " netRequestEnable=" + z + " inVersion=" + zD + " joinExperiencePlan=" + z2 + " isProtocolGrant=" + zH);
        return z;
    }

    public static void e() {
        boolean zD = d();
        f2b.o("DCSSDK-V2_ReportUtil", "refreshApkBuildInfo needUpload=" + zD);
        if (zD) {
            qqc.p();
            qqc.o();
        }
    }

    public static void f(String str) {
        boolean zD = d();
        f2b.c("DCSSDK-V2_ReportUtil", "eventId = " + str + " needUpload=" + zD);
        if (zD) {
            qqc.l(str, new HashMap());
        } else {
            f2b.o("DCSSDK-V2_ReportUtil", "report 2 cancel: isEUVersion true!");
        }
    }

    public static void g(String str, HashMap<String, Object> map) {
        f2b.c("DCSSDK-V2_ReportUtil", "report() called with: eventId = [" + str + "]");
        boolean zD = d();
        f2b.c("DCSSDK-V2_ReportUtil", "eventId = " + str + Consistents.CONTACT_DOS + c(map) + " needUpload=" + zD);
        if (zD) {
            qqc.l(str, map);
        } else {
            f2b.o("DCSSDK-V2_ReportUtil", "report 1 cancel: isEUVersion true!");
        }
    }

    public static void h(String str, String str2) {
        f2b.o("DCSSDK-V2_ReportUtil", "reportTypeMap eventId=" + str + " mapValues=" + str2);
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        HashMap map = new HashMap();
        map.put("type", str2);
        g(str, map);
    }

    public static void i(Context context, String str, String str2, String str3) {
    }

    public static void j(Context context, String str) throws PackageManager.NameNotFoundException {
        f2b.c("DCSSDK-V2_ReportUtil", "setSsoID>> " + str);
        b();
        qqc.p();
    }
}
