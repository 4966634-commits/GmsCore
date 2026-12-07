package com.heytap.sports.cast.manager;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/sports/cast/manager/SportCastRegistrationDecision;", "", "<init>", "(Ljava/lang/String;I)V", "REGISTER", "SKIP_ALREADY_REGISTERED", "SKIP_LOCALLY_STOPPED", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportCastRegistrationDecision {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SportCastRegistrationDecision[] $VALUES;
    public static final SportCastRegistrationDecision REGISTER = new SportCastRegistrationDecision("REGISTER", 0);
    public static final SportCastRegistrationDecision SKIP_ALREADY_REGISTERED = new SportCastRegistrationDecision("SKIP_ALREADY_REGISTERED", 1);
    public static final SportCastRegistrationDecision SKIP_LOCALLY_STOPPED = new SportCastRegistrationDecision("SKIP_LOCALLY_STOPPED", 2);

    private static final /* synthetic */ SportCastRegistrationDecision[] $values() {
        return new SportCastRegistrationDecision[]{REGISTER, SKIP_ALREADY_REGISTERED, SKIP_LOCALLY_STOPPED};
    }

    static {
        SportCastRegistrationDecision[] sportCastRegistrationDecisionArr$values = $values();
        $VALUES = sportCastRegistrationDecisionArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(sportCastRegistrationDecisionArr$values);
    }

    private SportCastRegistrationDecision(String str, int i) {
    }

    @NotNull
    public static EnumEntries<SportCastRegistrationDecision> getEntries() {
        return $ENTRIES;
    }

    public static SportCastRegistrationDecision valueOf(String str) {
        return (SportCastRegistrationDecision) Enum.valueOf(SportCastRegistrationDecision.class, str);
    }

    public static SportCastRegistrationDecision[] values() {
        return (SportCastRegistrationDecision[]) $VALUES.clone();
    }
}
