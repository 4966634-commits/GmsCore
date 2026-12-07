package com.heytap.health.healthbase.ability.base;

import com.heytap.databaseengine.apiv2.health.HeytapHealthParams;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/healthbase/ability/base/DevicesAbilityEnum;", "", "<init>", "(Ljava/lang/String;I)V", HeytapHealthParams.HEART_RATE, HeytapHealthParams.SLEEP, "INTERVAL_SPO2", HeytapHealthParams.SPO2, "SNORE", "REM", "SPO2_WARNING", "SLEEP_BREATH_RATE", "SLEEP_HEART_RATE_RANGE", "SLEEP_DATUM_HEART_RATE", "SLEEP_DATA_CALIBRATION", "BLOOD_SUGAR", "WRIST_TEMPERATURE", "APNEA", "health_base_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class DevicesAbilityEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DevicesAbilityEnum[] $VALUES;
    public static final DevicesAbilityEnum HEART_RATE = new DevicesAbilityEnum(HeytapHealthParams.HEART_RATE, 0);
    public static final DevicesAbilityEnum SLEEP = new DevicesAbilityEnum(HeytapHealthParams.SLEEP, 1);
    public static final DevicesAbilityEnum INTERVAL_SPO2 = new DevicesAbilityEnum("INTERVAL_SPO2", 2);
    public static final DevicesAbilityEnum SPO2 = new DevicesAbilityEnum(HeytapHealthParams.SPO2, 3);
    public static final DevicesAbilityEnum SNORE = new DevicesAbilityEnum("SNORE", 4);
    public static final DevicesAbilityEnum REM = new DevicesAbilityEnum("REM", 5);
    public static final DevicesAbilityEnum SPO2_WARNING = new DevicesAbilityEnum("SPO2_WARNING", 6);
    public static final DevicesAbilityEnum SLEEP_BREATH_RATE = new DevicesAbilityEnum("SLEEP_BREATH_RATE", 7);
    public static final DevicesAbilityEnum SLEEP_HEART_RATE_RANGE = new DevicesAbilityEnum("SLEEP_HEART_RATE_RANGE", 8);
    public static final DevicesAbilityEnum SLEEP_DATUM_HEART_RATE = new DevicesAbilityEnum("SLEEP_DATUM_HEART_RATE", 9);
    public static final DevicesAbilityEnum SLEEP_DATA_CALIBRATION = new DevicesAbilityEnum("SLEEP_DATA_CALIBRATION", 10);
    public static final DevicesAbilityEnum BLOOD_SUGAR = new DevicesAbilityEnum("BLOOD_SUGAR", 11);
    public static final DevicesAbilityEnum WRIST_TEMPERATURE = new DevicesAbilityEnum("WRIST_TEMPERATURE", 12);
    public static final DevicesAbilityEnum APNEA = new DevicesAbilityEnum("APNEA", 13);

    private static final /* synthetic */ DevicesAbilityEnum[] $values() {
        return new DevicesAbilityEnum[]{HEART_RATE, SLEEP, INTERVAL_SPO2, SPO2, SNORE, REM, SPO2_WARNING, SLEEP_BREATH_RATE, SLEEP_HEART_RATE_RANGE, SLEEP_DATUM_HEART_RATE, SLEEP_DATA_CALIBRATION, BLOOD_SUGAR, WRIST_TEMPERATURE, APNEA};
    }

    static {
        DevicesAbilityEnum[] devicesAbilityEnumArr$values = $values();
        $VALUES = devicesAbilityEnumArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(devicesAbilityEnumArr$values);
    }

    private DevicesAbilityEnum(String str, int i) {
    }

    @NotNull
    public static EnumEntries<DevicesAbilityEnum> getEntries() {
        return $ENTRIES;
    }

    public static DevicesAbilityEnum valueOf(String str) {
        return (DevicesAbilityEnum) Enum.valueOf(DevicesAbilityEnum.class, str);
    }

    public static DevicesAbilityEnum[] values() {
        return (DevicesAbilityEnum[]) $VALUES.clone();
    }
}
