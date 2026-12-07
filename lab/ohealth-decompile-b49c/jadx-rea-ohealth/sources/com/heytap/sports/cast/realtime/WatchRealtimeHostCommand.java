package com.heytap.sports.cast.realtime;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/heytap/sports/cast/realtime/WatchRealtimeHostCommand;", "", "<init>", "(Ljava/lang/String;I)V", "PAUSE", "RESUME", "SWITCH_TO_FLOAT", "STOP_LOCAL_DISPLAY", "REQUEST_END", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class WatchRealtimeHostCommand {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ WatchRealtimeHostCommand[] $VALUES;
    public static final WatchRealtimeHostCommand PAUSE = new WatchRealtimeHostCommand("PAUSE", 0);
    public static final WatchRealtimeHostCommand RESUME = new WatchRealtimeHostCommand("RESUME", 1);
    public static final WatchRealtimeHostCommand SWITCH_TO_FLOAT = new WatchRealtimeHostCommand("SWITCH_TO_FLOAT", 2);
    public static final WatchRealtimeHostCommand STOP_LOCAL_DISPLAY = new WatchRealtimeHostCommand("STOP_LOCAL_DISPLAY", 3);
    public static final WatchRealtimeHostCommand REQUEST_END = new WatchRealtimeHostCommand("REQUEST_END", 4);

    private static final /* synthetic */ WatchRealtimeHostCommand[] $values() {
        return new WatchRealtimeHostCommand[]{PAUSE, RESUME, SWITCH_TO_FLOAT, STOP_LOCAL_DISPLAY, REQUEST_END};
    }

    static {
        WatchRealtimeHostCommand[] watchRealtimeHostCommandArr$values = $values();
        $VALUES = watchRealtimeHostCommandArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(watchRealtimeHostCommandArr$values);
    }

    private WatchRealtimeHostCommand(String str, int i) {
    }

    @NotNull
    public static EnumEntries<WatchRealtimeHostCommand> getEntries() {
        return $ENTRIES;
    }

    public static WatchRealtimeHostCommand valueOf(String str) {
        return (WatchRealtimeHostCommand) Enum.valueOf(WatchRealtimeHostCommand.class, str);
    }

    public static WatchRealtimeHostCommand[] values() {
        return (WatchRealtimeHostCommand[]) $VALUES.clone();
    }
}
