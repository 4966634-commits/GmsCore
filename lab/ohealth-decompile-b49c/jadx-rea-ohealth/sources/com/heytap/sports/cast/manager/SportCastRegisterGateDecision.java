package com.heytap.sports.cast.manager;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/heytap/sports/cast/manager/SportCastRegisterGateDecision;", "", "<init>", "(Ljava/lang/String;I)V", "REGISTER_NOW", "SHOW_FOREGROUND_DIALOG", "SHOW_BACKGROUND_PROMPT", "SUPPRESS", "WAIT", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportCastRegisterGateDecision {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SportCastRegisterGateDecision[] $VALUES;
    public static final SportCastRegisterGateDecision REGISTER_NOW = new SportCastRegisterGateDecision("REGISTER_NOW", 0);
    public static final SportCastRegisterGateDecision SHOW_FOREGROUND_DIALOG = new SportCastRegisterGateDecision("SHOW_FOREGROUND_DIALOG", 1);
    public static final SportCastRegisterGateDecision SHOW_BACKGROUND_PROMPT = new SportCastRegisterGateDecision("SHOW_BACKGROUND_PROMPT", 2);
    public static final SportCastRegisterGateDecision SUPPRESS = new SportCastRegisterGateDecision("SUPPRESS", 3);
    public static final SportCastRegisterGateDecision WAIT = new SportCastRegisterGateDecision("WAIT", 4);

    private static final /* synthetic */ SportCastRegisterGateDecision[] $values() {
        return new SportCastRegisterGateDecision[]{REGISTER_NOW, SHOW_FOREGROUND_DIALOG, SHOW_BACKGROUND_PROMPT, SUPPRESS, WAIT};
    }

    static {
        SportCastRegisterGateDecision[] sportCastRegisterGateDecisionArr$values = $values();
        $VALUES = sportCastRegisterGateDecisionArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(sportCastRegisterGateDecisionArr$values);
    }

    private SportCastRegisterGateDecision(String str, int i) {
    }

    @NotNull
    public static EnumEntries<SportCastRegisterGateDecision> getEntries() {
        return $ENTRIES;
    }

    public static SportCastRegisterGateDecision valueOf(String str) {
        return (SportCastRegisterGateDecision) Enum.valueOf(SportCastRegisterGateDecision.class, str);
    }

    public static SportCastRegisterGateDecision[] values() {
        return (SportCastRegisterGateDecision[]) $VALUES.clone();
    }
}
