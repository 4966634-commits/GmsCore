package com.heytap.health.core.widget.charts.data;

import com.github.mikephil.charting.components.LimitLine;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.FontOption;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0013B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\u0003J\u0006\u0010\u0012\u001a\u00020\u0003R\u000e\u0010\t\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/core/widget/charts/data/HealthLimitLine;", "Lcom/github/mikephil/charting/components/LimitLine;", "limit", "", "<init>", "(F)V", "label", "", "(FLjava/lang/String;)V", "value", "limitLabelPosition2", "Lcom/heytap/health/core/widget/charts/data/HealthLimitLine$LimitLabelPosition2;", "getLimitLabelPosition2", "()Lcom/heytap/health/core/widget/charts/data/HealthLimitLine$LimitLabelPosition2;", "setLimitLabelPosition2", "(Lcom/heytap/health/core/widget/charts/data/HealthLimitLine$LimitLabelPosition2;)V", "setDrawValue", "", "getValue", "LimitLabelPosition2", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class HealthLimitLine extends LimitLine {

    @NotNull
    private LimitLabelPosition2 limitLabelPosition2;
    private float value;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/health/core/widget/charts/data/HealthLimitLine$LimitLabelPosition2;", "", "<init>", "(Ljava/lang/String;I)V", FontOption.ALIGN_LEFT, "TOP", FontOption.ALIGN_RIGHT, "BOTTOM", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LimitLabelPosition2 {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ LimitLabelPosition2[] $VALUES;
        public static final LimitLabelPosition2 LEFT = new LimitLabelPosition2(FontOption.ALIGN_LEFT, 0);
        public static final LimitLabelPosition2 TOP = new LimitLabelPosition2("TOP", 1);
        public static final LimitLabelPosition2 RIGHT = new LimitLabelPosition2(FontOption.ALIGN_RIGHT, 2);
        public static final LimitLabelPosition2 BOTTOM = new LimitLabelPosition2("BOTTOM", 3);

        private static final /* synthetic */ LimitLabelPosition2[] $values() {
            return new LimitLabelPosition2[]{LEFT, TOP, RIGHT, BOTTOM};
        }

        static {
            LimitLabelPosition2[] limitLabelPosition2Arr$values = $values();
            $VALUES = limitLabelPosition2Arr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(limitLabelPosition2Arr$values);
        }

        private LimitLabelPosition2(String str, int i) {
        }

        @NotNull
        public static EnumEntries<LimitLabelPosition2> getEntries() {
            return $ENTRIES;
        }

        public static LimitLabelPosition2 valueOf(String str) {
            return (LimitLabelPosition2) Enum.valueOf(LimitLabelPosition2.class, str);
        }

        public static LimitLabelPosition2[] values() {
            return (LimitLabelPosition2[]) $VALUES.clone();
        }
    }

    public HealthLimitLine(float f) {
        super(f);
        this.limitLabelPosition2 = LimitLabelPosition2.LEFT;
    }

    @NotNull
    public final LimitLabelPosition2 getLimitLabelPosition2() {
        return this.limitLabelPosition2;
    }

    public final float getValue() {
        return this.value;
    }

    public final void setDrawValue(float value) {
        this.value = value;
    }

    public final void setLimitLabelPosition2(@NotNull LimitLabelPosition2 limitLabelPosition2) {
        Intrinsics.checkNotNullParameter(limitLabelPosition2, "<set-?>");
        this.limitLabelPosition2 = limitLabelPosition2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HealthLimitLine(float f, @NotNull String label) {
        super(f, label);
        Intrinsics.checkNotNullParameter(label, "label");
        this.limitLabelPosition2 = LimitLabelPosition2.LEFT;
    }
}
