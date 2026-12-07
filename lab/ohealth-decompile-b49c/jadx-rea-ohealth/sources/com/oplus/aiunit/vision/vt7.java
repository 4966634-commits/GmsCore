package com.oplus.aiunit.vision;

import android.app.Activity;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.RequiresApi;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

@RequiresApi(26)
/* loaded from: classes9.dex */
public final class vt7 implements w78 {
    public final Set<Activity> a = Collections.newSetFromMap(new WeakHashMap());
    public volatile boolean b;

    public class a implements ViewTreeObserver.OnDrawListener {
        public final /* synthetic */ View i;

        /* renamed from: com.oplus.aiunit.vision.vt7$a$a, reason: collision with other inner class name */
        public class RunnableC0579a implements Runnable {
            public final /* synthetic */ ViewTreeObserver.OnDrawListener i;

            public RunnableC0579a(ViewTreeObserver.OnDrawListener onDrawListener) {
                this.i = onDrawListener;
            }

            @Override // java.lang.Runnable
            public void run() {
                xo8.b().h();
                vt7.this.b = true;
                vt7.b(a.this.i, this.i);
                vt7.this.a.clear();
            }
        }

        public a(View view) {
            this.i = view;
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public void onDraw() {
            e9o.w(new RunnableC0579a(this));
        }
    }

    public static void b(View view, ViewTreeObserver.OnDrawListener onDrawListener) {
        view.getViewTreeObserver().removeOnDrawListener(onDrawListener);
    }

    @Override // com.oplus.aiunit.vision.w78
    public void a(Activity activity) {
        if (!this.b && this.a.add(activity)) {
            View decorView = activity.getWindow().getDecorView();
            decorView.getViewTreeObserver().addOnDrawListener(new a(decorView));
        }
    }
}
