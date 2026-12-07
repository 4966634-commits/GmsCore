package com.oplus.aiunit.vision;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;

/* loaded from: classes2.dex */
public class zs {
    public static void a(Context context, Intent intent) {
        try {
            ComponentName component = intent.getComponent();
            if (component != null) {
                gp4.a("ActivityStartManager", "start act " + component.getClassName());
            }
            if (context.getPackageManager().resolveActivity(intent, 65536) == null) {
                gp4.a("ActivityStartManager", "resolveInfo is null");
            } else {
                context.startActivity(intent);
            }
        } catch (Exception unused) {
            gp4.a("ActivityStartManager", "activity not found");
        }
    }
}
