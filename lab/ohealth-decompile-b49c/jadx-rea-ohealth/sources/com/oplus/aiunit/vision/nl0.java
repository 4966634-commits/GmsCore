package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.health.base.oplus.RegionUtils;
import com.heytap.health.base.router.libcore.LibCoreRrouterService;

/* loaded from: classes8.dex */
public class nl0 {
    public static final RegionUtils.AccountRegion[] a = {RegionUtils.AccountRegion.RU, RegionUtils.AccountRegion.CN};
    public static final RegionUtils.AccountRegion[] b = {RegionUtils.AccountRegion.VN, RegionUtils.AccountRegion.SG};

    public static String a(Context context) {
        String strF = ((LibCoreRrouterService) u1.c().a("/lib_core/LibCoreRrouterService").navigation()).f();
        f2b.c("AppVersion", "accountCountry country=" + strF + " process=" + c0f.a());
        return strF;
    }

    public static RegionUtils.AccountRegion b(Context context) {
        RegionUtils.AccountRegion accountRegionA = RegionUtils.a(a(context));
        f2b.c("AppVersion", "accountRegion | accountRegion=" + accountRegionA + " process=" + c0f.a());
        return accountRegionA;
    }

    public static boolean c() {
        RegionUtils.AccountRegion accountRegionB = b(v9k.a());
        RegionUtils.AccountRegion[] accountRegionArr = b;
        int length = accountRegionArr.length;
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            if (accountRegionArr[i] == accountRegionB) {
                z = true;
                break;
            }
            i++;
        }
        f2b.c("AppVersion", "isBandWatchFaceCloudVersion | isSupportCloud=" + z + " region=" + accountRegionB);
        return z;
    }

    public static boolean d() {
        RegionUtils.AccountRegion accountRegionB = b(v9k.a());
        f2b.c("AppVersion", "isINVersion | accountRegion=" + accountRegionB);
        return accountRegionB == RegionUtils.AccountRegion.IN;
    }

    public static boolean e(String str) {
        f2b.c("AppVersion", "AppVersion isLocalStatementRegion countryCode = " + str);
        return h(RegionUtils.a(str));
    }

    public static boolean f() {
        if (au9.b().c()) {
            return g(v9k.a());
        }
        return true;
    }

    public static boolean g(Context context) {
        boolean z;
        RegionUtils.AccountRegion accountRegionB = b(context);
        RegionUtils.AccountRegion[] accountRegionArr = a;
        int length = accountRegionArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                z = false;
                break;
            }
            if (accountRegionArr[i] == accountRegionB) {
                z = true;
                break;
            }
            i++;
        }
        f2b.c("AppVersion", "isNotHealthCloudVersion | isNotCloud=" + z + " region=" + accountRegionB + " MOCK_NOT_CLOUD=false");
        return z;
    }

    public static boolean h(RegionUtils.AccountRegion accountRegion) {
        boolean z;
        RegionUtils.AccountRegion[] accountRegionArr = a;
        int length = accountRegionArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                z = false;
                break;
            }
            if (accountRegionArr[i] == accountRegion) {
                z = true;
                break;
            }
            i++;
        }
        f2b.c("AppVersion", "isNotHealthCloudVersion | isNotCloud=" + z + " region=" + accountRegion + " MOCK_NOT_CLOUD=false");
        return z;
    }

    public static void i() {
        f2b.o("AppVersion", "reset");
    }
}
