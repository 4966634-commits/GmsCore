package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.manager.SportCastEndState;
import com.heytap.sports.cast.realtime.SportRealtimeTaskExit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\t\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"", "isTaskRoot", "Lcom/heytap/sports/cast/realtime/SportRealtimeTaskExit;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Z)Lcom/heytap/sports/cast/realtime/SportRealtimeTaskExit;", "Lcom/oplus/aiunit/vision/f0k;", "state", "", "entryMode", "b", "(Lcom/oplus/aiunit/vision/f0k;Ljava/lang/String;)Z", "sport_cast_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class qjk {
    @NotNull
    public static final SportRealtimeTaskExit a(boolean z) {
        return z ? SportRealtimeTaskExit.RemoveFromRecents : SportRealtimeTaskExit.FinishOnly;
    }

    public static final boolean b(@NotNull SportCastControlState state, @NotNull String entryMode) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(entryMode, "entryMode");
        return (Intrinsics.areEqual(entryMode, "end_waiting") || Intrinsics.areEqual(entryMode, "end_record_ready") || !state.getTerminalLatched() || state.getExerciseActive() || state.getEndState() != SportCastEndState.NONE) ? false : true;
    }
}
