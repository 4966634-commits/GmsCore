package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.video.api.DepthSegment;
import com.heytap.health.video.api.ExportFrameTrack;
import com.oplus.aiunit.vision.za7;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\nJ!\u0010\u000f\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\b2\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\nJ!\u0010\u0013\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0015\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u0017\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0016J!\u0010\u0018\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0014J!\u0010\u0019\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u0014J\r\u0010\u001a\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\b¢\u0006\u0004\b\u001c\u0010\u001bJ\r\u0010\u001d\u001a\u00020\b¢\u0006\u0004\b\u001d\u0010\u001bJE\u0010(\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010 2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\bH\u0000¢\u0006\u0004\b*\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lcom/oplus/aiunit/vision/xb3;", "", "Lcom/oplus/aiunit/vision/qc3;", "pipeline", "<init>", "(Lcom/oplus/aiunit/vision/qc3;)V", "", "applyOutline", "Landroid/graphics/Bitmap;", "r", "(Z)Landroid/graphics/Bitmap;", "c", "e", "belowOverlayBitmap", "aboveOverlayBitmap", "n", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", CmcdData.STREAMING_FORMAT_HLS, "backgroundOverlayBitmap", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/graphics/Bitmap;Z)Landroid/graphics/Bitmap;", CmcdData.OBJECT_TYPE_MANIFEST, "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Z)Landroid/graphics/Bitmap;", "k", CmcdData.STREAM_TYPE_LIVE, "f", "g", "()Landroid/graphics/Bitmap;", "q", "o", "Lcom/heytap/health/video/api/ExportFrameTrack;", "track", "Lcom/heytap/health/video/api/DepthSegment;", TtmlNode.RUBY_BASE, "", "Lcom/oplus/aiunit/vision/hyd;", "blits", "Lcom/oplus/aiunit/vision/mzd;", "textures", "portraitIncludesDepthBase", TtmlNode.TAG_P, "(Lcom/heytap/health/video/api/ExportFrameTrack;Lcom/heytap/health/video/api/DepthSegment;Ljava/util/List;Lcom/oplus/aiunit/vision/mzd;ZZ)Landroid/graphics/Bitmap;", "d", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/qc3;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCodecSurfacePboBitmapRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CodecSurfacePboBitmapRenderer.kt\ncom/heytap/health/video/internal/export/CodecSurfacePboBitmapRenderer\n+ 2 ExportPhaseTiming.kt\ncom/heytap/health/video/internal/export/ExportPhaseTiming\n*L\n1#1,280:1\n20#2,6:281\n20#2,6:287\n*S KotlinDebug\n*F\n+ 1 CodecSurfacePboBitmapRenderer.kt\ncom/heytap/health/video/internal/export/CodecSurfacePboBitmapRenderer\n*L\n167#1:281,6\n171#1:287,6\n*E\n"})
/* loaded from: classes10.dex */
public final class xb3 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final qc3 pipeline;

    public xb3(@NotNull qc3 pipeline) {
        Intrinsics.checkNotNullParameter(pipeline, "pipeline");
        this.pipeline = pipeline;
    }

    public static final Unit j(xb3 xb3Var, qa7 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        xb3Var.pipeline.V(it);
        return Unit.INSTANCE;
    }

    public final Bitmap c(boolean applyOutline) {
        this.pipeline.t(applyOutline);
        this.pipeline.v();
        return d();
    }

    @NotNull
    public final Bitmap d() {
        return da7.a.a(this.pipeline.I0(), this.pipeline.getOutWidth(), this.pipeline.getOutHeight(), this.pipeline.J0());
    }

    @NotNull
    public final Bitmap e(boolean applyOutline) {
        this.pipeline.k0();
        qa7 qa7VarH0 = qc3.h0(this.pipeline, false, false, 3, null);
        xa7 xa7Var = xa7.a;
        xa7Var.b(qa7VarH0);
        this.pipeline.Z(qa7VarH0);
        xa7Var.H();
        return c(applyOutline);
    }

    @NotNull
    public final Bitmap f(@Nullable Bitmap aboveOverlayBitmap, boolean applyOutline) {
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
        return c(false);
    }

    @NotNull
    public final Bitmap g() {
        this.pipeline.k0();
        va7 phaseTiming = this.pipeline.getPhaseTiming();
        if (phaseTiming == null) {
            this.pipeline.d0();
            this.pipeline.v();
            return d();
        }
        long jNanoTime = System.nanoTime();
        try {
            this.pipeline.d0();
            Unit unit = Unit.INSTANCE;
            phaseTiming.a("compose", System.nanoTime() - jNanoTime);
            this.pipeline.v();
            long jNanoTime2 = System.nanoTime();
            try {
                return d();
            } finally {
                phaseTiming.a("readback", System.nanoTime() - jNanoTime2);
            }
        } catch (Throwable th) {
            phaseTiming.a("compose", System.nanoTime() - jNanoTime);
            throw th;
        }
    }

    @NotNull
    public final Bitmap h(boolean applyOutline) {
        return this.pipeline.getUseStaticLayerExport() ? q() : this.pipeline.getUseStaticBgPlateExport() ? o() : r(applyOutline);
    }

    @NotNull
    public final Bitmap i(@Nullable Bitmap backgroundOverlayBitmap, boolean applyOutline) {
        this.pipeline.k0();
        if (backgroundOverlayBitmap == null || backgroundOverlayBitmap.isRecycled()) {
            return h(applyOutline);
        }
        qa7 qa7VarH0 = qc3.h0(this.pipeline, false, false, 3, null);
        qc3 qc3Var = this.pipeline;
        qc3Var.o1(v97.a.f(qa7VarH0, backgroundOverlayBitmap, qc3Var.getOverlayTexId(), new Function1() { // from class: com.oplus.aiunit.vision.wb3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return xb3.j(this.i, (qa7) obj);
            }
        }));
        return c(applyOutline);
    }

    @NotNull
    public final Bitmap k(@Nullable Bitmap belowOverlayBitmap, @Nullable Bitmap aboveOverlayBitmap, boolean applyOutline) {
        this.pipeline.k0();
        qc3 qc3Var = this.pipeline;
        qc3Var.o1(qc3.I(qc3Var, belowOverlayBitmap, aboveOverlayBitmap, applyOutline, null, 8, null));
        return c(false);
    }

    @NotNull
    public final Bitmap l(@Nullable Bitmap aboveOverlayBitmap, boolean applyOutline) {
        this.pipeline.k0();
        if (!this.pipeline.getUseStaticLayerExport()) {
            return aboveOverlayBitmap != null ? f(aboveOverlayBitmap, applyOutline) : e(applyOutline);
        }
        this.pipeline.Q(aboveOverlayBitmap);
        return c(applyOutline);
    }

    @NotNull
    public final Bitmap m(@Nullable Bitmap belowOverlayBitmap, @Nullable Bitmap aboveOverlayBitmap, boolean applyOutline) {
        this.pipeline.k0();
        qc3 qc3Var = this.pipeline;
        qc3Var.o1(qc3Var.O(belowOverlayBitmap, aboveOverlayBitmap, applyOutline));
        return c(false);
    }

    @NotNull
    public final Bitmap n(@Nullable Bitmap belowOverlayBitmap, @Nullable Bitmap aboveOverlayBitmap) {
        this.pipeline.k0();
        qc3 qc3Var = this.pipeline;
        qc3Var.o1(v97.a.k(qc3.h0(qc3Var, false, false, 3, null), belowOverlayBitmap, aboveOverlayBitmap, this.pipeline.getOverlayTexId()));
        this.pipeline.v();
        return d();
    }

    @NotNull
    public final Bitmap o() {
        if (!this.pipeline.getUseStaticBgPlateExport() || this.pipeline.getStaticExportPrograms() == null) {
            throw new IllegalArgumentException("Background plate export is not configured");
        }
        this.pipeline.k0();
        qa7 qa7VarH0 = qc3.h0(this.pipeline, false, false, 3, null);
        xa7 xa7Var = xa7.a;
        xa7Var.b(qa7VarH0);
        this.pipeline.W(qa7VarH0);
        xa7Var.H();
        this.pipeline.v();
        return d();
    }

    @NotNull
    public final Bitmap p(@NotNull ExportFrameTrack track, @Nullable DepthSegment base, @NotNull List<OverlayBlit> blits, @NotNull mzd textures, boolean portraitIncludesDepthBase, boolean applyOutline) {
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(blits, "blits");
        Intrinsics.checkNotNullParameter(textures, "textures");
        this.pipeline.k0();
        this.pipeline.P(track, base, blits, textures, portraitIncludesDepthBase, applyOutline);
        this.pipeline.v();
        return d();
    }

    @NotNull
    public final Bitmap q() {
        if (!this.pipeline.getUseStaticLayerExport() || this.pipeline.getStaticExportPrograms() == null) {
            throw new IllegalArgumentException("Static layer export is not configured");
        }
        this.pipeline.k0();
        qa7 qa7VarH0 = qc3.h0(this.pipeline, false, false, 3, null);
        xa7 xa7Var = xa7.a;
        xa7Var.b(qa7VarH0);
        za7 za7Var = za7.a;
        za7.Programs staticExportPrograms = this.pipeline.getStaticExportPrograms();
        Intrinsics.checkNotNull(staticExportPrograms);
        int bgProgram = staticExportPrograms.getBgProgram();
        int staticExportBgTexId = this.pipeline.getStaticExportBgTexId();
        DepthStaticLayerExportSource staticLayerExport = this.pipeline.getStaticLayerExport();
        za7.g(za7Var, qa7VarH0, bgProgram, staticExportBgTexId, staticLayerExport != null ? staticLayerExport.getBackgroundAlpha() : 1.0f, false, false, 48, null);
        xa7Var.H();
        this.pipeline.v();
        return d();
    }

    public final Bitmap r(boolean applyOutline) {
        this.pipeline.k0();
        qa7 qa7VarH0 = qc3.h0(this.pipeline, false, false, 3, null);
        xa7 xa7Var = xa7.a;
        xa7Var.b(qa7VarH0);
        if (this.pipeline.u1()) {
            this.pipeline.b0(false);
        } else {
            xa7.z(xa7Var, qa7VarH0, this.pipeline.getPrograms().getBgSdrProgram(), 0, 4, null);
        }
        xa7Var.H();
        return c(applyOutline);
    }
}
