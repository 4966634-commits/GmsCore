package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;

/* loaded from: classes4.dex */
public final class wrq {
    public static final ImmutableSet<String> a = ImmutableSet.of("_in", "_xa", "_xu", "_aq", "_aa", "_ai", "_ac", "campaign_details", "_ug", "_iapx", "_exp_set", "_exp_clear", "_exp_activate", "_exp_timeout", "_exp_expire");
    public static final ImmutableList<String> b = ImmutableList.of("_e", "_f", "_iap", "_s", "_au", "_ui", "_cd");
    public static final ImmutableList<String> c = ImmutableList.of("auto", zzfjs.zzaA, "am");
    public static final ImmutableList<String> d = ImmutableList.of("_r", "_dbg");
    public static final ImmutableList<String> e = new ImmutableList.a().k(p0s.a).k(p0s.b).e();
    public static final ImmutableList<String> f = ImmutableList.of("^_ltv_[A-Z]{3}$", "^_cc[1-5]{1}$");

    public static String a(String str) {
        String strA = l0s.a(str);
        return strA != null ? strA : str;
    }

    public static void b(String str, String str2, Bundle bundle) {
        if ("clx".equals(str) && "_ae".equals(str2)) {
            bundle.putLong("_r", 1L);
        }
    }

    public static boolean c(String str, Bundle bundle) {
        if (b.contains(str)) {
            return false;
        }
        if (bundle == null) {
            return true;
        }
        ImmutableList<String> immutableList = d;
        int size = immutableList.size();
        int i = 0;
        while (i < size) {
            String str2 = immutableList.get(i);
            i++;
            if (bundle.containsKey(str2)) {
                return false;
            }
        }
        return true;
    }

    public static boolean d(String str, String str2) {
        if ("_ce1".equals(str2) || "_ce2".equals(str2)) {
            return str.equals("fcm") || str.equals("frc");
        }
        if ("_ln".equals(str2)) {
            return str.equals("fcm") || str.equals("fiam");
        }
        if (e.contains(str2)) {
            return false;
        }
        ImmutableList<String> immutableList = f;
        int size = immutableList.size();
        int i = 0;
        while (i < size) {
            String str3 = immutableList.get(i);
            i++;
            if (str2.matches(str3)) {
                return false;
            }
        }
        return true;
    }

    public static boolean e(String str, String str2, Bundle bundle) {
        if (!"_cmp".equals(str2)) {
            return true;
        }
        if (!g(str) || bundle == null) {
            return false;
        }
        ImmutableList<String> immutableList = d;
        int size = immutableList.size();
        int i = 0;
        while (i < size) {
            String str3 = immutableList.get(i);
            i++;
            if (bundle.containsKey(str3)) {
                return false;
            }
        }
        str.getClass();
        switch (str) {
            case "fcm":
                bundle.putString("_cis", "fcm_integration");
                return true;
            case "fdl":
                bundle.putString("_cis", "fdl_integration");
                return true;
            case "fiam":
                bundle.putString("_cis", "fiam_integration");
                return true;
            default:
                return false;
        }
    }

    public static boolean f(String str) {
        return !a.contains(str);
    }

    public static boolean g(String str) {
        return !c.contains(str);
    }
}
