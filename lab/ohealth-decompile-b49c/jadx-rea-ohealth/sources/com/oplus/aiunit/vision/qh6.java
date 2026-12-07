package com.oplus.aiunit.vision;

import android.view.View;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public class qh6 {
    public static long a;

    public static /* synthetic */ void a(WeakReference weakReference) {
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        ((View) weakReference.get()).setClickable(true);
    }

    public static void b() {
        a = 0L;
    }

    public static boolean c() {
        return d(500L);
    }

    public static boolean d(long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = jCurrentTimeMillis - a < j;
        a = jCurrentTimeMillis;
        return z;
    }

    public static void e(View view) {
        if (view != null) {
            view.setClickable(false);
            final WeakReference weakReference = new WeakReference(view);
            View view2 = (View) weakReference.get();
            if (view2 != null) {
                view2.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.nh6
                    @Override // java.lang.Runnable
                    public final void run() {
                        qh6.a(weakReference);
                    }
                }, 500L);
            }
        }
    }
}
