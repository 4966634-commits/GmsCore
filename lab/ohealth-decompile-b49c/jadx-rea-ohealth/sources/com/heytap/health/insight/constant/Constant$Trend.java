package com.heytap.health.insight.constant;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"com/heytap/health/insight/constant/Constant$Trend", "", "Lcom/heytap/health/insight/constant/Constant$Trend;", "", "value", "<init>", "(Ljava/lang/String;II)V", "I", "getValue", "()I", "INC", "DEC", "FLAT", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class Constant$Trend {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Constant$Trend[] $VALUES;
    private final int value;
    public static final Constant$Trend INC = new Constant$Trend("INC", 0, 0);
    public static final Constant$Trend DEC = new Constant$Trend("DEC", 1, 1);
    public static final Constant$Trend FLAT = new Constant$Trend("FLAT", 2, 2);

    private static final /* synthetic */ Constant$Trend[] $values() {
        return new Constant$Trend[]{INC, DEC, FLAT};
    }

    static {
        Constant$Trend[] constant$TrendArr$values = $values();
        $VALUES = constant$TrendArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(constant$TrendArr$values);
    }

    private Constant$Trend(String str, int i, int i2) {
        this.value = i2;
    }

    @NotNull
    public static EnumEntries<Constant$Trend> getEntries() {
        return $ENTRIES;
    }

    public static Constant$Trend valueOf(String str) {
        return (Constant$Trend) Enum.valueOf(Constant$Trend.class, str);
    }

    public static Constant$Trend[] values() {
        return (Constant$Trend[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
