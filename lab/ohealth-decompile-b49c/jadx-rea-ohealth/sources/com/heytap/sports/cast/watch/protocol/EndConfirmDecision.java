package com.heytap.sports.cast.watch.protocol;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/sports/cast/watch/protocol/EndConfirmDecision;", "", "<init>", "(Ljava/lang/String;I)V", "CONTINUE", "END_WITHOUT_SAVE", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class EndConfirmDecision {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EndConfirmDecision[] $VALUES;
    public static final EndConfirmDecision CONTINUE = new EndConfirmDecision("CONTINUE", 0);
    public static final EndConfirmDecision END_WITHOUT_SAVE = new EndConfirmDecision("END_WITHOUT_SAVE", 1);

    private static final /* synthetic */ EndConfirmDecision[] $values() {
        return new EndConfirmDecision[]{CONTINUE, END_WITHOUT_SAVE};
    }

    static {
        EndConfirmDecision[] endConfirmDecisionArr$values = $values();
        $VALUES = endConfirmDecisionArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(endConfirmDecisionArr$values);
    }

    private EndConfirmDecision(String str, int i) {
    }

    @NotNull
    public static EnumEntries<EndConfirmDecision> getEntries() {
        return $ENTRIES;
    }

    public static EndConfirmDecision valueOf(String str) {
        return (EndConfirmDecision) Enum.valueOf(EndConfirmDecision.class, str);
    }

    public static EndConfirmDecision[] values() {
        return (EndConfirmDecision[]) $VALUES.clone();
    }
}
