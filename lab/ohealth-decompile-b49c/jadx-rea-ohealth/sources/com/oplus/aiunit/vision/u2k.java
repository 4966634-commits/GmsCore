package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.manager.SportCastScreenPowerState;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/aiunit/vision/u2k;", "", "<init>", "()V", "", "rawDisplayState", "", "aodFluidCloudShown", "Lcom/heytap/sports/cast/manager/SportCastScreenPowerState;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/Integer;Z)Lcom/heytap/sports/cast/manager/SportCastScreenPowerState;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class u2k {

    @NotNull
    public static final u2k a = new u2k();

    @NotNull
    public final SportCastScreenPowerState a(@Nullable Integer rawDisplayState, boolean aodFluidCloudShown) {
        return ((rawDisplayState != null && rawDisplayState.intValue() == 3) || (rawDisplayState != null && rawDisplayState.intValue() == 4)) ? aodFluidCloudShown ? SportCastScreenPowerState.AOD : SportCastScreenPowerState.OFF : (rawDisplayState != null && rawDisplayState.intValue() == 1) ? SportCastScreenPowerState.OFF : (rawDisplayState != null && rawDisplayState.intValue() == 2) ? SportCastScreenPowerState.ON : SportCastScreenPowerState.OTHER;
    }
}
