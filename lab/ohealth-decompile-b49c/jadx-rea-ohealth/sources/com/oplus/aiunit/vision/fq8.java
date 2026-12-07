package com.oplus.aiunit.vision;

import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u001d2\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ©\u0001\u0010\u0019\u001a\u00020\b26\u0010\u0011\u001a2\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\b0\u000b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u001226\u0010\u0017\u001a2\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\b0\u000b2\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u0012¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001d\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001eR\u0018\u0010!\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010 ¨\u0006\""}, d2 = {"Lcom/oplus/aiunit/vision/fq8;", "", "Lcom/oplus/aiunit/vision/oe8;", "eglThread", "<init>", "(Lcom/oplus/aiunit/vision/oe8;)V", "Lcom/oplus/aiunit/vision/nh9;", TypedValues.AttributesType.S_TARGET, "", "d", "(Lcom/oplus/aiunit/vision/nh9;)V", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "viewportWidth", "viewportHeight", "renderToViewport", "Lkotlin/Function0;", "getViewWidth", "getViewHeight", "viewWidth", "viewHeight", "updateVisibleRegion", "prepareHostGl", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "b", "()V", "c", "Lcom/oplus/aiunit/vision/oe8;", "Landroid/opengl/EGLSurface;", "Landroid/opengl/EGLSurface;", "hostEglSurface", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class fq8 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final oe8 eglThread;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public EGLSurface hostEglSurface;

    public fq8(@NotNull oe8 eglThread) {
        Intrinsics.checkNotNullParameter(eglThread, "eglThread");
        this.eglThread = eglThread;
    }

    public final void a(@NotNull Function2<? super Integer, ? super Integer, Unit> renderToViewport, @NotNull Function0<Integer> getViewWidth, @NotNull Function0<Integer> getViewHeight, @NotNull Function2<? super Integer, ? super Integer, Unit> updateVisibleRegion, @NotNull Function0<Unit> prepareHostGl) {
        Intrinsics.checkNotNullParameter(renderToViewport, "renderToViewport");
        Intrinsics.checkNotNullParameter(getViewWidth, "getViewWidth");
        Intrinsics.checkNotNullParameter(getViewHeight, "getViewHeight");
        Intrinsics.checkNotNullParameter(updateVisibleRegion, "updateVisibleRegion");
        Intrinsics.checkNotNullParameter(prepareHostGl, "prepareHostGl");
    }

    public final void b() {
        c();
    }

    public final void c() {
        EGLDisplay eglDisplay = this.eglThread.getEglDisplay();
        EGLSurface eGLSurface = this.hostEglSurface;
        if (eGLSurface != null && !Intrinsics.areEqual(eGLSurface, EGL14.EGL_NO_SURFACE)) {
            EGL14.eglDestroySurface(eglDisplay, eGLSurface);
        }
        this.hostEglSurface = null;
    }

    public final void d(@Nullable nh9 target) {
        c();
    }
}
