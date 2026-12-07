package com.heytap.sports.record.list.bean;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/sports/record/list/bean/SportModeValueType;", "", "<init>", "(Ljava/lang/String;I)V", "Duration", "SwimDistanceM", "DistanceKm", "RunAmount", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportModeValueType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SportModeValueType[] $VALUES;
    public static final SportModeValueType Duration = new SportModeValueType("Duration", 0);
    public static final SportModeValueType SwimDistanceM = new SportModeValueType("SwimDistanceM", 1);
    public static final SportModeValueType DistanceKm = new SportModeValueType("DistanceKm", 2);
    public static final SportModeValueType RunAmount = new SportModeValueType("RunAmount", 3);

    private static final /* synthetic */ SportModeValueType[] $values() {
        return new SportModeValueType[]{Duration, SwimDistanceM, DistanceKm, RunAmount};
    }

    static {
        SportModeValueType[] sportModeValueTypeArr$values = $values();
        $VALUES = sportModeValueTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(sportModeValueTypeArr$values);
    }

    private SportModeValueType(String str, int i) {
    }

    @NotNull
    public static EnumEntries<SportModeValueType> getEntries() {
        return $ENTRIES;
    }

    public static SportModeValueType valueOf(String str) {
        return (SportModeValueType) Enum.valueOf(SportModeValueType.class, str);
    }

    public static SportModeValueType[] values() {
        return (SportModeValueType[]) $VALUES.clone();
    }
}
