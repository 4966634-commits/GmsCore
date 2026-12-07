package com.heytap.sports.recommend.bean;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Keep
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/sports/recommend/bean/MENSTRUAL_STATUS;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "MENSTRUAL_PHASE", "FOLLICULAR_PHASE", "OVULATION_PHASE", "LUTEAL_PHASE", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class MENSTRUAL_STATUS {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MENSTRUAL_STATUS[] $VALUES;
    private final int value;
    public static final MENSTRUAL_STATUS MENSTRUAL_PHASE = new MENSTRUAL_STATUS("MENSTRUAL_PHASE", 0, 1);
    public static final MENSTRUAL_STATUS FOLLICULAR_PHASE = new MENSTRUAL_STATUS("FOLLICULAR_PHASE", 1, 2);
    public static final MENSTRUAL_STATUS OVULATION_PHASE = new MENSTRUAL_STATUS("OVULATION_PHASE", 2, 3);
    public static final MENSTRUAL_STATUS LUTEAL_PHASE = new MENSTRUAL_STATUS("LUTEAL_PHASE", 3, 4);

    private static final /* synthetic */ MENSTRUAL_STATUS[] $values() {
        return new MENSTRUAL_STATUS[]{MENSTRUAL_PHASE, FOLLICULAR_PHASE, OVULATION_PHASE, LUTEAL_PHASE};
    }

    static {
        MENSTRUAL_STATUS[] menstrual_statusArr$values = $values();
        $VALUES = menstrual_statusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(menstrual_statusArr$values);
    }

    private MENSTRUAL_STATUS(String str, int i, int i2) {
        this.value = i2;
    }

    @NotNull
    public static EnumEntries<MENSTRUAL_STATUS> getEntries() {
        return $ENTRIES;
    }

    public static MENSTRUAL_STATUS valueOf(String str) {
        return (MENSTRUAL_STATUS) Enum.valueOf(MENSTRUAL_STATUS.class, str);
    }

    public static MENSTRUAL_STATUS[] values() {
        return (MENSTRUAL_STATUS[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
