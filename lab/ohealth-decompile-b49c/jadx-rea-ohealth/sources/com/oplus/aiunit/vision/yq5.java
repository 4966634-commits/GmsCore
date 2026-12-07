package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public class yq5 {
    public static xq5 a;

    public static void a(Map<String, Object> map, xq5 xq5Var) {
        if (xq5Var == null || map == null) {
            return;
        }
        if (!TextUtils.isEmpty(xq5Var.d())) {
            map.put(DBTableConstants.ECGRecordTable.DEVICE_VERSION, xq5Var.d());
        }
        if (!TextUtils.isEmpty(xq5Var.b())) {
            map.put("device_model", xq5Var.b());
        }
        if (!TextUtils.isEmpty(xq5Var.c())) {
            map.put("device_sn", xq5Var.c());
        }
        if (TextUtils.isEmpty(xq5Var.a())) {
            return;
        }
        map.put("device_mac", xq5Var.a());
    }

    public static void b(xq5 xq5Var, Map<String, Object> map) {
        if (xq5Var != null) {
            a = xq5Var;
        }
        a(map, a);
        a = null;
    }

    public static void c(String str, String str2, Map<String, Object> map) {
        try {
            qqc.k(str, str2, map);
        } catch (Exception e) {
            f2b.v("DeviceBiReportUtil", "exception e " + e);
        }
    }

    public static void d(xq5 xq5Var, Map<String, Object> map) {
        try {
            b(xq5Var, map);
            f(map);
        } catch (Exception e) {
            f2b.v("DeviceBiReportUtil", "exception e " + e);
        }
    }

    public static void e(String str, Map<String, Object> map) {
        try {
            qqc.l(str, new HashMap(map));
        } catch (Exception e) {
            f2b.v("DeviceBiReportUtil", "exception e " + e);
        }
    }

    public static void f(Map<String, Object> map) {
        if (map == null) {
            return;
        }
        try {
            qqc.a(map);
            qqc.l(2002, new HashMap(map));
        } catch (Exception e) {
            f2b.v("DeviceBiReportUtil", "exception e " + e);
        }
    }

    public static void g(xq5 xq5Var, Map<String, Object> map) {
        try {
            b(xq5Var, map);
            h(map);
        } catch (Exception e) {
            f2b.v("DeviceBiReportUtil", "exception e " + e);
        }
    }

    public static void h(Map<String, Object> map) {
        if (map == null) {
            return;
        }
        try {
            qqc.a(map);
            qqc.l(2000, new HashMap(map));
        } catch (Exception e) {
            f2b.v("DeviceBiReportUtil", "exception e " + e);
        }
    }
}
