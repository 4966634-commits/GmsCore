package com.heytap.health.video.internal.export;

import android.graphics.Bitmap;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.video.api.MainContentExportTrack;
import com.heytap.health.video.depth.DepthCompositeTopOverlayExportCompositor;
import com.oplus.aiunit.vision.PortraitOverlayFrames;
import com.oplus.aiunit.vision.ab7;
import com.oplus.aiunit.vision.p97;
import com.oplus.aiunit.vision.qc3;
import com.oplus.aiunit.vision.ryd;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0011\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0018B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0018\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0019\u0010\u0014J)\u0010\u001d\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u001d\u0010\u001eJ-\u0010!\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u00112\b\u0010 \u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b!\u0010\"J!\u0010$\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010#\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b$\u0010%J)\u0010(\u001a\u0004\u0018\u00010\u00112\u0016\u0010'\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00110&\"\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/heytap/health/video/internal/export/b;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/qc3;", "pipeline", "Lcom/heytap/health/video/internal/export/ExportDepthSplitLayout;", TtmlNode.TAG_LAYOUT, "Lcom/oplus/aiunit/vision/rre;", "overlays", "", "outlineEffectEnabled", "Lcom/heytap/health/video/api/MainContentExportTrack;", "mainContentExportTrack", "Lcom/heytap/health/video/internal/export/b$a;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/qc3;Lcom/heytap/health/video/internal/export/ExportDepthSplitLayout;Lcom/oplus/aiunit/vision/rre;ZLcom/heytap/health/video/api/MainContentExportTrack;)Lcom/heytap/health/video/internal/export/b$a;", "Landroid/graphics/Bitmap;", TtmlNode.RUBY_BASE, "d", "(Landroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/rre;)Landroid/graphics/Bitmap;", "portraitBase", "e", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "", "outWidth", "outHeight", "g", "(IILcom/oplus/aiunit/vision/rre;)Landroid/graphics/Bitmap;", "below", "above", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/qc3;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "overlay", "c", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "", "layers", "f", "([Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExportDepthSplitFrameRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExportDepthSplitFrameRenderer.kt\ncom/heytap/health/video/internal/export/ExportDepthSplitFrameRenderer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,191:1\n1#2:192\n*E\n"})
/* loaded from: classes10.dex */
public final class b {

