package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.accountsdk.base.common.constants.AcBaseConstants;
import com.oplus.accountsdk.base.common.util.AcLogUtil;

/* loaded from: classes11.dex */
public class pd {
    public static void a(Context context) {
        try {
            nb.b(context, c() + "_" + AcBaseConstants.b.d);
            nb.b(context, c() + "_" + AcBaseConstants.b.e);
        } catch (Exception e) {
            AcLogUtil.e("AcOpenCoreShareUtil", "delectCache error: " + e.getMessage());
        }
    }

    public static String b(String str) {
        String str2 = c() + "_";
        if (AcBaseConstants.b.c.equals(str)) {
            return str2 + AcBaseConstants.b.e;
        }
        return str2 + AcBaseConstants.b.d;
    }

    public static String c() {
        return "OPEN_SDK".toLowerCase();
    }

    public static void d(Context context, String str, String str2) {
        String strB = b(str2);
        try {
            nb.j(context, strB, str2, str);
        } catch (Exception e) {
            AcLogUtil.e("AcOpenCoreShareUtil", "write " + strB + " error: " + e.getMessage());
        }
    }
}
