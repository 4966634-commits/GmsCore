package com.heytap.sports.realtimeui;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/sports/realtimeui/RealtimeAction;", "", "<init>", "(Ljava/lang/String;I)V", "PAUSE", "RESUME", "LOCK_INTERACTION", "UNLOCK_INTERACTION", "SWITCH_TO_FLOAT", "OPEN_SETTINGS", "STOP_LOCAL_DISPLAY", "REQUEST_END", "sport_realtime_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class RealtimeAction {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RealtimeAction[] $VALUES;
    public static final RealtimeAction PAUSE = new RealtimeAction("PAUSE", 0);
    public static final RealtimeAction RESUME = new RealtimeAction("RESUME", 1);
    public static final RealtimeAction LOCK_INTERACTION = new RealtimeAction("LOCK_INTERACTION", 2);
    public static final RealtimeAction UNLOCK_INTERACTION = new RealtimeAction("UNLOCK_INTERACTION", 3);
    public static final RealtimeAction SWITCH_TO_FLOAT = new RealtimeAction("SWITCH_TO_FLOAT", 4);
    public static final RealtimeAction OPEN_SETTINGS = new RealtimeAction("OPEN_SETTINGS", 5);
    public static final RealtimeAction STOP_LOCAL_DISPLAY = new RealtimeAction("STOP_LOCAL_DISPLAY", 6);
    public static final RealtimeAction REQUEST_END = new RealtimeAction("REQUEST_END", 7);

    private static final /* synthetic */ RealtimeAction[] $values() {
        return new RealtimeAction[]{PAUSE, RESUME, LOCK_INTERACTION, UNLOCK_INTERACTION, SWITCH_TO_FLOAT, OPEN_SETTINGS, STOP_LOCAL_DISPLAY, REQUEST_END};
    }

    static {
        RealtimeAction[] realtimeActionArr$values = $values();
        $VALUES = realtimeActionArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(realtimeActionArr$values);
    }

    private RealtimeAction(String str, int i) {
    }

    @NotNull
    public static EnumEntries<RealtimeAction> getEntries() {
        return $ENTRIES;
    }

    public static RealtimeAction valueOf(String str) {
        return (RealtimeAction) Enum.valueOf(RealtimeAction.class, str);
    }

    public static RealtimeAction[] values() {
        return (RealtimeAction[]) $VALUES.clone();
    }
}
