package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import com.heytap.sports.cast.watch.routing.CastControlAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/y2k;", "", "<init>", "()V", "Lcom/heytap/sports/cast/watch/routing/CastControlAction;", Constants.EXTRA_INTENT_ACTION, "", "resCode", "", "b", "(Lcom/heytap/sports/cast/watch/routing/CastControlAction;I)Z", "", "nowMs", "lastRequestAtMs", "minIntervalMs", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(JJJ)Z", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class y2k {

    @NotNull
    public static final y2k a = new y2k();

    public final boolean a(long nowMs, long lastRequestAtMs, long minIntervalMs) {
        return lastRequestAtMs > 0 && nowMs - lastRequestAtMs < minIntervalMs;
    }

    public final boolean b(@NotNull CastControlAction action, int resCode) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action == CastControlAction.END) {
            return resCode == 100005 || resCode == -1;
        }
        return false;
    }
}
