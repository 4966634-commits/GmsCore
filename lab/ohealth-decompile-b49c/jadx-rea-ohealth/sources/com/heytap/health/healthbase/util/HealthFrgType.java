package com.heytap.health.healthbase.util;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/health/healthbase/util/HealthFrgType;", "", "<init>", "(Ljava/lang/String;I)V", "DAY", "WEEK", "MONTH", "YEAR", "health_base_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class HealthFrgType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ HealthFrgType[] $VALUES;
    public static final HealthFrgType DAY = new HealthFrgType("DAY", 0);
    public static final HealthFrgType WEEK = new HealthFrgType("WEEK", 1);
    public static final HealthFrgType MONTH = new HealthFrgType("MONTH", 2);
    public static final HealthFrgType YEAR = new HealthFrgType("YEAR", 3);

    private static final /* synthetic */ HealthFrgType[] $values() {
        return new HealthFrgType[]{DAY, WEEK, MONTH, YEAR};
    }

    static {
        HealthFrgType[] healthFrgTypeArr$values = $values();
        $VALUES = healthFrgTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(healthFrgTypeArr$values);
    }

    private HealthFrgType(String str, int i) {
    }

    @NotNull
    public static EnumEntries<HealthFrgType> getEntries() {
        return $ENTRIES;
    }

    public static HealthFrgType valueOf(String str) {
        return (HealthFrgType) Enum.valueOf(HealthFrgType.class, str);
    }

    public static HealthFrgType[] values() {
        return (HealthFrgType[]) $VALUES.clone();
    }
}
