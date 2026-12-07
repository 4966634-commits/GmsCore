package com.heytap.sports.cast.manager;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.manager.i;
import com.oplus.aiunit.vision.SportCastConnectionResult;
import com.oplus.aiunit.vision.SportCastConnectionState;
import com.oplus.aiunit.vision.WatchSportDisplayData;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0010\u001a\u00020\b*\u00020\u00042\u0012\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\r\"\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/heytap/sports/cast/manager/j;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/d0k;", "current", "", "connected", "Lcom/oplus/aiunit/vision/c0k;", "b", "(Lcom/oplus/aiunit/vision/d0k;Z)Lcom/oplus/aiunit/vision/c0k;", "c", "(Lcom/oplus/aiunit/vision/d0k;)Lcom/oplus/aiunit/vision/c0k;", "", "Lcom/heytap/sports/cast/manager/i;", "effects", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/d0k;[Lcom/heytap/sports/cast/manager/i;)Lcom/oplus/aiunit/vision/c0k;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class j {
    public final SportCastConnectionResult a(SportCastConnectionState sportCastConnectionState, i... iVarArr) {
        return new SportCastConnectionResult(sportCastConnectionState, ArraysKt.toList(iVarArr));
    }

    @NotNull
    public final SportCastConnectionResult b(@NotNull SportCastConnectionState current, boolean connected) {
        WatchSportDisplayData watchSportDisplayDataS;
        Intrinsics.checkNotNullParameter(current, "current");
        SportCastConnectionState sportCastConnectionStateB = SportCastConnectionState.b(current, false, connected, null, 5, null);
        if (!current.getExerciseActive() || connected) {
            return a(sportCastConnectionStateB, new i[0]);
        }
        WatchSportDisplayData lastDisplayData = current.getLastDisplayData();
        return (lastDisplayData == null || (watchSportDisplayDataS = lastDisplayData.S()) == null) ? a(sportCastConnectionStateB, new i[0]) : a(SportCastConnectionState.b(sportCastConnectionStateB, false, false, watchSportDisplayDataS, 3, null), new i.DispatchDisconnectedData(watchSportDisplayDataS), i.d.a);
    }

    @NotNull
    public final SportCastConnectionResult c(@NotNull SportCastConnectionState current) {
        Intrinsics.checkNotNullParameter(current, "current");
        return current.getIsWatchConnected() ? a(current, new i[0]) : a(new SportCastConnectionState(false, false, null, 7, null), i.e.a, i.c.a, i.a.a);
    }
}
