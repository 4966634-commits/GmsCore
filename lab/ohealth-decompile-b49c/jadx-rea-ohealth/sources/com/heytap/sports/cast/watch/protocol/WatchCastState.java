package com.heytap.sports.cast.watch.protocol;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/sports/cast/watch/protocol/WatchCastState;", "", "<init>", "(Ljava/lang/String;I)V", "UNKNOWN", "ON", "OFF", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class WatchCastState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ WatchCastState[] $VALUES;
    public static final WatchCastState UNKNOWN = new WatchCastState("UNKNOWN", 0);
    public static final WatchCastState ON = new WatchCastState("ON", 1);
    public static final WatchCastState OFF = new WatchCastState("OFF", 2);

    private static final /* synthetic */ WatchCastState[] $values() {
        return new WatchCastState[]{UNKNOWN, ON, OFF};
    }

    static {
        WatchCastState[] watchCastStateArr$values = $values();
        $VALUES = watchCastStateArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(watchCastStateArr$values);
    }

    private WatchCastState(String str, int i) {
    }

    @NotNull
    public static EnumEntries<WatchCastState> getEntries() {
        return $ENTRIES;
    }

    public static WatchCastState valueOf(String str) {
        return (WatchCastState) Enum.valueOf(WatchCastState.class, str);
    }

    public static WatchCastState[] values() {
        return (WatchCastState[]) $VALUES.clone();
    }
}
