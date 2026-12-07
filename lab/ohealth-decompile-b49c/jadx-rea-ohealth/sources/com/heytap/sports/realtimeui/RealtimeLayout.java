package com.heytap.sports.realtimeui;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/sports/realtimeui/RealtimeLayout;", "", "<init>", "(Ljava/lang/String;I)V", "MAP", "NO_MAP", "sport_realtime_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class RealtimeLayout {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RealtimeLayout[] $VALUES;
    public static final RealtimeLayout MAP = new RealtimeLayout("MAP", 0);
    public static final RealtimeLayout NO_MAP = new RealtimeLayout("NO_MAP", 1);

    private static final /* synthetic */ RealtimeLayout[] $values() {
        return new RealtimeLayout[]{MAP, NO_MAP};
    }

    static {
        RealtimeLayout[] realtimeLayoutArr$values = $values();
        $VALUES = realtimeLayoutArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(realtimeLayoutArr$values);
    }

    private RealtimeLayout(String str, int i) {
    }

    @NotNull
    public static EnumEntries<RealtimeLayout> getEntries() {
        return $ENTRIES;
    }

    public static RealtimeLayout valueOf(String str) {
        return (RealtimeLayout) Enum.valueOf(RealtimeLayout.class, str);
    }

    public static RealtimeLayout[] values() {
        return (RealtimeLayout[]) $VALUES.clone();
    }
}
