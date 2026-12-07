package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.oplus.accountsdk.base.common.constants.AcBaseConstants;

/* loaded from: classes11.dex */
public class v9 {
    public static String a() {
        String strA = yj.a(AcBaseConstants.c.f, "CN");
        return "OC".equalsIgnoreCase(strA) ? "CN" : strA;
    }

    public static String b() {
        String strA = yj.a(AcBaseConstants.c.c(), "CN");
        return TextUtils.isEmpty(strA) ? a() : "OC".equalsIgnoreCase(strA) ? "CN" : strA;
    }
}
