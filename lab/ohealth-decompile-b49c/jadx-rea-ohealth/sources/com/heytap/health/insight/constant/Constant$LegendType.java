package com.heytap.health.insight.constant;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"com/heytap/health/insight/constant/Constant$LegendType", "", "Lcom/heytap/health/insight/constant/Constant$LegendType;", "", "type", "<init>", "(Ljava/lang/String;II)V", "I", "getType", "()I", "ROUND", "RECT", "ROUND_RECT_CROSS", "DOTTED", "STACKED_BAR", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class Constant$LegendType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Constant$LegendType[] $VALUES;
    private final int type;
    public static final Constant$LegendType ROUND = new Constant$LegendType("ROUND", 0, 0);
    public static final Constant$LegendType RECT = new Constant$LegendType("RECT", 1, 1);
    public static final Constant$LegendType ROUND_RECT_CROSS = new Constant$LegendType("ROUND_RECT_CROSS", 2, 3);
    public static final Constant$LegendType DOTTED = new Constant$LegendType("DOTTED", 3, 2);
    public static final Constant$LegendType STACKED_BAR = new Constant$LegendType("STACKED_BAR", 4, 4);

    private static final /* synthetic */ Constant$LegendType[] $values() {
        return new Constant$LegendType[]{ROUND, RECT, ROUND_RECT_CROSS, DOTTED, STACKED_BAR};
    }

    static {
        Constant$LegendType[] constant$LegendTypeArr$values = $values();
        $VALUES = constant$LegendTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(constant$LegendTypeArr$values);
    }

    private Constant$LegendType(String str, int i, int i2) {
        this.type = i2;
    }

    @NotNull
    public static EnumEntries<Constant$LegendType> getEntries() {
        return $ENTRIES;
    }

    public static Constant$LegendType valueOf(String str) {
        return (Constant$LegendType) Enum.valueOf(Constant$LegendType.class, str);
    }

    public static Constant$LegendType[] values() {
        return (Constant$LegendType[]) $VALUES.clone();
    }

    public final int getType() {
        return this.type;
    }
}
