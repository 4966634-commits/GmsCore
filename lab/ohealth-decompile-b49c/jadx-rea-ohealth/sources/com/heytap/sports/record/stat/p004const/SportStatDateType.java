package com.heytap.sports.record.stat.p004const;

import androidx.annotation.Keep;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Keep
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/heytap/sports/record/stat/const/SportStatDateType;", "Ljava/io/Serializable;", "", "<init>", "(Ljava/lang/String;I)V", "Week", "Month", "Year", "Total", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportStatDateType implements Serializable {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SportStatDateType[] $VALUES;
    public static final SportStatDateType Week = new SportStatDateType("Week", 0);
    public static final SportStatDateType Month = new SportStatDateType("Month", 1);
    public static final SportStatDateType Year = new SportStatDateType("Year", 2);
    public static final SportStatDateType Total = new SportStatDateType("Total", 3);

    private static final /* synthetic */ SportStatDateType[] $values() {
        return new SportStatDateType[]{Week, Month, Year, Total};
    }

    static {
        SportStatDateType[] sportStatDateTypeArr$values = $values();
        $VALUES = sportStatDateTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(sportStatDateTypeArr$values);
    }

    private SportStatDateType(String str, int i) {
    }

    @NotNull
    public static EnumEntries<SportStatDateType> getEntries() {
        return $ENTRIES;
    }

    public static SportStatDateType valueOf(String str) {
        return (SportStatDateType) Enum.valueOf(SportStatDateType.class, str);
    }

    public static SportStatDateType[] values() {
        return (SportStatDateType[]) $VALUES.clone();
    }
}
