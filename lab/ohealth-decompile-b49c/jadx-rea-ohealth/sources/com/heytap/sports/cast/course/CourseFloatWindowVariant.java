package com.heytap.sports.cast.course;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/sports/cast/course/CourseFloatWindowVariant;", "", "<init>", "(Ljava/lang/String;I)V", "FAT_BURN", "STANDARD", "TRAINING_ASSISTANT_CARD", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class CourseFloatWindowVariant {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CourseFloatWindowVariant[] $VALUES;
    public static final CourseFloatWindowVariant FAT_BURN = new CourseFloatWindowVariant("FAT_BURN", 0);
    public static final CourseFloatWindowVariant STANDARD = new CourseFloatWindowVariant("STANDARD", 1);
    public static final CourseFloatWindowVariant TRAINING_ASSISTANT_CARD = new CourseFloatWindowVariant("TRAINING_ASSISTANT_CARD", 2);

    private static final /* synthetic */ CourseFloatWindowVariant[] $values() {
        return new CourseFloatWindowVariant[]{FAT_BURN, STANDARD, TRAINING_ASSISTANT_CARD};
    }

    static {
        CourseFloatWindowVariant[] courseFloatWindowVariantArr$values = $values();
        $VALUES = courseFloatWindowVariantArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(courseFloatWindowVariantArr$values);
    }

    private CourseFloatWindowVariant(String str, int i) {
    }

    @NotNull
    public static EnumEntries<CourseFloatWindowVariant> getEntries() {
        return $ENTRIES;
    }

    public static CourseFloatWindowVariant valueOf(String str) {
        return (CourseFloatWindowVariant) Enum.valueOf(CourseFloatWindowVariant.class, str);
    }

    public static CourseFloatWindowVariant[] values() {
        return (CourseFloatWindowVariant[]) $VALUES.clone();
    }
}
