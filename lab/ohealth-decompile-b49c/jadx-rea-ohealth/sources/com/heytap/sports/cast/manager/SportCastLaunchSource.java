package com.heytap.sports.cast.manager;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/sports/cast/manager/SportCastLaunchSource;", "", "<init>", "(Ljava/lang/String;I)V", "WATCH_LINKAGE", "PHONE_STANDALONE", "COURSE_PROJECTION", "REVERSE_START", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportCastLaunchSource {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SportCastLaunchSource[] $VALUES;
    public static final SportCastLaunchSource WATCH_LINKAGE = new SportCastLaunchSource("WATCH_LINKAGE", 0);
    public static final SportCastLaunchSource PHONE_STANDALONE = new SportCastLaunchSource("PHONE_STANDALONE", 1);
    public static final SportCastLaunchSource COURSE_PROJECTION = new SportCastLaunchSource("COURSE_PROJECTION", 2);
    public static final SportCastLaunchSource REVERSE_START = new SportCastLaunchSource("REVERSE_START", 3);

    private static final /* synthetic */ SportCastLaunchSource[] $values() {
        return new SportCastLaunchSource[]{WATCH_LINKAGE, PHONE_STANDALONE, COURSE_PROJECTION, REVERSE_START};
    }

    static {
        SportCastLaunchSource[] sportCastLaunchSourceArr$values = $values();
        $VALUES = sportCastLaunchSourceArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(sportCastLaunchSourceArr$values);
    }

    private SportCastLaunchSource(String str, int i) {
    }

    @NotNull
    public static EnumEntries<SportCastLaunchSource> getEntries() {
        return $ENTRIES;
    }

    public static SportCastLaunchSource valueOf(String str) {
        return (SportCastLaunchSource) Enum.valueOf(SportCastLaunchSource.class, str);
    }

    public static SportCastLaunchSource[] values() {
        return (SportCastLaunchSource[]) $VALUES.clone();
    }
}
