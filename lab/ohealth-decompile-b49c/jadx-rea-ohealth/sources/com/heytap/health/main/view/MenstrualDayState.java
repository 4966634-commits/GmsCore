package com.heytap.health.main.view;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/main/view/MenstrualDayState;", "", "<init>", "(Ljava/lang/String;I)V", "None", "Period", "PredictPeriod", "Ovulation", "OvulationDay", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class MenstrualDayState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MenstrualDayState[] $VALUES;
    public static final MenstrualDayState None = new MenstrualDayState("None", 0);
    public static final MenstrualDayState Period = new MenstrualDayState("Period", 1);
    public static final MenstrualDayState PredictPeriod = new MenstrualDayState("PredictPeriod", 2);
    public static final MenstrualDayState Ovulation = new MenstrualDayState("Ovulation", 3);
    public static final MenstrualDayState OvulationDay = new MenstrualDayState("OvulationDay", 4);

    private static final /* synthetic */ MenstrualDayState[] $values() {
        return new MenstrualDayState[]{None, Period, PredictPeriod, Ovulation, OvulationDay};
    }

    static {
        MenstrualDayState[] menstrualDayStateArr$values = $values();
        $VALUES = menstrualDayStateArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(menstrualDayStateArr$values);
    }

    private MenstrualDayState(String str, int i) {
    }

    @NotNull
    public static EnumEntries<MenstrualDayState> getEntries() {
        return $ENTRIES;
    }

    public static MenstrualDayState valueOf(String str) {
        return (MenstrualDayState) Enum.valueOf(MenstrualDayState.class, str);
    }

    public static MenstrualDayState[] values() {
        return (MenstrualDayState[]) $VALUES.clone();
    }
}
