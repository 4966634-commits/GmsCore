package com.heytap.sports.cast.course;

import com.heytap.databaseengine.apiv2.health.HeytapHealthParams;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/heytap/sports/cast/course/CourseFloatWindowField;", "", "<init>", "(Ljava/lang/String;I)V", HeytapHealthParams.HEART_RATE, "INTENSITY_PROMPT", "CALORIES", "FAT_GRAMS", "CARBOHYDRATE_GRAMS", "HEART_RATE_ZONE", "DURATION", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class CourseFloatWindowField {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CourseFloatWindowField[] $VALUES;
    public static final CourseFloatWindowField HEART_RATE = new CourseFloatWindowField(HeytapHealthParams.HEART_RATE, 0);
    public static final CourseFloatWindowField INTENSITY_PROMPT = new CourseFloatWindowField("INTENSITY_PROMPT", 1);
    public static final CourseFloatWindowField CALORIES = new CourseFloatWindowField("CALORIES", 2);
    public static final CourseFloatWindowField FAT_GRAMS = new CourseFloatWindowField("FAT_GRAMS", 3);
    public static final CourseFloatWindowField CARBOHYDRATE_GRAMS = new CourseFloatWindowField("CARBOHYDRATE_GRAMS", 4);
    public static final CourseFloatWindowField HEART_RATE_ZONE = new CourseFloatWindowField("HEART_RATE_ZONE", 5);
    public static final CourseFloatWindowField DURATION = new CourseFloatWindowField("DURATION", 6);

    private static final /* synthetic */ CourseFloatWindowField[] $values() {
        return new CourseFloatWindowField[]{HEART_RATE, INTENSITY_PROMPT, CALORIES, FAT_GRAMS, CARBOHYDRATE_GRAMS, HEART_RATE_ZONE, DURATION};
    }

    static {
        CourseFloatWindowField[] courseFloatWindowFieldArr$values = $values();
        $VALUES = courseFloatWindowFieldArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(courseFloatWindowFieldArr$values);
    }

    private CourseFloatWindowField(String str, int i) {
    }

    @NotNull
    public static EnumEntries<CourseFloatWindowField> getEntries() {
        return $ENTRIES;
    }

    public static CourseFloatWindowField valueOf(String str) {
        return (CourseFloatWindowField) Enum.valueOf(CourseFloatWindowField.class, str);
    }

    public static CourseFloatWindowField[] values() {
        return (CourseFloatWindowField[]) $VALUES.clone();
    }
}
