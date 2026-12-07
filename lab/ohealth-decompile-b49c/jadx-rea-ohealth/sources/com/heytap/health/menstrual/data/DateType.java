package com.heytap.health.menstrual.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/heytap/health/menstrual/data/DateType;", "", "<init>", "(Ljava/lang/String;I)V", "PERIOD", "PREDICT_PERIOD", "OVULATION", "OVULATION_DAY", "PAST", "FUTURE", "TODAY", "menstrual_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class DateType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DateType[] $VALUES;
    public static final DateType PERIOD = new DateType("PERIOD", 0);
    public static final DateType PREDICT_PERIOD = new DateType("PREDICT_PERIOD", 1);
    public static final DateType OVULATION = new DateType("OVULATION", 2);
    public static final DateType OVULATION_DAY = new DateType("OVULATION_DAY", 3);
    public static final DateType PAST = new DateType("PAST", 4);
    public static final DateType FUTURE = new DateType("FUTURE", 5);
    public static final DateType TODAY = new DateType("TODAY", 6);

    private static final /* synthetic */ DateType[] $values() {
        return new DateType[]{PERIOD, PREDICT_PERIOD, OVULATION, OVULATION_DAY, PAST, FUTURE, TODAY};
    }

    static {
        DateType[] dateTypeArr$values = $values();
        $VALUES = dateTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(dateTypeArr$values);
    }

    private DateType(String str, int i) {
    }

    @NotNull
    public static EnumEntries<DateType> getEntries() {
        return $ENTRIES;
    }

    public static DateType valueOf(String str) {
        return (DateType) Enum.valueOf(DateType.class, str);
    }

    public static DateType[] values() {
        return (DateType[]) $VALUES.clone();
    }
}
