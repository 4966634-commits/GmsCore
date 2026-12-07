package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class g5d {
    public static String a = "OOBEUtil";

    public static final int b(Context context, String str) {
        int iB = ifi.b(context.getApplicationContext(), "oobe_current_state/" + str);
        gp4.a(a, "getCurrentState, mac:" + str + ", state:" + iB);
        return iB;
    }

    public static String c(Context context) {
        return ifi.c(context, "oobe_current_mac");
    }

    public static String d(Context context) {
        return ifi.c(context, "oobe_devcie_model");
    }

    public static Intent e(String str, String str2) {
        Intent intent = new Intent();
        intent.putExtra("device_address", str);
        intent.putExtra("device_model", str2);
        return intent;
    }

    public static boolean f() {
        return 1 == ifi.b(null, "enter_oobe");
    }

    public static boolean g(String str, int i) {
        boolean z;
        String str2;
        if (((Boolean) ur5.d(str).a(new Function1() { // from class: com.oplus.aiunit.vision.f5d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((uv5) obj).F7());
            }
        })).booleanValue()) {
            z = i == 0 || 1 == i;
            str2 = "band";
        } else {
            z = (10 < i && 60 > i) || 10 == i || i == 0;
            str2 = "not band";
        }
        gp4.a(a, "oobeUndone, mac:" + str + ", type:" + str2 + ", undone:" + z + ", status:" + i);
        return z;
    }

    public static void h(Context context, String str) {
        if (TextUtils.equals(c(context), str)) {
            gp4.a(a, "has saveOOBEOrMigrateMac:" + str);
            return;
        }
        gp4.a(a, "saveOOBEMac:" + str);
        ifi.g(context, "oobe_current_mac", str);
    }

    public static void i(Context context, String str) {
        if (TextUtils.equals(d(context), str)) {
            gp4.a(a, "has saveOOBEOrMigrateModel:" + str);
            return;
        }
        gp4.a(a, "saveOOBEModel:" + str);
        ifi.g(context, "oobe_devcie_model", str);
    }

    public static void j(Context context, String str, String str2) {
        Intent intent = new Intent("pair_success_action");
        intent.putExtra("device_address", str);
        intent.putExtra("device_model", str2);
        LocalBroadcastManager.getInstance(context).sendBroadcast(intent);
    }

    public static final void k(Context context, String str, int i) {
        gp4.a(a, "setCurrentState, mac:" + str + ", tate:" + i);
        Context applicationContext = context.getApplicationContext();
        StringBuilder sb = new StringBuilder();
        sb.append("oobe_current_state/");
        sb.append(str);
        ifi.f(applicationContext, sb.toString(), i);
    }

    public static void l(boolean z) {
        if (f() == z) {
            f2b.c(a, "has setEnterOOBE:" + z);
            return;
        }
        f2b.c(a, "setHasEnterOOBE:" + z);
        ifi.f(null, "enter_oobe", z ? 1 : 0);
    }
}