    @NotNull
    public static final b a = new b();

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/video/internal/export/b$a;", "", "Landroid/graphics/Bitmap;", "bg", "portrait", "<init>", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "b", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.video.internal.export.b$a, reason: from toString */
    public static final /* data */ class FrameBitmaps {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @Nullable
        public final Bitmap bg;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public final Bitmap portrait;

        public FrameBitmaps(@Nullable Bitmap bitmap, @Nullable Bitmap bitmap2) {
            this.bg = bitmap;
            this.portrait = bitmap2;
        }

        @Nullable
        /* renamed from: a, reason: from getter */
        public final Bitmap getBg() {
            return this.bg;
        }

        @Nullable
        /* renamed from: b, reason: from getter */
        public final Bitmap getPortrait() {
            return this.portrait;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FrameBitmaps)) {
                return false;
            }
            FrameBitmaps frameBitmaps = (FrameBitmaps) other;
            return Intrinsics.areEqual(this.bg, frameBitmaps.bg) && Intrinsics.areEqual(this.portrait, frameBitmaps.portrait);
        }

        public int hashCode() {
            Bitmap bitmap = this.bg;
            int iHashCode = (bitmap == null ? 0 : bitmap.hashCode()) * 31;
            Bitmap bitmap2 = this.portrait;
            return iHashCode + (bitmap2 != null ? bitmap2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "FrameBitmaps(bg=" + this.bg + ", portrait=" + this.portrait + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.video.internal.export.b$b, reason: collision with other inner class name */
    public static final /* synthetic */ class C0409b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ExportDepthSplitLayout.values().length];
            try {
                iArr[ExportDepthSplitLayout.DEPTH_OFF_OVERLAY_SPLIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ExportDepthSplitLayout.DEPTH_OFF_MASKED_SINGLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ExportDepthSplitLayout.DEPTH_ON_MASKED_SINGLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ExportDepthSplitLayout.DEPTH_ON_SPLIT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ExportDepthSplitLayout.DEPTH_ON_SXJK_SHADE_SPLIT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public final Bitmap a(@NotNull Bitmap base, @Nullable PortraitOverlayFrames overlays) {
        Intrinsics.checkNotNullParameter(base, "base");
        Bitmap bitmapF = f(overlays != null ? overlays.getBackgroundTrack() : null, overlays != null ? overlays.getBelowPortrait() : null, overlays != null ? overlays.getAbovePortrait() : null);
        return bitmapF == null ? base : DepthCompositeTopOverlayExportCompositor.INSTANCE.a(base, bitmapF);
    }

    @NotNull
    public final Bitmap b(@NotNull Bitmap base, @Nullable PortraitOverlayFrames overlays) {
        Bitmap backgroundTrack;
        Intrinsics.checkNotNullParameter(base, "base");
        if (overlays != null && (backgroundTrack = overlays.getBackgroundTrack()) != null) {
            if (backgroundTrack.isRecycled()) {
                backgroundTrack = null;
            }
            if (backgroundTrack != null) {
                return c(base, backgroundTrack);
            }
        }
        return base;
    }

    public final Bitmap c(Bitmap base, Bitmap overlay) {
        if (overlay == null || overlay.isRecycled()) {
            return base;
        }
        Bitmap bitmapA = DepthCompositeTopOverlayExportCompositor.INSTANCE.a(base, overlay);
        if (bitmapA != base && !base.isRecycled()) {
            base.recycle();
        }
        return bitmapA;
    }

    @NotNull
    public final Bitmap d(@NotNull Bitmap base, @Nullable PortraitOverlayFrames overlays) {
        Intrinsics.checkNotNullParameter(base, "base");
        return c(c(base, overlays != null ? overlays.getBackgroundTrack() : null), ryd.a.c(overlays != null ? overlays.getBelowPortrait() : null, overlays != null ? overlays.getAbovePortrait() : null));
    }

    @NotNull
    public final Bitmap e(@NotNull Bitmap portraitBase) {
        Intrinsics.checkNotNullParameter(portraitBase, "portraitBase");
        Bitmap bitmapA = ab7.a.a(portraitBase);
        if (bitmapA != portraitBase && !portraitBase.isRecycled()) {
            portraitBase.recycle();
        }
        return bitmapA;
    }

    public final Bitmap f(Bitmap... layers) {
        return ryd.a.c((Bitmap[]) Arrays.copyOf(layers, layers.length));
    }

    @Nullable
    public final Bitmap g(int outWidth, int outHeight, @Nullable PortraitOverlayFrames overlays) {
        Bitmap belowPortrait = overlays != null ? overlays.getBelowPortrait() : null;
        Bitmap abovePortrait = overlays != null ? overlays.getAbovePortrait() : null;
        if ((belowPortrait == null || belowPortrait.isRecycled()) && (abovePortrait == null || abovePortrait.isRecycled())) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(outWidth, outHeight, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        bitmapCreateBitmap.eraseColor(0);
        return ryd.a.b(bitmapCreateBitmap, belowPortrait, abovePortrait);
    }

    public final Bitmap h(qc3 pipeline, Bitmap below, Bitmap above) {
        if ((below == null || below.isRecycled()) && (above == null || above.isRecycled())) {
            return null;
        }
        return pipeline.e1(below, above);
    }

    @NotNull
    public final FrameBitmaps i(@NotNull qc3 pipeline, @NotNull ExportDepthSplitLayout layout, @Nullable PortraitOverlayFrames overlays, boolean outlineEffectEnabled, @Nullable MainContentExportTrack mainContentExportTrack) {
        Intrinsics.checkNotNullParameter(pipeline, "pipeline");
        Intrinsics.checkNotNullParameter(layout, "layout");
        Bitmap backgroundTrack = overlays != null ? overlays.getBackgroundTrack() : null;
        Bitmap belowPortrait = overlays != null ? overlays.getBelowPortrait() : null;
        Bitmap abovePortrait = overlays != null ? overlays.getAbovePortrait() : null;
        int i = C0409b.$EnumSwitchMapping$0[layout.ordinal()];
        if (i == 1) {
            return new FrameBitmaps(pipeline.R0(backgroundTrack, outlineEffectEnabled), h(pipeline, belowPortrait, abovePortrait));
        }
        if (i == 2) {
            return p97.d(layout, mainContentExportTrack) ? new FrameBitmaps(pipeline.Z0(backgroundTrack, outlineEffectEnabled), h(pipeline, belowPortrait, abovePortrait)) : new FrameBitmaps(null, pipeline.Z0(f(backgroundTrack, belowPortrait, abovePortrait), outlineEffectEnabled));
        }
        if (i == 3) {
            return new FrameBitmaps(null, pipeline.V0(f(backgroundTrack, belowPortrait), abovePortrait, outlineEffectEnabled));
        }
        if (i == 4) {
            return new FrameBitmaps(qc3.S0(pipeline, backgroundTrack, false, 2, null), pipeline.b1(belowPortrait, abovePortrait, outlineEffectEnabled));
        }
        if (i == 5) {
            return new FrameBitmaps(d(pipeline.getUseStaticBgPlateExport() ? pipeline.g1() : qc3.Q0(pipeline, false, 1, null), overlays), e(qc3.W0(pipeline, null, null, false, 4, null)));
        }
        throw new NoWhenBranchMatchedException();
    }
}
