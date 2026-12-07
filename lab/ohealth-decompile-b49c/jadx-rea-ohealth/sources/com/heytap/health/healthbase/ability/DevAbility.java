package com.heytap.health.healthbase.ability;

import com.heytap.health.healthbase.ability.base.DevicesAbilityEnum;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001d\b\u0002\u0012\u0012\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\"\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u001b\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u0019"}, d2 = {"Lcom/heytap/health/healthbase/ability/DevAbility;", "", "abilityEnum", "", "Lcom/heytap/health/healthbase/ability/base/DevicesAbilityEnum;", "<init>", "(Ljava/lang/String;I[Lcom/heytap/health/healthbase/ability/base/DevicesAbilityEnum;)V", "getAbilityEnum", "()[Lcom/heytap/health/healthbase/ability/base/DevicesAbilityEnum;", "[Lcom/heytap/health/healthbase/ability/base/DevicesAbilityEnum;", "WATCH1", "WATCH2", "WATCH3", "WATCH4", "WATCH_RX", "WATCH_FREE", "WATCH_STAR", "WATCH_STAR_RIVER", "WATCH_ASTRA_AND_HALO", "WATCH_WU_YI", "WATCH_COLUMBUS_OPPO", "WATCH_COLUMBUS_ONE_PLUS", "BAND_ONE", "BAND_HSB", "TAY_CAN", "health_base_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class DevAbility {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DevAbility[] $VALUES;
    public static final DevAbility BAND_HSB;
    public static final DevAbility BAND_ONE;
    public static final DevAbility TAY_CAN;
    public static final DevAbility WATCH1;
    public static final DevAbility WATCH2;
    public static final DevAbility WATCH3;
    public static final DevAbility WATCH4;
    public static final DevAbility WATCH_ASTRA_AND_HALO;
    public static final DevAbility WATCH_COLUMBUS_ONE_PLUS;
    public static final DevAbility WATCH_COLUMBUS_OPPO;
    public static final DevAbility WATCH_FREE;
    public static final DevAbility WATCH_RX;
    public static final DevAbility WATCH_STAR;
    public static final DevAbility WATCH_STAR_RIVER;
    public static final DevAbility WATCH_WU_YI;

    @NotNull
    private final DevicesAbilityEnum[] abilityEnum;

    private static final /* synthetic */ DevAbility[] $values() {
        return new DevAbility[]{WATCH1, WATCH2, WATCH3, WATCH4, WATCH_RX, WATCH_FREE, WATCH_STAR, WATCH_STAR_RIVER, WATCH_ASTRA_AND_HALO, WATCH_WU_YI, WATCH_COLUMBUS_OPPO, WATCH_COLUMBUS_ONE_PLUS, BAND_ONE, BAND_HSB, TAY_CAN};
    }

    static {
        DevicesAbilityEnum devicesAbilityEnum = DevicesAbilityEnum.HEART_RATE;
        DevicesAbilityEnum devicesAbilityEnum2 = DevicesAbilityEnum.SLEEP;
        WATCH1 = new DevAbility("WATCH1", 0, devicesAbilityEnum, devicesAbilityEnum2);
        DevicesAbilityEnum devicesAbilityEnum3 = DevicesAbilityEnum.INTERVAL_SPO2;
        DevicesAbilityEnum devicesAbilityEnum4 = DevicesAbilityEnum.SPO2;
        DevicesAbilityEnum devicesAbilityEnum5 = DevicesAbilityEnum.SNORE;
        DevicesAbilityEnum devicesAbilityEnum6 = DevicesAbilityEnum.REM;
        DevicesAbilityEnum devicesAbilityEnum7 = DevicesAbilityEnum.SLEEP_DATA_CALIBRATION;
        WATCH2 = new DevAbility("WATCH2", 1, devicesAbilityEnum, devicesAbilityEnum2, devicesAbilityEnum3, devicesAbilityEnum4, devicesAbilityEnum5, devicesAbilityEnum6, devicesAbilityEnum7);
        DevicesAbilityEnum devicesAbilityEnum8 = DevicesAbilityEnum.SPO2_WARNING;
        DevicesAbilityEnum devicesAbilityEnum9 = DevicesAbilityEnum.SLEEP_BREATH_RATE;
        DevicesAbilityEnum devicesAbilityEnum10 = DevicesAbilityEnum.SLEEP_HEART_RATE_RANGE;
        DevicesAbilityEnum devicesAbilityEnum11 = DevicesAbilityEnum.SLEEP_DATUM_HEART_RATE;
        WATCH3 = new DevAbility("WATCH3", 2, devicesAbilityEnum, devicesAbilityEnum2, devicesAbilityEnum3, devicesAbilityEnum4, devicesAbilityEnum5, devicesAbilityEnum6, devicesAbilityEnum8, devicesAbilityEnum9, devicesAbilityEnum10, devicesAbilityEnum11, devicesAbilityEnum7);
        DevicesAbilityEnum devicesAbilityEnum12 = DevicesAbilityEnum.BLOOD_SUGAR;
        DevicesAbilityEnum devicesAbilityEnum13 = DevicesAbilityEnum.WRIST_TEMPERATURE;
        WATCH4 = new DevAbility("WATCH4", 3, devicesAbilityEnum, devicesAbilityEnum2, devicesAbilityEnum3, devicesAbilityEnum4, devicesAbilityEnum5, devicesAbilityEnum6, devicesAbilityEnum8, devicesAbilityEnum9, devicesAbilityEnum10, devicesAbilityEnum11, devicesAbilityEnum7, devicesAbilityEnum12, devicesAbilityEnum13);
        WATCH_RX = new DevAbility("WATCH_RX", 4, devicesAbilityEnum, devicesAbilityEnum2, devicesAbilityEnum3);
        WATCH_FREE = new DevAbility("WATCH_FREE", 5, devicesAbilityEnum, devicesAbilityEnum2, devicesAbilityEnum3, devicesAbilityEnum4, devicesAbilityEnum5, devicesAbilityEnum6);
        WATCH_STAR = new DevAbility("WATCH_STAR", 6, devicesAbilityEnum, devicesAbilityEnum2, devicesAbilityEnum3, devicesAbilityEnum4, devicesAbilityEnum5, devicesAbilityEnum6, devicesAbilityEnum8, devicesAbilityEnum9, devicesAbilityEnum10, devicesAbilityEnum11, devicesAbilityEnum7, devicesAbilityEnum12);
        WATCH_STAR_RIVER = new DevAbility("WATCH_STAR_RIVER", 7, devicesAbilityEnum, devicesAbilityEnum2, devicesAbilityEnum3, devicesAbilityEnum4, devicesAbilityEnum5, devicesAbilityEnum6, devicesAbilityEnum8, devicesAbilityEnum9, devicesAbilityEnum10, devicesAbilityEnum11, devicesAbilityEnum7, devicesAbilityEnum13);
        WATCH_ASTRA_AND_HALO = new DevAbility("WATCH_ASTRA_AND_HALO", 8, devicesAbilityEnum, devicesAbilityEnum2, devicesAbilityEnum3, devicesAbilityEnum4, devicesAbilityEnum5, devicesAbilityEnum6, devicesAbilityEnum8, devicesAbilityEnum9, devicesAbilityEnum10, devicesAbilityEnum11, devicesAbilityEnum7);
        WATCH_WU_YI = new DevAbility("WATCH_WU_YI", 9, devicesAbilityEnum, devicesAbilityEnum2, devicesAbilityEnum3, devicesAbilityEnum4, devicesAbilityEnum5, devicesAbilityEnum6, devicesAbilityEnum8, devicesAbilityEnum9, devicesAbilityEnum10, devicesAbilityEnum11, devicesAbilityEnum7);
        WATCH_COLUMBUS_OPPO = new DevAbility("WATCH_COLUMBUS_OPPO", 10, devicesAbilityEnum, devicesAbilityEnum2, devicesAbilityEnum3, devicesAbilityEnum4, devicesAbilityEnum6, devicesAbilityEnum8, devicesAbilityEnum9, devicesAbilityEnum10, devicesAbilityEnum11, devicesAbilityEnum7, devicesAbilityEnum13);
        WATCH_COLUMBUS_ONE_PLUS = new DevAbility("WATCH_COLUMBUS_ONE_PLUS", 11, devicesAbilityEnum, devicesAbilityEnum2, devicesAbilityEnum3, devicesAbilityEnum4, devicesAbilityEnum5, devicesAbilityEnum6, devicesAbilityEnum8, devicesAbilityEnum9, devicesAbilityEnum10, devicesAbilityEnum11, devicesAbilityEnum7, devicesAbilityEnum13);
        BAND_ONE = new DevAbility("BAND_ONE", 12, devicesAbilityEnum, devicesAbilityEnum2, devicesAbilityEnum3, devicesAbilityEnum4, devicesAbilityEnum5);
        BAND_HSB = new DevAbility("BAND_HSB", 13, devicesAbilityEnum, devicesAbilityEnum2, devicesAbilityEnum3, devicesAbilityEnum4, devicesAbilityEnum5, devicesAbilityEnum6, devicesAbilityEnum11);
        TAY_CAN = new DevAbility("TAY_CAN", 14, devicesAbilityEnum, devicesAbilityEnum2, devicesAbilityEnum3, devicesAbilityEnum4, devicesAbilityEnum6, devicesAbilityEnum8, devicesAbilityEnum9, devicesAbilityEnum10, devicesAbilityEnum11, devicesAbilityEnum7, devicesAbilityEnum13);
        DevAbility[] devAbilityArr$values = $values();
        $VALUES = devAbilityArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(devAbilityArr$values);
    }

    private DevAbility(String str, int i, DevicesAbilityEnum... devicesAbilityEnumArr) {
        this.abilityEnum = devicesAbilityEnumArr;
    }

    @NotNull
    public static EnumEntries<DevAbility> getEntries() {
        return $ENTRIES;
    }

    public static DevAbility valueOf(String str) {
        return (DevAbility) Enum.valueOf(DevAbility.class, str);
    }

    public static DevAbility[] values() {
        return (DevAbility[]) $VALUES.clone();
    }

    @NotNull
    public final DevicesAbilityEnum[] getAbilityEnum() {
        return this.abilityEnum;
    }
}
