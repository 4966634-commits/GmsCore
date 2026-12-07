package com.heytap.sports.cast.watch.protocol;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/heytap/sports/cast/watch/protocol/WatchSportLifecycleState;", "", "<init>", "(Ljava/lang/String;I)V", "UNKNOWN", "PRE_START", "PREPARE", "ACTIVE", "PAUSED", "PRE_STOP", "STOPPING", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class WatchSportLifecycleState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ WatchSportLifecycleState[] $VALUES;
    public static final WatchSportLifecycleState UNKNOWN = new WatchSportLifecycleState("UNKNOWN", 0);
    public static final WatchSportLifecycleState PRE_START = new WatchSportLifecycleState("PRE_START", 1);
    public static final WatchSportLifecycleState PREPARE = new WatchSportLifecycleState("PREPARE", 2);
    public static final WatchSportLifecycleState ACTIVE = new WatchSportLifecycleState("ACTIVE", 3);
    public static final WatchSportLifecycleState PAUSED = new WatchSportLifecycleState("PAUSED", 4);
    public static final WatchSportLifecycleState PRE_STOP = new WatchSportLifecycleState("PRE_STOP", 5);
    public static final WatchSportLifecycleState STOPPING = new WatchSportLifecycleState("STOPPING", 6);

    private static final /* synthetic */ WatchSportLifecycleState[] $values() {
        return new WatchSportLifecycleState[]{UNKNOWN, PRE_START, PREPARE, ACTIVE, PAUSED, PRE_STOP, STOPPING};
    }

    static {
        WatchSportLifecycleState[] watchSportLifecycleStateArr$values = $values();
        $VALUES = watchSportLifecycleStateArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(watchSportLifecycleStateArr$values);
    }

    private WatchSportLifecycleState(String str, int i) {
    }

    @NotNull
    public static EnumEntries<WatchSportLifecycleState> getEntries() {
        return $ENTRIES;
    }

    public static WatchSportLifecycleState valueOf(String str) {
        return (WatchSportLifecycleState) Enum.valueOf(WatchSportLifecycleState.class, str);
    }

    public static WatchSportLifecycleState[] values() {
        return (WatchSportLifecycleState[]) $VALUES.clone();
    }
}
