package com.heytap.health.menstrual_period.view.compose;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/health/menstrual_period/view/compose/PhaseType;", "", "<init>", "(Ljava/lang/String;I)V", "PERIOD", "FOLLICULAR", "OVULATION", "LUTEAL", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
final class PhaseType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PhaseType[] $VALUES;
    public static final PhaseType PERIOD = new PhaseType("PERIOD", 0);
    public static final PhaseType FOLLICULAR = new PhaseType("FOLLICULAR", 1);
    public static final PhaseType OVULATION = new PhaseType("OVULATION", 2);
    public static final PhaseType LUTEAL = new PhaseType("LUTEAL", 3);

    private static final /* synthetic */ PhaseType[] $values() {
        return new PhaseType[]{PERIOD, FOLLICULAR, OVULATION, LUTEAL};
    }

    static {
        PhaseType[] phaseTypeArr$values = $values();
        $VALUES = phaseTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(phaseTypeArr$values);
    }

    private PhaseType(String str, int i) {
    }

    @NotNull
    public static EnumEntries<PhaseType> getEntries() {
        return $ENTRIES;
    }

    public static PhaseType valueOf(String str) {
        return (PhaseType) Enum.valueOf(PhaseType.class, str);
    }

    public static PhaseType[] values() {
        return (PhaseType[]) $VALUES.clone();
    }
}
