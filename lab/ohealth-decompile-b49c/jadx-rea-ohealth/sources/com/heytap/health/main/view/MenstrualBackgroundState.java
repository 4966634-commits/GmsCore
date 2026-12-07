package com.heytap.health.main.view;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/health/main/view/MenstrualBackgroundState;", "", "<init>", "(Ljava/lang/String;I)V", "None", "Period", "PredictPeriod", "Ovulation", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class MenstrualBackgroundState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MenstrualBackgroundState[] $VALUES;
    public static final MenstrualBackgroundState None = new MenstrualBackgroundState("None", 0);
    public static final MenstrualBackgroundState Period = new MenstrualBackgroundState("Period", 1);
    public static final MenstrualBackgroundState PredictPeriod = new MenstrualBackgroundState("PredictPeriod", 2);
    public static final MenstrualBackgroundState Ovulation = new MenstrualBackgroundState("Ovulation", 3);

    private static final /* synthetic */ MenstrualBackgroundState[] $values() {
        return new MenstrualBackgroundState[]{None, Period, PredictPeriod, Ovulation};
    }

    static {
        MenstrualBackgroundState[] menstrualBackgroundStateArr$values = $values();
        $VALUES = menstrualBackgroundStateArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(menstrualBackgroundStateArr$values);
    }

    private MenstrualBackgroundState(String str, int i) {
    }

    @NotNull
    public static EnumEntries<MenstrualBackgroundState> getEntries() {
        return $ENTRIES;
    }

    public static MenstrualBackgroundState valueOf(String str) {
        return (MenstrualBackgroundState) Enum.valueOf(MenstrualBackgroundState.class, str);
    }

    public static MenstrualBackgroundState[] values() {
        return (MenstrualBackgroundState[]) $VALUES.clone();
    }
}
