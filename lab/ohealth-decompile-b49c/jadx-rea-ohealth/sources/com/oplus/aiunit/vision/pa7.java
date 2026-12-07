package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ai\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"", "slotMaskTexId", "bgSlotMaskTexId", "fgSlotMaskTexId", "placeholderTexId", "", "userMaskEffectEnabled", "cutoutEnabled", "depthEffectEnabled", "outlineSlotBaseBeforeDepth", "staticBgPortraitVideoHybrid", "programDeclaresFgMask", "forceSlotBgMaskOnly", "Lcom/oplus/aiunit/vision/oa7;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(IIIIZZZZZZZ)Lcom/oplus/aiunit/vision/oa7;", "lib_video_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class pa7 {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0031  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ExportMaskedSlotSamplerPlan a(int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        boolean z8 = true;
        boolean z9 = z && i != 0;
        int iA = ya7.a(i, i4);
        if (!z6) {
            return new ExportMaskedSlotSamplerPlan(z9, false, iA, 0);
        }
        boolean z10 = i != 0 && i == i2;
        boolean z11 = z && i2 != 0;
        if (!z10 || z7) {
            z8 = false;
        } else {
            if (z4) {
                z3 = false;
            }
            if (!bn5.a(z11, i3, z2, z3, z5)) {
            }
        }
        if (!z8) {
            i3 = 0;
        }
        return new ExportMaskedSlotSamplerPlan(z9, z8, iA, ya7.a(i3, i4));
    }
}
