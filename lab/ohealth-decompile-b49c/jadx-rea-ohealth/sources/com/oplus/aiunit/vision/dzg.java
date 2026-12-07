package com.oplus.aiunit.vision;

import android.app.Application;
import android.os.Process;
import android.util.Log;

/* loaded from: classes8.dex */
public class dzg {
    public static void a(Application application) {
        boolean z = application.getResources() == null || application.getResources().getAssets() == null;
        Log.i("ResChecker", "checkRes | app is " + application + " isNull is " + z);
        if (z) {
            Process.myPid();
            Log.i("ResChecker", "checkRes | killProcess");
            c0f.k("checkRes");
        }
    }
}
