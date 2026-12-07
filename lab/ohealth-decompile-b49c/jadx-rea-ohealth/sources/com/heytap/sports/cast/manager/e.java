package com.heytap.sports.cast.manager;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.manager.d;
import com.heytap.sports.cast.watch.routing.CastControlAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"", "requestedAction", "", "isPaused", "Lcom/heytap/sports/cast/manager/d;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Z)Lcom/heytap/sports/cast/manager/d;", "sport_cast_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class e {
    @NotNull
    public static final d a(@Nullable String str, boolean z) {
        if (str == null) {
            return new d.Send(z ? CastControlAction.RESUME : CastControlAction.PAUSE);
        }
        return Intrinsics.areEqual(str, "PAUSE") ? z ? new d.AlreadyApplied(true) : new d.Send(CastControlAction.PAUSE) : Intrinsics.areEqual(str, "RESUME") ? z ? new d.Send(CastControlAction.RESUME) : new d.AlreadyApplied(false) : d.b.a;
    }
}
