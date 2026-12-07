package com.heytap.health.sport.services;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/health/sport/services/CourseProjectionSurfaceMode;", "", "<init>", "(Ljava/lang/String;I)V", "FLOAT", "INLINE", "sport_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class CourseProjectionSurfaceMode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CourseProjectionSurfaceMode[] $VALUES;
    public static final CourseProjectionSurfaceMode FLOAT = new CourseProjectionSurfaceMode("FLOAT", 0);
    public static final CourseProjectionSurfaceMode INLINE = new CourseProjectionSurfaceMode("INLINE", 1);

    private static final /* synthetic */ CourseProjectionSurfaceMode[] $values() {
        return new CourseProjectionSurfaceMode[]{FLOAT, INLINE};
    }

    static {
        CourseProjectionSurfaceMode[] courseProjectionSurfaceModeArr$values = $values();
        $VALUES = courseProjectionSurfaceModeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(courseProjectionSurfaceModeArr$values);
    }

    private CourseProjectionSurfaceMode(String str, int i) {
    }

    @NotNull
    public static EnumEntries<CourseProjectionSurfaceMode> getEntries() {
        return $ENTRIES;
    }

    public static CourseProjectionSurfaceMode valueOf(String str) {
        return (CourseProjectionSurfaceMode) Enum.valueOf(CourseProjectionSurfaceMode.class, str);
    }

    public static CourseProjectionSurfaceMode[] values() {
        return (CourseProjectionSurfaceMode[]) $VALUES.clone();
    }
}
