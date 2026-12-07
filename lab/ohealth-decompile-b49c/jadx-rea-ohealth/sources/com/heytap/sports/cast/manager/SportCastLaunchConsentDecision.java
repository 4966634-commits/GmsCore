package com.heytap.sports.cast.manager;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/sports/cast/manager/SportCastLaunchConsentDecision;", "", "<init>", "(Ljava/lang/String;I)V", "ALLOW_CAST_UI", "SHOW_PROMPT", "SUPPRESS_CAST_UI", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportCastLaunchConsentDecision {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SportCastLaunchConsentDecision[] $VALUES;
    public static final SportCastLaunchConsentDecision ALLOW_CAST_UI = new SportCastLaunchConsentDecision("ALLOW_CAST_UI", 0);
    public static final SportCastLaunchConsentDecision SHOW_PROMPT = new SportCastLaunchConsentDecision("SHOW_PROMPT", 1);
    public static final SportCastLaunchConsentDecision SUPPRESS_CAST_UI = new SportCastLaunchConsentDecision("SUPPRESS_CAST_UI", 2);

    private static final /* synthetic */ SportCastLaunchConsentDecision[] $values() {
        return new SportCastLaunchConsentDecision[]{ALLOW_CAST_UI, SHOW_PROMPT, SUPPRESS_CAST_UI};
    }

    static {
        SportCastLaunchConsentDecision[] sportCastLaunchConsentDecisionArr$values = $values();
        $VALUES = sportCastLaunchConsentDecisionArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(sportCastLaunchConsentDecisionArr$values);
    }

    private SportCastLaunchConsentDecision(String str, int i) {
    }

    @NotNull
    public static EnumEntries<SportCastLaunchConsentDecision> getEntries() {
        return $ENTRIES;
    }

    public static SportCastLaunchConsentDecision valueOf(String str) {
        return (SportCastLaunchConsentDecision) Enum.valueOf(SportCastLaunchConsentDecision.class, str);
    }

    public static SportCastLaunchConsentDecision[] values() {
        return (SportCastLaunchConsentDecision[]) $VALUES.clone();
    }
}
