package com.oplus.aiunit.vision;

import java.util.HashMap;

/* loaded from: classes11.dex */
public interface my0 {
    static HashMap<String, Object> a(String str, String str2) {
        HashMap<String, Object> map = new HashMap<>();
        map.put(str, str2);
        return map;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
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
        if (i == 34) {
            return "6";
        }
        if (i == 909) {
            return "1";
        }
        if (i != 9 && i != 10) {
            switch (i) {
                case 12:
                    return "4";
                case 13:
                case 14:
                case 15:
                case 17:
                    return "1";
                case 16:
                case 18:
                    break;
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
                            break;
                        case 104:
                            return "5";
                        default:
                            return "0";
                    }
            }
        }
        return "3";
    }

    static void c(int i) {
        dxg.g("20107", a("sportsType", b(i)));
    }

    static void d(int i) {
        dxg.g("20108", a("sportsType", b(i)));
    }

    static void e(int i) {
        dxg.g("20204", a("sportsType", b(i)));
    }

    static void f(int i) {
        dxg.g("20106", a("sportsType", b(i)));
    }
}
