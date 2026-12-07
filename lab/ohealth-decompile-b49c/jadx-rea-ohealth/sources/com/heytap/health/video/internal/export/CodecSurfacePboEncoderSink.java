package com.heytap.health.video.internal.export;

import android.graphics.Bitmap;
import android.opengl.EGL14;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.view.Surface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.video.internal.export.CodecSurfacePboEncoderSink;
import com.oplus.aiunit.vision.qa7;
import com.oplus.aiunit.vision.qc3;
import com.oplus.aiunit.vision.v97;
import com.oplus.aiunit.vision.va7;
import com.oplus.aiunit.vision.xa7;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001:\u00013B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JS\u0010\u0013\u001a\u00020\u00122\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u0015\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00122\b\u0010\u001c\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001d\u0010\u001eJ3\u0010\u001f\u001a\u00020\u00122\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u001f\u0010 J3\u0010!\u001a\u00020\u00122\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b!\u0010\"J=\u0010#\u001a\u00020\u00122\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b#\u0010$J=\u0010%\u001a\u00020\u00122\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b%\u0010$J3\u0010&\u001a\u00020\u00122\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b&\u0010\"J3\u0010'\u001a\u00020\u00122\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b'\u0010\"JI\u0010+\u001a\u00020\u00122\u0006\u0010)\u001a\u00020(2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b+\u0010,J\u001d\u0010-\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b-\u0010\u0016J\u001f\u0010.\u001a\u00020\u00122\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b.\u0010\u0016J\u001f\u0010/\u001a\u00020\u00122\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b/\u0010\u0016J\u001f\u00100\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b0\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102¨\u00064"}, d2 = {"Lcom/heytap/health/video/internal/export/CodecSurfacePboEncoderSink;", "", "Lcom/oplus/aiunit/vision/qc3;", "pipeline", "<init>", "(Lcom/oplus/aiunit/vision/qc3;)V", "Landroid/opengl/EGLSurface;", "encoderSurface", "", "ptsUs", "Landroid/graphics/Bitmap;", "belowOverlayBitmap", "aboveOverlayBitmap", "backgroundOverlayBitmap", "Lcom/heytap/health/video/internal/export/CodecSurfacePboEncoderSink$ExportDepthPortraitTrackMode;", "portraitTrackMode", "", "applyOutline", "", TtmlNode.TAG_P, "(Landroid/opengl/EGLSurface;JLandroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Lcom/heytap/health/video/internal/export/CodecSurfacePboEncoderSink$ExportDepthPortraitTrackMode;Z)V", "f", "(Landroid/opengl/EGLSurface;J)V", "g", "Landroid/view/Surface;", "inputSurface", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/view/Surface;)Landroid/opengl/EGLSurface;", "eglSurface", "j", "(Landroid/opengl/EGLSurface;)V", "t", "(Landroid/opengl/EGLSurface;JLandroid/graphics/Bitmap;Landroid/graphics/Bitmap;)V", CmcdData.STREAM_TYPE_LIVE, "(Landroid/opengl/EGLSurface;JLandroid/graphics/Bitmap;Z)V", "o", "(Landroid/opengl/EGLSurface;JLandroid/graphics/Bitmap;Landroid/graphics/Bitmap;Z)V", CmcdData.OBJECT_TYPE_MANIFEST, "n", "k", "", "program", "overlayBitmap", "v", "(ILandroid/opengl/EGLSurface;JLandroid/graphics/Bitmap;Landroid/graphics/Bitmap;Z)V", CmcdData.STREAMING_FORMAT_SS, "u", "z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/qc3;", "ExportDepthPortraitTrackMode", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCodecSurfacePboEncoderSink.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CodecSurfacePboEncoderSink.kt\ncom/heytap/health/video/internal/export/CodecSurfacePboEncoderSink\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ExportPhaseTiming.kt\ncom/heytap/health/video/internal/export/ExportPhaseTiming\n*L\n1#1,425:1\n1#2:426\n20#3,6:427\n20#3,6:433\n*S KotlinDebug\n*F\n+ 1 CodecSurfacePboEncoderSink.kt\ncom/heytap/health/video/internal/export/CodecSurfacePboEncoderSink\n*L\n233#1:427,6\n237#1:433,6\n*E\n"})
/* loaded from: classes10.dex */
public final class CodecSurfacePboEncoderSink {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final qc3 pipeline;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/health/video/internal/export/CodecSurfacePboEncoderSink$ExportDepthPortraitTrackMode;", "", "<init>", "(Ljava/lang/String;I)V", "BACKGROUND_ONLY", "PORTRAIT_WITH_OVERLAYS", "MASKED_COMPOSITE", "OVERLAYS_ONLY", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ExportDepthPortraitTrackMode {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ExportDepthPortraitTrackMode[] $VALUES;
        public static final ExportDepthPortraitTrackMode BACKGROUND_ONLY = new ExportDepthPortraitTrackMode("BACKGROUND_ONLY", 0);
        public static final ExportDepthPortraitTrackMode PORTRAIT_WITH_OVERLAYS = new ExportDepthPortraitTrackMode("PORTRAIT_WITH_OVERLAYS", 1);
        public static final ExportDepthPortraitTrackMode MASKED_COMPOSITE = new ExportDepthPortraitTrackMode("MASKED_COMPOSITE", 2);
        public static final ExportDepthPortraitTrackMode OVERLAYS_ONLY = new ExportDepthPortraitTrackMode("OVERLAYS_ONLY", 3);

