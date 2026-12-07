package com.heytap.sports.realtimeui;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/heytap/sports/realtimeui/RealtimeGpsLevel;", "", "<init>", "(Ljava/lang/String;I)V", "UNAVAILABLE", "SEARCHING", "WEAK", "MODERATE", "STRONG", "sport_realtime_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class RealtimeGpsLevel {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RealtimeGpsLevel[] $VALUES;
    public static final RealtimeGpsLevel UNAVAILABLE = new RealtimeGpsLevel("UNAVAILABLE", 0);
    public static final RealtimeGpsLevel SEARCHING = new RealtimeGpsLevel("SEARCHING", 1);
    public static final RealtimeGpsLevel WEAK = new RealtimeGpsLevel("WEAK", 2);
    public static final RealtimeGpsLevel MODERATE = new RealtimeGpsLevel("MODERATE", 3);
    public static final RealtimeGpsLevel STRONG = new RealtimeGpsLevel("STRONG", 4);

    private static final /* synthetic */ RealtimeGpsLevel[] $values() {
        return new RealtimeGpsLevel[]{UNAVAILABLE, SEARCHING, WEAK, MODERATE, STRONG};
    }

    static {
        RealtimeGpsLevel[] realtimeGpsLevelArr$values = $values();
        $VALUES = realtimeGpsLevelArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(realtimeGpsLevelArr$values);
    }

    private RealtimeGpsLevel(String str, int i) {
    }

    @NotNull
    public static EnumEntries<RealtimeGpsLevel> getEntries() {
        return $ENTRIES;
    }

    public static RealtimeGpsLevel valueOf(String str) {
        return (RealtimeGpsLevel) Enum.valueOf(RealtimeGpsLevel.class, str);
    }

    public static RealtimeGpsLevel[] values() {
        return (RealtimeGpsLevel[]) $VALUES.clone();
    }
}
