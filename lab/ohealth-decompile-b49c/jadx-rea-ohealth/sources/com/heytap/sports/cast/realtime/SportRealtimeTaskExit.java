package com.heytap.sports.cast.realtime;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/sports/cast/realtime/SportRealtimeTaskExit;", "", "<init>", "(Ljava/lang/String;I)V", "RemoveFromRecents", "FinishOnly", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportRealtimeTaskExit {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SportRealtimeTaskExit[] $VALUES;
    public static final SportRealtimeTaskExit RemoveFromRecents = new SportRealtimeTaskExit("RemoveFromRecents", 0);
    public static final SportRealtimeTaskExit FinishOnly = new SportRealtimeTaskExit("FinishOnly", 1);

    private static final /* synthetic */ SportRealtimeTaskExit[] $values() {
        return new SportRealtimeTaskExit[]{RemoveFromRecents, FinishOnly};
    }

    static {
        SportRealtimeTaskExit[] sportRealtimeTaskExitArr$values = $values();
        $VALUES = sportRealtimeTaskExitArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(sportRealtimeTaskExitArr$values);
    }

    private SportRealtimeTaskExit(String str, int i) {
    }

    @NotNull
    public static EnumEntries<SportRealtimeTaskExit> getEntries() {
        return $ENTRIES;
    }

    public static SportRealtimeTaskExit valueOf(String str) {
        return (SportRealtimeTaskExit) Enum.valueOf(SportRealtimeTaskExit.class, str);
    }

    public static SportRealtimeTaskExit[] values() {
        return (SportRealtimeTaskExit[]) $VALUES.clone();
    }
}
