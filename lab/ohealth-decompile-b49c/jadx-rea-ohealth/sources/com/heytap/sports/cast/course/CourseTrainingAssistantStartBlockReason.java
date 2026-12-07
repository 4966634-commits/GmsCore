package com.heytap.sports.cast.course;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/sports/cast/course/CourseTrainingAssistantStartBlockReason;", "", "<init>", "(Ljava/lang/String;I)V", "COURSE_NOT_PLAYING", "UNSUPPORTED_ENDPOINT", "OVERSEAS_MARKET_UNSUPPORTED", "FLOAT_WINDOW_PERMISSION_BLOCKED", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class CourseTrainingAssistantStartBlockReason {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CourseTrainingAssistantStartBlockReason[] $VALUES;
    public static final CourseTrainingAssistantStartBlockReason COURSE_NOT_PLAYING = new CourseTrainingAssistantStartBlockReason("COURSE_NOT_PLAYING", 0);
    public static final CourseTrainingAssistantStartBlockReason UNSUPPORTED_ENDPOINT = new CourseTrainingAssistantStartBlockReason("UNSUPPORTED_ENDPOINT", 1);
    public static final CourseTrainingAssistantStartBlockReason OVERSEAS_MARKET_UNSUPPORTED = new CourseTrainingAssistantStartBlockReason("OVERSEAS_MARKET_UNSUPPORTED", 2);
    public static final CourseTrainingAssistantStartBlockReason FLOAT_WINDOW_PERMISSION_BLOCKED = new CourseTrainingAssistantStartBlockReason("FLOAT_WINDOW_PERMISSION_BLOCKED", 3);

    private static final /* synthetic */ CourseTrainingAssistantStartBlockReason[] $values() {
        return new CourseTrainingAssistantStartBlockReason[]{COURSE_NOT_PLAYING, UNSUPPORTED_ENDPOINT, OVERSEAS_MARKET_UNSUPPORTED, FLOAT_WINDOW_PERMISSION_BLOCKED};
    }

    static {
        CourseTrainingAssistantStartBlockReason[] courseTrainingAssistantStartBlockReasonArr$values = $values();
        $VALUES = courseTrainingAssistantStartBlockReasonArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(courseTrainingAssistantStartBlockReasonArr$values);
    }

    private CourseTrainingAssistantStartBlockReason(String str, int i) {
    }

    @NotNull
    public static EnumEntries<CourseTrainingAssistantStartBlockReason> getEntries() {
        return $ENTRIES;
    }

    public static CourseTrainingAssistantStartBlockReason valueOf(String str) {
        return (CourseTrainingAssistantStartBlockReason) Enum.valueOf(CourseTrainingAssistantStartBlockReason.class, str);
    }

    public static CourseTrainingAssistantStartBlockReason[] values() {
        return (CourseTrainingAssistantStartBlockReason[]) $VALUES.clone();
    }
}
