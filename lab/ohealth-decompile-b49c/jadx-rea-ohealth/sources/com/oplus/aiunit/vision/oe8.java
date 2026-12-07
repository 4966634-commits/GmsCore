package com.oplus.aiunit.vision;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.view.Surface;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000{\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0004*\u0001l\b\u0000\u0018\u0000 P2\u00020\u0001:\u00016B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0011J\u000f\u0010\u0017\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\u0011J!\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u000b¢\u0006\u0004\b\u001e\u0010\u0011J\u0015\u0010!\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u0002¢\u0006\u0004\b$\u0010%J\u001b\u0010(\u001a\u00020\u00072\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000b0&¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020\u000b¢\u0006\u0004\b*\u0010\u0011J\r\u0010+\u001a\u00020\u000b¢\u0006\u0004\b+\u0010\u0011J\r\u0010,\u001a\u00020\u000b¢\u0006\u0004\b,\u0010\u0011J%\u0010.\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010,\u001a\u00020\u00022\u0006\u0010-\u001a\u00020\u0002¢\u0006\u0004\b.\u0010/J%\u00100\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010,\u001a\u00020\u00022\u0006\u0010-\u001a\u00020\u0002¢\u0006\u0004\b0\u0010/J\u0015\u00101\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b1\u0010\u000fJ\u0015\u00102\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b2\u0010\u0015J\r\u00103\u001a\u00020\u0007¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\u0007¢\u0006\u0004\b5\u00104R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010\u0004\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00107R\u0014\u0010<\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010@\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010E\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010G\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010DR\u0016\u0010H\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010DR\u0016\u0010J\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010DR\u0016\u0010L\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010DR$\u0010R\u001a\u00020\u00182\u0006\u0010M\u001a\u00020\u00188\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR(\u0010W\u001a\u0004\u0018\u00010\u001b2\b\u0010M\u001a\u0004\u0018\u00010\u001b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR$\u0010]\u001a\u00020X2\u0006\u0010M\u001a\u00020X8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R$\u0010c\u001a\u00020^2\u0006\u0010M\u001a\u00020^8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\ba\u0010bR\u0018\u0010e\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010dR\u0018\u0010i\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0016\u0010j\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u00107R\u0016\u0010k\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u00107R\u0014\u0010n\u001a\u00020l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010m¨\u0006o"}, d2 = {"Lcom/oplus/aiunit/vision/oe8;", "", "", "eglContextClientVersion", "renderMode", "<init>", "(II)V", "", "clearRenderer", "", "timeoutMs", "", "o", "(ZJ)V", "D", "(Z)V", "Q", "()V", "Landroid/graphics/SurfaceTexture;", "surfaceTexture", "u", "(Landroid/graphics/SurfaceTexture;)Z", "G", "r", "Landroid/opengl/EGLDisplay;", "display", "version", "Landroid/opengl/EGLConfig;", "q", "(Landroid/opengl/EGLDisplay;I)Landroid/opengl/EGLConfig;", "P", "Lcom/oplus/aiunit/vision/qe8;", "renderer", "N", "(Lcom/oplus/aiunit/vision/qe8;)V", "mode", "L", "(I)V", "Lkotlin/Function0;", "block", ExifInterface.LONGITUDE_EAST, "(Lkotlin/jvm/functions/Function0;)Z", "J", "x", "w", CmcdData.STREAMING_FORMAT_HLS, "y", "(Landroid/graphics/SurfaceTexture;II)V", "B", "H", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "v", "()Z", CmcdData.STREAMING_FORMAT_SS, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "Landroid/os/HandlerThread;", "c", "Landroid/os/HandlerThread;", "handlerThread", "Landroid/os/Handler;", "d", "Landroid/os/Handler;", "glHandler", "e", "Lcom/oplus/aiunit/vision/qe8;", "f", "Z", "running", "g", "paused", "surfaceReady", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "eglReleased", "j", "eglDetachedForOffscreen", "value", "k", "Landroid/opengl/EGLDisplay;", "t", "()Landroid/opengl/EGLDisplay;", "eglDisplay", CmcdData.STREAM_TYPE_LIVE, "Landroid/opengl/EGLConfig;", "getEglConfig", "()Landroid/opengl/EGLConfig;", "eglConfig", "Landroid/opengl/EGLContext;", CmcdData.OBJECT_TYPE_MANIFEST, "Landroid/opengl/EGLContext;", "getEglContext", "()Landroid/opengl/EGLContext;", "eglContext", "Landroid/opengl/EGLSurface;", "n", "Landroid/opengl/EGLSurface;", "getWindowSurface", "()Landroid/opengl/EGLSurface;", "windowSurface", "Landroid/graphics/SurfaceTexture;", "boundSurfaceTexture", "Landroid/view/Surface;", TtmlNode.TAG_P, "Landroid/view/Surface;", "windowAndroidSurface", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "com/oplus/aiunit/vision/oe8$b", "Lcom/oplus/aiunit/vision/oe8$b;", "continuousRunnable", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class oe8 {

    /* renamed from: a, reason: from kotlin metadata */
    public final int eglContextClientVersion;

    /* renamed from: b, reason: from kotlin metadata */
    public int renderMode;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final HandlerThread handlerThread;

    /* renamed from: d, reason: from kotlin metadata */
    public Handler glHandler;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public qe8 renderer;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean running;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean paused;

    /* renamed from: h, reason: from kotlin metadata */
    public boolean surfaceReady;

    /* renamed from: i, reason: from kotlin metadata */
    public volatile boolean eglReleased;

    /* renamed from: j, reason: from kotlin metadata */
    public volatile boolean eglDetachedForOffscreen;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public EGLDisplay eglDisplay;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public EGLConfig eglConfig;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public EGLContext eglContext;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public EGLSurface windowSurface;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public SurfaceTexture boundSurfaceTexture;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public Surface windowAndroidSurface;

    /* renamed from: q, reason: from kotlin metadata */
    public int width;

    /* renamed from: r, reason: from kotlin metadata */
    public int height;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final b continuousRunnable;

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/oplus/aiunit/vision/oe8$b", "Ljava/lang/Runnable;", "", "run", "()V", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!oe8.this.running || oe8.this.paused || oe8.this.eglDetachedForOffscreen || oe8.this.renderMode != 1) {
                return;
            }
            oe8.this.r();
            Handler handler = oe8.this.glHandler;
            if (handler == null) {
                Intrinsics.throwUninitializedPropertyAccessException("glHandler");
                handler = null;
            }
            handler.post(this);
        }
    }

    public oe8(int i, int i2) {
        this.eglContextClientVersion = i;
        this.renderMode = i2;
        this.handlerThread = new HandlerThread("GlPreviewEgl-" + i);
        EGLDisplay EGL_NO_DISPLAY = EGL14.EGL_NO_DISPLAY;
        Intrinsics.checkNotNullExpressionValue(EGL_NO_DISPLAY, "EGL_NO_DISPLAY");
        this.eglDisplay = EGL_NO_DISPLAY;
        EGLContext EGL_NO_CONTEXT = EGL14.EGL_NO_CONTEXT;
        Intrinsics.checkNotNullExpressionValue(EGL_NO_CONTEXT, "EGL_NO_CONTEXT");
        this.eglContext = EGL_NO_CONTEXT;
        EGLSurface EGL_NO_SURFACE = EGL14.EGL_NO_SURFACE;
        Intrinsics.checkNotNullExpressionValue(EGL_NO_SURFACE, "EGL_NO_SURFACE");
        this.windowSurface = EGL_NO_SURFACE;
        this.width = 1;
        this.height = 1;
        this.continuousRunnable = new b();
    }

    public static final Unit C(oe8 oe8Var, int i, int i2, SurfaceTexture surfaceTexture) {
        oe8Var.width = RangesKt.coerceAtLeast(i, 1);
        int iCoerceAtLeast = RangesKt.coerceAtLeast(i2, 1);
        oe8Var.height = iCoerceAtLeast;
        surfaceTexture.setDefaultBufferSize(oe8Var.width, iCoerceAtLeast);
        qe8 qe8Var = oe8Var.renderer;
        if (qe8Var != null) {
            qe8Var.c(oe8Var.width, oe8Var.height);
        }
        oe8Var.J();
        return Unit.INSTANCE;
    }

    public static final void F(Function0 function0) {
        function0.invoke();
    }

    public static final Unit I(oe8 oe8Var, boolean z) {
        oe8Var.D(z);
        oe8Var.Q();
        return Unit.INSTANCE;
    }

    public static final Unit K(oe8 oe8Var) {
        oe8Var.r();
        return Unit.INSTANCE;
    }

    public static final Unit M(oe8 oe8Var, int i) {
        oe8Var.renderMode = i;
        Handler handler = null;
        if (i == 1 && oe8Var.surfaceReady && !oe8Var.paused) {
            Handler handler2 = oe8Var.glHandler;
            if (handler2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("glHandler");
                handler2 = null;
            }
            handler2.removeCallbacks(oe8Var.continuousRunnable);
            Handler handler3 = oe8Var.glHandler;
            if (handler3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("glHandler");
            } else {
                handler = handler3;
            }
            handler.post(oe8Var.continuousRunnable);
        } else {
            Handler handler4 = oe8Var.glHandler;
            if (handler4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("glHandler");
            } else {
                handler = handler4;
            }
            handler.removeCallbacks(oe8Var.continuousRunnable);
        }
        return Unit.INSTANCE;
    }

    public static final Unit O(oe8 oe8Var, qe8 qe8Var) {
        oe8Var.renderer = qe8Var;
        return Unit.INSTANCE;
    }

    public static final Unit p(oe8 oe8Var, boolean z, CountDownLatch countDownLatch) {
        oe8Var.D(z);
        countDownLatch.countDown();
        return Unit.INSTANCE;
    }

    public static final Unit z(oe8 oe8Var, SurfaceTexture surfaceTexture, int i, int i2) {
        oe8Var.G();
        oe8Var.boundSurfaceTexture = surfaceTexture;
        oe8Var.width = RangesKt.coerceAtLeast(i, 1);
        int iCoerceAtLeast = RangesKt.coerceAtLeast(i2, 1);
        oe8Var.height = iCoerceAtLeast;
        surfaceTexture.setDefaultBufferSize(oe8Var.width, iCoerceAtLeast);
        if (!oe8Var.u(surfaceTexture)) {
            tho.b("GlPreviewEglThread", "initEgl failed");
            return Unit.INSTANCE;
        }
        oe8Var.surfaceReady = true;
        qe8 qe8Var = oe8Var.renderer;
        if (qe8Var != null) {
            qe8Var.b();
        }
        qe8 qe8Var2 = oe8Var.renderer;
        if (qe8Var2 != null) {
            qe8Var2.c(oe8Var.width, oe8Var.height);
        }
        if (oe8Var.renderMode != 1 || oe8Var.paused) {
            oe8Var.r();
        } else {
            Handler handler = oe8Var.glHandler;
            if (handler == null) {
                Intrinsics.throwUninitializedPropertyAccessException("glHandler");
                handler = null;
            }
            handler.post(oe8Var.continuousRunnable);
        }
        return Unit.INSTANCE;
    }

    public final boolean A(@NotNull SurfaceTexture surfaceTexture) throws InterruptedException {
        Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
        if (this.eglReleased) {
            return true;
        }
        o(false, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        return true;
    }

    public final void B(@NotNull final SurfaceTexture surfaceTexture, final int w, final int h) {
        Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
        E(new Function0() { // from class: com.oplus.aiunit.vision.ke8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return oe8.C(this.i, w, h, surfaceTexture);
            }
        });
    }

    public final void D(boolean clearRenderer) {
        if (this.eglReleased) {
            return;
        }
        this.eglReleased = true;
        Handler handler = this.glHandler;
        if (handler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("glHandler");
            handler = null;
        }
        handler.removeCallbacks(this.continuousRunnable);
        G();
        this.surfaceReady = false;
        this.boundSurfaceTexture = null;
        if (clearRenderer) {
            this.renderer = null;
        }
    }

    public final boolean E(@NotNull final Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (!this.running) {
            return false;
        }
        Handler handler = this.glHandler;
        if (handler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("glHandler");
            handler = null;
        }
        handler.post(new Runnable() { // from class: com.oplus.aiunit.vision.le8
            @Override // java.lang.Runnable
            public final void run() {
                oe8.F(block);
            }
        });
        return true;
    }

    public final void G() {
        if (!Intrinsics.areEqual(this.eglDisplay, EGL14.EGL_NO_DISPLAY)) {
            EGLDisplay eGLDisplay = this.eglDisplay;
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
        }
        if (!Intrinsics.areEqual(this.windowSurface, EGL14.EGL_NO_SURFACE)) {
            EGL14.eglDestroySurface(this.eglDisplay, this.windowSurface);
            EGLSurface EGL_NO_SURFACE = EGL14.EGL_NO_SURFACE;
            Intrinsics.checkNotNullExpressionValue(EGL_NO_SURFACE, "EGL_NO_SURFACE");
            this.windowSurface = EGL_NO_SURFACE;
        }
        Surface surface = this.windowAndroidSurface;
        if (surface != null) {
            surface.release();
        }
        this.windowAndroidSurface = null;
        if (!Intrinsics.areEqual(this.eglContext, EGL14.EGL_NO_CONTEXT)) {
            EGL14.eglDestroyContext(this.eglDisplay, this.eglContext);
            EGLContext EGL_NO_CONTEXT = EGL14.EGL_NO_CONTEXT;
            Intrinsics.checkNotNullExpressionValue(EGL_NO_CONTEXT, "EGL_NO_CONTEXT");
            this.eglContext = EGL_NO_CONTEXT;
        }
        if (!Intrinsics.areEqual(this.eglDisplay, EGL14.EGL_NO_DISPLAY)) {
            EGL14.eglTerminate(this.eglDisplay);
            EGLDisplay EGL_NO_DISPLAY = EGL14.EGL_NO_DISPLAY;
            Intrinsics.checkNotNullExpressionValue(EGL_NO_DISPLAY, "EGL_NO_DISPLAY");
            this.eglDisplay = EGL_NO_DISPLAY;
        }
        this.eglConfig = null;
    }

    public final void H(final boolean clearRenderer) throws InterruptedException {
        if (this.eglReleased) {
            Q();
        } else if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            E(new Function0() { // from class: com.oplus.aiunit.vision.ne8
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return oe8.I(this.i, clearRenderer);
                }
            });
        } else {
            o(clearRenderer, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
            Q();
        }
    }

    public final void J() {
        if (!this.eglDetachedForOffscreen && this.renderMode == 0) {
            E(new Function0() { // from class: com.oplus.aiunit.vision.je8
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return oe8.K(this.i);
                }
            });
        }
    }

    public final void L(final int mode) {
        E(new Function0() { // from class: com.oplus.aiunit.vision.ie8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return oe8.M(this.i, mode);
            }
        });
    }

    public final void N(@NotNull final qe8 renderer) {
        Intrinsics.checkNotNullParameter(renderer, "renderer");
        E(new Function0() { // from class: com.oplus.aiunit.vision.me8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return oe8.O(this.i, renderer);
            }
        });
    }

    public final void P() {
        if (this.running) {
            return;
        }
        this.handlerThread.start();
        this.glHandler = new Handler(this.handlerThread.getLooper());
        this.running = true;
    }

    public final void Q() {
        if (this.running) {
            this.running = false;
            this.handlerThread.quitSafely();
        }
    }

    public final void o(final boolean clearRenderer, long timeoutMs) throws InterruptedException {
        if (this.eglReleased) {
            return;
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        E(new Function0() { // from class: com.oplus.aiunit.vision.he8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return oe8.p(this.i, clearRenderer, countDownLatch);
            }
        });
        countDownLatch.await(timeoutMs, TimeUnit.MILLISECONDS);
    }

    public final EGLConfig q(EGLDisplay display, int version) {
        int i;
        int iAbs;
        EGLConfig[] eGLConfigArr = new EGLConfig[64];
        int[] iArr = new int[1];
        EGLConfig eGLConfig = null;
        if (!EGL14.eglChooseConfig(display, new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12352, version >= 3 ? 64 : 4, 12339, 4, 12344}, 0, eGLConfigArr, 0, 64, iArr, 0) || (i = iArr[0]) <= 0) {
            return null;
        }
        int[] iArr2 = new int[1];
        int i2 = Integer.MAX_VALUE;
        for (int i3 = 0; i3 < i; i3++) {
            EGLConfig eGLConfig2 = eGLConfigArr[i3];
            if (eGLConfig2 != null) {
                EGL14.eglGetConfigAttrib(display, eGLConfig2, 12321, iArr2, 0);
                if (iArr2[0] >= 8) {
                    EGL14.eglGetConfigAttrib(display, eGLConfig2, 12325, iArr2, 0);
                    int i4 = iArr2[0];
                    if (i4 >= 16 && (iAbs = Math.abs(i4 - 16)) < i2) {
                        eGLConfig = eGLConfig2;
                        i2 = iAbs;
                    }
                }
            }
        }
        return eGLConfig == null ? eGLConfigArr[0] : eGLConfig;
    }

    public final void r() {
        if (this.eglDetachedForOffscreen || !this.surfaceReady || Intrinsics.areEqual(this.windowSurface, EGL14.EGL_NO_SURFACE)) {
            return;
        }
        EGLDisplay eGLDisplay = this.eglDisplay;
        EGLSurface eGLSurface = this.windowSurface;
        if (EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.eglContext)) {
            qe8 qe8Var = this.renderer;
            if (qe8Var != null) {
                qe8Var.a();
            }
            EGL14.eglSwapBuffers(this.eglDisplay, this.windowSurface);
        }
    }

    public final boolean s() {
        if (this.eglDetachedForOffscreen || !v() || Intrinsics.areEqual(this.eglDisplay, EGL14.EGL_NO_DISPLAY) || Intrinsics.areEqual(this.windowSurface, EGL14.EGL_NO_SURFACE)) {
            return false;
        }
        EGLDisplay eGLDisplay = this.eglDisplay;
        EGLSurface eGLSurface = this.windowSurface;
        return EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.eglContext);
    }

    @NotNull
    /* renamed from: t, reason: from getter */
    public final EGLDisplay getEglDisplay() {
        return this.eglDisplay;
    }

    public final boolean u(SurfaceTexture surfaceTexture) {
        EGLConfig eGLConfigQ;
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        Intrinsics.checkNotNullExpressionValue(eGLDisplayEglGetDisplay, "eglGetDisplay(...)");
        this.eglDisplay = eGLDisplayEglGetDisplay;
        if (Intrinsics.areEqual(eGLDisplayEglGetDisplay, EGL14.EGL_NO_DISPLAY)) {
            return false;
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(this.eglDisplay, iArr, 0, iArr, 1) || (eGLConfigQ = q(this.eglDisplay, this.eglContextClientVersion)) == null) {
            return false;
        }
        this.eglConfig = eGLConfigQ;
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(this.eglDisplay, eGLConfigQ, EGL14.EGL_NO_CONTEXT, new int[]{12440, this.eglContextClientVersion, 12344}, 0);
        Intrinsics.checkNotNullExpressionValue(eGLContextEglCreateContext, "eglCreateContext(...)");
        this.eglContext = eGLContextEglCreateContext;
        if (Intrinsics.areEqual(eGLContextEglCreateContext, EGL14.EGL_NO_CONTEXT)) {
            return false;
        }
        Surface surface = new Surface(surfaceTexture);
        this.windowAndroidSurface = surface;
        EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(this.eglDisplay, this.eglConfig, surface, new int[]{12344}, 0);
        Intrinsics.checkNotNullExpressionValue(eGLSurfaceEglCreateWindowSurface, "eglCreateWindowSurface(...)");
        this.windowSurface = eGLSurfaceEglCreateWindowSurface;
        if (eGLSurfaceEglCreateWindowSurface == null || Intrinsics.areEqual(eGLSurfaceEglCreateWindowSurface, EGL14.EGL_NO_SURFACE)) {
            return false;
        }
        EGLDisplay eGLDisplay = this.eglDisplay;
        EGLSurface eGLSurface = this.windowSurface;
        return EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.eglContext);
    }

    public final boolean v() {
        return this.surfaceReady && !this.eglReleased;
    }

    public final void w() {
        this.paused = true;
        Handler handler = this.glHandler;
        if (handler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("glHandler");
            handler = null;
        }
        handler.removeCallbacks(this.continuousRunnable);
    }

    public final void x() {
        this.paused = false;
        if (this.renderMode != 1 || !this.surfaceReady) {
            J();
            return;
        }
        Handler handler = this.glHandler;
        if (handler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("glHandler");
            handler = null;
        }
        handler.post(this.continuousRunnable);
    }

    public final void y(@NotNull final SurfaceTexture surfaceTexture, final int w, final int h) {
        Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
        E(new Function0() { // from class: com.oplus.aiunit.vision.ge8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return oe8.z(this.i, surfaceTexture, w, h);
            }
        });
    }
}
