package com.heytap.sports.home.compose;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/sports/home/compose/ValueTabType;", "", "<init>", "(Ljava/lang/String;I)V", "Calories", "Distance", "SwimDistance", "Count", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ValueTabType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ValueTabType[] $VALUES;
    public static final ValueTabType Calories = new ValueTabType("Calories", 0);
    public static final ValueTabType Distance = new ValueTabType("Distance", 1);
    public static final ValueTabType SwimDistance = new ValueTabType("SwimDistance", 2);
    public static final ValueTabType Count = new ValueTabType("Count", 3);

    private static final /* synthetic */ ValueTabType[] $values() {
        return new ValueTabType[]{Calories, Distance, SwimDistance, Count};
    }

    static {
        ValueTabType[] valueTabTypeArr$values = $values();
        $VALUES = valueTabTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(valueTabTypeArr$values);
    }

    private ValueTabType(String str, int i) {
    }

    @NotNull
    public static EnumEntries<ValueTabType> getEntries() {
        return $ENTRIES;
    }

    public static ValueTabType valueOf(String str) {
        return (ValueTabType) Enum.valueOf(ValueTabType.class, str);
    }

    public static ValueTabType[] values() {
        return (ValueTabType[]) $VALUES.clone();
    }
}
