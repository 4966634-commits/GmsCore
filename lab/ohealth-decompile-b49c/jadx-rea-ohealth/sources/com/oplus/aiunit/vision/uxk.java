package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/uxk;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/o3p;", "data", "Lcom/oplus/aiunit/vision/pdk;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/o3p;)Lcom/oplus/aiunit/vision/pdk;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class uxk {

    @NotNull
    public static final uxk a = new uxk();

    @NotNull
    public final SportIconBackgroundSpec a(@NotNull WatchSportDisplayData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return (!data.getIsFatBurnMode() || data.getSportMode() == 9) ? new SportIconBackgroundSpec(-14162584, null, null, 6, null) : new SportIconBackgroundSpec(null, -11690, -30664, 1, null);
    }
}
