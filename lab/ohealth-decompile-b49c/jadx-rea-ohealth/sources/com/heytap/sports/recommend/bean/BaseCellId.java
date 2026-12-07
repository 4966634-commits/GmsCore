package com.heytap.sports.recommend.bean;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Keep
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/heytap/sports/recommend/bean/BaseCellId;", "", "<init>", "(Ljava/lang/String;I)V", "B_NULL", "WRIST_TEMP", "OXYGEN", "MENSTRUAL", "BLOOD_PRESSURE", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class BaseCellId {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BaseCellId[] $VALUES;
    public static final BaseCellId B_NULL = new BaseCellId("B_NULL", 0);
    public static final BaseCellId WRIST_TEMP = new BaseCellId("WRIST_TEMP", 1);
    public static final BaseCellId OXYGEN = new BaseCellId("OXYGEN", 2);
    public static final BaseCellId MENSTRUAL = new BaseCellId("MENSTRUAL", 3);
    public static final BaseCellId BLOOD_PRESSURE = new BaseCellId("BLOOD_PRESSURE", 4);

    private static final /* synthetic */ BaseCellId[] $values() {
        return new BaseCellId[]{B_NULL, WRIST_TEMP, OXYGEN, MENSTRUAL, BLOOD_PRESSURE};
    }

    static {
        BaseCellId[] baseCellIdArr$values = $values();
        $VALUES = baseCellIdArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(baseCellIdArr$values);
    }

    private BaseCellId(String str, int i) {
    }

    @NotNull
    public static EnumEntries<BaseCellId> getEntries() {
        return $ENTRIES;
    }

    public static BaseCellId valueOf(String str) {
        return (BaseCellId) Enum.valueOf(BaseCellId.class, str);
    }

    public static BaseCellId[] values() {
        return (BaseCellId[]) $VALUES.clone();
    }
}
