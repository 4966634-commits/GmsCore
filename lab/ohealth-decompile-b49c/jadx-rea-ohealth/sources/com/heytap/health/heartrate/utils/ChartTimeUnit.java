package com.heytap.health.heartrate.utils;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/health/heartrate/utils/ChartTimeUnit;", "", "timeUnit", "", "<init>", "(Ljava/lang/String;II)V", "getTimeUnit", "()I", "WEEK", "MONTH", "YEAR", "DAY", "heartrate_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ChartTimeUnit {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ChartTimeUnit[] $VALUES;
    private final int timeUnit;
    public static final ChartTimeUnit WEEK = new ChartTimeUnit("WEEK", 0, 0);
    public static final ChartTimeUnit MONTH = new ChartTimeUnit("MONTH", 1, 1);
    public static final ChartTimeUnit YEAR = new ChartTimeUnit("YEAR", 2, 2);
    public static final ChartTimeUnit DAY = new ChartTimeUnit("DAY", 3, 3);

    private static final /* synthetic */ ChartTimeUnit[] $values() {
        return new ChartTimeUnit[]{WEEK, MONTH, YEAR, DAY};
    }

    static {
        ChartTimeUnit[] chartTimeUnitArr$values = $values();
        $VALUES = chartTimeUnitArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(chartTimeUnitArr$values);
    }

    private ChartTimeUnit(String str, int i, int i2) {
        this.timeUnit = i2;
    }

    @NotNull
    public static EnumEntries<ChartTimeUnit> getEntries() {
        return $ENTRIES;
    }

    public static ChartTimeUnit valueOf(String str) {
        return (ChartTimeUnit) Enum.valueOf(ChartTimeUnit.class, str);
    }

    public static ChartTimeUnit[] values() {
        return (ChartTimeUnit[]) $VALUES.clone();
    }

    public final int getTimeUnit() {
        return this.timeUnit;
    }
}