        private static final /* synthetic */ ExportDepthPortraitTrackMode[] $values() {
            return new ExportDepthPortraitTrackMode[]{BACKGROUND_ONLY, PORTRAIT_WITH_OVERLAYS, MASKED_COMPOSITE, OVERLAYS_ONLY};
        }

        static {
            ExportDepthPortraitTrackMode[] exportDepthPortraitTrackModeArr$values = $values();
            $VALUES = exportDepthPortraitTrackModeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(exportDepthPortraitTrackModeArr$values);
        }

        private ExportDepthPortraitTrackMode(String str, int i) {
        }

        @NotNull
        public static EnumEntries<ExportDepthPortraitTrackMode> getEntries() {
            return $ENTRIES;
        }

        public static ExportDepthPortraitTrackMode valueOf(String str) {
            return (ExportDepthPortraitTrackMode) Enum.valueOf(ExportDepthPortraitTrackMode.class, str);
        }

        public static ExportDepthPortraitTrackMode[] values() {
            return (ExportDepthPortraitTrackMode[]) $VALUES.clone();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ExportDepthPortraitTrackMode.values().length];
            try {
                iArr[ExportDepthPortraitTrackMode.MASKED_COMPOSITE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ExportDepthPortraitTrackMode.PORTRAIT_WITH_OVERLAYS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ExportDepthPortraitTrackMode.OVERLAYS_ONLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ExportDepthPortraitTrackMode.BACKGROUND_ONLY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public CodecSurfacePboEncoderSink(@NotNull qc3 pipeline) {
        Intrinsics.checkNotNullParameter(pipeline, "pipeline");
        this.pipeline = pipeline;
    }

    public static /* synthetic */ void q(CodecSurfacePboEncoderSink codecSurfacePboEncoderSink, EGLSurface eGLSurface, long j, Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, ExportDepthPortraitTrackMode exportDepthPortraitTrackMode, boolean z, int i, Object obj) {
        codecSurfacePboEncoderSink.p(eGLSurface, j, bitmap, bitmap2, (i & 16) != 0 ? null : bitmap3, exportDepthPortraitTrackMode, (i & 64) != 0 ? false : z);
    }

    public static final Unit r(CodecSurfacePboEncoderSink codecSurfacePboEncoderSink, qa7 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        codecSurfacePboEncoderSink.pipeline.V(it);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void w(CodecSurfacePboEncoderSink codecSurfacePboEncoderSink, int i, EGLSurface eGLSurface, long j, Bitmap bitmap, Bitmap bitmap2, boolean z, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            bitmap = null;
        }
        if ((i2 & 16) != 0) {
            bitmap2 = null;
        }
        if ((i2 & 32) != 0) {
            z = false;
        }
        codecSurfacePboEncoderSink.v(i, eGLSurface, j, bitmap, bitmap2, z);
    }

    public static final Unit x(int i, qa7 s) {
        Intrinsics.checkNotNullParameter(s, "s");
        xa7.z(xa7.a, s, i, 0, 4, null);
        return Unit.INSTANCE;
    }

    public static final Unit y(CodecSurfacePboEncoderSink codecSurfacePboEncoderSink) {
        codecSurfacePboEncoderSink.pipeline.t(true);
        return Unit.INSTANCE;
    }

    public final void f(EGLSurface encoderSurface, long ptsUs) {
        this.pipeline.v();
        g(encoderSurface, ptsUs);
    }

    public final void g(EGLSurface encoderSurface, long ptsUs) {
        int iF0 = this.pipeline.F0();
        if (!EGL14.eglMakeCurrent(this.pipeline.getEgl().getDisplay(), encoderSurface, encoderSurface, this.pipeline.getEgl().getContext())) {
            throw new IllegalArgumentException("eglMakeCurrent encoder failed");
        }
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16384);
        xa7.o(xa7.a, qc3.H0(this.pipeline, false, false, 3, null), iF0, this.pipeline.getPresentationShape().c(), false, this.pipeline.getOutWidth(), this.pipeline.getOutHeight(), 8, null);
        EGLExt.eglPresentationTimeANDROID(this.pipeline.getEgl().getDisplay(), encoderSurface, ptsUs * 1000);
        if (!EGL14.eglSwapBuffers(this.pipeline.getEgl().getDisplay(), encoderSurface)) {
            throw new IllegalArgumentException("eglSwapBuffers failed");
        }
        if (!EGL14.eglMakeCurrent(this.pipeline.getEgl().getDisplay(), this.pipeline.getEgl().getSurface(), this.pipeline.getEgl().getSurface(), this.pipeline.getEgl().getContext())) {
            throw new IllegalArgumentException("eglMakeCurrent pbuffer restore failed");
        }
    }

    @NotNull
    public final EGLSurface h(@NotNull Surface inputSurface) {
        Intrinsics.checkNotNullParameter(inputSurface, "inputSurface");
        this.pipeline.k0();
        EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(this.pipeline.getEgl().getDisplay(), this.pipeline.getEgl().getCom.heytap.databaseengineservice.db.table.DBTableConstants.BreathRateTable.CONFIG java.lang.String(), inputSurface, new int[]{12344}, 0);
        if (Intrinsics.areEqual(eGLSurfaceEglCreateWindowSurface, EGL14.EGL_NO_SURFACE)) {
            throw new IllegalArgumentException("eglCreateWindowSurface failed");
        }
        Intrinsics.checkNotNull(eGLSurfaceEglCreateWindowSurface);
        return eGLSurfaceEglCreateWindowSurface;
    }

    public final void i(@NotNull EGLSurface encoderSurface, long ptsUs) {
        Intrinsics.checkNotNullParameter(encoderSurface, "encoderSurface");
        f(encoderSurface, ptsUs);
    }

    public final void j(@Nullable EGLSurface eglSurface) {
        if (eglSurface == null || Intrinsics.areEqual(eglSurface, EGL14.EGL_NO_SURFACE)) {
            return;
        }
        this.pipeline.k0();
        EGL14.eglDestroySurface(this.pipeline.getEgl().getDisplay(), eglSurface);
    }

    public final void k(@Nullable EGLSurface encoderSurface, long ptsUs, @Nullable Bitmap aboveOverlayBitmap, boolean applyOutline) {
        if (!this.pipeline.getSlotMaskExportEnabled() || this.pipeline.getPrograms().getBgMaskedSdrProgram() == 0) {
            throw new IllegalArgumentException("Background slot-mask export is not enabled");
        }
        if (encoderSurface == null || Intrinsics.areEqual(encoderSurface, EGL14.EGL_NO_SURFACE)) {
            throw new IllegalArgumentException("Encoder EGLSurface is invalid");
        }
        this.pipeline.k0();
        qa7 qa7VarH0 = qc3.h0(this.pipeline, false, false, 3, null);
        xa7 xa7Var = xa7.a;
        xa7Var.b(qa7VarH0);
        this.pipeline.Z(qa7VarH0);
        this.pipeline.t(applyOutline);
        int[] iArr = {this.pipeline.getOverlayTexId()};
        v97.a.q(qa7VarH0, aboveOverlayBitmap, iArr);
        this.pipeline.o1(iArr[0]);
        xa7Var.H();
        f(encoderSurface, ptsUs);
    }

    public final void l(@Nullable EGLSurface encoderSurface, long ptsUs, @Nullable Bitmap backgroundOverlayBitmap, boolean applyOutline) {
        if (backgroundOverlayBitmap != null && !backgroundOverlayBitmap.isRecycled()) {
            p(encoderSurface, ptsUs, null, null, backgroundOverlayBitmap, ExportDepthPortraitTrackMode.BACKGROUND_ONLY, applyOutline);
            return;
        }
        if (this.pipeline.getUseStaticLayerExport()) {
            z(encoderSurface, ptsUs);
        } else if (this.pipeline.getUseStaticBgPlateExport()) {
            u(encoderSurface, ptsUs);
        } else {
            w(this, this.pipeline.m0(), encoderSurface, ptsUs, null, null, applyOutline, 24, null);
        }
    }

    public final void m(@Nullable EGLSurface encoderSurface, long ptsUs, @Nullable Bitmap belowOverlayBitmap, @Nullable Bitmap aboveOverlayBitmap, boolean applyOutline) {
        if (!this.pipeline.getSlotMaskExportEnabled()) {
            throw new IllegalArgumentException("Foreground slot-mask export is not enabled");
        }
        q(this, encoderSurface, ptsUs, belowOverlayBitmap, aboveOverlayBitmap, null, ExportDepthPortraitTrackMode.MASKED_COMPOSITE, applyOutline, 16, null);
    }

    public final void n(@Nullable EGLSurface encoderSurface, long ptsUs, @Nullable Bitmap aboveOverlayBitmap, boolean applyOutline) {
        if (!this.pipeline.getUseStaticLayerExport()) {
            k(encoderSurface, ptsUs, aboveOverlayBitmap, applyOutline);
            return;
        }
        this.pipeline.k0();
        this.pipeline.Q(aboveOverlayBitmap);
        this.pipeline.t(applyOutline);
        Intrinsics.checkNotNull(encoderSurface);
        f(encoderSurface, ptsUs);
    }

    public final void o(@Nullable EGLSurface encoderSurface, long ptsUs, @Nullable Bitmap belowOverlayBitmap, @Nullable Bitmap aboveOverlayBitmap, boolean applyOutline) {
        q(this, encoderSurface, ptsUs, belowOverlayBitmap, aboveOverlayBitmap, null, ExportDepthPortraitTrackMode.PORTRAIT_WITH_OVERLAYS, applyOutline, 16, null);
    }

    public final void p(EGLSurface encoderSurface, long ptsUs, Bitmap belowOverlayBitmap, Bitmap aboveOverlayBitmap, Bitmap backgroundOverlayBitmap, ExportDepthPortraitTrackMode portraitTrackMode, boolean applyOutline) {
        if (encoderSurface == null || Intrinsics.areEqual(encoderSurface, EGL14.EGL_NO_SURFACE)) {
            throw new IllegalArgumentException("Encoder EGLSurface is invalid");
        }
        this.pipeline.k0();
        int i = a.$EnumSwitchMapping$0[portraitTrackMode.ordinal()];
        if (i == 1) {
            qc3 qc3Var = this.pipeline;
            qc3Var.o1(qc3.I(qc3Var, belowOverlayBitmap, aboveOverlayBitmap, applyOutline, null, 8, null));
        } else if (i == 2) {
            qc3 qc3Var2 = this.pipeline;
            qc3Var2.o1(qc3Var2.O(belowOverlayBitmap, aboveOverlayBitmap, applyOutline));
        } else if (i == 3) {
            qc3 qc3Var3 = this.pipeline;
            qc3Var3.o1(v97.a.k(qc3.h0(qc3Var3, false, false, 3, null), belowOverlayBitmap, aboveOverlayBitmap, this.pipeline.getOverlayTexId()));
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            qa7 qa7VarH0 = qc3.h0(this.pipeline, false, false, 3, null);
            if (backgroundOverlayBitmap == null || backgroundOverlayBitmap.isRecycled()) {
                xa7 xa7Var = xa7.a;
                xa7Var.b(qa7VarH0);
                if (this.pipeline.getUseStaticBgPlateExport()) {
                    this.pipeline.W(qa7VarH0);
                } else if (this.pipeline.getUseStaticLayerExport()) {
                    this.pipeline.V(qa7VarH0);
                } else if (this.pipeline.u1()) {
                    this.pipeline.b0(false);
                } else {
                    xa7.z(xa7Var, qa7VarH0, this.pipeline.getPrograms().getBgSdrProgram(), 0, 4, null);
                }
                xa7Var.H();
            } else {
                qc3 qc3Var4 = this.pipeline;
                qc3Var4.o1(v97.a.f(qa7VarH0, backgroundOverlayBitmap, qc3Var4.getOverlayTexId(), new Function1() { // from class: com.oplus.aiunit.vision.ac3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CodecSurfacePboEncoderSink.r(this.i, (qa7) obj);
                    }
                }));
            }
            this.pipeline.t(applyOutline);
        }
        if (portraitTrackMode != ExportDepthPortraitTrackMode.MASKED_COMPOSITE && portraitTrackMode != ExportDepthPortraitTrackMode.PORTRAIT_WITH_OVERLAYS && portraitTrackMode != ExportDepthPortraitTrackMode.BACKGROUND_ONLY) {
            this.pipeline.t(applyOutline);
        }
        f(encoderSurface, ptsUs);
    }

