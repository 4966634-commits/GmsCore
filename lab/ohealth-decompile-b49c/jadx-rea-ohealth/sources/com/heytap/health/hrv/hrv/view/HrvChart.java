package com.heytap.health.hrv.hrv.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.CombinedData;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.model.GradientColor;
import com.github.mikephil.charting.renderer.DataRenderer;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.core.widget.charts.GluCombineChart;
import com.heytap.health.core.widget.charts.data.HealthLineCandleCombinedData;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.renderer.GluCombinedChartRenderer;
import com.heytap.health.hrv.R$color;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.wv8;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0018\u001a\u00020\f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u0017\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/heytap/health/hrv/hrv/view/HrvChart;", "Lcom/heytap/health/core/widget/charts/GluCombineChart;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", DBTableConstants.BreathRateTable.CONFIG, "()V", "maxValue", "minValue", "b", "(II)V", "", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "lineData", "", "chartStartTime", "c", "(Ljava/util/List;J)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "J", "getChartStartTime", "()J", "setChartStartTime", "(J)V", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class HrvChart extends GluCombineChart {

    /* renamed from: i, reason: from kotlin metadata */
    public long chartStartTime;

    public HrvChart(@Nullable Context context) {
        super(context);
        config();
    }

    private final void config() {
        if (ml0.o(getContext())) {
            DataRenderer dataRenderer = this.mRenderer;
            Intrinsics.checkNotNull(dataRenderer, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.GluCombinedChartRenderer");
            Context context = getContext();
            int i = R$color.health_hrv_chart_line_color;
            ((GluCombinedChartRenderer) dataRenderer).setGradientColor(null, new GradientColor(ContextCompat.getColor(context, i), ContextCompat.getColor(getContext(), i)), new GradientColor(ContextCompat.getColor(getContext(), i), ContextCompat.getColor(getContext(), i)), new GradientColor(ContextCompat.getColor(getContext(), i), ContextCompat.getColor(getContext(), i)));
            DataRenderer dataRenderer2 = this.mRenderer;
            Intrinsics.checkNotNull(dataRenderer2, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.GluCombinedChartRenderer");
            ((GluCombinedChartRenderer) dataRenderer2).setMaskColor(ContextCompat.getColor(getContext(), com.heytap.health.lib_chart.R$color.lib_chart_glu_mask_color_night));
            setLineColor(ContextCompat.getColor(getContext(), i));
            setLineColor2(ContextCompat.getColor(getContext(), com.heytap.health.lib_chart.R$color.lib_chart_B3B3B3));
            setBarColor(ContextCompat.getColor(getContext(), i));
        } else {
            DataRenderer dataRenderer3 = this.mRenderer;
            Intrinsics.checkNotNull(dataRenderer3, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.GluCombinedChartRenderer");
            Context context2 = getContext();
            int i2 = R$color.health_hrv_chart_line_color;
            ((GluCombinedChartRenderer) dataRenderer3).setGradientColor(null, new GradientColor(ContextCompat.getColor(context2, i2), ContextCompat.getColor(getContext(), i2)), new GradientColor(ContextCompat.getColor(getContext(), i2), ContextCompat.getColor(getContext(), i2)), new GradientColor(ContextCompat.getColor(getContext(), i2), ContextCompat.getColor(getContext(), i2)));
            DataRenderer dataRenderer4 = this.mRenderer;
            Intrinsics.checkNotNull(dataRenderer4, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.GluCombinedChartRenderer");
            ((GluCombinedChartRenderer) dataRenderer4).setMaskColor(ContextCompat.getColor(getContext(), com.heytap.health.lib_chart.R$color.lib_chart_glu_mask_color));
            setLineColor(ContextCompat.getColor(getContext(), i2));
            setLineColor2(ContextCompat.getColor(getContext(), com.heytap.health.lib_chart.R$color.lib_chart_B3B3B3));
            setBarColor(ContextCompat.getColor(getContext(), i2));
        }
        DataRenderer dataRenderer5 = this.mRenderer;
        Intrinsics.checkNotNull(dataRenderer5, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.GluCombinedChartRenderer");
        ((GluCombinedChartRenderer) dataRenderer5).setXCutInterval(24.0f);
    }

    public final void b(int maxValue, int minValue) {
        int iCeil = (int) ((Math.ceil(minValue / 20.0d) - 1) * 20);
        if (iCeil < 0) {
            iCeil = 0;
        }
        setYAxisRightValues(new float[]{iCeil, ((r8 - iCeil) / 2) + iCeil, ((maxValue / 20) + 1) * 20});
    }

    public final void c(@NotNull List<? extends TimeStampedData> lineData, long chartStartTime) {
        Intrinsics.checkNotNullParameter(lineData, "lineData");
        this.chartStartTime = chartStartTime;
        ArrayList arrayList = new ArrayList();
        int size = lineData.size();
        for (int i = 0; i < size; i++) {
            TimeStampedData timeStampedData = lineData.get(i);
            wv8 wv8Var = wv8.a;
            arrayList.add(new Entry(wv8Var.e(wv8Var.i(chartStartTime), wv8Var.i(timeStampedData.getTimestamp())), timeStampedData.getY(), timeStampedData));
        }
        LineDataSet lineDataSet = new LineDataSet(arrayList, "");
        lineDataSet.setDrawCircles(false);
        lineDataSet.setDrawCircleHole(false);
        lineDataSet.setAxisDependency(YAxis.AxisDependency.RIGHT);
        lineDataSet.setDrawValues(false);
        lineDataSet.setMode(LineDataSet.Mode.HORIZONTAL_BEZIER);
        lineDataSet.setDrawHighlightIndicators(false);
        lineDataSet.setColor(getLineColor());
        lineDataSet.setLineWidth(getLineStrokeWidth());
        lineDataSet.setDrawFilled(false);
        lineDataSet.setHighlightEnabled(getLineMode());
        HealthLineCandleCombinedData healthLineCandleCombinedData = new HealthLineCandleCombinedData(lineDataSet, null, 2, null);
        healthLineCandleCombinedData.setData(new LineData(lineDataSet));
        setData((CombinedData) healthLineCandleCombinedData);
    }

    public final long getChartStartTime() {
        return this.chartStartTime;
    }

    public final void setChartStartTime(long j) {
        this.chartStartTime = j;
    }

    public HrvChart(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        config();
    }

    public HrvChart(@Nullable Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        config();
    }
}
