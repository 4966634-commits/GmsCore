package com.heytap.health.cardiovascular.bean;

import com.heytap.databaseengine.apiv2.health.HeytapHealthParams;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/cardiovascular/bean/QuicklyCheckupV2CardType;", "", "<init>", "(Ljava/lang/String;I)V", HeytapHealthParams.ECG, HeytapHealthParams.HEART_RATE, "REST_HEART_RATE", "BLOOD_OXYGEN", "VASCULAR", "VASCULAR_AGE", "BLOOD_PRESSURE", "SLEEP_SCORE", "SLEEP_RECOVERY", "SLEEP_SNORE", "SLEEP_BASE_HEART_RATE", "WRIST_TEMPERATURE", "HRV", "WEEK_HRV", "HRV_FOCUS_ACTION", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class QuicklyCheckupV2CardType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ QuicklyCheckupV2CardType[] $VALUES;
    public static final QuicklyCheckupV2CardType ECG = new QuicklyCheckupV2CardType(HeytapHealthParams.ECG, 0);
    public static final QuicklyCheckupV2CardType HEART_RATE = new QuicklyCheckupV2CardType(HeytapHealthParams.HEART_RATE, 1);
    public static final QuicklyCheckupV2CardType REST_HEART_RATE = new QuicklyCheckupV2CardType("REST_HEART_RATE", 2);
    public static final QuicklyCheckupV2CardType BLOOD_OXYGEN = new QuicklyCheckupV2CardType("BLOOD_OXYGEN", 3);
    public static final QuicklyCheckupV2CardType VASCULAR = new QuicklyCheckupV2CardType("VASCULAR", 4);
    public static final QuicklyCheckupV2CardType VASCULAR_AGE = new QuicklyCheckupV2CardType("VASCULAR_AGE", 5);
    public static final QuicklyCheckupV2CardType BLOOD_PRESSURE = new QuicklyCheckupV2CardType("BLOOD_PRESSURE", 6);
    public static final QuicklyCheckupV2CardType SLEEP_SCORE = new QuicklyCheckupV2CardType("SLEEP_SCORE", 7);
    public static final QuicklyCheckupV2CardType SLEEP_RECOVERY = new QuicklyCheckupV2CardType("SLEEP_RECOVERY", 8);
    public static final QuicklyCheckupV2CardType SLEEP_SNORE = new QuicklyCheckupV2CardType("SLEEP_SNORE", 9);
    public static final QuicklyCheckupV2CardType SLEEP_BASE_HEART_RATE = new QuicklyCheckupV2CardType("SLEEP_BASE_HEART_RATE", 10);
    public static final QuicklyCheckupV2CardType WRIST_TEMPERATURE = new QuicklyCheckupV2CardType("WRIST_TEMPERATURE", 11);
    public static final QuicklyCheckupV2CardType HRV = new QuicklyCheckupV2CardType("HRV", 12);
    public static final QuicklyCheckupV2CardType WEEK_HRV = new QuicklyCheckupV2CardType("WEEK_HRV", 13);
    public static final QuicklyCheckupV2CardType HRV_FOCUS_ACTION = new QuicklyCheckupV2CardType("HRV_FOCUS_ACTION", 14);

    private static final /* synthetic */ QuicklyCheckupV2CardType[] $values() {
        return new QuicklyCheckupV2CardType[]{ECG, HEART_RATE, REST_HEART_RATE, BLOOD_OXYGEN, VASCULAR, VASCULAR_AGE, BLOOD_PRESSURE, SLEEP_SCORE, SLEEP_RECOVERY, SLEEP_SNORE, SLEEP_BASE_HEART_RATE, WRIST_TEMPERATURE, HRV, WEEK_HRV, HRV_FOCUS_ACTION};
    }

    static {
        QuicklyCheckupV2CardType[] quicklyCheckupV2CardTypeArr$values = $values();
        $VALUES = quicklyCheckupV2CardTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(quicklyCheckupV2CardTypeArr$values);
    }

    private QuicklyCheckupV2CardType(String str, int i) {
    }

    @NotNull
    public static EnumEntries<QuicklyCheckupV2CardType> getEntries() {
        return $ENTRIES;
    }

    public static QuicklyCheckupV2CardType valueOf(String str) {
        return (QuicklyCheckupV2CardType) Enum.valueOf(QuicklyCheckupV2CardType.class, str);
    }

    public static QuicklyCheckupV2CardType[] values() {
        return (QuicklyCheckupV2CardType[]) $VALUES.clone();
    }
}
