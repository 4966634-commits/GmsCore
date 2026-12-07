package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.sport.model.MovingGoal;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/aiunit/vision/ehe;", "", "<init>", "()V", "Lcom/heytap/health/sport/model/MovingGoal;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/health/sport/model/MovingGoal;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ehe {

    @NotNull
    public static final ehe a = new ehe();

    @Nullable
    public final MovingGoal a() {
        String strT = hnh.l().t("user_moving_goal");
        if (strT == null || strT.length() == 0) {
            return null;
        }
        return (MovingGoal) nk8.a(strT, MovingGoal.class);
    }
}
