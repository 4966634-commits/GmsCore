package com.heytap.sports.cast.realtime;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/sports/cast/realtime/SportCastVisualTheme;", "", "<init>", "(Ljava/lang/String;I)V", "SYSTEM", "LIGHT", "DARK", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportCastVisualTheme {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SportCastVisualTheme[] $VALUES;
    public static final SportCastVisualTheme SYSTEM = new SportCastVisualTheme("SYSTEM", 0);
    public static final SportCastVisualTheme LIGHT = new SportCastVisualTheme("LIGHT", 1);
    public static final SportCastVisualTheme DARK = new SportCastVisualTheme("DARK", 2);

    private static final /* synthetic */ SportCastVisualTheme[] $values() {
        return new SportCastVisualTheme[]{SYSTEM, LIGHT, DARK};
    }

    static {
        SportCastVisualTheme[] sportCastVisualThemeArr$values = $values();
        $VALUES = sportCastVisualThemeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(sportCastVisualThemeArr$values);
    }

    private SportCastVisualTheme(String str, int i) {
    }

    @NotNull
    public static EnumEntries<SportCastVisualTheme> getEntries() {
        return $ENTRIES;
    }

    public static SportCastVisualTheme valueOf(String str) {
        return (SportCastVisualTheme) Enum.valueOf(SportCastVisualTheme.class, str);
    }

    public static SportCastVisualTheme[] values() {
        return (SportCastVisualTheme[]) $VALUES.clone();
    }
}
