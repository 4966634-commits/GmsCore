package com.heytap.sports.cast.manager;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/sports/cast/manager/SportCastEndState;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "WAITING_RECORD", "RECORD_READY", "RECORD_READY_NORMAL", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportCastEndState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SportCastEndState[] $VALUES;
    public static final SportCastEndState NONE = new SportCastEndState("NONE", 0);
    public static final SportCastEndState WAITING_RECORD = new SportCastEndState("WAITING_RECORD", 1);
    public static final SportCastEndState RECORD_READY = new SportCastEndState("RECORD_READY", 2);
    public static final SportCastEndState RECORD_READY_NORMAL = new SportCastEndState("RECORD_READY_NORMAL", 3);

    private static final /* synthetic */ SportCastEndState[] $values() {
        return new SportCastEndState[]{NONE, WAITING_RECORD, RECORD_READY, RECORD_READY_NORMAL};
    }

    static {
        SportCastEndState[] sportCastEndStateArr$values = $values();
        $VALUES = sportCastEndStateArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(sportCastEndStateArr$values);
    }

    private SportCastEndState(String str, int i) {
    }

    @NotNull
    public static EnumEntries<SportCastEndState> getEntries() {
        return $ENTRIES;
    }

    public static SportCastEndState valueOf(String str) {
        return (SportCastEndState) Enum.valueOf(SportCastEndState.class, str);
    }

    public static SportCastEndState[] values() {
        return (SportCastEndState[]) $VALUES.clone();
    }
}
