package com.oplus.aiunit.vision;

import com.heytap.health.base.oplus.RegionUtils;

/* loaded from: classes11.dex */
public class oz6 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[RegionUtils.AccountRegion.values().length];
            a = iArr;
            try {
                iArr[RegionUtils.AccountRegion.EU.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[RegionUtils.AccountRegion.IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[RegionUtils.AccountRegion.US.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public oz6(String str, String str2, String str3, String str4, String str5) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
    }

    public static oz6 a() {
        int i = a.a[nl0.b(v9k.a()).ordinal()];
        if (i == 1) {
            return new oz6("watch_client", "rmY@uC2B1PxV0HcP", "Qxca", "r9YRY9mDNu490Ru9RKeKbfnHF8b6PMycP0IMYWx5oBGW7pgg", "24mBGggN2A0NwDfB");
        }
        if (i != 2 && i == 3) {
            return new oz6("watch_client", "FllUAATA", "ftHFj", "2aLhBJ2gMrAJ2vynjbFMsYaD4GUMU6Qsca3LtMaoZxcTNFCB", "jH0Wyj465t71CWip");
        }
        return new oz6("watch_client", "4jx6jHKB", "q(zm4g3*", "cADs2Q7LhZqaPKYeVmG2eIrqvmZAyyvA3g62CscFFJE1BAC1", "yRbfU44IGu3E9Gz2");
    }

    public static oz6 b(String str) {
        str.getClass();
        switch (str) {
            case "EU":
            case "EUEX":
                return new oz6("watch_client", "rmY@uC2B1PxV0HcP", "Qxca", "r9YRY9mDNu490Ru9RKeKbfnHF8b6PMycP0IMYWx5oBGW7pgg", "24mBGggN2A0NwDfB");
            case "IN":
                return new oz6("watch_client", "4jx6jHKB", "q(zm4g3*", "cADs2Q7LhZqaPKYeVmG2eIrqvmZAyyvA3g62CscFFJE1BAC1", "yRbfU44IGu3E9Gz2");
            case "US":
                return new oz6("watch_client", "FllUAATA", "ftHFj", "2aLhBJ2gMrAJ2vynjbFMsYaD4GUMU6Qsca3LtMaoZxcTNFCB", "jH0Wyj465t71CWip");
            default:
                return new oz6("watch_client", "4jx6jHKB", "q(zm4g3*", "cADs2Q7LhZqaPKYeVmG2eIrqvmZAyyvA3g62CscFFJE1BAC1", "yRbfU44IGu3E9Gz2");
        }
    }
}
