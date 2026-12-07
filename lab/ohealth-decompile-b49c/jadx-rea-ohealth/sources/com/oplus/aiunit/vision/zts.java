package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.autofill.HintConstants;

/* loaded from: classes3.dex */
public final class zts {

    @Nullable
    public static String a = null;
    public static int b = -1;

    @SuppressLint({"HardwareIds"})
    public static String a(Context context) {
        String str = a;
        if (str != null) {
            return str;
        }
        String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        a = string;
        return string;
    }

    public static int b(Context context) {
        if (b == -1) {
            if (j26.f(context)) {
                b = 3;
            } else if (j26.d(context) || j26.a(context)) {
                b = 0;
            } else if (!j26.c(context.getResources()) || c(context)) {
                String str = Build.PRODUCT;
                if (TextUtils.isEmpty(str) || !str.startsWith("glass_")) {
                    b = 1;
                } else {
                    b = 6;
                }
            } else {
                b = 2;
            }
        }
        return b;
    }

    public static boolean c(Context context) {
        try {
            return ((TelephonyManager) ise.l((TelephonyManager) context.getSystemService(HintConstants.AUTOFILL_HINT_PHONE))).getPhoneType() != 0;
        } catch (Resources.NotFoundException e) {
            Log.e("Fitness", "Unable to determine type of device, assuming phone.", e);
            return true;
        }
    }
}
