package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.api.PreviewComposeBand;
import com.heytap.health.video.depth.GlOverlayVideoKind;
import com.heytap.health.video.depth.MaskedSlotComposePass;
import com.oplus.aiunit.vision.dzd;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012JK\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/vision/hab;", "", "<init>", "()V", "", "layerZ", "", "c", "(I)Z", "Lcom/heytap/health/video/depth/GlOverlayVideoKind;", "kind", "d", "(Lcom/heytap/health/video/depth/GlOverlayVideoKind;I)Z", "Lcom/oplus/aiunit/vision/dzd$c;", "spec", "", "Lcom/oplus/aiunit/vision/eab;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/dzd$c;)Ljava/util/List;", "Landroid/graphics/Bitmap;", "backgroundSlotMask", "foregroundSlotMask", "", "maskOutsideVideoAlpha", "portraitOnlySampling", "b", "(Lcom/heytap/health/video/depth/GlOverlayVideoKind;ILandroid/graphics/Bitmap;Landroid/graphics/Bitmap;FZ)Ljava/util/List;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class hab {

    @NotNull
    public static final hab a = new hab();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GlOverlayVideoKind.values().length];
            try {
                iArr[GlOverlayVideoKind.MASKED_SLOT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GlOverlayVideoKind.MASKED_SLOT_OUTLINE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[GlOverlayVideoKind.MASKED_SLOT_SPLIT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[GlOverlayVideoKind.MASKED_SLOT_SPLIT_OUTLINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[GlOverlayVideoKind.PLAIN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[GlOverlayVideoKind.SPLIT_PORTRAIT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public final List<MaskedSlotComposeLayer> a(@NotNull dzd.MaskedSlotVideo spec) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        return b(MaskedSlotOverlayPlan.INSTANCE.a(spec).getKind(), spec.getLayerZ(), spec.getBackgroundSlotMask(), spec.getForegroundSlotMask(), spec.getMaskOutsideVideoAlpha(), spec.getPortraitOnlySampling());
    }

    @NotNull
    public final List<MaskedSlotComposeLayer> b(@NotNull GlOverlayVideoKind kind, int layerZ, @Nullable Bitmap backgroundSlotMask, @Nullable Bitmap foregroundSlotMask, float maskOutsideVideoAlpha, boolean portraitOnlySampling) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        boolean zD = d(kind, layerZ);
        PreviewComposeBand previewComposeBand = layerZ <= 10 ? PreviewComposeBand.BELOW_PORTRAIT : PreviewComposeBand.ABOVE_PORTRAIT;
        if (portraitOnlySampling) {
            boolean zC = c(layerZ);
            Bitmap bitmap = zC ? backgroundSlotMask : null;
            Bitmap bitmap2 = zC ? null : foregroundSlotMask;
            MaskedSlotComposeLayer maskedSlotComposeLayer = new MaskedSlotComposeLayer(MaskedSlotComposePass.PORTRAIT, previewComposeBand, bitmap, bitmap2, 0.0f);
            return (kind == GlOverlayVideoKind.MASKED_SLOT_OUTLINE || kind == GlOverlayVideoKind.MASKED_SLOT_SPLIT_OUTLINE) ? CollectionsKt.listOf((Object[]) new MaskedSlotComposeLayer[]{maskedSlotComposeLayer, new MaskedSlotComposeLayer(MaskedSlotComposePass.STROKE, previewComposeBand, bitmap, bitmap2, 0.0f)}) : CollectionsKt.listOf(maskedSlotComposeLayer);
        }
        PreviewComposeBand previewComposeBand2 = zD ? PreviewComposeBand.BELOW_PORTRAIT : previewComposeBand;
        PreviewComposeBand previewComposeBand3 = zD ? PreviewComposeBand.ABOVE_PORTRAIT : previewComposeBand;
        switch (a.$EnumSwitchMapping$0[kind.ordinal()]) {
            case 1:
                return CollectionsKt.listOf(new MaskedSlotComposeLayer(MaskedSlotComposePass.BASE, previewComposeBand, backgroundSlotMask, foregroundSlotMask, maskOutsideVideoAlpha));
            case 2:
                return CollectionsKt.listOf((Object[]) new MaskedSlotComposeLayer[]{new MaskedSlotComposeLayer(MaskedSlotComposePass.BASE, previewComposeBand, backgroundSlotMask, foregroundSlotMask, maskOutsideVideoAlpha), new MaskedSlotComposeLayer(MaskedSlotComposePass.STROKE, previewComposeBand, backgroundSlotMask, null, maskOutsideVideoAlpha)});
            case 3:
                return CollectionsKt.listOf((Object[]) new MaskedSlotComposeLayer[]{new MaskedSlotComposeLayer(MaskedSlotComposePass.BASE, previewComposeBand2, backgroundSlotMask, null, maskOutsideVideoAlpha), new MaskedSlotComposeLayer(MaskedSlotComposePass.PORTRAIT, previewComposeBand3, null, foregroundSlotMask, 0.0f)});
            case 4:
                MaskedSlotComposeLayer maskedSlotComposeLayer2 = new MaskedSlotComposeLayer(MaskedSlotComposePass.BASE, previewComposeBand2, backgroundSlotMask, null, maskOutsideVideoAlpha);
                MaskedSlotComposePass maskedSlotComposePass = MaskedSlotComposePass.STROKE;
                PreviewComposeBand previewComposeBand4 = previewComposeBand3;
                return CollectionsKt.listOf((Object[]) new MaskedSlotComposeLayer[]{maskedSlotComposeLayer2, new MaskedSlotComposeLayer(maskedSlotComposePass, previewComposeBand2, backgroundSlotMask, null, maskOutsideVideoAlpha), new MaskedSlotComposeLayer(MaskedSlotComposePass.PORTRAIT, previewComposeBand4, null, foregroundSlotMask, 0.0f), new MaskedSlotComposeLayer(maskedSlotComposePass, previewComposeBand4, null, foregroundSlotMask, 0.0f)});
            case 5:
            case 6:
                throw new IllegalStateException(("MaskedSlotPreviewComposition requires MaskedSlot kind, was " + kind).toString());
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final boolean c(int layerZ) {
        return layerZ <= 10;
    }

    public final boolean d(@NotNull GlOverlayVideoKind kind, int layerZ) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        return layerZ <= 10 && iab.a(kind);
    }
}
