package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\"\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00000\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006¨\u0006\b"}, d2 = {"", Constants.EXTRA_INTENT_ACTION, "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Z", "", "Ljava/util/Set;", "SESSION_BOUND_SPORT_ACTIONS", "sport_cast_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class e0k {

    @NotNull
    public static final Set<String> a = SetsKt.setOf((Object[]) new String[]{"com.heytap.sports.ACTION_PAUSE_RESUME", "com.heytap.sports.ACTION_STOP", "com.heytap.sports.ACTION_PRE_END_CALIBRATION", "com.heytap.sports.ACTION_STOP_WITH_CALIBRATION", "com.heytap.sports.ACTION_STOP_LOCAL_DISPLAY", "com.heytap.sports.ACTION_SWITCH_TO_FLOAT", "com.heytap.sports.ACTION_NOTIFICATION_DISMISSED"});

    public static final boolean a(@NotNull String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return a.contains(action);
    }
}
