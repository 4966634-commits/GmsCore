package com.heytap.sports.cast.watch.course;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/sports/cast/watch/course/CourseProjectionTransportStopAction;", "", "<init>", "(Ljava/lang/String;I)V", "STOP_LOCAL_DISPLAY", "REJECT", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class CourseProjectionTransportStopAction {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CourseProjectionTransportStopAction[] $VALUES;
    public static final CourseProjectionTransportStopAction STOP_LOCAL_DISPLAY = new CourseProjectionTransportStopAction("STOP_LOCAL_DISPLAY", 0);
    public static final CourseProjectionTransportStopAction REJECT = new CourseProjectionTransportStopAction("REJECT", 1);

    private static final /* synthetic */ CourseProjectionTransportStopAction[] $values() {
        return new CourseProjectionTransportStopAction[]{STOP_LOCAL_DISPLAY, REJECT};
    }

    static {
        CourseProjectionTransportStopAction[] courseProjectionTransportStopActionArr$values = $values();
        $VALUES = courseProjectionTransportStopActionArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(courseProjectionTransportStopActionArr$values);
    }

    private CourseProjectionTransportStopAction(String str, int i) {
    }

    @NotNull
    public static EnumEntries<CourseProjectionTransportStopAction> getEntries() {
        return $ENTRIES;
    }

    public static CourseProjectionTransportStopAction valueOf(String str) {
        return (CourseProjectionTransportStopAction) Enum.valueOf(CourseProjectionTransportStopAction.class, str);
    }

    public static CourseProjectionTransportStopAction[] values() {
        return (CourseProjectionTransportStopAction[]) $VALUES.clone();
    }
}
