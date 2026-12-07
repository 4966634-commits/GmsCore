package com.heytap.sports.cast.floatwindow;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/sports/cast/floatwindow/FloatWindowPositionMode;", "", "prefRatioX", "", "prefRatioY", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getPrefRatioX", "()Ljava/lang/String;", "getPrefRatioY", "DESKTOP", "COURSE_VIDEO", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class FloatWindowPositionMode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FloatWindowPositionMode[] $VALUES;

    @NotNull
    private final String prefRatioX;

    @NotNull
    private final String prefRatioY;
    public static final FloatWindowPositionMode DESKTOP = new FloatWindowPositionMode("DESKTOP", 0, "pref_float_window_ratio_x", "pref_float_window_ratio_y");
    public static final FloatWindowPositionMode COURSE_VIDEO = new FloatWindowPositionMode("COURSE_VIDEO", 1, "pref_float_window_course_ratio_x", "pref_float_window_course_ratio_y");

    private static final /* synthetic */ FloatWindowPositionMode[] $values() {
        return new FloatWindowPositionMode[]{DESKTOP, COURSE_VIDEO};
    }

    static {
        FloatWindowPositionMode[] floatWindowPositionModeArr$values = $values();
        $VALUES = floatWindowPositionModeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(floatWindowPositionModeArr$values);
    }

    private FloatWindowPositionMode(String str, int i, String str2, String str3) {
        this.prefRatioX = str2;
        this.prefRatioY = str3;
    }

    @NotNull
    public static EnumEntries<FloatWindowPositionMode> getEntries() {
        return $ENTRIES;
    }

    public static FloatWindowPositionMode valueOf(String str) {
        return (FloatWindowPositionMode) Enum.valueOf(FloatWindowPositionMode.class, str);
    }

    public static FloatWindowPositionMode[] values() {
        return (FloatWindowPositionMode[]) $VALUES.clone();
    }

    @NotNull
    public final String getPrefRatioX() {
        return this.prefRatioX;
    }

    @NotNull
    public final String getPrefRatioY() {
        return this.prefRatioY;
    }
}
