package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.oplus.aiunit.vision.dzd;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\u000eJ;\u0010\u0016\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017JG\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/sgj;", "", "<init>", "()V", "Landroid/graphics/Bitmap;", "cover", "Lcom/oplus/aiunit/vision/dzd$c;", "spec", "Lcom/oplus/aiunit/vision/eab;", "layer", "b", "(Landroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/dzd$c;Lcom/oplus/aiunit/vision/eab;)Landroid/graphics/Bitmap;", "slotAlphaMask", "c", "(Landroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/dzd$c;Lcom/oplus/aiunit/vision/eab;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "backgroundSlotMask", "foregroundSlotMask", "", "maskOutsideVideoAlpha", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(IILandroid/graphics/Bitmap;Landroid/graphics/Bitmap;F)Landroid/graphics/Bitmap;", "d", "(Landroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/dzd$c;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;FLandroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class sgj {

    @NotNull
    public static final sgj a = new sgj();

    @Nullable
    public final Bitmap a(int width, int height, @Nullable Bitmap backgroundSlotMask, @Nullable Bitmap foregroundSlotMask, float maskOutsideVideoAlpha) {
        return czd.a.c(width, height, backgroundSlotMask, foregroundSlotMask, maskOutsideVideoAlpha);
    }

    @NotNull
    public final Bitmap b(@NotNull Bitmap cover, @NotNull dzd.MaskedSlotVideo spec, @NotNull MaskedSlotComposeLayer layer) {
        Intrinsics.checkNotNullParameter(cover, "cover");
        Intrinsics.checkNotNullParameter(spec, "spec");
        Intrinsics.checkNotNullParameter(layer, "layer");
        return c(cover, spec, layer, null);
    }

    @NotNull
    public final Bitmap c(@NotNull Bitmap cover, @NotNull dzd.MaskedSlotVideo spec, @NotNull MaskedSlotComposeLayer layer, @Nullable Bitmap slotAlphaMask) {
        Intrinsics.checkNotNullParameter(cover, "cover");
        Intrinsics.checkNotNullParameter(spec, "spec");
        Intrinsics.checkNotNullParameter(layer, "layer");
        return d(cover, spec, layer.getBackgroundSlotMask(), layer.getForegroundSlotMask(), layer.getMaskOutsideVideoAlpha(), slotAlphaMask);
    }

    public final Bitmap d(Bitmap cover, dzd.MaskedSlotVideo spec, Bitmap backgroundSlotMask, Bitmap foregroundSlotMask, float maskOutsideVideoAlpha, Bitmap slotAlphaMask) {
        Bitmap bitmapA = h9n.a.a(cover, gab.a.a(spec, cover.getWidth(), cover.getHeight()), RangesKt.coerceAtLeast(spec.getLayout().getWidthPx(), 1), RangesKt.coerceAtLeast(spec.getLayout().getHeightPx(), 1));
        return (backgroundSlotMask == null && foregroundSlotMask == null) ? bitmapA : slotAlphaMask != null ? czd.a.g(bitmapA, slotAlphaMask) : czd.a.a(bitmapA, backgroundSlotMask, foregroundSlotMask, maskOutsideVideoAlpha);
    }
}
