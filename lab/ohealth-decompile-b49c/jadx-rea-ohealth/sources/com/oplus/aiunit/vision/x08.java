package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/oplus/aiunit/vision/x08;", "", "<init>", "()V", "", ResourcesUtil.ResourceType.RAW, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(F)F", "c", "storedOrCurrent", "b", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class x08 {

    @NotNull
    public static final x08 a = new x08();

    public final float a(float raw) {
        return RangesKt.coerceIn(raw, 0.4f, 1.0f);
    }

    public final float b(float storedOrCurrent) {
        return a(storedOrCurrent);
    }

    public final float c(float raw) {
        if (Float.isNaN(raw) || raw < 0.4f || raw > 1.0f) {
            return 1.0f;
        }
        return raw;
    }
}
