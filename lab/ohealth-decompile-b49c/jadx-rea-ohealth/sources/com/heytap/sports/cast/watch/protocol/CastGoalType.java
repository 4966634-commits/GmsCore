package com.heytap.sports.cast.watch.protocol;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/sports/cast/watch/protocol/CastGoalType;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "DISTANCE", "DURATION", "CALORIE", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class CastGoalType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CastGoalType[] $VALUES;
    public static final CastGoalType NONE = new CastGoalType("NONE", 0);
    public static final CastGoalType DISTANCE = new CastGoalType("DISTANCE", 1);
    public static final CastGoalType DURATION = new CastGoalType("DURATION", 2);
    public static final CastGoalType CALORIE = new CastGoalType("CALORIE", 3);

    private static final /* synthetic */ CastGoalType[] $values() {
        return new CastGoalType[]{NONE, DISTANCE, DURATION, CALORIE};
    }

    static {
        CastGoalType[] castGoalTypeArr$values = $values();
        $VALUES = castGoalTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(castGoalTypeArr$values);
    }

    private CastGoalType(String str, int i) {
    }

    @NotNull
    public static EnumEntries<CastGoalType> getEntries() {
        return $ENTRIES;
    }

    public static CastGoalType valueOf(String str) {
        return (CastGoalType) Enum.valueOf(CastGoalType.class, str);
    }

    public static CastGoalType[] values() {
        return (CastGoalType[]) $VALUES.clone();
    }
}
