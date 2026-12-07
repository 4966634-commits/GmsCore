package com.heytap.sports.cast.course;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/sports/cast/course/CourseFloatWindowPermissionBlockReason;", "", "<init>", "(Ljava/lang/String;I)V", "SYSTEM_OVERLAY_PERMISSION", "SPORT_TRACK_FLOAT_WINDOW_SWITCH", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class CourseFloatWindowPermissionBlockReason {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CourseFloatWindowPermissionBlockReason[] $VALUES;
    public static final CourseFloatWindowPermissionBlockReason SYSTEM_OVERLAY_PERMISSION = new CourseFloatWindowPermissionBlockReason("SYSTEM_OVERLAY_PERMISSION", 0);
    public static final CourseFloatWindowPermissionBlockReason SPORT_TRACK_FLOAT_WINDOW_SWITCH = new CourseFloatWindowPermissionBlockReason("SPORT_TRACK_FLOAT_WINDOW_SWITCH", 1);

    private static final /* synthetic */ CourseFloatWindowPermissionBlockReason[] $values() {
        return new CourseFloatWindowPermissionBlockReason[]{SYSTEM_OVERLAY_PERMISSION, SPORT_TRACK_FLOAT_WINDOW_SWITCH};
    }

    static {
        CourseFloatWindowPermissionBlockReason[] courseFloatWindowPermissionBlockReasonArr$values = $values();
        $VALUES = courseFloatWindowPermissionBlockReasonArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(courseFloatWindowPermissionBlockReasonArr$values);
    }

    private CourseFloatWindowPermissionBlockReason(String str, int i) {
    }

    @NotNull
    public static EnumEntries<CourseFloatWindowPermissionBlockReason> getEntries() {
        return $ENTRIES;
    }

    public static CourseFloatWindowPermissionBlockReason valueOf(String str) {
        return (CourseFloatWindowPermissionBlockReason) Enum.valueOf(CourseFloatWindowPermissionBlockReason.class, str);
    }

    public static CourseFloatWindowPermissionBlockReason[] values() {
        return (CourseFloatWindowPermissionBlockReason[]) $VALUES.clone();
    }
}
