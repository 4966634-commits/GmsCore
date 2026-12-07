package com.oplus.aiunit.vision;

import android.view.View;
import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public class vh6 {
    public static long a;

    public static /* synthetic */ void a(WeakReference weakReference) {
        if (weakReference.get() != null) {
            ((View) weakReference.get()).setClickable(true);
        }
    }

    public static boolean b() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = jCurrentTimeMillis - a < 1000;
        a = jCurrentTimeMillis;
        return z;
    }

    public static void c(View view) {
        if (view == null) {
            return;
        }
        view.setClickable(false);
        final WeakReference weakReference = new WeakReference(view);
        view.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.th6
            @Override // java.lang.Runnable
            public final void run() {
                vh6.a(weakReference);
            }
        }, 1000L);
    }
}
