package com.heytap.sports.cast.realtime;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/sports/cast/realtime/SportEndCalibrationType;", "", "<init>", "(Ljava/lang/String;I)V", "DISTANCE", "FLOOR_LAYER", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportEndCalibrationType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SportEndCalibrationType[] $VALUES;
    public static final SportEndCalibrationType DISTANCE = new SportEndCalibrationType("DISTANCE", 0);
    public static final SportEndCalibrationType FLOOR_LAYER = new SportEndCalibrationType("FLOOR_LAYER", 1);

    private static final /* synthetic */ SportEndCalibrationType[] $values() {
        return new SportEndCalibrationType[]{DISTANCE, FLOOR_LAYER};
    }

    static {
        SportEndCalibrationType[] sportEndCalibrationTypeArr$values = $values();
        $VALUES = sportEndCalibrationTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(sportEndCalibrationTypeArr$values);
    }

    private SportEndCalibrationType(String str, int i) {
    }

    @NotNull
    public static EnumEntries<SportEndCalibrationType> getEntries() {
        return $ENTRIES;
    }

    public static SportEndCalibrationType valueOf(String str) {
        return (SportEndCalibrationType) Enum.valueOf(SportEndCalibrationType.class, str);
    }

    public static SportEndCalibrationType[] values() {
        return (SportEndCalibrationType[]) $VALUES.clone();
    }
}
