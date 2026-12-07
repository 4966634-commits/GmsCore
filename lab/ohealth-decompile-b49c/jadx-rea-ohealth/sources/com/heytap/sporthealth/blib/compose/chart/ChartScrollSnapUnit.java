package com.heytap.sporthealth.blib.compose.chart;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/heytap/sporthealth/blib/compose/chart/ChartScrollSnapUnit;", "", "<init>", "(Ljava/lang/String;I)V", "MILLISECOND", "SECOND", "MINUTE", "HOUR", "DAY", "MONTH", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ChartScrollSnapUnit {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ChartScrollSnapUnit[] $VALUES;
    public static final ChartScrollSnapUnit MILLISECOND = new ChartScrollSnapUnit("MILLISECOND", 0);
    public static final ChartScrollSnapUnit SECOND = new ChartScrollSnapUnit("SECOND", 1);
    public static final ChartScrollSnapUnit MINUTE = new ChartScrollSnapUnit("MINUTE", 2);
    public static final ChartScrollSnapUnit HOUR = new ChartScrollSnapUnit("HOUR", 3);
    public static final ChartScrollSnapUnit DAY = new ChartScrollSnapUnit("DAY", 4);
    public static final ChartScrollSnapUnit MONTH = new ChartScrollSnapUnit("MONTH", 5);

    private static final /* synthetic */ ChartScrollSnapUnit[] $values() {
        return new ChartScrollSnapUnit[]{MILLISECOND, SECOND, MINUTE, HOUR, DAY, MONTH};
    }

    static {
        ChartScrollSnapUnit[] chartScrollSnapUnitArr$values = $values();
        $VALUES = chartScrollSnapUnitArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(chartScrollSnapUnitArr$values);
    }

    private ChartScrollSnapUnit(String str, int i) {
    }

    @NotNull
    public static EnumEntries<ChartScrollSnapUnit> getEntries() {
        return $ENTRIES;
    }

    public static ChartScrollSnapUnit valueOf(String str) {
        return (ChartScrollSnapUnit) Enum.valueOf(ChartScrollSnapUnit.class, str);
    }

    public static ChartScrollSnapUnit[] values() {
        return (ChartScrollSnapUnit[]) $VALUES.clone();
    }
}
