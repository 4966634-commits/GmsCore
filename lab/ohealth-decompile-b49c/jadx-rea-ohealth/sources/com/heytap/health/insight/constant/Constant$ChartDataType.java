package com.heytap.health.insight.constant;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"com/heytap/health/insight/constant/Constant$ChartDataType", "", "Lcom/heytap/health/insight/constant/Constant$ChartDataType;", "", "type", "<init>", "(Ljava/lang/String;II)V", "I", "getType", "()I", "LINE", "BAR", "STACKED_BAR", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class Constant$ChartDataType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Constant$ChartDataType[] $VALUES;
    private final int type;
    public static final Constant$ChartDataType LINE = new Constant$ChartDataType("LINE", 0, 0);
    public static final Constant$ChartDataType BAR = new Constant$ChartDataType("BAR", 1, 1);
    public static final Constant$ChartDataType STACKED_BAR = new Constant$ChartDataType("STACKED_BAR", 2, 2);

    private static final /* synthetic */ Constant$ChartDataType[] $values() {
        return new Constant$ChartDataType[]{LINE, BAR, STACKED_BAR};
    }

    static {
        Constant$ChartDataType[] constant$ChartDataTypeArr$values = $values();
        $VALUES = constant$ChartDataTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(constant$ChartDataTypeArr$values);
    }

    private Constant$ChartDataType(String str, int i, int i2) {
        this.type = i2;
    }

    @NotNull
    public static EnumEntries<Constant$ChartDataType> getEntries() {
        return $ENTRIES;
    }

    public static Constant$ChartDataType valueOf(String str) {
        return (Constant$ChartDataType) Enum.valueOf(Constant$ChartDataType.class, str);
    }

    public static Constant$ChartDataType[] values() {
        return (Constant$ChartDataType[]) $VALUES.clone();
    }

    public final int getType() {
        return this.type;
    }
}
