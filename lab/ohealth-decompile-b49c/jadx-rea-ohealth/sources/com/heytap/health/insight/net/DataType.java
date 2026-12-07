package com.heytap.health.insight.net;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/insight/net/DataType;", "", "type", "", "<init>", "(Ljava/lang/String;II)V", "getType", "()I", "INSLEEP", "SCORE", "STEP", "DEEP_SLEEP_RATE", "WAKE_DURATION", "WAKE_TIMES", "SPORTS", "SLEEP_HR", "WRIST_TEMPER", "SLEEP_DURATION", "SPORTS_HR", "INVALID", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class DataType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DataType[] $VALUES;
    private final int type;
    public static final DataType INSLEEP = new DataType("INSLEEP", 0, 0);
    public static final DataType SCORE = new DataType("SCORE", 1, 1);
    public static final DataType STEP = new DataType("STEP", 2, 2);
    public static final DataType DEEP_SLEEP_RATE = new DataType("DEEP_SLEEP_RATE", 3, 3);
    public static final DataType WAKE_DURATION = new DataType("WAKE_DURATION", 4, 4);
    public static final DataType WAKE_TIMES = new DataType("WAKE_TIMES", 5, 5);
    public static final DataType SPORTS = new DataType("SPORTS", 6, 6);
    public static final DataType SLEEP_HR = new DataType("SLEEP_HR", 7, 7);
    public static final DataType WRIST_TEMPER = new DataType("WRIST_TEMPER", 8, 8);
    public static final DataType SLEEP_DURATION = new DataType("SLEEP_DURATION", 9, 9);
    public static final DataType SPORTS_HR = new DataType("SPORTS_HR", 10, 10);
    public static final DataType INVALID = new DataType("INVALID", 11, -1);

    private static final /* synthetic */ DataType[] $values() {
        return new DataType[]{INSLEEP, SCORE, STEP, DEEP_SLEEP_RATE, WAKE_DURATION, WAKE_TIMES, SPORTS, SLEEP_HR, WRIST_TEMPER, SLEEP_DURATION, SPORTS_HR, INVALID};
    }

    static {
        DataType[] dataTypeArr$values = $values();
        $VALUES = dataTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(dataTypeArr$values);
    }

    private DataType(String str, int i, int i2) {
        this.type = i2;
    }

    @NotNull
    public static EnumEntries<DataType> getEntries() {
        return $ENTRIES;
    }

    public static DataType valueOf(String str) {
        return (DataType) Enum.valueOf(DataType.class, str);
    }

    public static DataType[] values() {
        return (DataType[]) $VALUES.clone();
    }

    public final int getType() {
        return this.type;
    }
}
