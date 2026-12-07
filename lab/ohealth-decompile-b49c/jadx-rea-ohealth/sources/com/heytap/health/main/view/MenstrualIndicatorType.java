package com.heytap.health.main.view;

import com.heytap.health.health.impl.R$drawable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/heytap/health/main/view/MenstrualIndicatorType;", "", "resId", "", "<init>", "(Ljava/lang/String;II)V", "getResId", "()I", "EMPTY", "PINK", "BLUE", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class MenstrualIndicatorType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MenstrualIndicatorType[] $VALUES;
    private final int resId;
    public static final MenstrualIndicatorType EMPTY = new MenstrualIndicatorType("EMPTY", 0, R$drawable.health_menstrual_chart_indicator_empty);
    public static final MenstrualIndicatorType PINK = new MenstrualIndicatorType("PINK", 1, R$drawable.health_menstrual_chart_indicator);
    public static final MenstrualIndicatorType BLUE = new MenstrualIndicatorType("BLUE", 2, R$drawable.health_menstrual_chart_indicator_blue);

    private static final /* synthetic */ MenstrualIndicatorType[] $values() {
        return new MenstrualIndicatorType[]{EMPTY, PINK, BLUE};
    }

    static {
        MenstrualIndicatorType[] menstrualIndicatorTypeArr$values = $values();
        $VALUES = menstrualIndicatorTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(menstrualIndicatorTypeArr$values);
    }

    private MenstrualIndicatorType(String str, int i, int i2) {
        this.resId = i2;
    }

    @NotNull
    public static EnumEntries<MenstrualIndicatorType> getEntries() {
        return $ENTRIES;
    }

    public static MenstrualIndicatorType valueOf(String str) {
        return (MenstrualIndicatorType) Enum.valueOf(MenstrualIndicatorType.class, str);
    }

    public static MenstrualIndicatorType[] values() {
        return (MenstrualIndicatorType[]) $VALUES.clone();
    }

    public final int getResId() {
        return this.resId;
    }
}
