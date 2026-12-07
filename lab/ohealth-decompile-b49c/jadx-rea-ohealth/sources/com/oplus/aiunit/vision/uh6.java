package com.oplus.aiunit.vision;

import android.view.View;

/* loaded from: classes7.dex */
public class uh6 {
    public static /* synthetic */ void a(View view) {
        if (view != null) {
            view.setClickable(true);
        }
    }

    public static void b(final View view) {
        view.setClickable(false);
        view.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.sh6
            @Override // java.lang.Runnable
            public final void run() {
                uh6.a(view);
            }
        }, 1000L);
    }
}
