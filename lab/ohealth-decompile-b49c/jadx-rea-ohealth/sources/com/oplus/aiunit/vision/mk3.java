package com.oplus.aiunit.vision;

import android.content.Context;

/* loaded from: classes7.dex */
public class mk3 implements tu9 {
    @Override // com.oplus.aiunit.vision.tu9
    public boolean a(Context context) {
        if (context != null) {
            return wbo.a() ? new kde().a(context) : context.checkCallingPermission("com.oppo.permission.safe.SECURITY") == 0;
        }
        return false;
    }
}
