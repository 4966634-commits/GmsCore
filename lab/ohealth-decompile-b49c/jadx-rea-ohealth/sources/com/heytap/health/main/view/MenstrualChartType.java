package com.heytap.health.main.view;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/main/view/MenstrualChartType;", "", "<init>", "(Ljava/lang/String;I)V", "MENSTRUATION", "PREDICT", "OVULATION", "OVULATION_DAY", "EMPTY", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class MenstrualChartType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MenstrualChartType[] $VALUES;
    public static final MenstrualChartType MENSTRUATION = new MenstrualChartType("MENSTRUATION", 0);
    public static final MenstrualChartType PREDICT = new MenstrualChartType("PREDICT", 1);
    public static final MenstrualChartType OVULATION = new MenstrualChartType("OVULATION", 2);
    public static final MenstrualChartType OVULATION_DAY = new MenstrualChartType("OVULATION_DAY", 3);
    public static final MenstrualChartType EMPTY = new MenstrualChartType("EMPTY", 4);

    private static final /* synthetic */ MenstrualChartType[] $values() {
        return new MenstrualChartType[]{MENSTRUATION, PREDICT, OVULATION, OVULATION_DAY, EMPTY};
    }

    static {
        MenstrualChartType[] menstrualChartTypeArr$values = $values();
        $VALUES = menstrualChartTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(menstrualChartTypeArr$values);
    }

    private MenstrualChartType(String str, int i) {
    }

    @NotNull
    public static EnumEntries<MenstrualChartType> getEntries() {
        return $ENTRIES;
    }

    public static MenstrualChartType valueOf(String str) {
        return (MenstrualChartType) Enum.valueOf(MenstrualChartType.class, str);
    }

    public static MenstrualChartType[] values() {
        return (MenstrualChartType[]) $VALUES.clone();
    }
}
