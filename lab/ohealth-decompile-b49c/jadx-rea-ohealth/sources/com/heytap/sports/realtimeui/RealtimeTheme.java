package com.heytap.sports.realtimeui;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/sports/realtimeui/RealtimeTheme;", "", "<init>", "(Ljava/lang/String;I)V", "SYSTEM", "LIGHT", "DARK", "sport_realtime_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class RealtimeTheme {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RealtimeTheme[] $VALUES;
    public static final RealtimeTheme SYSTEM = new RealtimeTheme("SYSTEM", 0);
    public static final RealtimeTheme LIGHT = new RealtimeTheme("LIGHT", 1);
    public static final RealtimeTheme DARK = new RealtimeTheme("DARK", 2);

    private static final /* synthetic */ RealtimeTheme[] $values() {
        return new RealtimeTheme[]{SYSTEM, LIGHT, DARK};
    }

    static {
        RealtimeTheme[] realtimeThemeArr$values = $values();
        $VALUES = realtimeThemeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(realtimeThemeArr$values);
    }

    private RealtimeTheme(String str, int i) {
    }

    @NotNull
    public static EnumEntries<RealtimeTheme> getEntries() {
        return $ENTRIES;
    }

    public static RealtimeTheme valueOf(String str) {
        return (RealtimeTheme) Enum.valueOf(RealtimeTheme.class, str);
    }

    public static RealtimeTheme[] values() {
        return (RealtimeTheme[]) $VALUES.clone();
    }
}
