package com.heytap.health.core.widget.charts;

import com.heytap.databaseengine.apiv2.health.HeytapHealthParams;
import com.heytap.health.lib_chart.R$color;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/heytap/health/core/widget/charts/CrossAnalysisCompat;", "", "<init>", "()V", "CompatColor", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class CrossAnalysisCompat {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001BA\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rj\u0002\b\u0014¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/core/widget/charts/CrossAnalysisCompat$CompatColor;", "", "barNormal", "", "barHighlight", "circleNormal", "circleHighlight", "limitNormal", "limitHighlight", "lineColor", "<init>", "(Ljava/lang/String;IIIIIIII)V", "getBarNormal", "()I", "getBarHighlight", "getCircleNormal", "getCircleHighlight", "getLimitNormal", "getLimitHighlight", "getLineColor", HeytapHealthParams.SLEEP, "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CompatColor {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ CompatColor[] $VALUES;
        public static final CompatColor SLEEP;
        private final int barHighlight;
        private final int barNormal;
        private final int circleHighlight;
        private final int circleNormal;
        private final int limitHighlight;
        private final int limitNormal;
        private final int lineColor;

        private static final /* synthetic */ CompatColor[] $values() {
            return new CompatColor[]{SLEEP};
        }

        static {
            int i = R$color.lib_chart_ecg_axis_middle_line;
            int i2 = R$color.lib_chart_d6d2ff;
            int i3 = R$color.lib_chart_B3B3B3;
            int i4 = R$color.lib_chart_7366FF;
            SLEEP = new CompatColor(HeytapHealthParams.SLEEP, 0, i, i2, i3, i4, i4, i4, R$color.lib_chart_66A75FFF);
            CompatColor[] compatColorArr$values = $values();
            $VALUES = compatColorArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(compatColorArr$values);
        }

        private CompatColor(String str, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            this.barNormal = i2;
            this.barHighlight = i3;
            this.circleNormal = i4;
            this.circleHighlight = i5;
            this.limitNormal = i6;
            this.limitHighlight = i7;
            this.lineColor = i8;
        }

        @NotNull
        public static EnumEntries<CompatColor> getEntries() {
            return $ENTRIES;
        }

        public static CompatColor valueOf(String str) {
            return (CompatColor) Enum.valueOf(CompatColor.class, str);
        }

        public static CompatColor[] values() {
            return (CompatColor[]) $VALUES.clone();
        }

        public final int getBarHighlight() {
            return this.barHighlight;
        }

        public final int getBarNormal() {
            return this.barNormal;
        }

        public final int getCircleHighlight() {
            return this.circleHighlight;
        }

        public final int getCircleNormal() {
            return this.circleNormal;
        }

        public final int getLimitHighlight() {
            return this.limitHighlight;
        }

        public final int getLimitNormal() {
            return this.limitNormal;
        }

        public final int getLineColor() {
            return this.lineColor;
        }
    }
}
