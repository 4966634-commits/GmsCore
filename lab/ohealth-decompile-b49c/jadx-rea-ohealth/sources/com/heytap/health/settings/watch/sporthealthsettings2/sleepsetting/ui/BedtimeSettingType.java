package com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/BedtimeSettingType;", "", "<init>", "(Ljava/lang/String;I)V", "BEDTIME_STATE", "BEDTIME_AUTO_RECOGNIZE", "BEDTIME_REST_SWITCH", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class BedtimeSettingType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BedtimeSettingType[] $VALUES;
    public static final BedtimeSettingType BEDTIME_STATE = new BedtimeSettingType("BEDTIME_STATE", 0);
    public static final BedtimeSettingType BEDTIME_AUTO_RECOGNIZE = new BedtimeSettingType("BEDTIME_AUTO_RECOGNIZE", 1);
    public static final BedtimeSettingType BEDTIME_REST_SWITCH = new BedtimeSettingType("BEDTIME_REST_SWITCH", 2);

    private static final /* synthetic */ BedtimeSettingType[] $values() {
        return new BedtimeSettingType[]{BEDTIME_STATE, BEDTIME_AUTO_RECOGNIZE, BEDTIME_REST_SWITCH};
    }

    static {
        BedtimeSettingType[] bedtimeSettingTypeArr$values = $values();
        $VALUES = bedtimeSettingTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(bedtimeSettingTypeArr$values);
    }

    private BedtimeSettingType(String str, int i) {
    }

    @NotNull
    public static EnumEntries<BedtimeSettingType> getEntries() {
        return $ENTRIES;
    }

    public static BedtimeSettingType valueOf(String str) {
        return (BedtimeSettingType) Enum.valueOf(BedtimeSettingType.class, str);
    }

    public static BedtimeSettingType[] values() {
        return (BedtimeSettingType[]) $VALUES.clone();
    }
}
