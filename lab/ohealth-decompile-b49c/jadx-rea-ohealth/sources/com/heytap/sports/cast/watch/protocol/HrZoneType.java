package com.heytap.sports.cast.watch.protocol;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/heytap/sports/cast/watch/protocol/HrZoneType;", "", "<init>", "(Ljava/lang/String;I)V", "UNKNOWN", "WARM_UP", "FAT_BURN", "STAMINA", "AEROBIC", "LIMIT", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class HrZoneType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ HrZoneType[] $VALUES;
    public static final HrZoneType UNKNOWN = new HrZoneType("UNKNOWN", 0);
    public static final HrZoneType WARM_UP = new HrZoneType("WARM_UP", 1);
    public static final HrZoneType FAT_BURN = new HrZoneType("FAT_BURN", 2);
    public static final HrZoneType STAMINA = new HrZoneType("STAMINA", 3);
    public static final HrZoneType AEROBIC = new HrZoneType("AEROBIC", 4);
    public static final HrZoneType LIMIT = new HrZoneType("LIMIT", 5);

    private static final /* synthetic */ HrZoneType[] $values() {
        return new HrZoneType[]{UNKNOWN, WARM_UP, FAT_BURN, STAMINA, AEROBIC, LIMIT};
    }

    static {
        HrZoneType[] hrZoneTypeArr$values = $values();
        $VALUES = hrZoneTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(hrZoneTypeArr$values);
    }

    private HrZoneType(String str, int i) {
    }

    @NotNull
    public static EnumEntries<HrZoneType> getEntries() {
        return $ENTRIES;
    }

    public static HrZoneType valueOf(String str) {
        return (HrZoneType) Enum.valueOf(HrZoneType.class, str);
    }

    public static HrZoneType[] values() {
        return (HrZoneType[]) $VALUES.clone();
    }
}
