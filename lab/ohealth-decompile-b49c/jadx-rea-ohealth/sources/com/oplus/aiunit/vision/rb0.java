package com.oplus.aiunit.vision;

import android.annotation.TargetApi;
import android.hardware.display.DisplayManager;
import android.opengl.GLSurfaceView;
import android.os.Process;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.View;
import androidx.media3.common.C;
import com.badlogic.gdx.Application;
import com.badlogic.gdx.Graphics;
import com.badlogic.gdx.backends.android.surfaceview.GLSurfaceView20;
import com.badlogic.gdx.graphics.Cubemap;
import com.badlogic.gdx.graphics.Mesh;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.glutils.GLVersion;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.heytap.sporthealth.blib.Consistents;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes9.dex */
public class rb0 extends z7 implements GLSurfaceView.Renderer {
    public static volatile boolean Z = false;
    public int A;
    public volatile boolean B;
    public volatile boolean C;
    public volatile boolean D;
    public volatile boolean E;
    public volatile boolean F;
    public float G;
    public float H;
    public float I;
    public float L;
    public float M;
    public final ja0 Q;
    public Graphics.a R;
    public boolean W;
    public int[] X;
    public Object Y;
    public final GLSurfaceView20 i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public ia0 p;
    public bb8 q;
    public cb8 r;
    public EGLContext s;
    public GLVersion t;
    public String u;
    public long v;
    public float w;
    public long x;
    public long y;
    public int z;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (rb0.this.D) {
                rb0.this.onDrawFrame(null);
            }
        }
    }

    public class b extends Graphics.b {
        public b(int i, int i2, int i3, int i4) {
            super(i, i2, i3, i4);
        }
    }

    public rb0(ia0 ia0Var, ja0 ja0Var, com.badlogic.gdx.backends.android.surfaceview.b bVar) {
        this(ia0Var, ja0Var, bVar, true);
    }

    @TargetApi(28)
    public void A() {
        this.l = 0;
        this.m = 0;
        this.o = 0;
        this.n = 0;
        try {
            DisplayCutout displayCutout = this.p.J().getDecorView().getRootWindowInsets().getDisplayCutout();
            if (displayCutout != null) {
                this.o = displayCutout.getSafeInsetRight();
                this.n = displayCutout.getSafeInsetBottom();
                this.m = displayCutout.getSafeInsetTop();
                this.l = displayCutout.getSafeInsetLeft();
            }
        } catch (UnsupportedOperationException unused) {
            ec8.a.c("AndroidGraphics", "Unable to get safe area insets");
        }
    }

    @Override // com.badlogic.gdx.Graphics
    public boolean a(String str) {
        if (this.u == null) {
            this.u = ec8.g.q(7939);
        }
        return this.u.contains(str);
    }

    @Override // com.badlogic.gdx.Graphics
    public void b() {
        GLSurfaceView20 gLSurfaceView20 = this.i;
        if (gLSurfaceView20 != null) {
            gLSurfaceView20.requestRender();
        }
    }

    @Override // com.badlogic.gdx.Graphics
    public boolean c() {
        return this.W;
    }

    @Override // com.badlogic.gdx.Graphics
    public int d() {
        return this.j;
    }

    @Override // com.badlogic.gdx.Graphics
    public Graphics.a e() {
        return this.R;
    }

    @Override // com.badlogic.gdx.Graphics
    public int f() {
        return this.A;
    }

    @Override // com.badlogic.gdx.Graphics
    public float g() {
        return this.w;
    }

    @Override // com.badlogic.gdx.Graphics
    public int getHeight() {
        return this.k;
    }

    @Override // com.badlogic.gdx.Graphics
    public int getWidth() {
        return this.j;
    }

    @Override // com.badlogic.gdx.Graphics
    public int h() {
        return this.k;
    }

    @Override // com.badlogic.gdx.Graphics
    public Graphics.b i() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display display = ((DisplayManager) this.p.getContext().getSystemService("display")).getDisplay(0);
        display.getRealMetrics(displayMetrics);
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        int iO = mib.o(display.getRefreshRate());
        ja0 ja0Var = this.Q;
        return new b(i, i2, iO, ja0Var.a + ja0Var.b + ja0Var.c + ja0Var.d);
    }

    public boolean j() {
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        egl10.eglInitialize(eGLDisplayEglGetDisplay, new int[2]);
        int[] iArr = new int[1];
        egl10.eglChooseConfig(eGLDisplayEglGetDisplay, new int[]{12324, 4, 12323, 4, 12322, 4, 12352, 4, 12344}, new EGLConfig[10], 10, iArr);
        egl10.eglTerminate(eGLDisplayEglGetDisplay);
        return iArr[0] > 0;
    }

    public void k() {
        Mesh.o(this.p);
        Texture.z(this.p);
        Cubemap.z(this.p);
        com.badlogic.gdx.graphics.c.y(this.p);
        m8i.m(this.p);
        db8.m(this.p);
        r();
    }

    public GLSurfaceView20 l(ia0 ia0Var, com.badlogic.gdx.backends.android.surfaceview.b bVar) {
        if (!j()) {
            throw new GdxRuntimeException("libGDX requires OpenGL ES 2.0");
        }
        GLSurfaceView.EGLConfigChooser eGLConfigChooserO = o();
        GLSurfaceView20 gLSurfaceView20 = new GLSurfaceView20(ia0Var.getContext(), bVar, this.Q.t ? 3 : 2);
        if (eGLConfigChooserO != null) {
            gLSurfaceView20.setEGLConfigChooser(eGLConfigChooserO);
        } else {
            ja0 ja0Var = this.Q;
            gLSurfaceView20.setEGLConfigChooser(ja0Var.a, ja0Var.b, ja0Var.c, ja0Var.d, ja0Var.e, ja0Var.f);
        }
        gLSurfaceView20.setRenderer(this);
        return gLSurfaceView20;
    }

    public void m() {
        synchronized (this.Y) {
            this.C = false;
            this.F = true;
            while (this.F) {
                try {
                    this.Y.wait();
                } catch (InterruptedException unused) {
                    ec8.a.c("AndroidGraphics", "waiting for destroy synchronization failed!");
                }
            }
        }
    }

    public final int n(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i, int i2) {
        return egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i, this.X) ? this.X[0] : i2;
    }

    public GLSurfaceView.EGLConfigChooser o() {
        ja0 ja0Var = this.Q;
        return new fc8(ja0Var.a, ja0Var.b, ja0Var.c, ja0Var.d, ja0Var.e, ja0Var.f, ja0Var.g);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        long jNanoTime = System.nanoTime();
        if (this.E) {
            this.w = 0.0f;
        } else {
            this.w = (jNanoTime - this.v) / 1.0E9f;
        }
        this.v = jNanoTime;
        synchronized (this.Y) {
            try {
                z = this.C;
                z2 = this.D;
                z3 = this.F;
                z4 = this.E;
                if (this.E) {
                    this.E = false;
                }
                if (this.D) {
                    this.D = false;
                    this.Y.notifyAll();
                }
                if (this.F) {
                    this.F = false;
                    this.Y.notifyAll();
                }
            } finally {
            }
        }
        if (z4) {
            xhj<yta> xhjVarG = this.p.G();
            synchronized (xhjVarG) {
                try {
                    yta[] ytaVarArrP = xhjVarG.p();
                    int i = xhjVarG.j;
                    for (int i2 = 0; i2 < i; i2++) {
                        ytaVarArrP[i2].resume();
                    }
                    xhjVarG.q();
                } finally {
                }
            }
            this.p.q().resume();
            ec8.a.c("AndroidGraphics", "resumed");
        }
        if (z) {
            synchronized (this.p.P()) {
                this.p.h().clear();
                this.p.h().b(this.p.P());
                this.p.P().clear();
            }
            for (int i3 = 0; i3 < this.p.h().j; i3++) {
                this.p.h().get(i3).run();
            }
            this.p.getInput().E7();
            this.y++;
            this.p.q().b();
        }
        if (z2) {
            xhj<yta> xhjVarG2 = this.p.G();
            synchronized (xhjVarG2) {
                try {
                    yta[] ytaVarArrP2 = xhjVarG2.p();
                    int i4 = xhjVarG2.j;
                    for (int i5 = 0; i5 < i4; i5++) {
                        ytaVarArrP2[i5].pause();
                    }
                } finally {
                }
            }
            this.p.q().pause();
            ec8.a.c("AndroidGraphics", "paused");
        }
        if (z3) {
            xhj<yta> xhjVarG3 = this.p.G();
            synchronized (xhjVarG3) {
                try {
                    yta[] ytaVarArrP3 = xhjVarG3.p();
                    int i6 = xhjVarG3.j;
                    for (int i7 = 0; i7 < i6; i7++) {
                        ytaVarArrP3[i7].dispose();
                    }
                } finally {
                }
            }
            this.p.q().dispose();
            ec8.a.c("AndroidGraphics", "destroyed");
        }
        if (jNanoTime - this.x > C.NANOS_PER_SECOND) {
            this.A = this.z;
            this.z = 0;
            this.x = jNanoTime;
        }
        this.z++;
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i, int i2) {
        this.j = i;
        this.k = i2;
        z();
        A();
        gl10.glViewport(0, 0, this.j, this.k);
        if (!this.B) {
            this.p.q().create();
            this.B = true;
            synchronized (this) {
                this.C = true;
            }
        }
        this.p.q().a(i, i2);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        this.s = ((EGL10) EGLContext.getEGL()).eglGetCurrentContext();
        y(gl10);
        q(eGLConfig);
        z();
        A();
        Mesh.x(this.p);
        Texture.E(this.p);
        Cubemap.C(this.p);
        com.badlogic.gdx.graphics.c.z(this.p);
        m8i.A(this.p);
        db8.q(this.p);
        r();
        Display defaultDisplay = this.p.getWindowManager().getDefaultDisplay();
        this.j = defaultDisplay.getWidth();
        this.k = defaultDisplay.getHeight();
        this.v = System.nanoTime();
        gl10.glViewport(0, 0, this.j, this.k);
    }

    public View p() {
        return this.i;
    }

    public void q(EGLConfig eGLConfig) {
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        int iN = n(egl10, eGLDisplayEglGetDisplay, eGLConfig, 12324, 0);
        int iN2 = n(egl10, eGLDisplayEglGetDisplay, eGLConfig, 12323, 0);
        int iN3 = n(egl10, eGLDisplayEglGetDisplay, eGLConfig, 12322, 0);
        int iN4 = n(egl10, eGLDisplayEglGetDisplay, eGLConfig, 12321, 0);
        int iN5 = n(egl10, eGLDisplayEglGetDisplay, eGLConfig, 12325, 0);
        int iN6 = n(egl10, eGLDisplayEglGetDisplay, eGLConfig, 12326, 0);
        int iMax = Math.max(n(egl10, eGLDisplayEglGetDisplay, eGLConfig, 12337, 0), n(egl10, eGLDisplayEglGetDisplay, eGLConfig, 12513, 0));
        boolean z = n(egl10, eGLDisplayEglGetDisplay, eGLConfig, 12513, 0) != 0;
        ec8.a.c("AndroidGraphics", "framebuffer: (" + iN + Consistents.SPLIT_DOS + iN2 + Consistents.SPLIT_DOS + iN3 + Consistents.SPLIT_DOS + iN4 + ")");
        Application application = ec8.a;
        StringBuilder sb = new StringBuilder();
        sb.append("depthbuffer: (");
        sb.append(iN5);
        sb.append(")");
        application.c("AndroidGraphics", sb.toString());
        ec8.a.c("AndroidGraphics", "stencilbuffer: (" + iN6 + ")");
        ec8.a.c("AndroidGraphics", "samples: (" + iMax + ")");
        ec8.a.c("AndroidGraphics", "coverage sampling: (" + z + ")");
        this.R = new Graphics.a(iN, iN2, iN3, iN4, iN5, iN6, iMax, z);
    }

    public void r() {
        ec8.a.c("AndroidGraphics", Mesh.t());
        ec8.a.c("AndroidGraphics", Texture.B());
        ec8.a.c("AndroidGraphics", Cubemap.B());
        ec8.a.c("AndroidGraphics", m8i.z());
        ec8.a.c("AndroidGraphics", db8.o());
    }

    public void s() {
        GLSurfaceView20 gLSurfaceView20 = this.i;
        if (gLSurfaceView20 != null) {
            gLSurfaceView20.onPause();
        }
    }

    public void t() {
        GLSurfaceView20 gLSurfaceView20 = this.i;
        if (gLSurfaceView20 != null) {
            gLSurfaceView20.onResume();
        }
    }

    public void u() {
        synchronized (this.Y) {
            try {
                if (this.C) {
                    this.C = false;
                    this.D = true;
                    this.i.queueEvent(new a());
                    while (this.D) {
                        try {
                            this.Y.wait(4000L);
                            if (this.D) {
                                ec8.a.error("AndroidGraphics", "waiting for pause synchronization took too long; assuming deadlock and killing");
                                Process.killProcess(Process.myPid());
                            }
                        } catch (InterruptedException unused) {
                            ec8.a.c("AndroidGraphics", "waiting for pause synchronization failed!");
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void v() {
        this.i.setPreserveEGLContextOnPause(true);
    }

    public void w() {
        synchronized (this.Y) {
            this.C = true;
            this.E = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    public void x(boolean z) {
        if (this.i != null) {
            ?? r2 = (Z || z) ? 1 : 0;
            this.W = r2;
            this.i.setRenderMode(r2);
        }
    }

    public void y(GL10 gl10) {
        GLVersion gLVersion = new GLVersion(Application.ApplicationType.Android, gl10.glGetString(7938), gl10.glGetString(7936), gl10.glGetString(7937));
        this.t = gLVersion;
        if (!this.Q.t || gLVersion.b() <= 2) {
            if (this.q != null) {
                return;
            }
            pb0 pb0Var = new pb0();
            this.q = pb0Var;
            ec8.g = pb0Var;
            ec8.h = pb0Var;
        } else {
            if (this.r != null) {
                return;
            }
            qb0 qb0Var = new qb0();
            this.r = qb0Var;
            this.q = qb0Var;
            ec8.g = qb0Var;
            ec8.h = qb0Var;
            ec8.i = qb0Var;
        }
        ec8.a.c("AndroidGraphics", "OGL renderer: " + gl10.glGetString(7937));
        ec8.a.c("AndroidGraphics", "OGL vendor: " + gl10.glGetString(7936));
        ec8.a.c("AndroidGraphics", "OGL version: " + gl10.glGetString(7938));
        ec8.a.c("AndroidGraphics", "OGL extensions: " + gl10.glGetString(7939));
    }

    public void z() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.p.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        float f = displayMetrics.xdpi;
        this.G = f;
        float f2 = displayMetrics.ydpi;
        this.H = f2;
        this.I = f / 2.54f;
        this.L = f2 / 2.54f;
        this.M = displayMetrics.density;
    }

    public rb0(ia0 ia0Var, ja0 ja0Var, com.badlogic.gdx.backends.android.surfaceview.b bVar, boolean z) {
        this.v = System.nanoTime();
        this.w = 0.0f;
        this.x = System.nanoTime();
        this.y = -1L;
        this.z = 0;
        this.B = false;
        this.C = false;
        this.D = false;
        this.E = false;
        this.F = false;
        this.G = 0.0f;
        this.H = 0.0f;
        this.I = 0.0f;
        this.L = 0.0f;
        this.M = 1.0f;
        this.W = true;
        this.X = new int[1];
        this.Y = new Object();
        this.R = new Graphics.a(ja0Var.a, ja0Var.b, ja0Var.c, ja0Var.d, ja0Var.e, ja0Var.f, ja0Var.g, ja0Var.h);
        this.Q = ja0Var;
        this.p = ia0Var;
        GLSurfaceView20 gLSurfaceView20L = l(ia0Var, bVar);
        this.i = gLSurfaceView20L;
        v();
        if (z) {
            gLSurfaceView20L.setFocusable(true);
            gLSurfaceView20L.setFocusableInTouchMode(true);
        }
    }
}
