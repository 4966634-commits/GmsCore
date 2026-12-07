package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import java.util.List;

/* loaded from: classes2.dex */
public class il0 {
    public static boolean d() {
        Context contextA = jf8.a();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) contextA.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses != null && !runningAppProcesses.isEmpty()) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.processName.equals(contextA.getPackageName()) && runningAppProcessInfo.importance == 100) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void e(int i) {
        f(jf8.a().getString(i));
    }

    @SuppressLint({"CheckResult"})
    public static void f(final String str) {
        ocd.q(new odd() { // from class: com.oplus.aiunit.vision.cl0
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                addVar.onNext(Boolean.TRUE);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.el0
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return il0.d();
            }
        }).D0(mqh.d()).h0(oc0.b()).d(new a04() { // from class: com.oplus.aiunit.vision.gl0
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                iin.e(str);
            }
        });
    }
}
