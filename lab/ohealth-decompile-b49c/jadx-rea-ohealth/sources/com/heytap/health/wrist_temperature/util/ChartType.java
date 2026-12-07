package com.heytap.health.wrist_temperature.util;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/health/wrist_temperature/util/ChartType;", "", "<init>", "(Ljava/lang/String;I)V", "DAY", "WEEK", "MONTH", "YEAR", "wrist_temperature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class ChartType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ChartType[] $VALUES;
    public static final ChartType DAY = new ChartType("DAY", 0);
    public static final ChartType WEEK = new ChartType("WEEK", 1);
    public static final ChartType MONTH = new ChartType("MONTH", 2);
    public static final ChartType YEAR = new ChartType("YEAR", 3);

    private static final /* synthetic */ ChartType[] $values() {
        return new ChartType[]{DAY, WEEK, MONTH, YEAR};
    }

    static {
        ChartType[] chartTypeArr$values = $values();
        $VALUES = chartTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(chartTypeArr$values);
    }

    private ChartType(String str, int i) {
    }

    @NotNull
    public static EnumEntries<ChartType> getEntries() {
        return $ENTRIES;
    }

    public static ChartType valueOf(String str) {
        return (ChartType) Enum.valueOf(ChartType.class, str);
    }

    public static ChartType[] values() {
        return (ChartType[]) $VALUES.clone();
    }
}
