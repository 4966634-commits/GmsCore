package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J5\u0010\f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/do9;", "", "<init>", "()V", "", "b", "()Z", "outlineEffectEnabled", "depthEffectEnabled", "isFusedStage", "useStaticBgFgImages", "useSplitVideoSampling", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ZZZZZ)Z", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class do9 {

    @NotNull
    public static final do9 a = new do9();

    public final boolean a(boolean outlineEffectEnabled, boolean depthEffectEnabled, boolean isFusedStage, boolean useStaticBgFgImages, boolean useSplitVideoSampling) {
        return outlineEffectEnabled && depthEffectEnabled && isFusedStage && !useStaticBgFgImages && useSplitVideoSampling;
    }

    public final boolean b() {
        return false;
    }
}
