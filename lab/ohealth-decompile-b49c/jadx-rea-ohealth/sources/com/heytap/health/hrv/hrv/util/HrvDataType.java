package com.heytap.health.hrv.hrv.util;

import com.heytap.databaseengine.apiv2.health.HeytapHealthParams;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/health/hrv/hrv/util/HrvDataType;", "", "<init>", "(Ljava/lang/String;I)V", "ALL_DAY", HeytapHealthParams.SLEEP, "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class HrvDataType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ HrvDataType[] $VALUES;
    public static final HrvDataType ALL_DAY = new HrvDataType("ALL_DAY", 0);
    public static final HrvDataType SLEEP = new HrvDataType(HeytapHealthParams.SLEEP, 1);

    private static final /* synthetic */ HrvDataType[] $values() {
        return new HrvDataType[]{ALL_DAY, SLEEP};
    }

    static {
        HrvDataType[] hrvDataTypeArr$values = $values();
        $VALUES = hrvDataTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(hrvDataTypeArr$values);
    }

    private HrvDataType(String str, int i) {
    }

    @NotNull
    public static EnumEntries<HrvDataType> getEntries() {
        return $ENTRIES;
    }

    public static HrvDataType valueOf(String str) {
        return (HrvDataType) Enum.valueOf(HrvDataType.class, str);
    }

    public static HrvDataType[] values() {
        return (HrvDataType[]) $VALUES.clone();
    }
}
