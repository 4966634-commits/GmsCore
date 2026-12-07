package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.model.OverlaySlotSplitPass;
import com.oplus.aiunit.vision.nzd;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u0015\u0010\u0006\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0003\"\u0015\u0010\b\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0003¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/nzd;", "", "c", "(Lcom/oplus/aiunit/vision/nzd;)Z", "straightRgb", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "fusesPremulOverUnderlay", "b", "snapsOpaqueInsideOnBlit", "lib_video_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class kyd {
    public static final boolean a(@NotNull nzd nzdVar) {
        Intrinsics.checkNotNullParameter(nzdVar, "<this>");
        if (!(nzdVar instanceof nzd.MaskedSlotVideo)) {
            return false;
        }
        nzd.MaskedSlotVideo maskedSlotVideo = (nzd.MaskedSlotVideo) nzdVar;
        return maskedSlotVideo.getSpec().getPortraitOnlySampling() && maskedSlotVideo.getSpec().getOutlineEffectEnabled();
    }

    public static final boolean b(@NotNull nzd nzdVar) {
        Intrinsics.checkNotNullParameter(nzdVar, "<this>");
        if (!(nzdVar instanceof nzd.MaskedSlotVideo)) {
            return false;
        }
        nzd.MaskedSlotVideo maskedSlotVideo = (nzd.MaskedSlotVideo) nzdVar;
        return maskedSlotVideo.getSpec().getOpaqueInsideSlotMask() && maskedSlotVideo.getSplitPass() == OverlaySlotSplitPass.COMPOSED && !maskedSlotVideo.getSpec().getDofEnabled() && !maskedSlotVideo.getSpec().getPortraitOnlySampling();
    }

    public static final boolean c(@NotNull nzd nzdVar) {
        Intrinsics.checkNotNullParameter(nzdVar, "<this>");
        return (nzdVar instanceof nzd.MaskedSlotVideo) && !a(nzdVar);
    }
}
