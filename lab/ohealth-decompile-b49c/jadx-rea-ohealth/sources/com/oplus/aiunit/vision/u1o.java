package com.oplus.aiunit.vision;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes8.dex */
public class u1o {
    public static void a(int i) {
        d(i, null, -1, -1);
    }

    public static void b(int i, int i2) {
        d(i, null, i2, -1);
    }

    public static void c(int i, String str) {
        d(i, str, -1, -1);
    }

    public static void d(int i, String str, int i2, int i3) {
        e(null, i, str, i2, i3);
    }

    public static void e(xq5 xq5Var, int i, String str, int i2, int i3) {
        f(xq5Var, h(i, str, i2, i3));
    }

    public static void f(xq5 xq5Var, Map<String, Object> map) {
        yq5.d(xq5Var, map);
    }

    public static void g(Map<String, Object> map) {
        yq5.f(map);
    }

    @NotNull
    public static HashMap<String, Object> h(int i, String str, int i2, int i3) {
        HashMap<String, Object> map = new HashMap<>();
        if (i != -1) {
            map.put("moduleid", Integer.valueOf(i));
        }
        if (i2 != -1) {
            map.put("position1", Integer.valueOf(i2));
        }
        if (i3 != -1) {
            map.put("position2", Integer.valueOf(i3));
        }
        if (!TextUtils.isEmpty(str)) {
            map.put("element", str);
        }
        return map;
    }

    public static void i(String str, String str2, Map<String, Object> map) {
        yq5.c(str, str2, map);
    }

    public static void j(String str, Map<String, Object> map) {
        yq5.e(str, map);
    }

    public static void k(int i, String str) {
        l(i, str, -1, -1);
    }

    public static void l(int i, String str, int i2, int i3) {
        n(null, i, str, i2, i3);
    }

    public static void m(int i, Map<String, Object> map) {
        HashMap<String, Object> mapH = h(i, null, -1, -1);
        mapH.putAll(map);
        o(null, mapH);
    }

    public static void n(xq5 xq5Var, int i, String str, int i2, int i3) {
        o(xq5Var, h(i, str, i2, i3));
    }

    public static void o(xq5 xq5Var, Map<String, Object> map) {
        yq5.g(xq5Var, map);
    }
}
