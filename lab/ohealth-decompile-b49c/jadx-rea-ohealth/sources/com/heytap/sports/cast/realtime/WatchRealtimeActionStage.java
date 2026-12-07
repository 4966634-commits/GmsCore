package com.heytap.sports.cast.realtime;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/sports/cast/realtime/WatchRealtimeActionStage;", "", "<init>", "(Ljava/lang/String;I)V", "CONTROL", "PRE_END", "FINAL_END", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class WatchRealtimeActionStage {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ WatchRealtimeActionStage[] $VALUES;
    public static final WatchRealtimeActionStage CONTROL = new WatchRealtimeActionStage("CONTROL", 0);
    public static final WatchRealtimeActionStage PRE_END = new WatchRealtimeActionStage("PRE_END", 1);
    public static final WatchRealtimeActionStage FINAL_END = new WatchRealtimeActionStage("FINAL_END", 2);

    private static final /* synthetic */ WatchRealtimeActionStage[] $values() {
        return new WatchRealtimeActionStage[]{CONTROL, PRE_END, FINAL_END};
    }

    static {
        WatchRealtimeActionStage[] watchRealtimeActionStageArr$values = $values();
        $VALUES = watchRealtimeActionStageArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(watchRealtimeActionStageArr$values);
    }

    private WatchRealtimeActionStage(String str, int i) {
    }

    @NotNull
    public static EnumEntries<WatchRealtimeActionStage> getEntries() {
        return $ENTRIES;
    }

    public static WatchRealtimeActionStage valueOf(String str) {
        return (WatchRealtimeActionStage) Enum.valueOf(WatchRealtimeActionStage.class, str);
    }

    public static WatchRealtimeActionStage[] values() {
        return (WatchRealtimeActionStage[]) $VALUES.clone();
    }
}
