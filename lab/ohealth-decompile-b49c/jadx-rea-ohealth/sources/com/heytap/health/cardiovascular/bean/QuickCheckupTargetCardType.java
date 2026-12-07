package com.heytap.health.cardiovascular.bean;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/heytap/health/cardiovascular/bean/QuickCheckupTargetCardType;", "", "<init>", "(Ljava/lang/String;I)V", "Vascular", "Ecg", "HeartRate", "BloodOxygen", "Stress", "WristTemp", "Sleep", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class QuickCheckupTargetCardType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ QuickCheckupTargetCardType[] $VALUES;
    public static final QuickCheckupTargetCardType Vascular = new QuickCheckupTargetCardType("Vascular", 0);
    public static final QuickCheckupTargetCardType Ecg = new QuickCheckupTargetCardType("Ecg", 1);
    public static final QuickCheckupTargetCardType HeartRate = new QuickCheckupTargetCardType("HeartRate", 2);
    public static final QuickCheckupTargetCardType BloodOxygen = new QuickCheckupTargetCardType("BloodOxygen", 3);
    public static final QuickCheckupTargetCardType Stress = new QuickCheckupTargetCardType("Stress", 4);
    public static final QuickCheckupTargetCardType WristTemp = new QuickCheckupTargetCardType("WristTemp", 5);
    public static final QuickCheckupTargetCardType Sleep = new QuickCheckupTargetCardType("Sleep", 6);

    private static final /* synthetic */ QuickCheckupTargetCardType[] $values() {
        return new QuickCheckupTargetCardType[]{Vascular, Ecg, HeartRate, BloodOxygen, Stress, WristTemp, Sleep};
    }

    static {
        QuickCheckupTargetCardType[] quickCheckupTargetCardTypeArr$values = $values();
        $VALUES = quickCheckupTargetCardTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(quickCheckupTargetCardTypeArr$values);
    }

    private QuickCheckupTargetCardType(String str, int i) {
    }

    @NotNull
    public static EnumEntries<QuickCheckupTargetCardType> getEntries() {
        return $ENTRIES;
    }

    public static QuickCheckupTargetCardType valueOf(String str) {
        return (QuickCheckupTargetCardType) Enum.valueOf(QuickCheckupTargetCardType.class, str);
    }

    public static QuickCheckupTargetCardType[] values() {
        return (QuickCheckupTargetCardType[]) $VALUES.clone();
    }
}