    public final void s(@NotNull EGLSurface encoderSurface, long ptsUs) {
        Intrinsics.checkNotNullParameter(encoderSurface, "encoderSurface");
        if (Intrinsics.areEqual(encoderSurface, EGL14.EGL_NO_SURFACE)) {
            throw new IllegalArgumentException("Encoder EGLSurface is invalid");
        }
        this.pipeline.k0();
        va7 phaseTiming = this.pipeline.getPhaseTiming();
        if (phaseTiming == null) {
            this.pipeline.d0();
            this.pipeline.v();
            f(encoderSurface, ptsUs);
            return;
        }
        long jNanoTime = System.nanoTime();
        try {
            this.pipeline.d0();
            Unit unit = Unit.INSTANCE;
            phaseTiming.a("compose", System.nanoTime() - jNanoTime);
            this.pipeline.v();
            long jNanoTime2 = System.nanoTime();
            try {
                g(encoderSurface, ptsUs);
            } finally {
                phaseTiming.a("encoderPresent", System.nanoTime() - jNanoTime2);
            }
        } catch (Throwable th) {
            phaseTiming.a("compose", System.nanoTime() - jNanoTime);
            throw th;
        }
    }

    public final void t(@Nullable EGLSurface encoderSurface, long ptsUs, @Nullable Bitmap belowOverlayBitmap, @Nullable Bitmap aboveOverlayBitmap) {
        q(this, encoderSurface, ptsUs, belowOverlayBitmap, aboveOverlayBitmap, null, ExportDepthPortraitTrackMode.OVERLAYS_ONLY, false, 80, null);
    }

