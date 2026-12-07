package com.heytap.sports.cast.manager;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/sports/cast/manager/SportCastScreenPowerState;", "", "<init>", "(Ljava/lang/String;I)V", "AOD", "OFF", "ON", "OTHER", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportCastScreenPowerState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SportCastScreenPowerState[] $VALUES;
    public static final SportCastScreenPowerState AOD = new SportCastScreenPowerState("AOD", 0);
    public static final SportCastScreenPowerState OFF = new SportCastScreenPowerState("OFF", 1);
    public static final SportCastScreenPowerState ON = new SportCastScreenPowerState("ON", 2);
    public static final SportCastScreenPowerState OTHER = new SportCastScreenPowerState("OTHER", 3);

    private static final /* synthetic */ SportCastScreenPowerState[] $values() {
        return new SportCastScreenPowerState[]{AOD, OFF, ON, OTHER};
    }

    static {
        SportCastScreenPowerState[] sportCastScreenPowerStateArr$values = $values();
        $VALUES = sportCastScreenPowerStateArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(sportCastScreenPowerStateArr$values);
    }

    private SportCastScreenPowerState(String str, int i) {
    }

    @NotNull
    public static EnumEntries<SportCastScreenPowerState> getEntries() {
        return $ENTRIES;
    }

    public static SportCastScreenPowerState valueOf(String str) {
        return (SportCastScreenPowerState) Enum.valueOf(SportCastScreenPowerState.class, str);
    }

    public static SportCastScreenPowerState[] values() {
        return (SportCastScreenPowerState[]) $VALUES.clone();
    }
}
