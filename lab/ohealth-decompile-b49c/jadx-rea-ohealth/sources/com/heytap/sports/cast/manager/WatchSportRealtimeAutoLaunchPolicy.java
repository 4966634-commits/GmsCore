package com.heytap.sports.cast.manager;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.watch.protocol.SportSessionSource;
import com.heytap.sports.cast.watch.protocol.WatchCastState;
import com.heytap.sports.cast.watch.protocol.WatchSportLifecycleState;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\u0010B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/heytap/sports/cast/manager/WatchSportRealtimeAutoLaunchPolicy;", "", "<init>", "()V", "Lcom/heytap/sports/cast/watch/protocol/SportSessionSource;", "sessionSource", "Lcom/heytap/sports/cast/watch/protocol/WatchSportLifecycleState;", "lifecycleState", "Lcom/heytap/sports/cast/watch/protocol/WatchCastState;", "castState", "", "mainAppForeground", "courseProjectionActive", "Lcom/heytap/sports/cast/manager/WatchSportRealtimeAutoLaunchPolicy$Decision;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/sports/cast/watch/protocol/SportSessionSource;Lcom/heytap/sports/cast/watch/protocol/WatchSportLifecycleState;Lcom/heytap/sports/cast/watch/protocol/WatchCastState;ZZ)Lcom/heytap/sports/cast/manager/WatchSportRealtimeAutoLaunchPolicy$Decision;", "Decision", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class WatchSportRealtimeAutoLaunchPolicy {

    @NotNull
    public static final WatchSportRealtimeAutoLaunchPolicy a = new WatchSportRealtimeAutoLaunchPolicy();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/sports/cast/manager/WatchSportRealtimeAutoLaunchPolicy$Decision;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "IMMEDIATELY", "WHEN_APP_FOREGROUND", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Decision {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Decision[] $VALUES;
        public static final Decision NONE = new Decision("NONE", 0);
        public static final Decision IMMEDIATELY = new Decision("IMMEDIATELY", 1);
        public static final Decision WHEN_APP_FOREGROUND = new Decision("WHEN_APP_FOREGROUND", 2);

        private static final /* synthetic */ Decision[] $values() {
            return new Decision[]{NONE, IMMEDIATELY, WHEN_APP_FOREGROUND};
        }

        static {
            Decision[] decisionArr$values = $values();
            $VALUES = decisionArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(decisionArr$values);
        }

        private Decision(String str, int i) {
        }

        @NotNull
        public static EnumEntries<Decision> getEntries() {
            return $ENTRIES;
        }

        public static Decision valueOf(String str) {
            return (Decision) Enum.valueOf(Decision.class, str);
        }

        public static Decision[] values() {
            return (Decision[]) $VALUES.clone();
        }
    }

    @NotNull
    public final Decision a(@NotNull SportSessionSource sessionSource, @NotNull WatchSportLifecycleState lifecycleState, @NotNull WatchCastState castState, boolean mainAppForeground, boolean courseProjectionActive) {
        Intrinsics.checkNotNullParameter(sessionSource, "sessionSource");
        Intrinsics.checkNotNullParameter(lifecycleState, "lifecycleState");
        Intrinsics.checkNotNullParameter(castState, "castState");
        return Decision.NONE;
    }
}
