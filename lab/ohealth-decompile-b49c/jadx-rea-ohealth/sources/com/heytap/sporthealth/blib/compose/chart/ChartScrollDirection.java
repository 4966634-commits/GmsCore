package com.heytap.sporthealth.blib.compose.chart;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/sporthealth/blib/compose/chart/ChartScrollDirection;", "", "<init>", "(Ljava/lang/String;I)V", "NORMAL", "FORWARD", "BACKWARD", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ChartScrollDirection {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ChartScrollDirection[] $VALUES;
    public static final ChartScrollDirection NORMAL = new ChartScrollDirection("NORMAL", 0);
    public static final ChartScrollDirection FORWARD = new ChartScrollDirection("FORWARD", 1);
    public static final ChartScrollDirection BACKWARD = new ChartScrollDirection("BACKWARD", 2);

    private static final /* synthetic */ ChartScrollDirection[] $values() {
        return new ChartScrollDirection[]{NORMAL, FORWARD, BACKWARD};
    }

    static {
        ChartScrollDirection[] chartScrollDirectionArr$values = $values();
        $VALUES = chartScrollDirectionArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(chartScrollDirectionArr$values);
    }

    private ChartScrollDirection(String str, int i) {
    }

    @NotNull
    public static EnumEntries<ChartScrollDirection> getEntries() {
        return $ENTRIES;
    }

    public static ChartScrollDirection valueOf(String str) {
        return (ChartScrollDirection) Enum.valueOf(ChartScrollDirection.class, str);
    }

    public static ChartScrollDirection[] values() {
        return (ChartScrollDirection[]) $VALUES.clone();
    }
}
