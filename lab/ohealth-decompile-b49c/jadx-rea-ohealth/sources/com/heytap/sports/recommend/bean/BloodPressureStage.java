package com.heytap.sports.recommend.bean;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Keep
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/sports/recommend/bean/BloodPressureStage;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "BLOOD_PRESSURE_NULL", "BLOOD_PRESSURE_KNOWN", "BLOOD_PRESSURE_SUSPECTED", "BLOOD_PRESSURE_NOT_FOUND", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class BloodPressureStage {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BloodPressureStage[] $VALUES;
    private final int value;
    public static final BloodPressureStage BLOOD_PRESSURE_NULL = new BloodPressureStage("BLOOD_PRESSURE_NULL", 0, 0);
    public static final BloodPressureStage BLOOD_PRESSURE_KNOWN = new BloodPressureStage("BLOOD_PRESSURE_KNOWN", 1, 1);
    public static final BloodPressureStage BLOOD_PRESSURE_SUSPECTED = new BloodPressureStage("BLOOD_PRESSURE_SUSPECTED", 2, 2);
    public static final BloodPressureStage BLOOD_PRESSURE_NOT_FOUND = new BloodPressureStage("BLOOD_PRESSURE_NOT_FOUND", 3, 3);

    private static final /* synthetic */ BloodPressureStage[] $values() {
        return new BloodPressureStage[]{BLOOD_PRESSURE_NULL, BLOOD_PRESSURE_KNOWN, BLOOD_PRESSURE_SUSPECTED, BLOOD_PRESSURE_NOT_FOUND};
    }

    static {
        BloodPressureStage[] bloodPressureStageArr$values = $values();
        $VALUES = bloodPressureStageArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(bloodPressureStageArr$values);
    }

    private BloodPressureStage(String str, int i, int i2) {
        this.value = i2;
    }

    @NotNull
    public static EnumEntries<BloodPressureStage> getEntries() {
        return $ENTRIES;
    }

    public static BloodPressureStage valueOf(String str) {
        return (BloodPressureStage) Enum.valueOf(BloodPressureStage.class, str);
    }

    public static BloodPressureStage[] values() {
        return (BloodPressureStage[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
