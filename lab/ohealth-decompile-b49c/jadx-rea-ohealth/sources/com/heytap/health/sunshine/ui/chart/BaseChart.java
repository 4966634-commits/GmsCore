package com.heytap.health.sunshine.ui.chart;

import android.content.Context;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.util.AttributeSet;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.charts.CombinedChart;
import com.github.mikephil.charting.components.AxisBase;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.CombinedData;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.renderer.DataRenderer;
import com.github.mikephil.charting.renderer.XAxisRenderer;
import com.github.mikephil.charting.renderer.YAxisRenderer;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.band.cities.CityBean;
import com.heytap.health.core.widget.charts.ControllableOffsetCombinedChart;
import com.heytap.health.core.widget.charts.data.HealthSingleBarEntry;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.listener.HealthBarLineChartTouchListener;
import com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.LineCombinedChartYAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer;
import com.heytap.health.sunshine.R$color;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.ytl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b$\b\u0007\u0018\u0000 n2\u00020\u0001:\u0001oB\u0013\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ!\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001a\u001a\u00020\u00112\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001c\u001a\u00020\u00112\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\fH\u0014¢\u0006\u0004\b\u001d\u0010\u000eJ\u0015\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u0013¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010#\u001a\u00020\f2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u0015\u0010%\u001a\u00020\f2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b%\u0010$J\u0015\u0010(\u001a\u00020\f2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J%\u0010+\u001a\u00020\f2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b+\u0010,J\u001b\u0010-\u001a\u00020\f2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017¢\u0006\u0004\b-\u0010.J\u0015\u00101\u001a\u00020\f2\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J\u0017\u00105\u001a\u00020\f2\b\u00104\u001a\u0004\u0018\u000103¢\u0006\u0004\b5\u00106J\u0015\u00108\u001a\u00020\f2\u0006\u00107\u001a\u00020\t¢\u0006\u0004\b8\u00109J\u001b\u0010;\u001a\u00020\f2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\t0\u0017¢\u0006\u0004\b;\u0010.J\u0015\u0010=\u001a\u00020\f2\u0006\u0010<\u001a\u00020\t¢\u0006\u0004\b=\u00109R\"\u0010C\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010)R\"\u0010K\u001a\u00020D8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR$\u0010S\u001a\u0004\u0018\u00010L8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR$\u0010W\u001a\u0004\u0018\u00010L8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010N\u001a\u0004\bU\u0010P\"\u0004\bV\u0010RR\"\u0010]\u001a\u00020/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u00102R\"\u0010c\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u00109R\"\u0010i\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010 R\"\u0010m\u001a\u00020/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bj\u0010Y\u001a\u0004\bk\u0010[\"\u0004\bl\u00102¨\u0006p"}, d2 = {"Lcom/heytap/health/sunshine/ui/chart/BaseChart;", "Lcom/heytap/health/core/widget/charts/ControllableOffsetCombinedChart;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", DBTableConstants.BreathRateTable.CONFIG, "()V", "initXAxisFormatter", "initYAxisFormatter", "Lcom/github/mikephil/charting/data/BarDataSet;", "barDataSet", "", "barWidth", "d", "(Lcom/github/mikephil/charting/data/BarDataSet;F)V", "", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "barData", "b", "(Ljava/util/List;)Lcom/github/mikephil/charting/data/BarDataSet;", "c", "init", "extraSpace", "setExtraSpace", "(F)V", "", "timestamp", "setTimeXAxisMinimum", "(J)V", "setTimeXAxisMaximum", "", "xMaximum", "setXAxisMaximum", "(D)V", "barDatas", "e", "(Ljava/util/List;F)V", "setBarEntryDataYear", "(Ljava/util/List;)V", "", "drawZeroGridLine", "setDrawZeroGridLine", "(Z)V", "", CityBean.POS, "setGridLinePos", "([F)V", "type", "setChartType", "(I)V", "baselines", "setBaseLines", "color", "setChartBackgroundColor", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "D", "getXStart", "()D", "setXStart", "xStart", "Lcom/heytap/health/core/widget/charts/data/TimeUnit;", "j", "Lcom/heytap/health/core/widget/charts/data/TimeUnit;", "getXAxisTimeUnit", "()Lcom/heytap/health/core/widget/charts/data/TimeUnit;", "setXAxisTimeUnit", "(Lcom/heytap/health/core/widget/charts/data/TimeUnit;)V", "xAxisTimeUnit", "Lcom/heytap/health/core/widget/charts/formatter/AxisValueFormatter;", "k", "Lcom/heytap/health/core/widget/charts/formatter/AxisValueFormatter;", "getXAxisValueFormatter", "()Lcom/heytap/health/core/widget/charts/formatter/AxisValueFormatter;", "setXAxisValueFormatter", "(Lcom/heytap/health/core/widget/charts/formatter/AxisValueFormatter;)V", "xAxisValueFormatter", CmcdData.STREAM_TYPE_LIVE, "getYAxisValueFormatter", "setYAxisValueFormatter", "yAxisValueFormatter", CmcdData.OBJECT_TYPE_MANIFEST, "Z", "getShowYAxisStartLine", "()Z", "setShowYAxisStartLine", "showYAxisStartLine", "n", "I", "getLineColor", "()I", "setLineColor", "lineColor", "o", UserInfo.SEX_FEMALE, "getExtraXAxisSpace", "()F", "setExtraXAxisSpace", "extraXAxisSpace", TtmlNode.TAG_P, "getIfIntercept", "setIfIntercept", "ifIntercept", "q", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class BaseChart extends ControllableOffsetCombinedChart {
    public static final int r = 8;

    /* renamed from: i, reason: from kotlin metadata */
    public double xStart;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public TimeUnit xAxisTimeUnit;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public AxisValueFormatter xAxisValueFormatter;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public AxisValueFormatter yAxisValueFormatter;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean showYAxisStartLine;

    /* renamed from: n, reason: from kotlin metadata */
    public int lineColor;

    /* renamed from: o, reason: from kotlin metadata */
    public float extraXAxisSpace;

    /* renamed from: p, reason: from kotlin metadata */
    public boolean ifIntercept;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"com/heytap/health/sunshine/ui/chart/BaseChart$b", "Lcom/github/mikephil/charting/formatter/ValueFormatter;", "", "value", "Lcom/github/mikephil/charting/components/AxisBase;", "axis", "", "getAxisLabel", "(FLcom/github/mikephil/charting/components/AxisBase;)Ljava/lang/String;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/Map;", "labelCache", "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends ValueFormatter {

        /* renamed from: a, reason: from kotlin metadata */
        public final Map<String, String> labelCache = new HashMap();

        public b() {
        }

        @Override // com.github.mikephil.charting.formatter.ValueFormatter
        public String getAxisLabel(float value, AxisBase axis) {
            Intrinsics.checkNotNullParameter(axis, "axis");
            if (BaseChart.this.getXAxisValueFormatter() == null) {
                String axisLabel = super.getAxisLabel(value, axis);
                Intrinsics.checkNotNull(axisLabel);
                return axisLabel;
            }
            int length = axis.mEntries.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                }
                if (value == axis.mEntries[i]) {
                    break;
                }
                i++;
            }
            double d = value;
            String str = i + "_" + (BaseChart.this.getXStart() + d);
            String axisLabel2 = this.labelCache.get(str);
            if (TextUtils.isEmpty(axisLabel2)) {
                double xStart = BaseChart.this.getXStart() + d;
                AxisValueFormatter xAxisValueFormatter = BaseChart.this.getXAxisValueFormatter();
                Intrinsics.checkNotNull(xAxisValueFormatter);
                axisLabel2 = xAxisValueFormatter.getAxisLabel(i, xStart);
                this.labelCache.put(str, axisLabel2);
            }
            Intrinsics.checkNotNull(axisLabel2);
            return axisLabel2;
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"com/heytap/health/sunshine/ui/chart/BaseChart$c", "Lcom/github/mikephil/charting/formatter/ValueFormatter;", "", "value", "Lcom/github/mikephil/charting/components/AxisBase;", "axis", "", "getAxisLabel", "(FLcom/github/mikephil/charting/components/AxisBase;)Ljava/lang/String;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/Map;", "labelCache", "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends ValueFormatter {

        /* renamed from: a, reason: from kotlin metadata */
        public final Map<String, String> labelCache = new HashMap();

        public c() {
        }

        @Override // com.github.mikephil.charting.formatter.ValueFormatter
        public String getAxisLabel(float value, AxisBase axis) {
            Intrinsics.checkNotNullParameter(axis, "axis");
            if (BaseChart.this.getYAxisValueFormatter() == null) {
                String axisLabel = super.getAxisLabel(value, axis);
                Intrinsics.checkNotNull(axisLabel);
                return axisLabel;
            }
            int length = axis.mEntries.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                }
                if (value == axis.mEntries[i]) {
                    break;
                }
                i++;
            }
            if (!BaseChart.this.getShowYAxisStartLine() && i <= 0) {
                String axisLabel2 = super.getAxisLabel(value, axis);
                Intrinsics.checkNotNullExpressionValue(axisLabel2, "getAxisLabel(...)");
                return axisLabel2;
            }
            if (!BaseChart.this.getShowYAxisStartLine()) {
                i--;
            }
            String str = i + "_" + value;
            String axisLabel3 = this.labelCache.get(str);
            if (TextUtils.isEmpty(axisLabel3)) {
                AxisValueFormatter yAxisValueFormatter = BaseChart.this.getYAxisValueFormatter();
                Intrinsics.checkNotNull(yAxisValueFormatter);
                axisLabel3 = yAxisValueFormatter.getAxisLabel(i, value);
                this.labelCache.put(str, axisLabel3);
            }
            Intrinsics.checkNotNull(axisLabel3);
            return axisLabel3;
        }
    }

    public BaseChart(@Nullable Context context) {
        super(context);
        this.xAxisTimeUnit = TimeUnit.ORIGINAL;
        this.showYAxisStartLine = true;
        this.lineColor = ContextCompat.getColor(getContext(), R$color.health_sunshine_one);
        config();
    }

    private final BarDataSet b(List<? extends TimeStampedData> barData) {
        ArrayList arrayList = new ArrayList();
        int size = barData.size();
        for (int i = 0; i < size; i++) {
            TimeStampedData timeStampedData = barData.get(i);
            arrayList.add(new HealthSingleBarEntry((float) (this.xAxisTimeUnit.timeStampToUnitDouble(timeStampedData.getTimestamp()) - this.xStart), timeStampedData.getY(), timeStampedData, timeStampedData.getColor(), timeStampedData.getGradientColor()));
        }
        return new BarDataSet(CollectionsKt.toList(arrayList), "");
    }

    private final BarDataSet c(List<? extends TimeStampedData> barData) {
        ArrayList arrayList = new ArrayList();
        int size = barData.size();
        for (int i = 0; i < size; i++) {
            TimeStampedData timeStampedData = barData.get(i);
            arrayList.add(new HealthSingleBarEntry(i, timeStampedData.getY(), timeStampedData, timeStampedData.getColor(), timeStampedData.getGradientColor()));
        }
        return new BarDataSet(arrayList, "");
    }

    private final void config() {
        setExtraTopOffset(65.0f);
        setExtraLeftOffset(0.0f);
        setExtraRightOffset(0.0f);
        setExtraBottomOffset(0.0f);
        getXAxis().setPosition(XAxis.XAxisPosition.BOTTOM);
        getXAxis().setDrawLabels(true);
        getXAxis().setDrawAxisLine(false);
        getXAxis().setLabelCount(2);
        getXAxis().setTextSize(10.0f);
        getXAxis().setDrawGridLines(false);
        getAxisRight().setDrawAxisLine(false);
        getAxisRight().setDrawZeroLine(false);
        getAxisRight().setDrawLabels(true);
        getAxisRight().setAxisMinimum(0.0f);
        getAxisRight().setAxisMaximum(100.0f);
        getAxisRight().setGranularity(1.0f);
        getAxisLeft().setEnabled(false);
        getAxisLeft().setDrawGridLines(false);
        setScaleEnabled(false);
        setPinchZoom(false);
        setHighlightPerDragEnabled(false);
        getDescription().setEnabled(false);
        getLegend().setEnabled(false);
        initXAxisFormatter();
        initYAxisFormatter();
        customOffsetsEnabled(true, false, true, false);
        setOffsets(0.0f, 0.0f, 26.0f, 0.0f);
        if (ml0.o(getContext())) {
            XAxis xAxis = getXAxis();
            Context context = getContext();
            int i = com.heytap.health.lib_chart.R$color.lib_core_charts_axis_label_night;
            xAxis.setTextColor(ContextCompat.getColor(context, i));
            getAxisRight().setTextColor(ContextCompat.getColor(getContext(), i));
            return;
        }
        XAxis xAxis2 = getXAxis();
        Context context2 = getContext();
        int i2 = com.heytap.health.lib_chart.R$color.lib_core_charts_axis_label;
        xAxis2.setTextColor(ContextCompat.getColor(context2, i2));
        getAxisRight().setTextColor(ContextCompat.getColor(getContext(), i2));
    }

    public static /* synthetic */ void f(BaseChart baseChart, List list, float f, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 0.85f;
        }
        baseChart.e(list, f);
    }

    private final void initXAxisFormatter() {
        getXAxis().setValueFormatter(new b());
    }

    private final void initYAxisFormatter() {
        getAxisRight().setValueFormatter(new c());
    }

    public final void d(BarDataSet barDataSet, float barWidth) {
        barDataSet.setDrawValues(false);
        barDataSet.setDrawIcons(false);
        barDataSet.setAxisDependency(YAxis.AxisDependency.RIGHT);
        barDataSet.setHighLightAlpha(0);
        CombinedData combinedData = new CombinedData();
        BarData barData = new BarData(barDataSet);
        barData.setBarWidth(barWidth);
        combinedData.setData(barData);
        setData(combinedData);
        invalidate();
    }

    public final void e(@NotNull List<? extends TimeStampedData> barDatas, float barWidth) {
        Intrinsics.checkNotNullParameter(barDatas, "barDatas");
        d(b(barDatas), barWidth);
    }

    public final float getExtraXAxisSpace() {
        return this.extraXAxisSpace;
    }

    public final boolean getIfIntercept() {
        return this.ifIntercept;
    }

    public final int getLineColor() {
        return this.lineColor;
    }

    public final boolean getShowYAxisStartLine() {
        return this.showYAxisStartLine;
    }

    @NotNull
    public final TimeUnit getXAxisTimeUnit() {
        return this.xAxisTimeUnit;
    }

    @Nullable
    public final AxisValueFormatter getXAxisValueFormatter() {
        return this.xAxisValueFormatter;
    }

    public final double getXStart() {
        return this.xStart;
    }

    @Nullable
    public final AxisValueFormatter getYAxisValueFormatter() {
        return this.yAxisValueFormatter;
    }

    @Override // com.heytap.health.core.widget.charts.ControllableOffsetCombinedChart, com.github.mikephil.charting.charts.CombinedChart, com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.charts.Chart
    public void init() {
        super.init();
        this.mDrawOrder = new CombinedChart.DrawOrder[]{CombinedChart.DrawOrder.BAR, CombinedChart.DrawOrder.CANDLE, CombinedChart.DrawOrder.LINE, CombinedChart.DrawOrder.BUBBLE, CombinedChart.DrawOrder.SCATTER};
        ChartAnimator mAnimator = this.mAnimator;
        Intrinsics.checkNotNullExpressionValue(mAnimator, "mAnimator");
        ViewPortHandler mViewPortHandler = this.mViewPortHandler;
        Intrinsics.checkNotNullExpressionValue(mViewPortHandler, "mViewPortHandler");
        this.mRenderer = new ytl(this, mAnimator, mViewPortHandler);
        this.mAxisRendererRight = new LineCombinedChartYAxisRenderer(this, this.mViewPortHandler, this.mAxisRight, this.mRightAxisTransformer);
        this.mXAxisRenderer = new LineCombinedXAxisRenderer(this.mViewPortHandler, this.mXAxis, this.mLeftAxisTransformer);
        setOnTouchListener((ChartTouchListener) new HealthBarLineChartTouchListener(this, this.mViewPortHandler.getMatrixTouch(), 3.0f));
        setGridLineEndPos(BaseYAxisRenderer.LinePosition.CUSTOM_PERCENT, 0.9f);
        setGridLineStartPos(BaseYAxisRenderer.LinePosition.END, 0.0f);
    }

    public final void setBarEntryDataYear(@NotNull List<? extends TimeStampedData> barDatas) {
        Intrinsics.checkNotNullParameter(barDatas, "barDatas");
        d(c(barDatas), 0.5f);
    }

    public final void setBaseLines(@NotNull List<Integer> baselines) {
        Intrinsics.checkNotNullParameter(baselines, "baselines");
        DataRenderer dataRenderer = this.mRenderer;
        Intrinsics.checkNotNull(dataRenderer, "null cannot be cast to non-null type com.heytap.health.sunshine.ui.chart.SunshineChartRenderer");
        ((ytl) dataRenderer).a(baselines);
        invalidate();
    }

    public final void setChartBackgroundColor(int color) {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof ytl) {
            Intrinsics.checkNotNull(dataRenderer, "null cannot be cast to non-null type com.heytap.health.sunshine.ui.chart.SunshineChartRenderer");
            ((ytl) dataRenderer).b(color);
        }
    }

    public final void setChartType(int type) {
        DataRenderer dataRenderer = this.mRenderer;
        Intrinsics.checkNotNull(dataRenderer, "null cannot be cast to non-null type com.heytap.health.sunshine.ui.chart.SunshineChartRenderer");
        ((ytl) dataRenderer).c(type);
    }

    public final void setDrawZeroGridLine(boolean drawZeroGridLine) {
        YAxisRenderer yAxisRenderer = this.mAxisRendererRight;
        if (yAxisRenderer instanceof LineCombinedChartYAxisRenderer) {
            Intrinsics.checkNotNull(yAxisRenderer, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.LineCombinedChartYAxisRenderer");
            ((LineCombinedChartYAxisRenderer) yAxisRenderer).setDrawZeroGridLine(drawZeroGridLine);
        }
    }

    public final void setExtraSpace(float extraSpace) {
        this.extraXAxisSpace = extraSpace;
        XAxisRenderer xAxisRenderer = this.mXAxisRenderer;
        if (xAxisRenderer instanceof LineCombinedXAxisRenderer) {
            Intrinsics.checkNotNull(xAxisRenderer, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer");
            ((LineCombinedXAxisRenderer) xAxisRenderer).setExtraSpace(this.extraXAxisSpace);
        }
    }

    public final void setExtraXAxisSpace(float f) {
        this.extraXAxisSpace = f;
    }

    public final void setGridLinePos(@Nullable float[] pos) {
        XAxisRenderer xAxisRenderer = this.mXAxisRenderer;
        if (xAxisRenderer instanceof LineCombinedXAxisRenderer) {
            Intrinsics.checkNotNull(xAxisRenderer, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer");
            ((LineCombinedXAxisRenderer) xAxisRenderer).setGridLinePos(pos);
        }
    }

    public final void setIfIntercept(boolean z) {
        this.ifIntercept = z;
    }

    public final void setLineColor(int i) {
        this.lineColor = i;
    }

    public final void setShowYAxisStartLine(boolean z) {
        this.showYAxisStartLine = z;
    }

    public final void setTimeXAxisMaximum(long timestamp) {
        getXAxis().setAxisMaximum(((float) (this.xAxisTimeUnit.timeStampToUnitDouble(timestamp) - this.xStart)) + this.extraXAxisSpace);
        CharSequence charSequence = DateFormat.format("yyyy/MM/dd HH:mm:ss", timestamp);
        f2b.o("BaseChart", "setTimeXAxisMaximum" + ((Object) charSequence) + "/xStart:" + this.xStart + "/barWidth:" + (getBarWidth() / 2) + "/axisMaximum:" + getXAxis().getAxisMaximum());
    }

    public final void setTimeXAxisMinimum(long timestamp) {
        this.xStart = this.xAxisTimeUnit.timeStampToUnitDouble(timestamp);
        getXAxis().setAxisMinimum(0 - this.extraXAxisSpace);
        CharSequence charSequence = DateFormat.format("yyyy/MM/dd HH:mm:ss", timestamp);
        f2b.o("BaseChart", "setTimeXAxisMinimum" + ((Object) charSequence) + "/xStart:" + this.xStart + "/barWidth:" + (getBarWidth() / 2) + "/axisMinimum:" + getXAxis().getAxisMinimum());
    }

    public final void setXAxisMaximum(double xMaximum) {
        getXAxis().setAxisMaximum(((float) (xMaximum - this.xStart)) + this.extraXAxisSpace);
    }

    public final void setXAxisTimeUnit(@NotNull TimeUnit timeUnit) {
        Intrinsics.checkNotNullParameter(timeUnit, "<set-?>");
        this.xAxisTimeUnit = timeUnit;
    }

    public final void setXAxisValueFormatter(@Nullable AxisValueFormatter axisValueFormatter) {
        this.xAxisValueFormatter = axisValueFormatter;
    }

    public final void setXStart(double d) {
        this.xStart = d;
    }

    public final void setYAxisValueFormatter(@Nullable AxisValueFormatter axisValueFormatter) {
        this.yAxisValueFormatter = axisValueFormatter;
    }

    public BaseChart(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.xAxisTimeUnit = TimeUnit.ORIGINAL;
        this.showYAxisStartLine = true;
        this.lineColor = ContextCompat.getColor(getContext(), R$color.health_sunshine_one);
        config();
    }

    public BaseChart(@Nullable Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.xAxisTimeUnit = TimeUnit.ORIGINAL;
        this.showYAxisStartLine = true;
        this.lineColor = ContextCompat.getColor(getContext(), R$color.health_sunshine_one);
        config();
    }
}
