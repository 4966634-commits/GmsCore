package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.realtimeui.RealtimeGpsLevel;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"", "satelliteCount", "Lcom/heytap/sports/realtimeui/RealtimeGpsLevel;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/Integer;)Lcom/heytap/sports/realtimeui/RealtimeGpsLevel;", "sport_cast_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class r0p {
    @NotNull
    public static final RealtimeGpsLevel a(@Nullable Integer num) {
        return (num == null || num.intValue() < 0) ? RealtimeGpsLevel.UNAVAILABLE : num.intValue() <= 1 ? RealtimeGpsLevel.SEARCHING : num.intValue() <= 18 ? RealtimeGpsLevel.WEAK : num.intValue() <= 25 ? RealtimeGpsLevel.MODERATE : RealtimeGpsLevel.STRONG;
    }
}
