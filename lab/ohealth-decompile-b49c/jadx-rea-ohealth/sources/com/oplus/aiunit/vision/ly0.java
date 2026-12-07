package com.oplus.aiunit.vision;

import java.util.HashMap;

/* loaded from: classes7.dex */
public interface ly0 {
    static HashMap<String, Object> a(String str, String str2) {
        HashMap<String, Object> map = new HashMap<>();
        map.put(str, str2);
        return map;
    }

    static String b(int i) {
        if (i == 1) {
            return "2";
        }
        if (i == 2) {
            return "1";
        }
        if (i == 3) {
            return "6";
        }
        if (i == 7) {
            return "5";
        }
        if (i == 22) {
            return "1";
        }
        if (i == 34) {
            return "6";
        }
        if (i == 127 || i == 909) {
            return "1";
        }
        if (i == 9) {
            return "3";
        }
        if (i == 10) {
            return "1";
        }
        switch (i) {
            case 12:
                return "4";
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                return "1";
            case 19:
                return "2";
            default:
                switch (i) {
                    case 100:
                        return "1";
                    case 101:
                        return "2";
                    case 102:
                        return "6";
                    case 103:
                        return "3";
                    case 104:
                        return "5";
                    default:
                        return "0";
                }
        }
    }

    static void c(int i) {
        dxg.g("20202", a("trainID", b(i)));
    }
}
