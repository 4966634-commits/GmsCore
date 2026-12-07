package com.oplus.aiunit.vision;

import android.view.View;
import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public class rh6 {
    public static /* synthetic */ void a(WeakReference weakReference) {
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        ((View) weakReference.get()).setClickable(true);
    }

    public static void b(View view) {
        if (view != null) {
            view.setClickable(false);
            final WeakReference weakReference = new WeakReference(view);
            View view2 = (View) weakReference.get();
            if (view2 != null) {
                view2.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.oh6
                    @Override // java.lang.Runnable
                    public final void run() {
                        rh6.a(weakReference);
                    }
                }, 500L);
            }
        }
    }
}
