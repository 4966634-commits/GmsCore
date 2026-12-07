package com.oplus.aiunit.vision;

import com.oplus.accountsdk.base.common.constants.AcBaseConstants;

/* loaded from: classes11.dex */
public class yb {
    public static int a() throws ClassNotFoundException {
        try {
            Class<?> cls = Class.forName(AcBaseConstants.c.a());
            return ((Integer) cls.getDeclaredMethod(AcBaseConstants.c.b(), null).invoke(cls, null)).intValue();
        } catch (Exception unused) {
            return 0;
        }
    }
}
