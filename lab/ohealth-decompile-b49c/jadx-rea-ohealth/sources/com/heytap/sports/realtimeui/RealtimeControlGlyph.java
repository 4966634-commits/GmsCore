package com.heytap.sports.realtimeui;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/sports/realtimeui/RealtimeControlGlyph;", "", "<init>", "(Ljava/lang/String;I)V", "PAUSE", "RESUME", "LOCK", "UNLOCK", "FLOAT", "SETTINGS", "STOP_LOCAL_DISPLAY", "END", "sport_realtime_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class RealtimeControlGlyph {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RealtimeControlGlyph[] $VALUES;
    public static final RealtimeControlGlyph PAUSE = new RealtimeControlGlyph("PAUSE", 0);
    public static final RealtimeControlGlyph RESUME = new RealtimeControlGlyph("RESUME", 1);
    public static final RealtimeControlGlyph LOCK = new RealtimeControlGlyph("LOCK", 2);
    public static final RealtimeControlGlyph UNLOCK = new RealtimeControlGlyph("UNLOCK", 3);
    public static final RealtimeControlGlyph FLOAT = new RealtimeControlGlyph("FLOAT", 4);
    public static final RealtimeControlGlyph SETTINGS = new RealtimeControlGlyph("SETTINGS", 5);
    public static final RealtimeControlGlyph STOP_LOCAL_DISPLAY = new RealtimeControlGlyph("STOP_LOCAL_DISPLAY", 6);
    public static final RealtimeControlGlyph END = new RealtimeControlGlyph("END", 7);

    private static final /* synthetic */ RealtimeControlGlyph[] $values() {
        return new RealtimeControlGlyph[]{PAUSE, RESUME, LOCK, UNLOCK, FLOAT, SETTINGS, STOP_LOCAL_DISPLAY, END};
    }

    static {
        RealtimeControlGlyph[] realtimeControlGlyphArr$values = $values();
        $VALUES = realtimeControlGlyphArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(realtimeControlGlyphArr$values);
    }

    private RealtimeControlGlyph(String str, int i) {
    }

    @NotNull
    public static EnumEntries<RealtimeControlGlyph> getEntries() {
        return $ENTRIES;
    }

    public static RealtimeControlGlyph valueOf(String str) {
        return (RealtimeControlGlyph) Enum.valueOf(RealtimeControlGlyph.class, str);
    }

    public static RealtimeControlGlyph[] values() {
        return (RealtimeControlGlyph[]) $VALUES.clone();
    }
}
