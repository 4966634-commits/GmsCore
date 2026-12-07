package com.heytap.sports.cast.manager;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/sports/cast/manager/SportCastDisplayMode;", "", "<init>", "(Ljava/lang/String;I)V", "NOTIFICATION", "FLOAT_WINDOW", "FLUID_CLOUD", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportCastDisplayMode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SportCastDisplayMode[] $VALUES;
    public static final SportCastDisplayMode NOTIFICATION = new SportCastDisplayMode("NOTIFICATION", 0);
    public static final SportCastDisplayMode FLOAT_WINDOW = new SportCastDisplayMode("FLOAT_WINDOW", 1);
    public static final SportCastDisplayMode FLUID_CLOUD = new SportCastDisplayMode("FLUID_CLOUD", 2);

    private static final /* synthetic */ SportCastDisplayMode[] $values() {
        return new SportCastDisplayMode[]{NOTIFICATION, FLOAT_WINDOW, FLUID_CLOUD};
    }

    static {
        SportCastDisplayMode[] sportCastDisplayModeArr$values = $values();
        $VALUES = sportCastDisplayModeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(sportCastDisplayModeArr$values);
    }

    private SportCastDisplayMode(String str, int i) {
    }

    @NotNull
    public static EnumEntries<SportCastDisplayMode> getEntries() {
        return $ENTRIES;
    }

    public static SportCastDisplayMode valueOf(String str) {
        return (SportCastDisplayMode) Enum.valueOf(SportCastDisplayMode.class, str);
    }

    public static SportCastDisplayMode[] values() {
        return (SportCastDisplayMode[]) $VALUES.clone();
    }
}
