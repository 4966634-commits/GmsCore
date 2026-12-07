package com.heytap.sports.recommend.bean;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Keep
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/heytap/sports/recommend/bean/HealthStatusId;", "", "<init>", "(Ljava/lang/String;I)V", "S_NULL", "SLEEP_CELL", "PRESS_CELL", "MOTION_CELL", "HRV_CELL", "BASE_CELL", "MENSTRUAL_CELL", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class HealthStatusId {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ HealthStatusId[] $VALUES;
    public static final HealthStatusId S_NULL = new HealthStatusId("S_NULL", 0);
    public static final HealthStatusId SLEEP_CELL = new HealthStatusId("SLEEP_CELL", 1);
    public static final HealthStatusId PRESS_CELL = new HealthStatusId("PRESS_CELL", 2);
    public static final HealthStatusId MOTION_CELL = new HealthStatusId("MOTION_CELL", 3);
    public static final HealthStatusId HRV_CELL = new HealthStatusId("HRV_CELL", 4);
    public static final HealthStatusId BASE_CELL = new HealthStatusId("BASE_CELL", 5);
    public static final HealthStatusId MENSTRUAL_CELL = new HealthStatusId("MENSTRUAL_CELL", 6);

    private static final /* synthetic */ HealthStatusId[] $values() {
        return new HealthStatusId[]{S_NULL, SLEEP_CELL, PRESS_CELL, MOTION_CELL, HRV_CELL, BASE_CELL, MENSTRUAL_CELL};
    }

    static {
        HealthStatusId[] healthStatusIdArr$values = $values();
        $VALUES = healthStatusIdArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(healthStatusIdArr$values);
    }

    private HealthStatusId(String str, int i) {
    }

    @NotNull
    public static EnumEntries<HealthStatusId> getEntries() {
        return $ENTRIES;
    }

    public static HealthStatusId valueOf(String str) {
        return (HealthStatusId) Enum.valueOf(HealthStatusId.class, str);
    }

    public static HealthStatusId[] values() {
        return (HealthStatusId[]) $VALUES.clone();
    }
}
