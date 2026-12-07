package com.oplus.aiunit.vision;

import android.content.Context;

/* loaded from: classes7.dex */
public class kde implements tu9 {
    @Override // com.oplus.aiunit.vision.tu9
    public boolean a(Context context) {
        return context != null && context.checkCallingPermission("com.oplus.permission.safe.SECURITY") == 0;
    }
}
