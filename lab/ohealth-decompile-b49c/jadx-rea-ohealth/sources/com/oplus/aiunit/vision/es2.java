package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Handler;
import android.util.Log;
import com.journeyapps.barcodescanner.camera.CameraSettings;

/* loaded from: classes7.dex */
public class es2 {
    public static final String n = "es2";
    public ts2 a;
    public ss2 b;
    public com.journeyapps.barcodescanner.camera.b c;
    public Handler d;
    public jb6 e;
    public Handler h;
    public boolean f = false;
    public boolean g = true;
    public CameraSettings i = new CameraSettings();
    public Runnable j = new a();
    public Runnable k = new b();
    public Runnable l = new c();
    public Runnable m = new d();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Log.d(es2.n, "Opening camera");
                es2.this.c.l();
            } catch (Exception e) {
                es2.this.q(e);
                Log.e(es2.n, "Failed to open camera", e);
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Log.d(es2.n, "Configuring camera");
                es2.this.c.e();
                if (es2.this.d != null) {
                    es2.this.d.obtainMessage(com.google.zxing.client.android.R$id.zxing_prewiew_size_ready, es2.this.o()).sendToTarget();
                }
            } catch (Exception e) {
                es2.this.q(e);
                Log.e(es2.n, "Failed to configure camera", e);
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Log.d(es2.n, "Starting preview");
                es2.this.c.s(es2.this.b);
                es2.this.c.u();
            } catch (Exception e) {
                es2.this.q(e);
                Log.e(es2.n, "Failed to start preview", e);
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Log.d(es2.n, "Closing camera");
                es2.this.c.v();
                es2.this.c.d();
            } catch (Exception e) {
                Log.e(es2.n, "Failed to close camera", e);
            }
            es2.this.g = true;
            es2.this.d.sendEmptyMessage(com.google.zxing.client.android.R$id.zxing_camera_closed);
            es2.this.a.b();
        }
    }

    public es2(Context context) {
        k9o.a();
        this.a = ts2.d();
        com.journeyapps.barcodescanner.camera.b bVar = new com.journeyapps.barcodescanner.camera.b(context);
        this.c = bVar;
        bVar.o(this.i);
        this.h = new Handler();
    }

    public static /* synthetic */ void c(final es2 es2Var, final swe sweVar) {
        if (es2Var.f) {
            es2Var.a.c(new Runnable() { // from class: com.oplus.aiunit.vision.ds2
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.c.m(sweVar);
                }
            });
        } else {
            Log.d(n, "Camera is closed, not requesting preview");
        }
    }

    public void l() {
        k9o.a();
        if (this.f) {
            this.a.c(this.m);
        } else {
            this.g = true;
        }
        this.f = false;
    }

    public void m() {
        k9o.a();
        z();
        this.a.c(this.k);
    }

    public jb6 n() {
        return this.e;
    }

    public final zpi o() {
        return this.c.h();
    }

    public boolean p() {
        return this.g;
    }

    public final void q(Exception exc) {
        Handler handler = this.d;
        if (handler != null) {
            handler.obtainMessage(com.google.zxing.client.android.R$id.zxing_camera_error, exc).sendToTarget();
        }
    }

    public void r() {
        k9o.a();
        this.f = true;
        this.g = false;
        this.a.e(this.j);
    }

    public void s(final swe sweVar) {
        this.h.post(new Runnable() { // from class: com.oplus.aiunit.vision.bs2
            @Override // java.lang.Runnable
            public final void run() {
                es2.c(this.i, sweVar);
            }
        });
    }

    public void t(CameraSettings cameraSettings) {
        if (this.f) {
            return;
        }
        this.i = cameraSettings;
        this.c.o(cameraSettings);
    }

    public void u(jb6 jb6Var) {
        this.e = jb6Var;
        this.c.q(jb6Var);
    }

    public void v(Handler handler) {
        this.d = handler;
    }

    public void w(ss2 ss2Var) {
        this.b = ss2Var;
    }

    public void x(final boolean z) {
        k9o.a();
        if (this.f) {
            this.a.c(new Runnable() { // from class: com.oplus.aiunit.vision.cs2
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.c.t(z);
                }
            });
        }
    }

    public void y() {
        k9o.a();
        z();
        this.a.c(this.l);
    }

    public final void z() {
        if (!this.f) {
            throw new IllegalStateException("CameraInstance is not open");
        }
    }
}
