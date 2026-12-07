package com.heytap.sports.cast.course;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/sports/cast/course/CourseCastSurface;", "", "<init>", "(Ljava/lang/String;I)V", "HIDDEN", "FLOAT_WINDOW", "NOTIFICATION", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class CourseCastSurface {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CourseCastSurface[] $VALUES;
    public static final CourseCastSurface HIDDEN = new CourseCastSurface("HIDDEN", 0);
    public static final CourseCastSurface FLOAT_WINDOW = new CourseCastSurface("FLOAT_WINDOW", 1);
    public static final CourseCastSurface NOTIFICATION = new CourseCastSurface("NOTIFICATION", 2);

    private static final /* synthetic */ CourseCastSurface[] $values() {
        return new CourseCastSurface[]{HIDDEN, FLOAT_WINDOW, NOTIFICATION};
    }

    static {
        CourseCastSurface[] courseCastSurfaceArr$values = $values();
        $VALUES = courseCastSurfaceArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(courseCastSurfaceArr$values);
    }

    private CourseCastSurface(String str, int i) {
    }

    @NotNull
    public static EnumEntries<CourseCastSurface> getEntries() {
        return $ENTRIES;
    }

    public static CourseCastSurface valueOf(String str) {
        return (CourseCastSurface) Enum.valueOf(CourseCastSurface.class, str);
    }

    public static CourseCastSurface[] values() {
        return (CourseCastSurface[]) $VALUES.clone();
    }
}
