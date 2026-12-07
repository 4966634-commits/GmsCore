package com.heytap.health.menstrual_period.view;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.menstrual_period.R$color;
import com.heytap.health.menstrual_period.R$drawable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B+\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\nj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u0019"}, d2 = {"Lcom/heytap/health/menstrual_period/view/CircleStyle;", "", "textColor", "", "circleBgId", TtmlNode.TEXT_EMPHASIS_MARK_DOT, "selectedColor", "<init>", "(Ljava/lang/String;IIILjava/lang/Integer;I)V", "getTextColor", "()I", "getCircleBgId", "getDot", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSelectedColor", "Period", "PredictPeriod", "PredictPeriodFuture", "Ovulation", "OvulationFuture", "OvulationDay", "OvulationDayFuture", "Future", "NormalDay", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class CircleStyle {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CircleStyle[] $VALUES;
    public static final CircleStyle Future;
    public static final CircleStyle NormalDay;
    public static final CircleStyle Ovulation;
    public static final CircleStyle OvulationDay;
    public static final CircleStyle OvulationDayFuture;
    public static final CircleStyle OvulationFuture;
    public static final CircleStyle Period;
    public static final CircleStyle PredictPeriod;
    public static final CircleStyle PredictPeriodFuture;
    private final int circleBgId;

    @Nullable
    private final Integer dot;
    private final int selectedColor;
    private final int textColor;

    private static final /* synthetic */ CircleStyle[] $values() {
        return new CircleStyle[]{Period, PredictPeriod, PredictPeriodFuture, Ovulation, OvulationFuture, OvulationDay, OvulationDayFuture, Future, NormalDay};
    }

    static {
        int i = R$color.menstrual_circle_period_text;
        int i2 = R$drawable.ic_menstrual_period;
        int i3 = R$color.menstrual_ff688e;
        Period = new CircleStyle("Period", 0, i, i2, null, i3);
        int i4 = R$color.menstrual_000000;
        int i5 = R$drawable.ic_predict_menstrual_period_1;
        PredictPeriod = new CircleStyle("PredictPeriod", 1, i4, i5, null, i3);
        int i6 = R$color.menstrual_predict_period_text;
        PredictPeriodFuture = new CircleStyle("PredictPeriodFuture", 2, i6, i5, null, i3);
        int i7 = R$drawable.ic_ovulation_period;
        int i8 = R$color.menstrual_226BF5;
        Ovulation = new CircleStyle("Ovulation", 3, i4, i7, null, i8);
        OvulationFuture = new CircleStyle("OvulationFuture", 4, i6, i7, null, i8);
        OvulationDay = new CircleStyle("OvulationDay", 5, i, R$drawable.ic_ovulation_period_day, null, i8);
        OvulationDayFuture = new CircleStyle("OvulationDayFuture", 6, i6, R$drawable.ic_ovulation_day_future, null, i8);
        int i9 = R$drawable.month_future_day_bg;
        int i10 = R$color.menstrual_90_E6000000;
        Future = new CircleStyle("Future", 7, i6, i9, null, i10);
        NormalDay = new CircleStyle("NormalDay", 8, i10, R$drawable.month_normal_day_bg, null, i10);
        CircleStyle[] circleStyleArr$values = $values();
        $VALUES = circleStyleArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(circleStyleArr$values);
    }

    private CircleStyle(String str, int i, int i2, int i3, Integer num, int i4) {
        this.textColor = i2;
        this.circleBgId = i3;
        this.dot = num;
        this.selectedColor = i4;
    }

    @NotNull
    public static EnumEntries<CircleStyle> getEntries() {
        return $ENTRIES;
    }

    public static CircleStyle valueOf(String str) {
        return (CircleStyle) Enum.valueOf(CircleStyle.class, str);
    }

    public static CircleStyle[] values() {
        return (CircleStyle[]) $VALUES.clone();
    }

    public final int getCircleBgId() {
        return this.circleBgId;
    }

    @Nullable
    public final Integer getDot() {
        return this.dot;
    }

    public final int getSelectedColor() {
        return this.selectedColor;
    }

    public final int getTextColor() {
        return this.textColor;
    }
}
