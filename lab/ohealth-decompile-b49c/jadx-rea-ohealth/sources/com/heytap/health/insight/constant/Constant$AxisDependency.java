package com.heytap.health.insight.constant;

import com.heytap.health.watchface.business.creation.category.template.engine.parser.FontOption;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"com/heytap/health/insight/constant/Constant$AxisDependency", "", "Lcom/heytap/health/insight/constant/Constant$AxisDependency;", "", "value", "<init>", "(Ljava/lang/String;II)V", "I", "getValue", "()I", FontOption.ALIGN_LEFT, FontOption.ALIGN_RIGHT, "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class Constant$AxisDependency {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Constant$AxisDependency[] $VALUES;
    public static final Constant$AxisDependency LEFT = new Constant$AxisDependency(FontOption.ALIGN_LEFT, 0, 0);
    public static final Constant$AxisDependency RIGHT = new Constant$AxisDependency(FontOption.ALIGN_RIGHT, 1, 1);
    private final int value;

    private static final /* synthetic */ Constant$AxisDependency[] $values() {
        return new Constant$AxisDependency[]{LEFT, RIGHT};
    }

    static {
        Constant$AxisDependency[] constant$AxisDependencyArr$values = $values();
        $VALUES = constant$AxisDependencyArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(constant$AxisDependencyArr$values);
    }

    private Constant$AxisDependency(String str, int i, int i2) {
        this.value = i2;
    }

    @NotNull
    public static EnumEntries<Constant$AxisDependency> getEntries() {
        return $ENTRIES;
    }

    public static Constant$AxisDependency valueOf(String str) {
        return (Constant$AxisDependency) Enum.valueOf(Constant$AxisDependency.class, str);
    }

    public static Constant$AxisDependency[] values() {
        return (Constant$AxisDependency[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
