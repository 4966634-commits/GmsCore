package com.heytap.sports.cast.floatwindow;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/sports/cast/floatwindow/FloatWindowMode;", "", "<init>", "(Ljava/lang/String;I)V", "VIDEO_FG", "DESKTOP", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class FloatWindowMode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FloatWindowMode[] $VALUES;
    public static final FloatWindowMode VIDEO_FG = new FloatWindowMode("VIDEO_FG", 0);
    public static final FloatWindowMode DESKTOP = new FloatWindowMode("DESKTOP", 1);

    private static final /* synthetic */ FloatWindowMode[] $values() {
        return new FloatWindowMode[]{VIDEO_FG, DESKTOP};
    }

    static {
        FloatWindowMode[] floatWindowModeArr$values = $values();
        $VALUES = floatWindowModeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(floatWindowModeArr$values);
    }

    private FloatWindowMode(String str, int i) {
    }

    @NotNull
    public static EnumEntries<FloatWindowMode> getEntries() {
        return $ENTRIES;
    }

    public static FloatWindowMode valueOf(String str) {
        return (FloatWindowMode) Enum.valueOf(FloatWindowMode.class, str);
    }

    public static FloatWindowMode[] values() {
        return (FloatWindowMode[]) $VALUES.clone();
    }
}
