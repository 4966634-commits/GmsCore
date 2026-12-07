package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.manager.SportCastKeyguardSurfaceCommand;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/j1k;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/i1k;", "input", "Lcom/heytap/sports/cast/manager/SportCastKeyguardSurfaceCommand;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/i1k;)Lcom/heytap/sports/cast/manager/SportCastKeyguardSurfaceCommand;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class j1k {

    @NotNull
    public static final j1k a = new j1k();

    @NotNull
    public final SportCastKeyguardSurfaceCommand a(@NotNull SportCastKeyguardSurfaceInput input) {
        Intrinsics.checkNotNullParameter(input, "input");
        if (!input.getExerciseActive() || input.getInEndState() || input.getUiSuppressedByUser() || !input.getLaunchConsentAllowsCastUi()) {
            return SportCastKeyguardSurfaceCommand.NONE;
        }
        String broadcastAction = input.getBroadcastAction();
        int iHashCode = broadcastAction.hashCode();
        if (iHashCode != -2128145023) {
            if (iHashCode != -1454123155) {
                if (iHashCode == 823795052 && broadcastAction.equals("android.intent.action.USER_PRESENT")) {
                    return input.getLockParkedFromFloat() ? SportCastKeyguardSurfaceCommand.RESTORE_FLOAT : SportCastKeyguardSurfaceCommand.NONE;
                }
            } else if (broadcastAction.equals("android.intent.action.SCREEN_ON")) {
                return (!input.getLockParkedFromFloat() || input.getKeyguardLocked()) ? SportCastKeyguardSurfaceCommand.NONE : SportCastKeyguardSurfaceCommand.RESTORE_FLOAT;
            }
        } else if (broadcastAction.equals("android.intent.action.SCREEN_OFF")) {
            return (!input.getModeIsFloatWindow() || input.getLockParkedFromFloat() || !input.getNotificationsEnabled() || input.getSportNotificationSuppressed()) ? SportCastKeyguardSurfaceCommand.NONE : SportCastKeyguardSurfaceCommand.PARK_FLOAT;
        }
        return SportCastKeyguardSurfaceCommand.NONE;
    }
}
