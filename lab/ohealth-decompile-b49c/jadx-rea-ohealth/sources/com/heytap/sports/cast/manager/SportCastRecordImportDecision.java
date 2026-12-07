package com.heytap.sports.cast.manager;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/heytap/sports/cast/manager/SportCastRecordImportDecision;", "", "<init>", "(Ljava/lang/String;I)V", "ACCEPT", "REJECT_NO_BOUND_TOKEN", "REJECT_STALE_TOKEN", "REJECT_UNMATCHED_TRANSFER", "REJECT_INVALID_END", "REJECT_ALREADY_ACCEPTED", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportCastRecordImportDecision {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SportCastRecordImportDecision[] $VALUES;
    public static final SportCastRecordImportDecision ACCEPT = new SportCastRecordImportDecision("ACCEPT", 0);
    public static final SportCastRecordImportDecision REJECT_NO_BOUND_TOKEN = new SportCastRecordImportDecision("REJECT_NO_BOUND_TOKEN", 1);
    public static final SportCastRecordImportDecision REJECT_STALE_TOKEN = new SportCastRecordImportDecision("REJECT_STALE_TOKEN", 2);
    public static final SportCastRecordImportDecision REJECT_UNMATCHED_TRANSFER = new SportCastRecordImportDecision("REJECT_UNMATCHED_TRANSFER", 3);
    public static final SportCastRecordImportDecision REJECT_INVALID_END = new SportCastRecordImportDecision("REJECT_INVALID_END", 4);
    public static final SportCastRecordImportDecision REJECT_ALREADY_ACCEPTED = new SportCastRecordImportDecision("REJECT_ALREADY_ACCEPTED", 5);

    private static final /* synthetic */ SportCastRecordImportDecision[] $values() {
        return new SportCastRecordImportDecision[]{ACCEPT, REJECT_NO_BOUND_TOKEN, REJECT_STALE_TOKEN, REJECT_UNMATCHED_TRANSFER, REJECT_INVALID_END, REJECT_ALREADY_ACCEPTED};
    }

    static {
        SportCastRecordImportDecision[] sportCastRecordImportDecisionArr$values = $values();
        $VALUES = sportCastRecordImportDecisionArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(sportCastRecordImportDecisionArr$values);
    }

    private SportCastRecordImportDecision(String str, int i) {
    }

    @NotNull
    public static EnumEntries<SportCastRecordImportDecision> getEntries() {
        return $ENTRIES;
    }

    public static SportCastRecordImportDecision valueOf(String str) {
        return (SportCastRecordImportDecision) Enum.valueOf(SportCastRecordImportDecision.class, str);
    }

    public static SportCastRecordImportDecision[] values() {
        return (SportCastRecordImportDecision[]) $VALUES.clone();
    }
}
