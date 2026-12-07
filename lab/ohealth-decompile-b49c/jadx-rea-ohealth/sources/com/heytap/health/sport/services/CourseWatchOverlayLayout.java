package com.heytap.health.sport.services;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/health/sport/services/CourseWatchOverlayLayout;", "", "<init>", "(Ljava/lang/String;I)V", "HEART_ONLY", "FAT_BURN_FULL", "sport_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class CourseWatchOverlayLayout {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CourseWatchOverlayLayout[] $VALUES;
    public static final CourseWatchOverlayLayout HEART_ONLY = new CourseWatchOverlayLayout("HEART_ONLY", 0);
    public static final CourseWatchOverlayLayout FAT_BURN_FULL = new CourseWatchOverlayLayout("FAT_BURN_FULL", 1);

    private static final /* synthetic */ CourseWatchOverlayLayout[] $values() {
        return new CourseWatchOverlayLayout[]{HEART_ONLY, FAT_BURN_FULL};
    }

    static {
        CourseWatchOverlayLayout[] courseWatchOverlayLayoutArr$values = $values();
        $VALUES = courseWatchOverlayLayoutArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(courseWatchOverlayLayoutArr$values);
    }

    private CourseWatchOverlayLayout(String str, int i) {
    }

    @NotNull
    public static EnumEntries<CourseWatchOverlayLayout> getEntries() {
        return $ENTRIES;
    }

    public static CourseWatchOverlayLayout valueOf(String str) {
        return (CourseWatchOverlayLayout) Enum.valueOf(CourseWatchOverlayLayout.class, str);
    }

    public static CourseWatchOverlayLayout[] values() {
        return (CourseWatchOverlayLayout[]) $VALUES.clone();
    }
}
