package com.heytap.sports.cast.phone;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/sports/cast/phone/PhoneFloatExpandStrategy;", "", "<init>", "(Ljava/lang/String;I)V", "TOP_COMPENSATE", "BOTTOM_LIFT", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class PhoneFloatExpandStrategy {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PhoneFloatExpandStrategy[] $VALUES;
    public static final PhoneFloatExpandStrategy TOP_COMPENSATE = new PhoneFloatExpandStrategy("TOP_COMPENSATE", 0);
    public static final PhoneFloatExpandStrategy BOTTOM_LIFT = new PhoneFloatExpandStrategy("BOTTOM_LIFT", 1);

    private static final /* synthetic */ PhoneFloatExpandStrategy[] $values() {
        return new PhoneFloatExpandStrategy[]{TOP_COMPENSATE, BOTTOM_LIFT};
    }

    static {
        PhoneFloatExpandStrategy[] phoneFloatExpandStrategyArr$values = $values();
        $VALUES = phoneFloatExpandStrategyArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(phoneFloatExpandStrategyArr$values);
    }

    private PhoneFloatExpandStrategy(String str, int i) {
    }

    @NotNull
    public static EnumEntries<PhoneFloatExpandStrategy> getEntries() {
        return $ENTRIES;
    }

    public static PhoneFloatExpandStrategy valueOf(String str) {
        return (PhoneFloatExpandStrategy) Enum.valueOf(PhoneFloatExpandStrategy.class, str);
    }

    public static PhoneFloatExpandStrategy[] values() {
        return (PhoneFloatExpandStrategy[]) $VALUES.clone();
    }
}
