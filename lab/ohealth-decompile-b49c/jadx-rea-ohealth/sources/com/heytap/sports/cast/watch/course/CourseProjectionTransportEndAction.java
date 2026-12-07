package com.heytap.sports.cast.watch.course;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/sports/cast/watch/course/CourseProjectionTransportEndAction;", "", "<init>", "(Ljava/lang/String;I)V", "END_WATCH_SPORT", "REJECT", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class CourseProjectionTransportEndAction {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CourseProjectionTransportEndAction[] $VALUES;
    public static final CourseProjectionTransportEndAction END_WATCH_SPORT = new CourseProjectionTransportEndAction("END_WATCH_SPORT", 0);
    public static final CourseProjectionTransportEndAction REJECT = new CourseProjectionTransportEndAction("REJECT", 1);

    private static final /* synthetic */ CourseProjectionTransportEndAction[] $values() {
        return new CourseProjectionTransportEndAction[]{END_WATCH_SPORT, REJECT};
    }

    static {
        CourseProjectionTransportEndAction[] courseProjectionTransportEndActionArr$values = $values();
        $VALUES = courseProjectionTransportEndActionArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(courseProjectionTransportEndActionArr$values);
    }

    private CourseProjectionTransportEndAction(String str, int i) {
    }

    @NotNull
    public static EnumEntries<CourseProjectionTransportEndAction> getEntries() {
        return $ENTRIES;
    }

    public static CourseProjectionTransportEndAction valueOf(String str) {
        return (CourseProjectionTransportEndAction) Enum.valueOf(CourseProjectionTransportEndAction.class, str);
    }

    public static CourseProjectionTransportEndAction[] values() {
        return (CourseProjectionTransportEndAction[]) $VALUES.clone();
    }
}
