package com.oplus.aiunit.vision;

import android.view.View;

/* loaded from: classes9.dex */
public class yc0 {

    public class a implements View.OnSystemUiVisibilityChangeListener {
        public final /* synthetic */ ia0 a;

        /* renamed from: com.oplus.aiunit.vision.yc0$a$a, reason: collision with other inner class name */
        public class RunnableC0586a implements Runnable {
            public RunnableC0586a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.a.Z(true);
            }
        }

        public a(ia0 ia0Var) {
            this.a = ia0Var;
        }

        @Override // android.view.View.OnSystemUiVisibilityChangeListener
        public void onSystemUiVisibilityChange(int i) {
            this.a.getHandler().post(new RunnableC0586a());
        }
    }

    public void a(ia0 ia0Var) {
        try {
            ia0Var.J().getDecorView().setOnSystemUiVisibilityChangeListener(new a(ia0Var));
        } catch (Throwable th) {
            ia0Var.b("AndroidApplication", "Can't create OnSystemUiVisibilityChangeListener, unable to use immersive mode.", th);
        }
    }
}
