package com.heytap.health.base.router;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/health/base/router/TemperatureUnit;", "", "<init>", "(Ljava/lang/String;I)V", "CELSIUS", "FAHRENHEIT", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class TemperatureUnit {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TemperatureUnit[] $VALUES;
    public static final TemperatureUnit CELSIUS = new TemperatureUnit("CELSIUS", 0);
    public static final TemperatureUnit FAHRENHEIT = new TemperatureUnit("FAHRENHEIT", 1);

    private static final /* synthetic */ TemperatureUnit[] $values() {
        return new TemperatureUnit[]{CELSIUS, FAHRENHEIT};
    }

    static {
        TemperatureUnit[] temperatureUnitArr$values = $values();
        $VALUES = temperatureUnitArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(temperatureUnitArr$values);
    }

    private TemperatureUnit(String str, int i) {
    }

    @NotNull
    public static EnumEntries<TemperatureUnit> getEntries() {
        return $ENTRIES;
    }

    public static TemperatureUnit valueOf(String str) {
        return (TemperatureUnit) Enum.valueOf(TemperatureUnit.class, str);
    }

    public static TemperatureUnit[] values() {
        return (TemperatureUnit[]) $VALUES.clone();
    }
}
