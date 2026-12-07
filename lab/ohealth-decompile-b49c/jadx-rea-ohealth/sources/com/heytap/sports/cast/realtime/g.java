package com.heytap.sports.cast.realtime;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import com.heytap.sports.cast.realtime.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"", Constants.EXTRA_INTENT_ACTION, "Lcom/heytap/sports/cast/realtime/f;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Lcom/heytap/sports/cast/realtime/f;", "sport_cast_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class g {
    @Nullable
    public static final f a(@Nullable String str) {
        if (Intrinsics.areEqual(str, "com.heytap.sports.ACTION_WATCH_DISCONNECT_TIMEOUT_EXIT")) {
            return f.a.a;
        }
        return null;
    }
}
