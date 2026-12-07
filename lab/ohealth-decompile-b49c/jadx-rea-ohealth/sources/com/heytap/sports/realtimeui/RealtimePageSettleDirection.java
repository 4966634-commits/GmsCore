package com.heytap.sports.realtimeui;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/sports/realtimeui/RealtimePageSettleDirection;", "", "<init>", "(Ljava/lang/String;I)V", "PREVIOUS", "CURRENT", "NEXT", "sport_realtime_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class RealtimePageSettleDirection {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RealtimePageSettleDirection[] $VALUES;
    public static final RealtimePageSettleDirection PREVIOUS = new RealtimePageSettleDirection("PREVIOUS", 0);
    public static final RealtimePageSettleDirection CURRENT = new RealtimePageSettleDirection("CURRENT", 1);
    public static final RealtimePageSettleDirection NEXT = new RealtimePageSettleDirection("NEXT", 2);

    private static final /* synthetic */ RealtimePageSettleDirection[] $values() {
        return new RealtimePageSettleDirection[]{PREVIOUS, CURRENT, NEXT};
    }

    static {
        RealtimePageSettleDirection[] realtimePageSettleDirectionArr$values = $values();
        $VALUES = realtimePageSettleDirectionArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(realtimePageSettleDirectionArr$values);
    }

    private RealtimePageSettleDirection(String str, int i) {
    }

    @NotNull
    public static EnumEntries<RealtimePageSettleDirection> getEntries() {
        return $ENTRIES;
    }

    public static RealtimePageSettleDirection valueOf(String str) {
        return (RealtimePageSettleDirection) Enum.valueOf(RealtimePageSettleDirection.class, str);
    }

    public static RealtimePageSettleDirection[] values() {
        return (RealtimePageSettleDirection[]) $VALUES.clone();
    }
}
