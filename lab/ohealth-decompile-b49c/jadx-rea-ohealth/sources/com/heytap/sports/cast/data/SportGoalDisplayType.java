package com.heytap.sports.cast.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/sports/cast/data/SportGoalDisplayType;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "DISTANCE", "DURATION", "CALORIE", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportGoalDisplayType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SportGoalDisplayType[] $VALUES;
    public static final SportGoalDisplayType NONE = new SportGoalDisplayType("NONE", 0);
    public static final SportGoalDisplayType DISTANCE = new SportGoalDisplayType("DISTANCE", 1);
    public static final SportGoalDisplayType DURATION = new SportGoalDisplayType("DURATION", 2);
    public static final SportGoalDisplayType CALORIE = new SportGoalDisplayType("CALORIE", 3);

    private static final /* synthetic */ SportGoalDisplayType[] $values() {
        return new SportGoalDisplayType[]{NONE, DISTANCE, DURATION, CALORIE};
    }

    static {
        SportGoalDisplayType[] sportGoalDisplayTypeArr$values = $values();
        $VALUES = sportGoalDisplayTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(sportGoalDisplayTypeArr$values);
    }

    private SportGoalDisplayType(String str, int i) {
    }

    @NotNull
    public static EnumEntries<SportGoalDisplayType> getEntries() {
        return $ENTRIES;
    }

    public static SportGoalDisplayType valueOf(String str) {
        return (SportGoalDisplayType) Enum.valueOf(SportGoalDisplayType.class, str);
    }

    public static SportGoalDisplayType[] values() {
        return (SportGoalDisplayType[]) $VALUES.clone();
    }
}
