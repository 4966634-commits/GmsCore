package com.heytap.wearable.support.watchface.engine.gl;

import android.content.Context;
import android.opengl.GLDebugHelper;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.heytap.wearable.support.watchface.common.log.SdkDebugLog;
import com.heytap.wearable.support.watchface.common.utils.AppExecutors;
import com.heytap.wearable.support.watchface.engine.gl.CustomGLSurfaceView;
import com.oplus.aiunit.vision.ip6;
import java.io.Writer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes7.dex */
public class CustomGLSurfaceView extends SurfaceView implements SurfaceHolder.Callback2 {
    public static final int DEBUG_CHECK_GL_ERROR = 1;
    public static final int DEBUG_LOG_GL_CALLS = 2;
    private static final boolean LOG_ATTACH_DETACH = false;
    private static final boolean LOG_EGL = false;
    private static final boolean LOG_PAUSE_RESUME = false;
    private static final boolean LOG_RENDERER = false;
    private static final boolean LOG_RENDERER_DRAW_FRAME = false;
    private static final boolean LOG_SURFACE = false;
    private static final boolean LOG_THREADS = false;
    public static final int RENDERMODE_CONTINUOUSLY = 1;
    public static final int RENDERMODE_WHEN_DIRTY = 0;
    private static final String TAG = "CustomGLSurfaceView";
    private static final k sGLThreadManager = new k();
    private int mDebugFlags;
    private boolean mDetached;
    private f mEGLConfigChooser;
    private int mEGLContextClientVersion;
    private g mEGLContextFactory;
    private h mEGLWindowSurfaceFactory;
    private j mGLThread;
    private l mGLWrapper;
    private boolean mPreserveEGLContextOnPause;
    private n mRenderer;
    private final WeakReference<CustomGLSurfaceView> mThisWeakRef;

    public abstract class b implements f {
        public int[] a;

        public b(int[] iArr) {
            this.a = b(iArr);
        }

        public abstract EGLConfig a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr);

        public final int[] b(int[] iArr) {
            if (CustomGLSurfaceView.this.mEGLContextClientVersion != 2 && CustomGLSurfaceView.this.mEGLContextClientVersion != 3) {
                return iArr;
            }
            int length = iArr.length;
            int[] iArr2 = new int[length + 2];
            int i = length - 1;
            System.arraycopy(iArr, 0, iArr2, 0, i);
            iArr2[i] = 12352;
            if (CustomGLSurfaceView.this.mEGLContextClientVersion == 2) {
                iArr2[length] = 4;
            } else {
                iArr2[length] = 64;
            }
            iArr2[length + 1] = 12344;
            return iArr2;
        }

