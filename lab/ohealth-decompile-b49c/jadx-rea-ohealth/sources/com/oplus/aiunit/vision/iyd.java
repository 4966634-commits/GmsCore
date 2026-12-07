package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.model.OverlaySlotSplitPass;
import com.oplus.aiunit.vision.dzd;
import com.oplus.aiunit.vision.nzd;
import com.oplus.aiunit.vision.yin;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J;\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/iyd;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/yin;", "layer", "", "scaleX", "scaleY", "Lcom/heytap/health/video/model/OverlaySlotSplitPass;", "splitPass", "Lcom/oplus/aiunit/vision/hyd;", "b", "(Lcom/oplus/aiunit/vision/yin;FFLcom/heytap/health/video/model/OverlaySlotSplitPass;)Lcom/oplus/aiunit/vision/hyd;", "Lcom/oplus/aiunit/vision/yin$d;", "Lcom/oplus/aiunit/vision/dzd$c;", "d", "(Lcom/oplus/aiunit/vision/yin$d;)Lcom/oplus/aiunit/vision/dzd$c;", "", "sourceWidth", "sourceHeight", "Landroid/graphics/Matrix;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/yin;Ljava/lang/Integer;Ljava/lang/Integer;FF)Landroid/graphics/Matrix;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class iyd {

    @NotNull
    public static final iyd a = new iyd();

    public static /* synthetic */ OverlayBlit c(iyd iydVar, yin yinVar, float f, float f2, OverlaySlotSplitPass overlaySlotSplitPass, int i, Object obj) {
        if ((i & 8) != 0) {
            overlaySlotSplitPass = OverlaySlotSplitPass.COMPOSED;
        }
        return iydVar.b(yinVar, f, f2, overlaySlotSplitPass);
    }

    public final Matrix a(yin layer, Integer sourceWidth, Integer sourceHeight, float scaleX, float scaleY) {
        float childWidthPx = layer.getChildWidthPx();
        float childHeightPx = layer.getChildHeightPx();
        float f = childWidthPx / 2.0f;
        float f2 = childHeightPx / 2.0f;
        float childLeftPx = (layer.getChildLeftPx() + layer.getOffsetXPx() + f) * scaleX;
        float childTopPx = (layer.getChildTopPx() + layer.getOffsetYPx() + f2) * scaleY;
        float fCoerceAtLeast = RangesKt.coerceAtLeast(sourceWidth != null ? sourceWidth.intValue() : layer.getChildWidthPx(), 1);
        float fCoerceAtLeast2 = RangesKt.coerceAtLeast(sourceHeight != null ? sourceHeight.intValue() : layer.getChildHeightPx(), 1);
        Matrix matrix = new Matrix();
        matrix.setScale(childWidthPx / fCoerceAtLeast, childHeightPx / fCoerceAtLeast2);
        matrix.postTranslate(-f, -f2);
        matrix.postScale(layer.getScale() * scaleX, layer.getScale() * scaleY);
        matrix.postRotate(layer.getRotationDeg());
        matrix.postTranslate(childLeftPx, childTopPx);
        return matrix;
    }

    @Nullable
    public final OverlayBlit b(@NotNull yin layer, float scaleX, float scaleY, @NotNull OverlaySlotSplitPass splitPass) {
        nzd maskedSlotVideo;
        Bitmap bitmap;
        Bitmap bitmap2;
        Intrinsics.checkNotNullParameter(layer, "layer");
        Intrinsics.checkNotNullParameter(splitPass, "splitPass");
        boolean z = layer instanceof yin.Rasterized;
        Integer numValueOf = null;
        if (z) {
            yin.Rasterized rasterized = (yin.Rasterized) layer;
            maskedSlotVideo = rasterized.getBitmap().isRecycled() ? null : new nzd.Static(rasterized.getBitmap());
        } else if (layer instanceof yin.Image) {
            maskedSlotVideo = new nzd.StaticFile(((yin.Image) layer).getUri());
        } else {
            if (!(layer instanceof yin.Video)) {
                if (!(layer instanceof yin.SplitPortraitVideo)) {
                    throw new NoWhenBranchMatchedException();
                }
                throw new IllegalStateException(("SplitPortraitVideo overlay blit is not a multi slot source uri=" + ((yin.SplitPortraitVideo) layer).getUri()).toString());
            }
            maskedSlotVideo = new nzd.MaskedSlotVideo(d((yin.Video) layer), splitPass);
        }
        nzd nzdVar = maskedSlotVideo;
        if (nzdVar == null) {
            return null;
        }
        yin.Rasterized rasterized2 = z ? (yin.Rasterized) layer : null;
        Integer numValueOf2 = (rasterized2 == null || (bitmap2 = rasterized2.getBitmap()) == null) ? null : Integer.valueOf(bitmap2.getWidth());
        yin.Rasterized rasterized3 = z ? (yin.Rasterized) layer : null;
        if (rasterized3 != null && (bitmap = rasterized3.getBitmap()) != null) {
            numValueOf = Integer.valueOf(bitmap.getHeight());
        }
        return new OverlayBlit(nzdVar, a(layer, numValueOf2, numValueOf, scaleX, scaleY), RangesKt.coerceIn(layer.getAlpha(), 0.0f, 1.0f), false, false, 24, null);
    }

    public final dzd.MaskedSlotVideo d(yin.Video video) {
        if (video.getChildWidthPx() <= 0 || video.getChildHeightPx() <= 0) {
            throw new IllegalStateException(("slot video blit missing layout " + video.getChildWidthPx() + "x" + video.getChildHeightPx() + " uri=" + video.getUri()).toString());
        }
        return new dzd.MaskedSlotVideo(video.getUri(), new dzd.RectLayout(video.getChildLeftPx(), video.getChildTopPx(), video.getChildWidthPx(), video.getChildHeightPx()), video.getForegroundSlotMask(), video.getBackgroundSlotMask(), video.getTextureWindow(), 0.0f, 0.0f, 0.0f, 0, 0, video.getPortraitUri(), video.getDofEnabled(), video.getOutlineFusedUri(), video.getOutlineEffectEnabled(), video.getOutlineParams(), video.getMaskThreshold(), video.getMaskSoftness(), 0.0f, video.getOpaqueInsideSlotMask(), video.getClampPanToMask(), video.getPortraitOnlySampling(), video.getLayerZ(), video.getAlpha(), true, video.getExportTrack(), 132064, null);
    }
}
