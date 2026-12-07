package com.heytap.sports.realtimeui;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/sports/realtimeui/RealtimeControlLabel;", "", "<init>", "(Ljava/lang/String;I)V", "PAUSE", "RESUME", "LOCK", "UNLOCK", "SWITCH_TO_FLOAT", "OPEN_SETTINGS", "STOP_LOCAL_DISPLAY", "REQUEST_END", "sport_realtime_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class RealtimeControlLabel {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RealtimeControlLabel[] $VALUES;
    public static final RealtimeControlLabel PAUSE = new RealtimeControlLabel("PAUSE", 0);
    public static final RealtimeControlLabel RESUME = new RealtimeControlLabel("RESUME", 1);
    public static final RealtimeControlLabel LOCK = new RealtimeControlLabel("LOCK", 2);
    public static final RealtimeControlLabel UNLOCK = new RealtimeControlLabel("UNLOCK", 3);
    public static final RealtimeControlLabel SWITCH_TO_FLOAT = new RealtimeControlLabel("SWITCH_TO_FLOAT", 4);
    public static final RealtimeControlLabel OPEN_SETTINGS = new RealtimeControlLabel("OPEN_SETTINGS", 5);
    public static final RealtimeControlLabel STOP_LOCAL_DISPLAY = new RealtimeControlLabel("STOP_LOCAL_DISPLAY", 6);
    public static final RealtimeControlLabel REQUEST_END = new RealtimeControlLabel("REQUEST_END", 7);

    private static final /* synthetic */ RealtimeControlLabel[] $values() {
        return new RealtimeControlLabel[]{PAUSE, RESUME, LOCK, UNLOCK, SWITCH_TO_FLOAT, OPEN_SETTINGS, STOP_LOCAL_DISPLAY, REQUEST_END};
    }

    static {
        RealtimeControlLabel[] realtimeControlLabelArr$values = $values();
        $VALUES = realtimeControlLabelArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(realtimeControlLabelArr$values);
    }

    private RealtimeControlLabel(String str, int i) {
    }

    @NotNull
    public static EnumEntries<RealtimeControlLabel> getEntries() {
        return $ENTRIES;
    }

    public static RealtimeControlLabel valueOf(String str) {
        return (RealtimeControlLabel) Enum.valueOf(RealtimeControlLabel.class, str);
    }

    public static RealtimeControlLabel[] values() {
        return (RealtimeControlLabel[]) $VALUES.clone();
    }
}
