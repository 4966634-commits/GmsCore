package com.oplus.aiunit.vision;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.view.Surface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\rJ\r\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\rJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\rR\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012R\u0017\u0010\u0018\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\f\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u001d\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010!\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010&\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\b\u001f\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010*\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010'\u001a\u0004\b(\u0010)R\u0018\u0010-\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010,R\u0018\u00100\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010/¨\u00061"}, d2 = {"Lcom/oplus/aiunit/vision/wa7;", "", "", "outWidth", "outHeight", "", "useWindowSurface", "Landroid/opengl/EGLContext;", "shareContext", "<init>", "(IIZLandroid/opengl/EGLContext;)V", "", "b", "()V", "c", CmcdData.OBJECT_TYPE_AUDIO_ONLY, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "", "Ljava/lang/String;", "tag", "Landroid/opengl/EGLDisplay;", "Landroid/opengl/EGLDisplay;", "f", "()Landroid/opengl/EGLDisplay;", "display", "Landroid/opengl/EGLConfig;", "Landroid/opengl/EGLConfig;", "d", "()Landroid/opengl/EGLConfig;", DBTableConstants.BreathRateTable.CONFIG, "Landroid/opengl/EGLContext;", "e", "()Landroid/opengl/EGLContext;", "context", "Landroid/opengl/EGLSurface;", "Landroid/opengl/EGLSurface;", "g", "()Landroid/opengl/EGLSurface;", "surface", "Z", CmcdData.STREAMING_FORMAT_HLS, "()Z", "usesWindowSurface", "Landroid/graphics/SurfaceTexture;", "Landroid/graphics/SurfaceTexture;", "windowSurfaceTexture", "Landroid/view/Surface;", "Landroid/view/Surface;", "windowAndroidSurface", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExportPipelineEglSession.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExportPipelineEglSession.kt\ncom/heytap/health/video/internal/export/gl/ExportPipelineEglSession\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,153:1\n1#2:154\n*E\n"})
/* loaded from: classes10.dex */
public final class wa7 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String tag;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final EGLDisplay display;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final EGLConfig config;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final EGLContext context;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final EGLSurface surface;

    /* renamed from: f, reason: from kotlin metadata */
    public final boolean usesWindowSurface;

    /* renamed from: g, reason: from kotlin metadata */
    @Nullable
    public SurfaceTexture windowSurfaceTexture;

    /* renamed from: h, reason: from kotlin metadata */
    @Nullable
    public Surface windowAndroidSurface;

    public wa7(int i, int i2, boolean z, @NotNull EGLContext shareContext) {
        EGLSurface eGLSurfaceEglCreatePbufferSurface;
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        this.tag = "ExportPipelineEglSession";
        this.usesWindowSurface = z;
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        if (Intrinsics.areEqual(eGLDisplayEglGetDisplay, EGL14.EGL_NO_DISPLAY)) {
            throw new IllegalArgumentException("eglGetDisplay failed");
        }
        Intrinsics.checkNotNull(eGLDisplayEglGetDisplay);
        this.display = eGLDisplayEglGetDisplay;
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
            throw new IllegalArgumentException("eglInitialize failed");
        }
        EGLConfig eGLConfigA = na7.a.a(eGLDisplayEglGetDisplay);
        this.config = eGLConfigA;
        int[] iArr2 = {12440, 3, 12344};
        shareContext = Intrinsics.areEqual(shareContext, EGL14.EGL_NO_CONTEXT) ? EGL14.EGL_NO_CONTEXT : shareContext;
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplayEglGetDisplay, eGLConfigA, shareContext, iArr2, 0);
        Intrinsics.checkNotNullExpressionValue(eGLContextEglCreateContext, "eglCreateContext(...)");
        this.context = eGLContextEglCreateContext;
        if (Intrinsics.areEqual(eGLContextEglCreateContext, EGL14.EGL_NO_CONTEXT)) {
            throw new IllegalArgumentException(("eglCreateContext failed share=" + (!Intrinsics.areEqual(shareContext, EGL14.EGL_NO_CONTEXT)) + " err=" + EGL14.eglGetError()).toString());
        }
        tho.a("ExportPipelineEglSession", "eglCreateContext ok share=" + (!Intrinsics.areEqual(shareContext, EGL14.EGL_NO_CONTEXT)));
        int iCoerceAtLeast = RangesKt.coerceAtLeast(i, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(i2, 1);
        if (z) {
            SurfaceTexture surfaceTexture = new SurfaceTexture(0);
            surfaceTexture.setDefaultBufferSize(iCoerceAtLeast, iCoerceAtLeast2);
            this.windowSurfaceTexture = surfaceTexture;
            Surface surface = new Surface(surfaceTexture);
            this.windowAndroidSurface = surface;
            eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreateWindowSurface(eGLDisplayEglGetDisplay, eGLConfigA, surface, new int[]{12344}, 0);
            if (Intrinsics.areEqual(eGLSurfaceEglCreatePbufferSurface, EGL14.EGL_NO_SURFACE)) {
                throw new IllegalArgumentException("eglCreateWindowSurface failed");
            }
            tho.a("ExportPipelineEglSession", "EGL window surface " + iCoerceAtLeast + "x" + iCoerceAtLeast2);
        } else {
            eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplayEglGetDisplay, eGLConfigA, new int[]{12375, iCoerceAtLeast, 12374, iCoerceAtLeast2, 12344}, 0);
            if (Intrinsics.areEqual(eGLSurfaceEglCreatePbufferSurface, EGL14.EGL_NO_SURFACE)) {
                throw new IllegalArgumentException("eglCreatePbufferSurface failed");
            }
            tho.a("ExportPipelineEglSession", "EGL pbuffer surface " + iCoerceAtLeast + "x" + iCoerceAtLeast2);
        }
        Intrinsics.checkNotNull(eGLSurfaceEglCreatePbufferSurface);
        this.surface = eGLSurfaceEglCreatePbufferSurface;
        tho.a("ExportPipelineEglSession", "eglMakeCurrent begin thread=" + Thread.currentThread().getName());
        if (!EGL14.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext)) {
            throw new IllegalArgumentException("eglMakeCurrent failed");
        }
        tho.a("ExportPipelineEglSession", "eglMakeCurrent ok");
    }

    public final void a() {
        if (Intrinsics.areEqual(EGL14.eglGetCurrentContext(), this.context)) {
            EGLDisplay eGLDisplay = this.display;
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
        }
    }

    public final void b() {
        EGLContext eGLContextEglGetCurrentContext = EGL14.eglGetCurrentContext();
        EGLSurface eGLSurfaceEglGetCurrentSurface = EGL14.eglGetCurrentSurface(12377);
        EGLSurface eGLSurfaceEglGetCurrentSurface2 = EGL14.eglGetCurrentSurface(12378);
        if (Intrinsics.areEqual(eGLContextEglGetCurrentContext, this.context) && Intrinsics.areEqual(eGLSurfaceEglGetCurrentSurface, this.surface) && Intrinsics.areEqual(eGLSurfaceEglGetCurrentSurface2, this.surface)) {
            return;
        }
        if (!Intrinsics.areEqual(eGLContextEglGetCurrentContext, EGL14.EGL_NO_CONTEXT) && !Intrinsics.areEqual(eGLContextEglGetCurrentContext, this.context)) {
            EGLDisplay eGLDisplayEglGetCurrentDisplay = EGL14.eglGetCurrentDisplay();
            if (!Intrinsics.areEqual(eGLDisplayEglGetCurrentDisplay, EGL14.EGL_NO_DISPLAY)) {
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplayEglGetCurrentDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            }
        }
        EGLDisplay eGLDisplay = this.display;
        EGLSurface eGLSurface2 = this.surface;
        if (EGL14.eglMakeCurrent(eGLDisplay, eGLSurface2, eGLSurface2, this.context)) {
            return;
        }
        throw new IllegalStateException(("eglMakeCurrent failed (eglError=" + EGL14.eglGetError() + ", thread=" + Thread.currentThread().getName() + ")").toString());
    }

    public final void c() {
        if (this.usesWindowSurface) {
            b();
            if (EGL14.eglSwapBuffers(this.display, this.surface)) {
                return;
            }
            tho.e(this.tag, "eglSwapBuffers failed eglError=" + EGL14.eglGetError());
        }
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final EGLConfig getConfig() {
        return this.config;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final EGLContext getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final EGLDisplay getDisplay() {
        return this.display;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final EGLSurface getSurface() {
        return this.surface;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getUsesWindowSurface() {
        return this.usesWindowSurface;
    }

    public final void i() {
        EGLDisplay eGLDisplay = this.display;
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
        EGL14.eglDestroySurface(this.display, this.surface);
        EGL14.eglDestroyContext(this.display, this.context);
        EGL14.eglTerminate(this.display);
        Surface surface = this.windowAndroidSurface;
        if (surface != null) {
            surface.release();
        }
        this.windowAndroidSurface = null;
        SurfaceTexture surfaceTexture = this.windowSurfaceTexture;
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        this.windowSurfaceTexture = null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ wa7(int i, int i2, boolean z, EGLContext EGL_NO_CONTEXT, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        z = (i3 & 4) != 0 ? iho.a.j() : z;
        if ((i3 & 8) != 0) {
            EGL_NO_CONTEXT = EGL14.EGL_NO_CONTEXT;
            Intrinsics.checkNotNullExpressionValue(EGL_NO_CONTEXT, "EGL_NO_CONTEXT");
        }
        this(i, i2, z, EGL_NO_CONTEXT);
    }
}
