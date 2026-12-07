package com.heytap.sports.cast.watch.reverse;

import com.oplus.pantaconnect.sdk.connectionservice.lan.LanConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/sports/cast/watch/reverse/ReverseStartState;", "", "<init>", "(Ljava/lang/String;I)V", LanConstants.STATE_IDLE, "WAITING_SESSION_START", "STARTED", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ReverseStartState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ReverseStartState[] $VALUES;
    public static final ReverseStartState IDLE = new ReverseStartState(LanConstants.STATE_IDLE, 0);
    public static final ReverseStartState WAITING_SESSION_START = new ReverseStartState("WAITING_SESSION_START", 1);
    public static final ReverseStartState STARTED = new ReverseStartState("STARTED", 2);

    private static final /* synthetic */ ReverseStartState[] $values() {
        return new ReverseStartState[]{IDLE, WAITING_SESSION_START, STARTED};
    }

    static {
        ReverseStartState[] reverseStartStateArr$values = $values();
        $VALUES = reverseStartStateArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(reverseStartStateArr$values);
    }

    private ReverseStartState(String str, int i) {
    }

    @NotNull
    public static EnumEntries<ReverseStartState> getEntries() {
        return $ENTRIES;
    }

    public static ReverseStartState valueOf(String str) {
        return (ReverseStartState) Enum.valueOf(ReverseStartState.class, str);
    }

    public static ReverseStartState[] values() {
        return (ReverseStartState[]) $VALUES.clone();
    }
}
