package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import com.oplus.accountsdk.base.common.constants.AcBaseConstants;
import com.oplus.accountsdk.base.common.util.AcLogUtil;

/* loaded from: classes11.dex */
public class fk {
    public static void a(Context context) {
        String strC = c(AcBaseConstants.b.e);
        lb.a(context, strC);
        AcLogUtil.i("AcVirtualSettingsHelper", "clearInfoHashMockCache: " + strC);
    }

    public static void b(Context context) {
        String strC = c(AcBaseConstants.b.d);
        lb.a(context, strC);
        AcLogUtil.i("AcVirtualSettingsHelper", "clearTokenLoginMockCache: " + strC);
    }

    public static String c(String str) {
        return "OPEN_SDK".toLowerCase() + "_" + str;
    }

    public static String d(Context context) {
        String strC = c(AcBaseConstants.b.e);
        String strE = lb.e(context, strC, AcBaseConstants.b.c);
        AcLogUtil.i("AcVirtualSettingsHelper", "loadInfoHashMockCache file " + strC + " valueStr: " + strE);
        if (TextUtils.isEmpty(strE)) {
            return null;
        }
        return strE;
    }

    public static int e(Context context) {
        return ((Integer) pf.y().j(context, c(AcBaseConstants.b.d), AcBaseConstants.b.f, Integer.class)).intValue();
    }

    public static String f(Context context) {
        return pf.y().i(context, c(AcBaseConstants.b.d), AcBaseConstants.b.a);
    }
}
