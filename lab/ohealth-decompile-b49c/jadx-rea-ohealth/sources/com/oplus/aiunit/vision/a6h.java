package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.OrientationEventListener;
import android.view.WindowManager;

/* loaded from: classes7.dex */
public class a6h {
    public int a;
    public WindowManager b;
    public OrientationEventListener c;
    public x5h d;

    public class a extends OrientationEventListener {
        public a(Context context, int i) {
            super(context, i);
        }

        @Override // android.view.OrientationEventListener
        public void onOrientationChanged(int i) {
            int rotation;
            WindowManager windowManager = a6h.this.b;
            x5h x5hVar = a6h.this.d;
            if (a6h.this.b == null || x5hVar == null || (rotation = windowManager.getDefaultDisplay().getRotation()) == a6h.this.a) {
                return;
            }
            a6h.this.a = rotation;
            x5hVar.onRotationChanged(rotation);
        }
    }

    public void e(Context context, x5h x5hVar) {
        f();
        Context applicationContext = context.getApplicationContext();
        this.d = x5hVar;
        this.b = (WindowManager) applicationContext.getSystemService("window");
        a aVar = new a(applicationContext, 3);
        this.c = aVar;
        aVar.enable();
        this.a = this.b.getDefaultDisplay().getRotation();
    }

    public void f() {
        OrientationEventListener orientationEventListener = this.c;
        if (orientationEventListener != null) {
            orientationEventListener.disable();
        }
        this.c = null;
        this.b = null;
        this.d = null;
    }
}
