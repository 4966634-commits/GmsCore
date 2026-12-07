package com.heytap.sports.recommend.bean;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Keep
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/heytap/sports/recommend/bean/MenstrualStatusV2;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "MENSTRUAL_OTHER", "MENSTRUAL_PERIOD", "PROLIFERAT_PHASE", "OVULATION_PERIOD", "LUTEAL_PHASE", "PRE_MENSTRUAL_PERIOD", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class MenstrualStatusV2 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MenstrualStatusV2[] $VALUES;
    private final int value;
    public static final MenstrualStatusV2 MENSTRUAL_OTHER = new MenstrualStatusV2("MENSTRUAL_OTHER", 0, 0);
    public static final MenstrualStatusV2 MENSTRUAL_PERIOD = new MenstrualStatusV2("MENSTRUAL_PERIOD", 1, 1);
    public static final MenstrualStatusV2 PROLIFERAT_PHASE = new MenstrualStatusV2("PROLIFERAT_PHASE", 2, 2);
    public static final MenstrualStatusV2 OVULATION_PERIOD = new MenstrualStatusV2("OVULATION_PERIOD", 3, 3);
    public static final MenstrualStatusV2 LUTEAL_PHASE = new MenstrualStatusV2("LUTEAL_PHASE", 4, 4);
    public static final MenstrualStatusV2 PRE_MENSTRUAL_PERIOD = new MenstrualStatusV2("PRE_MENSTRUAL_PERIOD", 5, 5);

    private static final /* synthetic */ MenstrualStatusV2[] $values() {
        return new MenstrualStatusV2[]{MENSTRUAL_OTHER, MENSTRUAL_PERIOD, PROLIFERAT_PHASE, OVULATION_PERIOD, LUTEAL_PHASE, PRE_MENSTRUAL_PERIOD};
    }

    static {
        MenstrualStatusV2[] menstrualStatusV2Arr$values = $values();
        $VALUES = menstrualStatusV2Arr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(menstrualStatusV2Arr$values);
    }

    private MenstrualStatusV2(String str, int i, int i2) {
        this.value = i2;
    }

    @NotNull
    public static EnumEntries<MenstrualStatusV2> getEntries() {
        return $ENTRIES;
    }

    public static MenstrualStatusV2 valueOf(String str) {
        return (MenstrualStatusV2) Enum.valueOf(MenstrualStatusV2.class, str);
    }

    public static MenstrualStatusV2[] values() {
        return (MenstrualStatusV2[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
