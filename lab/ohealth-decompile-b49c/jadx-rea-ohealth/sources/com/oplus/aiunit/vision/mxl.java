package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.os.Build;

@SuppressLint({"NewApi"})
/* loaded from: classes11.dex */
public class mxl {
    public static boolean a() {
        if (xim.E()) {
            return true;
        }
        return (Build.VERSION.SDK_INT > 29 && xim.D()) || xim.y();
    }

    public static boolean b() {
        boolean z;
        if (a()) {
            z = true;
        } else {
            f2b.o("TelHealth.PhoneTelecomSupport", "supportHFPExtend: is not LinkageColorOsRom");
            z = false;
        }
        if (!zde.j(9, "android.permission.READ_PHONE_STATE")) {
            f2b.o("TelHealth.PhoneTelecomSupport", "supportHFPExtend: do not has READ_PHONE_STATE permission!");
            z = false;
        }
        if (!zde.j(9, "android.permission.CALL_PHONE")) {
            f2b.o("TelHealth.PhoneTelecomSupport", "supportHFPExtend: do not has CALL_PHONE permission!");
            z = false;
        }
        if (zde.j(9, "android.permission.READ_CALL_LOG")) {
            return z;
        }
        f2b.o("TelHealth.PhoneTelecomSupport", "supportHFPExtend: do not has READ_CALL_LOG permission!");
        return false;
    }

    public static boolean c() {
        boolean z;
        if (zde.j(9, "android.permission.READ_PHONE_STATE")) {
            z = true;
        } else {
            f2b.o("TelHealth.PhoneTelecomSupport", "supportPhoneStateObtain: do not has READ_PHONE_STATE permission!");
            z = false;
        }
        if (zde.j(9, "android.permission.READ_CALL_LOG")) {
            return z;
        }
        f2b.o("TelHealth.PhoneTelecomSupport", "supportPhoneStateObtain: do not has READ_CALL_LOG permission!");
        return false;
    }

    public static boolean d() {
        boolean z;
        if (zde.j(9, "android.permission.READ_PHONE_STATE")) {
            z = true;
        } else {
            f2b.o("TelHealth.PhoneTelecomSupport", "supportPhoneStateObtain: do not has READ_PHONE_STATE permission!");
            z = false;
        }
        if (zde.j(9, "android.permission.READ_CALL_LOG")) {
            return z;
        }
        f2b.o("TelHealth.PhoneTelecomSupport", "supportPhoneStateObtain: do not has READ_CALL_LOG permission!");
        return false;
    }

    public static boolean e() {
        boolean z;
        if (b()) {
            z = true;
        } else {
            f2b.o("TelHealth.PhoneTelecomSupport", "supportSmsExtend: is not supportHFPExtend");
            z = false;
        }
        if (zde.j(9, "android.permission.SEND_SMS")) {
            return z;
        }
        f2b.o("TelHealth.PhoneTelecomSupport", "supportHFPExtend: do not has SEND_SMS permission!");
        return false;
    }
}
