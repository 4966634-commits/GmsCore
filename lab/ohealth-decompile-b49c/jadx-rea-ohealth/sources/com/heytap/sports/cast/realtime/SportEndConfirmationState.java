package com.heytap.sports.cast.realtime;

import com.oplus.pantaconnect.sdk.connectionservice.lan.LanConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/sports/cast/realtime/SportEndConfirmationState;", "", "<init>", "(Ljava/lang/String;I)V", LanConstants.STATE_IDLE, "PENDING", "RESOLVING_CONTINUE", "RESOLVING_END", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportEndConfirmationState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SportEndConfirmationState[] $VALUES;
    public static final SportEndConfirmationState IDLE = new SportEndConfirmationState(LanConstants.STATE_IDLE, 0);
    public static final SportEndConfirmationState PENDING = new SportEndConfirmationState("PENDING", 1);
    public static final SportEndConfirmationState RESOLVING_CONTINUE = new SportEndConfirmationState("RESOLVING_CONTINUE", 2);
    public static final SportEndConfirmationState RESOLVING_END = new SportEndConfirmationState("RESOLVING_END", 3);

    private static final /* synthetic */ SportEndConfirmationState[] $values() {
        return new SportEndConfirmationState[]{IDLE, PENDING, RESOLVING_CONTINUE, RESOLVING_END};
    }

    static {
        SportEndConfirmationState[] sportEndConfirmationStateArr$values = $values();
        $VALUES = sportEndConfirmationStateArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(sportEndConfirmationStateArr$values);
    }

    private SportEndConfirmationState(String str, int i) {
    }

    @NotNull
    public static EnumEntries<SportEndConfirmationState> getEntries() {
        return $ENTRIES;
    }

    public static SportEndConfirmationState valueOf(String str) {
        return (SportEndConfirmationState) Enum.valueOf(SportEndConfirmationState.class, str);
    }

    public static SportEndConfirmationState[] values() {
        return (SportEndConfirmationState[]) $VALUES.clone();
    }
}