    public final void u(@Nullable EGLSurface encoderSurface, long ptsUs) {
        if (!this.pipeline.getUseStaticBgPlateExport() || this.pipeline.getStaticExportPrograms() == null) {
            throw new IllegalArgumentException("Background plate export is not configured");
        }
        q(this, encoderSurface, ptsUs, null, null, null, ExportDepthPortraitTrackMode.BACKGROUND_ONLY, false, 80, null);
    }

    public final void v(final int program, @Nullable EGLSurface encoderSurface, long ptsUs, @Nullable Bitmap belowOverlayBitmap, @Nullable Bitmap overlayBitmap, boolean applyOutline) {
        if (encoderSurface == null || Intrinsics.areEqual(encoderSurface, EGL14.EGL_NO_SURFACE)) {
            throw new IllegalArgumentException("Encoder EGLSurface is invalid");
        }
        if (program == 0) {
            throw new IllegalArgumentException("GL program id is invalid");
        }
        this.pipeline.k0();
        if (belowOverlayBitmap == null && overlayBitmap == null) {
            qc3 qc3Var = this.pipeline;
            qc3Var.f0(qc3.h0(qc3Var, false, false, 3, null), program);
            this.pipeline.t(applyOutline);
        } else {
            qc3 qc3Var2 = this.pipeline;
            qc3Var2.o1(v97.m(v97.a, qc3.h0(qc3Var2, false, false, 3, null), belowOverlayBitmap, overlayBitmap, this.pipeline.getOverlayTexId(), new Function1() { // from class: com.oplus.aiunit.vision.yb3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CodecSurfacePboEncoderSink.x(program, (qa7) obj);
                }
            }, null, applyOutline ? new Function0() { // from class: com.oplus.aiunit.vision.zb3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CodecSurfacePboEncoderSink.y(this.i);
                }
            } : null, 32, null));
        }
        f(encoderSurface, ptsUs);
    }

    public final void z(@Nullable EGLSurface encoderSurface, long ptsUs) {
        if (!this.pipeline.getUseStaticLayerExport() || this.pipeline.getStaticExportPrograms() == null) {
            throw new IllegalArgumentException("Static layer export is not configured");
        }
        q(this, encoderSurface, ptsUs, null, null, null, ExportDepthPortraitTrackMode.BACKGROUND_ONLY, false, 80, null);
    }
}
