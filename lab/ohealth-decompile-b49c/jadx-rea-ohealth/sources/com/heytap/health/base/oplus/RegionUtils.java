package com.heytap.health.base.oplus;

import android.text.TextUtils;
import android.util.Pair;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* loaded from: classes8.dex */
public class RegionUtils {
    public static final String[] a = {"IE", "EE", "AT", "BG", "BE", "IS", "PL", "DK", "FR", "DE", "FI", "NL", "CZ", "HR", "LV", "LT", "LI", "LU", "RO", "MT", "NO", "PT", "SE", "CH", "RS", "YU", "CY", "SK", "SI", "ES", "GR", "HU", "IT", "UK", "GB", "AX", "GF", "GP", "PF", "TF"};
    public static final String[] b = {"DZ", "OM", "EG", "AU", "PK", "BH", "PH", "KH", "QA", "KE", "LB", "MY", "BD", "MM", "MA", "MX", "NP", "NG", "JP", "SA", "LK", "TH", "TN", "UA", "SG", "NZ", "IQ", "ID", "JO", "TR", "MD"};
    public static final String[] c = {"IN", "IN-D"};
    public static final List<Pair<String, String>> d;
    public static final String[] e;

    public enum AccountRegion {
        EU,
        IN,
        CN,
        KZ,
        RU,
        VN,
        SG,
        US,
        OTHER
    }

    static {
        ArrayList arrayList = new ArrayList();
        d = arrayList;
        arrayList.add(new Pair("IN", "IN-D"));
        arrayList.add(new Pair("UK", "GB"));
        arrayList.add(new Pair("ZR", "CD"));
        e = new String[]{"TR", "MD", "AX", "GF", "GP", "PF", "TF"};
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static AccountRegion a(String str) {
        char c2 = 0;
        if (TextUtils.isEmpty(str)) {
            return AccountRegion.OTHER;
        }
        String upperCase = str.toUpperCase();
        for (String str2 : a) {
            if (b(upperCase, str2)) {
                return AccountRegion.EU;
            }
        }
        for (String str3 : b) {
            if (b(upperCase, str3)) {
                return AccountRegion.SG;
            }
        }
        for (String str4 : c) {
            if (b(upperCase, str4)) {
                return AccountRegion.IN;
            }
        }
        String upperCase2 = upperCase.toUpperCase();
        upperCase2.getClass();
        switch (upperCase2.hashCode()) {
            case 2155:
                if (!upperCase2.equals("CN")) {
                    c2 = 65535;
                    break;
                }
                break;
            case 2415:
                if (upperCase2.equals("KZ")) {
                    c2 = 1;
                    break;
                }
                break;
            case 2627:
                if (upperCase2.equals("RU")) {
                    c2 = 2;
                    break;
                }
                break;
            case 2718:
                if (upperCase2.equals("US")) {
                    c2 = 3;
                    break;
                }
                break;
            case 2744:
                if (upperCase2.equals("VN")) {
                    c2 = 4;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                return AccountRegion.CN;
            case 1:
                return AccountRegion.KZ;
            case 2:
                return AccountRegion.RU;
            case 3:
                return AccountRegion.US;
            case 4:
                return AccountRegion.VN;
            default:
                return AccountRegion.OTHER;
        }
    }

    public static boolean b(String str, String str2) {
        if (TextUtils.equals(str, str2)) {
            return true;
        }
        return !(c(str) == null && c(str2) == null) && Objects.equals(c(str), c(str2));
    }

    public static Pair<String, String> c(String str) {
        for (Pair<String, String> pair : d) {
            if (TextUtils.equals(str, (CharSequence) pair.first) || TextUtils.equals(str, (CharSequence) pair.second)) {
                return pair;
            }
        }
        return null;
    }

    public static boolean d(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        for (String str2 : e) {
            if (b(str, str2)) {
                return true;
            }
        }
        return false;
    }
}
