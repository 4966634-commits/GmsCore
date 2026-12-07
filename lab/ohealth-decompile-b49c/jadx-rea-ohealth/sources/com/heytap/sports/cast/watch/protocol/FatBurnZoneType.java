package com.heytap.sports.cast.watch.protocol;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/sports/cast/watch/protocol/FatBurnZoneType;", "", "<init>", "(Ljava/lang/String;I)V", "UNKNOWN", "BELOW", "OPTIMAL", "ABOVE", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class FatBurnZoneType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FatBurnZoneType[] $VALUES;
    public static final FatBurnZoneType UNKNOWN = new FatBurnZoneType("UNKNOWN", 0);
    public static final FatBurnZoneType BELOW = new FatBurnZoneType("BELOW", 1);
    public static final FatBurnZoneType OPTIMAL = new FatBurnZoneType("OPTIMAL", 2);
    public static final FatBurnZoneType ABOVE = new FatBurnZoneType("ABOVE", 3);

    private static final /* synthetic */ FatBurnZoneType[] $values() {
        return new FatBurnZoneType[]{UNKNOWN, BELOW, OPTIMAL, ABOVE};
    }

    static {
        FatBurnZoneType[] fatBurnZoneTypeArr$values = $values();
        $VALUES = fatBurnZoneTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(fatBurnZoneTypeArr$values);
    }

    private FatBurnZoneType(String str, int i) {
    }

    @NotNull
    public static EnumEntries<FatBurnZoneType> getEntries() {
        return $ENTRIES;
    }

    public static FatBurnZoneType valueOf(String str) {
        return (FatBurnZoneType) Enum.valueOf(FatBurnZoneType.class, str);
    }

    public static FatBurnZoneType[] values() {
        return (FatBurnZoneType[]) $VALUES.clone();
    }
}