        @Override // com.heytap.wearable.support.watchface.engine.gl.CustomGLSurfaceView.f
        public EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay) {
            int[] iArr = new int[1];
            if (!egl10.eglChooseConfig(eGLDisplay, this.a, null, 0, iArr)) {
                throw new IllegalArgumentException("eglChooseConfig failed");
            }
            int i = iArr[0];
            if (i <= 0) {
                throw new IllegalArgumentException("No configs match configSpec");
            }
            EGLConfig[] eGLConfigArr = new EGLConfig[i];
            if (!egl10.eglChooseConfig(eGLDisplay, this.a, eGLConfigArr, i, iArr)) {
                throw new IllegalArgumentException("eglChooseConfig#2 failed");
            }
            EGLConfig eGLConfigA = a(egl10, eGLDisplay, eGLConfigArr);
            if (eGLConfigA != null) {
                return eGLConfigA;
            }
            throw new IllegalArgumentException("No config chosen");
        }
    }

    public class c extends b {
        public int[] c;
        public int d;
        public int e;
        public int f;
        public int g;
        public int h;
        public int i;

        public c(int i, int i2, int i3, int i4, int i5, int i6) {
            super(new int[]{12324, i, 12323, i2, 12322, i3, 12321, i4, 12325, i5, 12326, i6, 12344});
            this.c = new int[1];
            this.d = i;
            this.e = i2;
            this.f = i3;
            this.g = i4;
            this.h = i5;
            this.i = i6;
        }

        @Override // com.heytap.wearable.support.watchface.engine.gl.CustomGLSurfaceView.b
        public EGLConfig a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr) {
            int length = eGLConfigArr.length;
            int i = 0;
            while (i < length) {
                EGLConfig eGLConfig = eGLConfigArr[i];
                c cVar = this;
                EGL10 egl102 = egl10;
                EGLDisplay eGLDisplay2 = eGLDisplay;
                int iC = cVar.c(egl102, eGLDisplay2, eGLConfig, 12325, 0);
                int iC2 = cVar.c(egl102, eGLDisplay2, eGLConfig, 12326, 0);
                if (iC >= cVar.h && iC2 >= cVar.i) {
                    int iC3 = cVar.c(egl102, eGLDisplay2, eGLConfig, 12324, 0);
                    int iC4 = cVar.c(egl102, eGLDisplay2, eGLConfig, 12323, 0);
                    int iC5 = cVar.c(egl102, eGLDisplay2, eGLConfig, 12322, 0);
                    int iC6 = cVar.c(egl102, eGLDisplay2, eGLConfig, 12321, 0);
                    if (iC3 == cVar.d && iC4 == cVar.e && iC5 == cVar.f && iC6 == cVar.g) {
                        return eGLConfig;
                    }
                }
                i++;
                this = cVar;
                egl10 = egl102;
                eGLDisplay = eGLDisplay2;
            }
            return null;
        }

        public final int c(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i, int i2) {
            return egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i, this.c) ? this.c[0] : i2;
        }
    }

    public class d implements g {
        public int a;

        public d() {
            this.a = 12440;
        }

        @Override // com.heytap.wearable.support.watchface.engine.gl.CustomGLSurfaceView.g
        public EGLContext createContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
            int[] iArr = {this.a, CustomGLSurfaceView.this.mEGLContextClientVersion, 12344};
            if (CustomGLSurfaceView.this.mEGLContextClientVersion == 0) {
                iArr = null;
            }
            return egl10.eglCreateContext(eGLDisplay, eGLConfig, EGL10.EGL_NO_CONTEXT, iArr);
        }

        @Override // com.heytap.wearable.support.watchface.engine.gl.CustomGLSurfaceView.g
        public void destroyContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) {
            if (egl10.eglDestroyContext(eGLDisplay, eGLContext)) {
                return;
            }
            Log.e("DefaultContextFactory", "display:" + eGLDisplay + " context: " + eGLContext);
            i.k("eglDestroyContex", egl10.eglGetError());
        }
    }

    public static class e implements h {
        public e() {
        }

        @Override // com.heytap.wearable.support.watchface.engine.gl.CustomGLSurfaceView.h
        public void a(EGL10 egl10, EGLDisplay eGLDisplay, EGLSurface eGLSurface) {
            egl10.eglDestroySurface(eGLDisplay, eGLSurface);
        }

        @Override // com.heytap.wearable.support.watchface.engine.gl.CustomGLSurfaceView.h
        public EGLSurface b(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, Object obj) {
            try {
                return egl10.eglCreateWindowSurface(eGLDisplay, eGLConfig, obj, null);
            } catch (IllegalArgumentException e) {
                Log.e(CustomGLSurfaceView.TAG, "eglCreateWindowSurface", e);
                return null;
            }
        }
    }

    public interface f {
        EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay);
    }

    public interface g {
        EGLContext createContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig);

        void destroyContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext);
    }

    public interface h {
        void a(EGL10 egl10, EGLDisplay eGLDisplay, EGLSurface eGLSurface);

        EGLSurface b(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, Object obj);
    }

    public static class i {
        public WeakReference<CustomGLSurfaceView> a;
        public EGL10 b;
        public EGLDisplay c;
        public EGLSurface d;
        public EGLConfig e;
        public EGLContext f;

        public i(WeakReference<CustomGLSurfaceView> weakReference) {
            this.a = weakReference;
        }

        public static String f(String str, int i) {
            return str + " failed: " + ip6.a(i);
        }

        public static void g(String str, String str2, int i) {
            Log.w(str, f(str2, i));
        }

        public static void k(String str, int i) {
            throw new RuntimeException(f(str, i));
        }

        public GL a() {
            GL gl = this.f.getGL();
            CustomGLSurfaceView customGLSurfaceView = this.a.get();
            if (customGLSurfaceView != null) {
                CustomGLSurfaceView.access$600(customGLSurfaceView);
                if ((customGLSurfaceView.mDebugFlags & 3) != 0) {
                    return GLDebugHelper.wrap(gl, (customGLSurfaceView.mDebugFlags & 1) == 0 ? 0 : 1, (customGLSurfaceView.mDebugFlags & 2) != 0 ? new m() : null);
                }
            }
            return gl;
        }

        public boolean b() {
            if (this.b == null) {
                throw new RuntimeException("egl not initialized");
            }
            if (this.c == null) {
                throw new RuntimeException("eglDisplay not initialized");
            }
            if (this.e == null) {
                throw new RuntimeException("mEglConfig not initialized");
            }
            d();
            CustomGLSurfaceView customGLSurfaceView = this.a.get();
            if (customGLSurfaceView != null) {
                this.d = customGLSurfaceView.mEGLWindowSurfaceFactory.b(this.b, this.c, this.e, customGLSurfaceView.getHolder());
            } else {
                this.d = null;
            }
            EGLSurface eGLSurface = this.d;
            if (eGLSurface == null || eGLSurface == EGL10.EGL_NO_SURFACE) {
                if (this.b.eglGetError() == 12299) {
                    Log.e("EglHelper", "createWindowSurface returned EGL_BAD_NATIVE_WINDOW.");
                }
                return false;
            }
            if (this.b.eglMakeCurrent(this.c, eGLSurface, eGLSurface, this.f)) {
                return true;
            }
            g("EGLHelper", "eglMakeCurrent", this.b.eglGetError());
            return false;
        }

        public void c() {
            d();
        }

        public final void d() {
            EGLSurface eGLSurface;
            EGLSurface eGLSurface2 = this.d;
            if (eGLSurface2 == null || eGLSurface2 == (eGLSurface = EGL10.EGL_NO_SURFACE)) {
                return;
            }
            this.b.eglMakeCurrent(this.c, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
            CustomGLSurfaceView customGLSurfaceView = this.a.get();
            if (customGLSurfaceView != null) {
                customGLSurfaceView.mEGLWindowSurfaceFactory.a(this.b, this.c, this.d);
            }
            this.d = null;
        }

        public void e() {
            if (this.f != null) {
                CustomGLSurfaceView customGLSurfaceView = this.a.get();
                if (customGLSurfaceView != null) {
                    customGLSurfaceView.mEGLContextFactory.destroyContext(this.b, this.c, this.f);
                }
                this.f = null;
            }
            EGLDisplay eGLDisplay = this.c;
            if (eGLDisplay != null) {
                this.b.eglTerminate(eGLDisplay);
                this.c = null;
            }
        }

        public void h() {
            EGL10 egl10 = (EGL10) EGLContext.getEGL();
            this.b = egl10;
            EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
            this.c = eGLDisplayEglGetDisplay;
            if (eGLDisplayEglGetDisplay == EGL10.EGL_NO_DISPLAY) {
                throw new RuntimeException("eglGetDisplay failed");
            }
            if (!this.b.eglInitialize(eGLDisplayEglGetDisplay, new int[2])) {
                throw new RuntimeException("eglInitialize failed");
            }
            CustomGLSurfaceView customGLSurfaceView = this.a.get();
            if (customGLSurfaceView == null) {
                this.e = null;
                this.f = null;
            } else {
                this.e = customGLSurfaceView.mEGLConfigChooser.chooseConfig(this.b, this.c);
                this.f = customGLSurfaceView.mEGLContextFactory.createContext(this.b, this.c, this.e);
            }
            EGLContext eGLContext = this.f;
            if (eGLContext == null || eGLContext == EGL10.EGL_NO_CONTEXT) {
                this.f = null;
                j("createContext");
            }
            this.d = null;
        }

        public int i() {
            if (this.b.eglSwapBuffers(this.c, this.d)) {
                return 12288;
            }
            return this.b.eglGetError();
        }

        public final void j(String str) {
            k(str, this.b.eglGetError());
        }
    }

    public static class j extends Thread {
        public i C;
        public WeakReference<CustomGLSurfaceView> D;
        public boolean i;
        public boolean j;
        public boolean k;
        public boolean l;
        public boolean m;
        public boolean n;
        public boolean o;
        public boolean p;
        public boolean q;
        public boolean r;
        public boolean s;
        public boolean y;
        public ArrayList<Runnable> z = new ArrayList<>();
        public boolean A = true;
        public Runnable B = null;
        public int t = 0;
        public int u = 0;
        public boolean w = true;
        public int v = 1;
        public boolean x = false;

        public j(WeakReference<CustomGLSurfaceView> weakReference) {
            this.D = weakReference;
        }

        public boolean a() {
            return this.p && this.q && i();
        }

        public int c() {
            int i;
            synchronized (CustomGLSurfaceView.sGLThreadManager) {
                i = this.v;
            }
            return i;
        }

        /* JADX WARN: Removed duplicated region for block: B:115:0x017f A[Catch: all -> 0x0145, TryCatch #5 {all -> 0x0145, blocks: (B:3:0x001f, B:4:0x0023, B:89:0x013e, B:94:0x014a, B:96:0x0152, B:97:0x0156, B:104:0x0166, B:105:0x0167, B:106:0x016b, B:113:0x017c, B:115:0x017f, B:117:0x018b, B:120:0x01a5, B:122:0x01aa, B:123:0x01ad, B:126:0x01b1, B:129:0x01c7, B:131:0x01cc, B:132:0x01cf, B:134:0x01d1, B:142:0x01f0, B:145:0x01f8, B:149:0x0206, B:150:0x0213, B:157:0x0222, B:143:0x01f4, B:144:0x01f7, B:167:0x0249, B:152:0x0215, B:153:0x021e, B:99:0x0158, B:100:0x0161, B:5:0x0024, B:7:0x0028, B:18:0x0039, B:20:0x0041, B:87:0x013b, B:21:0x004e, B:23:0x0054, B:25:0x005f, B:27:0x0063, B:29:0x006f, B:31:0x0078, B:33:0x007c, B:35:0x0081, B:37:0x0085, B:42:0x0097, B:40:0x0091, B:43:0x009a, B:45:0x009e, B:47:0x00a2, B:49:0x00a6, B:50:0x00a9, B:51:0x00b6, B:53:0x00ba, B:55:0x00be, B:57:0x00ca, B:58:0x00d8, B:60:0x00dc, B:62:0x00e2, B:64:0x00e8, B:68:0x00f0, B:70:0x00f6, B:72:0x0102, B:73:0x0109, B:74:0x010a, B:76:0x010e, B:78:0x0112, B:79:0x0118, B:81:0x011c, B:83:0x0120, B:84:0x012c, B:165:0x023e, B:164:0x0233, B:119:0x0195, B:108:0x016d, B:109:0x0178, B:128:0x01bb, B:136:0x01db, B:138:0x01e9), top: B:186:0x001f, inners: #0, #3, #6, #7, #8, #9, #10 }] */
        /* JADX WARN: Removed duplicated region for block: B:117:0x018b A[Catch: all -> 0x0145, TRY_LEAVE, TryCatch #5 {all -> 0x0145, blocks: (B:3:0x001f, B:4:0x0023, B:89:0x013e, B:94:0x014a, B:96:0x0152, B:97:0x0156, B:104:0x0166, B:105:0x0167, B:106:0x016b, B:113:0x017c, B:115:0x017f, B:117:0x018b, B:120:0x01a5, B:122:0x01aa, B:123:0x01ad, B:126:0x01b1, B:129:0x01c7, B:131:0x01cc, B:132:0x01cf, B:134:0x01d1, B:142:0x01f0, B:145:0x01f8, B:149:0x0206, B:150:0x0213, B:157:0x0222, B:143:0x01f4, B:144:0x01f7, B:167:0x0249, B:152:0x0215, B:153:0x021e, B:99:0x0158, B:100:0x0161, B:5:0x0024, B:7:0x0028, B:18:0x0039, B:20:0x0041, B:87:0x013b, B:21:0x004e, B:23:0x0054, B:25:0x005f, B:27:0x0063, B:29:0x006f, B:31:0x0078, B:33:0x007c, B:35:0x0081, B:37:0x0085, B:42:0x0097, B:40:0x0091, B:43:0x009a, B:45:0x009e, B:47:0x00a2, B:49:0x00a6, B:50:0x00a9, B:51:0x00b6, B:53:0x00ba, B:55:0x00be, B:57:0x00ca, B:58:0x00d8, B:60:0x00dc, B:62:0x00e2, B:64:0x00e8, B:68:0x00f0, B:70:0x00f6, B:72:0x0102, B:73:0x0109, B:74:0x010a, B:76:0x010e, B:78:0x0112, B:79:0x0118, B:81:0x011c, B:83:0x0120, B:84:0x012c, B:165:0x023e, B:164:0x0233, B:119:0x0195, B:108:0x016d, B:109:0x0178, B:128:0x01bb, B:136:0x01db, B:138:0x01e9), top: B:186:0x001f, inners: #0, #3, #6, #7, #8, #9, #10 }] */
        /* JADX WARN: Removed duplicated region for block: B:126:0x01b1 A[Catch: all -> 0x0145, TRY_LEAVE, TryCatch #5 {all -> 0x0145, blocks: (B:3:0x001f, B:4:0x0023, B:89:0x013e, B:94:0x014a, B:96:0x0152, B:97:0x0156, B:104:0x0166, B:105:0x0167, B:106:0x016b, B:113:0x017c, B:115:0x017f, B:117:0x018b, B:120:0x01a5, B:122:0x01aa, B:123:0x01ad, B:126:0x01b1, B:129:0x01c7, B:131:0x01cc, B:132:0x01cf, B:134:0x01d1, B:142:0x01f0, B:145:0x01f8, B:149:0x0206, B:150:0x0213, B:157:0x0222, B:143:0x01f4, B:144:0x01f7, B:167:0x0249, B:152:0x0215, B:153:0x021e, B:99:0x0158, B:100:0x0161, B:5:0x0024, B:7:0x0028, B:18:0x0039, B:20:0x0041, B:87:0x013b, B:21:0x004e, B:23:0x0054, B:25:0x005f, B:27:0x0063, B:29:0x006f, B:31:0x0078, B:33:0x007c, B:35:0x0081, B:37:0x0085, B:42:0x0097, B:40:0x0091, B:43:0x009a, B:45:0x009e, B:47:0x00a2, B:49:0x00a6, B:50:0x00a9, B:51:0x00b6, B:53:0x00ba, B:55:0x00be, B:57:0x00ca, B:58:0x00d8, B:60:0x00dc, B:62:0x00e2, B:64:0x00e8, B:68:0x00f0, B:70:0x00f6, B:72:0x0102, B:73:0x0109, B:74:0x010a, B:76:0x010e, B:78:0x0112, B:79:0x0118, B:81:0x011c, B:83:0x0120, B:84:0x012c, B:165:0x023e, B:164:0x0233, B:119:0x0195, B:108:0x016d, B:109:0x0178, B:128:0x01bb, B:136:0x01db, B:138:0x01e9), top: B:186:0x001f, inners: #0, #3, #6, #7, #8, #9, #10 }] */
        /* JADX WARN: Removed duplicated region for block: B:147:0x0202  */
        /* JADX WARN: Removed duplicated region for block: B:159:0x0226  */
        /* JADX WARN: Removed duplicated region for block: B:162:0x022d  */
        /* JADX WARN: Removed duplicated region for block: B:180:0x024f A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:194:0x01db A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:199:0x0142 A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void d() throws InterruptedException {
            Runnable runnable;
            CustomGLSurfaceView customGLSurfaceView;
            int i;
            boolean z;
            boolean z2;
            this.C = new i(this.D);
            this.p = false;
            this.q = false;
            this.x = false;
            boolean z3 = false;
            boolean z4 = false;
            boolean z5 = false;
            boolean z6 = false;
            boolean z7 = false;
            boolean z8 = false;
            boolean z9 = false;
            boolean z10 = false;
            int i2 = 0;
            int i3 = 0;
            Runnable runnable2 = null;
            GL10 gl10 = null;
            Runnable runnableRemove = null;
            while (true) {
                try {
                    synchronized (CustomGLSurfaceView.sGLThreadManager) {
                        while (!this.i) {
                            if (this.z.isEmpty()) {
                                boolean z11 = this.l;
                                boolean z12 = this.k;
                                if (z11 != z12) {
                                    this.l = z12;
                                    CustomGLSurfaceView.sGLThreadManager.notifyAll();
                                } else {
                                    z12 = false;
                                }
                                if (this.s) {
                                    o();
                                    n();
                                    this.s = false;
                                    z5 = true;
                                }
                                if (z3) {
                                    o();
                                    n();
                                    z3 = false;
                                }
                                if (z12 && this.q) {
                                    o();
                                }
                                if (z12 && this.p) {
                                    CustomGLSurfaceView customGLSurfaceView2 = this.D.get();
                                    if (!(customGLSurfaceView2 == null ? false : customGLSurfaceView2.mPreserveEGLContextOnPause)) {
                                        n();
                                    }
                                }
                                if (!this.m && !this.o) {
                                    if (this.q) {
                                        o();
                                    }
                                    this.o = true;
                                    this.n = false;
                                    CustomGLSurfaceView.sGLThreadManager.notifyAll();
                                }
                                if (this.m && this.o) {
                                    this.o = false;
                                    CustomGLSurfaceView.sGLThreadManager.notifyAll();
                                }
                                if (z4) {
                                    this.x = false;
                                    this.y = true;
                                    CustomGLSurfaceView.sGLThreadManager.notifyAll();
                                    z4 = false;
                                }
                                Runnable runnable3 = this.B;
                                if (runnable3 != null) {
                                    runnable = null;
                                    this.B = null;
                                    runnable2 = runnable3;
                                } else {
                                    runnable = null;
                                }
                                if (i()) {
                                    if (!this.p) {
                                        if (z5) {
                                            z5 = false;
                                        } else {
                                            try {
                                                this.C.h();
                                                this.p = true;
                                                CustomGLSurfaceView.sGLThreadManager.notifyAll();
                                                z6 = true;
                                            } catch (RuntimeException e) {
                                                CustomGLSurfaceView.sGLThreadManager.a(this);
                                                throw e;
                                            }
                                        }
                                    }
                                    if (this.p && !this.q) {
                                        this.q = true;
                                        z7 = true;
                                        z8 = true;
                                        z9 = true;
                                    }
                                    if (this.q) {
                                        if (this.A) {
                                            i2 = this.t;
                                            i3 = this.u;
                                            this.x = true;
                                            this.A = false;
                                            z7 = true;
                                            z9 = true;
                                        }
                                        this.w = false;
                                        CustomGLSurfaceView.sGLThreadManager.notifyAll();
                                        if (this.x) {
                                            z10 = true;
                                        }
                                    }
                                } else if (runnable2 != null) {
                                    Log.w(CustomGLSurfaceView.TAG, "Warning, !readyToDraw() but waiting for draw finished! Early reporting draw finished.");
                                    runnable2.run();
                                    runnable2 = null;
                                }
                                CustomGLSurfaceView.sGLThreadManager.wait();
                            } else {
                                runnableRemove = this.z.remove(0);
                                runnable = null;
                            }
                        }
                        synchronized (CustomGLSurfaceView.sGLThreadManager) {
                            o();
                        }
                        return;
                    }
                } catch (Throwable th) {
                    synchronized (CustomGLSurfaceView.sGLThreadManager) {
                    }
                }
                if (runnableRemove != null) {
                    runnableRemove.run();
                    runnableRemove = runnable;
                } else {
                    if (z7) {
                        if (this.C.b()) {
                            synchronized (CustomGLSurfaceView.sGLThreadManager) {
                                this.r = true;
                                CustomGLSurfaceView.sGLThreadManager.notifyAll();
                            }
                            z7 = false;
                            if (z8) {
                            }
                            if (z6) {
                            }
                            if (z9) {
                            }
                            customGLSurfaceView = this.D.get();
                            if (customGLSurfaceView != null) {
                            }
                            i = this.C.i();
                            if (i != 12288) {
                            }
                            z3 = z;
                            if (z10) {
                            }
                        } else {
                            synchronized (CustomGLSurfaceView.sGLThreadManager) {
                                this.r = true;
                                this.n = true;
                                CustomGLSurfaceView.sGLThreadManager.notifyAll();
                            }
                        }
                        synchronized (CustomGLSurfaceView.sGLThreadManager) {
                            o();
                            throw th;
                        }
                    }
                    if (z8) {
                        gl10 = (GL10) this.C.a();
                        z8 = false;
                    }
                    if (z6) {
                        CustomGLSurfaceView customGLSurfaceView3 = this.D.get();
                        if (customGLSurfaceView3 != null) {
                            try {
                                Trace.beginSection("onSurfaceCreated");
                                customGLSurfaceView3.mRenderer.onSurfaceCreated(gl10, this.C.e);
                                Trace.endSection();
                            } finally {
                            }
                        }
                        z6 = false;
                    }
                    if (z9) {
                        CustomGLSurfaceView customGLSurfaceView4 = this.D.get();
                        if (customGLSurfaceView4 != null) {
                            try {
                                Trace.beginSection("onSurfaceChanged");
                                customGLSurfaceView4.mRenderer.onSurfaceChanged(gl10, i2, i3);
                                Trace.endSection();
                            } finally {
                            }
                        }
                        z9 = false;
                    }
                    customGLSurfaceView = this.D.get();
                    if (customGLSurfaceView != null) {
                        try {
                            Trace.beginSection("onDrawFrame");
                            customGLSurfaceView.mRenderer.onDrawFrame(gl10);
                            if (runnable2 != null) {
                                runnable2.run();
                                runnable2 = runnable;
                            }
                            Trace.endSection();
                        } finally {
                        }
                    }
                    i = this.C.i();
                    if (i != 12288) {
                        z = z3;
                        z2 = true;
                    } else if (i != 12302) {
                        z = z3;
                        i.g("GLThread", "eglSwapBuffers", i);
                        synchronized (CustomGLSurfaceView.sGLThreadManager) {
                            z2 = true;
                            this.n = true;
                            CustomGLSurfaceView.sGLThreadManager.notifyAll();
                        }
                    } else {
                        z2 = true;
                        z3 = true;
                        if (z10) {
                            z4 = z2;
                            z10 = false;
                        }
                    }
                    z3 = z;
                    if (z10) {
                    }
                }
            }
        }

        public void e() {
            synchronized (CustomGLSurfaceView.sGLThreadManager) {
                this.k = true;
                CustomGLSurfaceView.sGLThreadManager.notifyAll();
                while (!this.j && !this.l) {
                    try {
                        CustomGLSurfaceView.sGLThreadManager.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        public void f() {
            synchronized (CustomGLSurfaceView.sGLThreadManager) {
                this.k = false;
                this.w = true;
                this.y = false;
                CustomGLSurfaceView.sGLThreadManager.notifyAll();
                while (!this.j && this.l && !this.y) {
                    try {
                        CustomGLSurfaceView.sGLThreadManager.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        public void g(int i, int i2) {
            synchronized (CustomGLSurfaceView.sGLThreadManager) {
                try {
                    this.t = i;
                    this.u = i2;
                    this.A = true;
                    this.w = true;
                    this.y = false;
                    if (Thread.currentThread() == this) {
                        return;
                    }
                    CustomGLSurfaceView.sGLThreadManager.notifyAll();
                    while (!this.j && !this.l && !this.y && a()) {
                        try {
                            CustomGLSurfaceView.sGLThreadManager.wait();
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void h(Runnable runnable) {
            if (runnable == null) {
                throw new IllegalArgumentException("r must not be null");
            }
            synchronized (CustomGLSurfaceView.sGLThreadManager) {
                this.z.add(runnable);
                CustomGLSurfaceView.sGLThreadManager.notifyAll();
            }
        }

        public final boolean i() {
            if (this.l || !this.m || this.n || this.t <= 0 || this.u <= 0) {
                return false;
            }
            return this.w || this.v == 1;
        }

        public void j() {
            synchronized (CustomGLSurfaceView.sGLThreadManager) {
                this.i = true;
                CustomGLSurfaceView.sGLThreadManager.notifyAll();
                while (!this.j) {
                    try {
                        m(1);
                        CustomGLSurfaceView.sGLThreadManager.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        public void k() {
            synchronized (CustomGLSurfaceView.sGLThreadManager) {
                this.w = true;
                CustomGLSurfaceView.sGLThreadManager.notifyAll();
            }
        }

        public void l(Runnable runnable) {
            synchronized (CustomGLSurfaceView.sGLThreadManager) {
                try {
                    if (Thread.currentThread() == this) {
                        return;
                    }
                    this.x = true;
                    this.w = true;
                    this.y = false;
                    this.B = runnable;
                    CustomGLSurfaceView.sGLThreadManager.notifyAll();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void m(int i) {
            if (i < 0 || i > 1) {
                throw new IllegalArgumentException("renderMode");
            }
            synchronized (CustomGLSurfaceView.sGLThreadManager) {
                this.v = i;
                CustomGLSurfaceView.sGLThreadManager.notifyAll();
            }
        }

        public final void n() {
            if (this.p) {
                this.C.e();
                this.p = false;
                CustomGLSurfaceView.sGLThreadManager.a(this);
            }
        }

        public final void o() {
            if (this.q) {
                this.q = false;
                this.C.c();
            }
        }

        public void p() {
            synchronized (CustomGLSurfaceView.sGLThreadManager) {
                this.m = true;
                this.r = false;
                CustomGLSurfaceView.sGLThreadManager.notifyAll();
                while (this.o && !this.r && !this.j) {
                    try {
                        CustomGLSurfaceView.sGLThreadManager.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        public void q() {
            synchronized (CustomGLSurfaceView.sGLThreadManager) {
                this.m = false;
                CustomGLSurfaceView.sGLThreadManager.notifyAll();
                while (!this.o && !this.j) {
                    try {
                        CustomGLSurfaceView.sGLThreadManager.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            setName("GLThread " + getId());
            try {
                d();
                CustomGLSurfaceView.sGLThreadManager.b(this);
                synchronized (CustomGLSurfaceView.sGLThreadManager) {
                    n();
                }
            } catch (InterruptedException unused) {
                CustomGLSurfaceView.sGLThreadManager.b(this);
                synchronized (CustomGLSurfaceView.sGLThreadManager) {
                    n();
                }
            } catch (Throwable th) {
                CustomGLSurfaceView.sGLThreadManager.b(this);
                synchronized (CustomGLSurfaceView.sGLThreadManager) {
                    n();
                    throw th;
                }
            }
        }
    }

    public static class k {
        public k() {
        }

        public void a(j jVar) {
            notifyAll();
        }

        public synchronized void b(j jVar) {
            jVar.j = true;
            notifyAll();
        }
    }

    public interface l {
    }

    public static class m extends Writer implements AutoCloseable {
        public StringBuilder i = new StringBuilder();

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            h();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
            h();
        }

        public final void h() {
            if (this.i.length() > 0) {
                Log.v(CustomGLSurfaceView.TAG, this.i.toString());
                StringBuilder sb = this.i;
                sb.delete(0, sb.length());
            }
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) {
            for (int i3 = 0; i3 < i2; i3++) {
                char c = cArr[i + i3];
                if (c == '\n') {
                    h();
                } else {
                    this.i.append(c);
                }
            }
        }
    }

    public interface n {
        void onDrawFrame(GL10 gl10);

        void onSurfaceChanged(GL10 gl10, int i, int i2);

        void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig);
    }

    public class o extends c {
        public o(boolean z) {
            super(8, 8, 8, 0, z ? 16 : 0, 0);
        }
    }

    public CustomGLSurfaceView(Context context) {
        super(context);
        this.mThisWeakRef = new WeakReference<>(this);
        init();
    }

    public static /* synthetic */ void a(CustomGLSurfaceView customGLSurfaceView) {
        j jVar = customGLSurfaceView.mGLThread;
        if (jVar != null) {
            jVar.j();
        }
    }

    public static /* synthetic */ l access$600(CustomGLSurfaceView customGLSurfaceView) {
        customGLSurfaceView.getClass();
        return null;
    }

    private void checkRenderThreadState() {
        if (this.mGLThread != null) {
            throw new IllegalStateException("setRenderer has already been called for this instance.");
        }
    }

    private void init() {
        getHolder().addCallback(this);
    }

    public void finalize() throws Throwable {
        try {
            AppExecutors.getInstance().diskIO().execute(new Runnable() { // from class: com.oplus.aiunit.vision.gf4
                @Override // java.lang.Runnable
                public final void run() {
                    CustomGLSurfaceView.a(this.i);
                }
            });
        } finally {
            super.finalize();
        }
    }

    public int getDebugFlags() {
        return this.mDebugFlags;
    }

    public boolean getPreserveEGLContextOnPause() {
        return this.mPreserveEGLContextOnPause;
    }

    public int getRenderMode() {
        return this.mGLThread.c();
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.mDetached && this.mRenderer != null) {
            j jVar = this.mGLThread;
            int iC = jVar != null ? jVar.c() : 1;
            j jVar2 = new j(this.mThisWeakRef);
            this.mGLThread = jVar2;
            if (iC != 1) {
                jVar2.m(iC);
            }
            this.mGLThread.start();
        }
        this.mDetached = false;
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onDetachedFromWindow() {
        j jVar = this.mGLThread;
        if (jVar != null) {
            jVar.j();
        }
        this.mDetached = true;
        super.onDetachedFromWindow();
    }

    public void onPause() {
        this.mGLThread.e();
    }

    public void onResume() {
        this.mGLThread.f();
    }

    public void queueEvent(Runnable runnable) {
        this.mGLThread.h(runnable);
    }

    public void requestRender() {
        this.mGLThread.k();
    }

    public void setDebugFlags(int i2) {
        this.mDebugFlags = i2;
    }

    public void setEGLConfigChooser(f fVar) {
        checkRenderThreadState();
        this.mEGLConfigChooser = fVar;
    }

    public void setEGLContextClientVersion(int i2) {
        checkRenderThreadState();
        this.mEGLContextClientVersion = i2;
    }

    public void setEGLContextFactory(g gVar) {
        checkRenderThreadState();
        this.mEGLContextFactory = gVar;
    }

    public void setEGLWindowSurfaceFactory(h hVar) {
        checkRenderThreadState();
        this.mEGLWindowSurfaceFactory = hVar;
    }

    public void setGLWrapper(l lVar) {
    }

    public void setPreserveEGLContextOnPause(boolean z) {
        this.mPreserveEGLContextOnPause = z;
    }

    public void setRenderMode(int i2) {
        this.mGLThread.m(i2);
    }

    public void setRenderer(n nVar) {
        checkRenderThreadState();
        if (this.mEGLConfigChooser == null) {
            this.mEGLConfigChooser = new o(true);
        }
        if (this.mEGLContextFactory == null) {
            this.mEGLContextFactory = new d();
        }
        if (this.mEGLWindowSurfaceFactory == null) {
            this.mEGLWindowSurfaceFactory = new e();
        }
        this.mRenderer = nVar;
        j jVar = new j(this.mThisWeakRef);
        this.mGLThread = jVar;
        jVar.start();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i2, int i3, int i4) {
        this.mGLThread.g(i3, i4);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.mGLThread.p();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.mGLThread.q();
    }

    @Override // android.view.SurfaceHolder.Callback2
    @Deprecated
    public void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
    }

    @Override // android.view.SurfaceHolder.Callback2
    public void surfaceRedrawNeededAsync(SurfaceHolder surfaceHolder, Runnable runnable) {
        j jVar = this.mGLThread;
        if (jVar != null) {
            jVar.l(runnable);
        }
    }

    public void windowStopped(boolean z) {
        SdkDebugLog.d(TAG, "[windowStopped] stopped=" + z);
    }

    public void setEGLConfigChooser(boolean z) {
        setEGLConfigChooser(new o(z));
    }

    public CustomGLSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mThisWeakRef = new WeakReference<>(this);
        init();
    }

    public void setEGLConfigChooser(int i2, int i3, int i4, int i5, int i6, int i7) {
        setEGLConfigChooser(new c(i2, i3, i4, i5, i6, i7));
    }
}
