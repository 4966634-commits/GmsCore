package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.opengl.EGLSurface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.video.api.MainContentExportTrack;
import com.heytap.health.video.internal.export.ExportDepthSplitLayout;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JY\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0019\u001a\u0004\u0018\u00010\u00172\u0016\u0010\u0018\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00170\u0016\"\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/vision/o97;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/qc3;", "pipeline", "Lcom/heytap/health/video/internal/export/ExportDepthSplitLayout;", TtmlNode.TAG_LAYOUT, "Landroid/opengl/EGLSurface;", "bgEncoderSurface", "portraitEncoderSurface", "", "ptsUs", "Lcom/oplus/aiunit/vision/rre;", "overlays", "", "outlineEffectEnabled", "Lcom/heytap/health/video/api/MainContentExportTrack;", "mainContentExportTrack", "", "b", "(Lcom/oplus/aiunit/vision/qc3;Lcom/heytap/health/video/internal/export/ExportDepthSplitLayout;Landroid/opengl/EGLSurface;Landroid/opengl/EGLSurface;JLcom/oplus/aiunit/vision/rre;ZLcom/heytap/health/video/api/MainContentExportTrack;)V", "", "Landroid/graphics/Bitmap;", "layers", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "([Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class o97 {

    @NotNull
    public static final o97 a = new o97();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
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

    public final Bitmap a(Bitmap... layers) {
        return ryd.a.c((Bitmap[]) Arrays.copyOf(layers, layers.length));
    }

    public final void b(@NotNull qc3 pipeline, @NotNull ExportDepthSplitLayout layout, @Nullable EGLSurface bgEncoderSurface, @Nullable EGLSurface portraitEncoderSurface, long ptsUs, @Nullable PortraitOverlayFrames overlays, boolean outlineEffectEnabled, @Nullable MainContentExportTrack mainContentExportTrack) {
        Intrinsics.checkNotNullParameter(pipeline, "pipeline");
        Intrinsics.checkNotNullParameter(layout, "layout");
        Bitmap backgroundTrack = overlays != null ? overlays.getBackgroundTrack() : null;
        Bitmap belowPortrait = overlays != null ? overlays.getBelowPortrait() : null;
        Bitmap abovePortrait = overlays != null ? overlays.getAbovePortrait() : null;
        int i = a.$EnumSwitchMapping$0[layout.ordinal()];
        if (i == 1) {
            pipeline.T0(bgEncoderSurface, ptsUs, backgroundTrack, outlineEffectEnabled);
            pipeline.f1(portraitEncoderSurface, ptsUs, belowPortrait, abovePortrait);
            return;
        }
        if (i == 2) {
            Bitmap bitmap = belowPortrait;
            Bitmap bitmap2 = abovePortrait;
            if (!p97.d(layout, mainContentExportTrack)) {
                pipeline.a1(portraitEncoderSurface, ptsUs, a(backgroundTrack, bitmap, bitmap2), outlineEffectEnabled);
                return;
            } else {
                pipeline.a1(bgEncoderSurface, ptsUs, backgroundTrack, outlineEffectEnabled);
                pipeline.f1(portraitEncoderSurface, ptsUs, bitmap, bitmap2);
                return;
            }
        }
        if (i == 3) {
            pipeline.X0(portraitEncoderSurface, ptsUs, a(backgroundTrack, belowPortrait), abovePortrait, outlineEffectEnabled);
            return;
        }
        if (i == 4) {
            pipeline.T0(bgEncoderSurface, ptsUs, backgroundTrack, false);
            pipeline.c1(portraitEncoderSurface, ptsUs, belowPortrait, abovePortrait, outlineEffectEnabled);
        } else {
            if (i != 5) {
                throw new NoWhenBranchMatchedException();
            }
            qc3.U0(pipeline, bgEncoderSurface, ptsUs, a(backgroundTrack, belowPortrait, abovePortrait), false, 8, null);
            qc3.Y0(pipeline, portraitEncoderSurface, ptsUs, null, null, false, 16, null);
        }
    }
}
