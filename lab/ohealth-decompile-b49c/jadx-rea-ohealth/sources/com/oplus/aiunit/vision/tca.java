package com.oplus.aiunit.vision;

import android.content.Context;

/* loaded from: classes4.dex */
public class tca {
    public String a;

    public static String b(Context context) {
        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        return installerPackageName == null ? "" : installerPackageName;
    }

    public synchronized String a(Context context) {
        try {
            if (this.a == null) {
                this.a = b(context);
            }
        } finally {
        }
        return "".equals(this.a) ? null : this.a;
    }
}
