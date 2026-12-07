package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;

@SuppressLint({"SimpleDateFormat"})
/* loaded from: classes7.dex */
public class m5q {
    public static List a;
    public static boolean b;
    public static String c;

    static {
        ArrayList arrayList = new ArrayList();
        a = arrayList;
        arrayList.add(1);
        a.add(2);
        b = true;
        c = "test";
    }

    public static String a(Object obj) {
        return "LS-BLE";
    }

    public static void b() {
        b = false;
    }

    public static void c(Object obj, String str, int i) {
        if (!TextUtils.isEmpty(str) && b) {
            if (!f().equals("LifesenseBluetooth")) {
                if (a.contains(Integer.valueOf(i))) {
                    Log.d(a(obj), str);
                    return;
                }
                return;
            }
            if (i == 1) {
                Log.i(a(obj), str);
            }
            if (i == 2) {
                Log.i(a(obj), str);
            }
            if (i == 3) {
                Log.e(a(obj), str);
            }
        }
    }

    public static void d(String str) {
        c = str;
    }

    public static void e() {
        b = true;
    }

    public static String f() {
        return c;
    }
}
