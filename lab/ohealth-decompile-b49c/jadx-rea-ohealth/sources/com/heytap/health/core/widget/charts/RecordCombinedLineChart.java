package com.heytap.health.core.widget.charts;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.camera.video.AudioStats;
import androidx.core.content.ContextCompat;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.components.AxisBase;
import com.github.mikephil.charting.components.IMarker;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;
import com.github.mikephil.charting.renderer.DataRenderer;
import com.github.mikephil.charting.utils.Utils;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.core.widget.charts.animator.CustomChartAnimator;
import com.heytap.health.core.widget.charts.components.markerview.TopMarkerView;
import com.heytap.health.core.widget.charts.data.HealthLineDataSet;
import com.heytap.health.core.widget.charts.data.HighlightLineBean;
import com.heytap.health.core.widget.charts.data.RecordCombinedData;
import com.heytap.health.core.widget.charts.data.RecordTimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.highlighter.HealthBaseChartHighlighter;
import com.heytap.health.core.widget.charts.renderer.HealthLineChartRenderer2;
import com.heytap.health.core.widget.charts.renderer.HealthXAxisRenderer;
import com.heytap.health.lib_chart.R$color;
import com.oplus.aiunit.vision.f2b;
import com.platform.account.webview.constant.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 R2\u00020\u0001:\u0001RB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\b\u0010%\u001a\u00020&H\u0014J\b\u0010'\u001a\u00020&H\u0014J\u000e\u0010(\u001a\u00020&2\u0006\u0010\f\u001a\u00020\rJ\u0016\u0010)\u001a\u00020&2\u0006\u0010*\u001a\u00020\r2\u0006\u0010+\u001a\u00020!JF\u0010,\u001a\u00020&2\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\nJV\u0010-\u001a\u00020&2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u000fJ\u0014\u0010.\u001a\u00020&2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020100J\u001e\u00102\u001a\u0002032\f\u00104\u001a\b\u0012\u0004\u0012\u000205002\u0006\u00106\u001a\u000207H\u0002J&\u00108\u001a\u0002032\f\u00104\u001a\b\u0012\u0004\u0012\u000205002\u0006\u00109\u001a\u0002072\u0006\u00106\u001a\u000207H\u0002J&\u0010:\u001a\u0002032\f\u00104\u001a\b\u0012\u0004\u0012\u000205002\u0006\u00109\u001a\u0002072\u0006\u00106\u001a\u000207H\u0002J\u001e\u0010;\u001a\u0002032\f\u00104\u001a\b\u0012\u0004\u0012\u000205002\u0006\u00106\u001a\u000207H\u0002J\u001e\u0010<\u001a\u0002032\f\u00104\u001a\b\u0012\u0004\u0012\u000205002\u0006\u00106\u001a\u000207H\u0002J\u001e\u0010=\u001a\u0002032\f\u00104\u001a\b\u0012\u0004\u0012\u000205002\u0006\u00106\u001a\u000207H\u0002J&\u0010>\u001a\u0002032\f\u00104\u001a\b\u0012\u0004\u0012\u000205002\u0006\u00109\u001a\u0002072\u0006\u00106\u001a\u000207H\u0002J\u001e\u0010?\u001a\u0002032\f\u00104\u001a\b\u0012\u0004\u0012\u000205002\u0006\u00106\u001a\u000207H\u0002J\u001e\u0010@\u001a\u0002032\f\u00104\u001a\b\u0012\u0004\u0012\u000205002\u0006\u00106\u001a\u000207H\u0002J\u001e\u0010A\u001a\u0002032\f\u00104\u001a\b\u0012\u0004\u0012\u000205002\u0006\u00106\u001a\u000207H\u0002J,\u0010B\u001a\b\u0012\u0004\u0012\u00020C002\f\u00104\u001a\b\u0012\u0004\u0012\u000205002\u0006\u0010D\u001a\u0002072\u0006\u0010E\u001a\u000207H\u0002J\u0018\u0010F\u001a\u0002072\u0006\u0010G\u001a\u0002072\u0006\u0010H\u001a\u000207H\u0002J\u0018\u0010I\u001a\u00020&2\u0006\u0010J\u001a\u0002032\u0006\u0010K\u001a\u00020!H\u0002J\u000e\u0010L\u001a\u00020&2\u0006\u0010M\u001a\u00020NJ\u0010\u0010O\u001a\u00020&2\u0006\u0010P\u001a\u000207H\u0016J\b\u0010Q\u001a\u00020&H\u0002R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R-\u0010\u001f\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020!0 j\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020!`\"¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u0006S"}, d2 = {"Lcom/heytap/health/core/widget/charts/RecordCombinedLineChart;", "Lcom/heytap/health/core/widget/charts/HealthLineChart;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "defaultShowType", "", "heartRateFillDrawable", "Landroid/graphics/drawable/Drawable;", "paceFillDrawable", "strideFillDrawable", "stepCadenceFillDrawable", "altitudeFillDrawable", "realTimeSpeedFillDrawable", "speedSpeedFillDrawable", "strokeSpeedFillDrawable", "heartRateLineColor", "paceLineColor", "strideLineColor", "stepCadenceLineColor", "altitudeLineColor", "realTimeSpeedLineColor", "speedLineColor", "strokeSpeedLineColor", "lineShowModelMap", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "getLineShowModelMap", "()Ljava/util/HashMap;", "init", "", DBTableConstants.BreathRateTable.CONFIG, "setDefaultShowType", Constants.JsbConstants.METHOD_REFRESH, "animationShowType", "select", "setLineColor", "setFillDrawable", "setChartData", "chartDataList", "", "Lcom/heytap/health/core/widget/charts/data/RecordCombinedData;", "setHeartRateData", "Lcom/heytap/health/core/widget/charts/data/HealthLineDataSet;", "timeStampedDataList", "Lcom/heytap/health/core/widget/charts/data/RecordTimeStampedData;", "maxValue", "", "setPaceData", "minValue", "set100mPaceData", "setStrokeFreqData", "setStrideData", "setStepCadenceData", "setAltitudeLineDataSetData", "setRealTimeSpeedData", "setSpeedData", "setClimbSpeedData", "convertData", "Lcom/github/mikephil/charting/data/Entry;", "yUnit", "yAxisMinimum", "transformYUnit", "minY", "maxY", "buildDataSet", "set", "drawCircles", "setHighlightLineBean", "highlightLineBean", "Lcom/heytap/health/core/widget/charts/data/HighlightLineBean;", "setXAxisMaximum", "xMaximum", "initXAxisRenderer", "Companion", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecordCombinedLineChart.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecordCombinedLineChart.kt\ncom/heytap/health/core/widget/charts/RecordCombinedLineChart\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,831:1\n1869#2,2:832\n1869#2,2:834\n1869#2,2:836\n1#3:838\n*S KotlinDebug\n*F\n+ 1 RecordCombinedLineChart.kt\ncom/heytap/health/core/widget/charts/RecordCombinedLineChart\n*L\n201#1:832,2\n290#1:834,2\n635#1:836,2\n*E\n"})
/* loaded from: classes10.dex */
public final class RecordCombinedLineChart extends HealthLineChart {

    @NotNull
    public static final String KEY_100M_PACE = "100m_pace";

    @NotNull
    public static final String KEY_ALTITUDE = "elevation";

    @NotNull
    public static final String KEY_CLIMB_SPEED = "climb_speed";

    @NotNull
    public static final String KEY_HEART_RATE = "heartRate";

    @NotNull
    public static final String KEY_PACE = "pace";

    @NotNull
    public static final String KEY_REAL_TIME_SPEED = "real_time_speed";

    @NotNull
    public static final String KEY_SPEED = "speed";

    @NotNull
    public static final String KEY_STEP_CADENCE = "frequency";

    @NotNull
    public static final String KEY_STRIDE = "stride";

    @NotNull
    public static final String KEY_STROKE_FREQ = "stroke_freq";

    @NotNull
    public static final String TAG = "RecordCombinedLineChart";
    public static final float Y_AXIS_MAXIMUM = 1000.0f;
    public static final float Y_AXIS_MINIMUM = 0.0f;

    @Nullable
    private Drawable altitudeFillDrawable;
    private int altitudeLineColor;

    @NotNull
    private String defaultShowType;

    @Nullable
    private Drawable heartRateFillDrawable;
    private int heartRateLineColor;

    @NotNull
    private final HashMap<String, Boolean> lineShowModelMap;

    @Nullable
    private Drawable paceFillDrawable;
    private int paceLineColor;

    @Nullable
    private Drawable realTimeSpeedFillDrawable;
    private int realTimeSpeedLineColor;
    private int speedLineColor;

    @Nullable
    private Drawable speedSpeedFillDrawable;

    @Nullable
    private Drawable stepCadenceFillDrawable;
    private int stepCadenceLineColor;

    @Nullable
    private Drawable strideFillDrawable;
    private int strideLineColor;

    @Nullable
    private Drawable strokeSpeedFillDrawable;
    private int strokeSpeedLineColor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordCombinedLineChart(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.defaultShowType = KEY_HEART_RATE;
        Boolean bool = Boolean.FALSE;
        this.lineShowModelMap = MapsKt.hashMapOf(TuplesKt.to(KEY_HEART_RATE, bool), TuplesKt.to(KEY_PACE, bool), TuplesKt.to(KEY_STRIDE, bool), TuplesKt.to(KEY_STEP_CADENCE, bool), TuplesKt.to("elevation", bool));
    }

    private final void buildDataSet(HealthLineDataSet set, boolean drawCircles) {
        set.setAxisDependency(YAxis.AxisDependency.RIGHT);
        set.setDrawIcons(false);
        set.setDrawValues(false);
        set.setDrawHighlightIndicators(false);
        set.setDrawCircleHole(false);
        set.setDrawCircles(drawCircles);
        float f = this.circleRadius;
        if (f > 0.0f) {
            set.setCircleRadius(f);
        }
        set.setLineWidth(2.0f);
        set.setMode(this.lineMode);
        set.setHighlightEnabled(true);
        set.setAnimationEnable(false);
    }

    private final List<Entry> convertData(List<RecordTimeStampedData> timeStampedDataList, float yUnit, float yAxisMinimum) {
        ArrayList arrayList = new ArrayList();
        for (RecordTimeStampedData recordTimeStampedData : timeStampedDataList) {
            arrayList.add(new Entry((float) (recordTimeStampedData.getX() / this.xAxisTimeUnit.getUnit()), (recordTimeStampedData.getY() - yAxisMinimum) * yUnit, recordTimeStampedData));
        }
        return arrayList;
    }

    private final void initXAxisRenderer() {
        this.mXAxisRenderer = new HealthXAxisRenderer(this.mViewPortHandler, this.mXAxis, this.mLeftAxisTransformer) { // from class: com.heytap.health.core.widget.charts.RecordCombinedLineChart.initXAxisRenderer.1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r12v11 */
            /* JADX WARN: Type inference failed for: r12v26 */
            /* JADX WARN: Type inference failed for: r12v27 */
            /* JADX WARN: Type inference failed for: r12v8, types: [boolean] */
            /* JADX WARN: Type inference failed for: r12v9, types: [int] */
            @Override // com.heytap.health.core.widget.charts.renderer.HealthXAxisRenderer, com.github.mikephil.charting.renderer.XAxisRenderer, com.github.mikephil.charting.renderer.AxisRenderer
            public void computeAxisValues(float min, float max) {
                float granularity;
                float f = min;
                int labelCount = this.mAxis.getLabelCount();
                double dAbs = Math.abs(max - f);
                if (labelCount == 0 || dAbs <= AudioStats.AUDIO_AMPLITUDE_NONE || Double.isInfinite(dAbs)) {
                    AxisBase axisBase = this.mAxis;
                    axisBase.mEntries = new float[0];
                    axisBase.mCenteredEntries = new float[0];
                    axisBase.mEntryCount = 0;
                    return;
                }
                int i = labelCount - 1;
                TimeUnit timeUnit = TimeUnit.SECOND;
                double unit = (dAbs / i) * timeUnit.getUnit();
                TimeUnit timeUnit2 = TimeUnit.MINUTE;
                double dCoerceAtLeast = RangesKt.coerceAtLeast((Math.floor(unit / timeUnit2.getUnit()) * timeUnit2.getUnit()) / timeUnit.getUnit(), timeUnit2.getUnit() / timeUnit.getUnit());
                if (this.mAxis.isGranularityEnabled()) {
                    if (this.forceGranularity) {
                        if (this.mAxis.getGranularity() != 0.0f) {
                            granularity = this.mAxis.getGranularity();
                            dCoerceAtLeast = granularity;
                        }
                    } else if (dCoerceAtLeast < this.mAxis.getGranularity()) {
                        granularity = this.mAxis.getGranularity();
                        dCoerceAtLeast = granularity;
                    }
                }
                if (dCoerceAtLeast % 1 != AudioStats.AUDIO_AMPLITUDE_NONE) {
                    double dRoundToNextSignificant = Utils.roundToNextSignificant(Math.pow(10.0d, (int) Math.log10(dCoerceAtLeast)));
                    if (((int) (dCoerceAtLeast / dRoundToNextSignificant)) > 5) {
                        dCoerceAtLeast = Math.floor(10 * dRoundToNextSignificant);
                    }
                }
                ?? IsCenterAxisLabelsEnabled = this.mAxis.isCenterAxisLabelsEnabled();
                if (this.mAxis.isForceLabelsEnabled()) {
                    dCoerceAtLeast = ((float) dAbs) / i;
                    AxisBase axisBase2 = this.mAxis;
                    axisBase2.mEntryCount = labelCount;
                    float[] fArr = axisBase2.mEntries;
                    if (fArr.length < labelCount || fArr.length > labelCount * 3) {
                        axisBase2.mEntries = new float[labelCount];
                    }
                    for (int i2 = 0; i2 < labelCount; i2++) {
                        this.mAxis.mEntries[i2] = f;
                        f += (float) dCoerceAtLeast;
                    }
                } else {
                    double dCeil = dCoerceAtLeast == AudioStats.AUDIO_AMPLITUDE_NONE ? 0.0d : Math.ceil(f / dCoerceAtLeast) * dCoerceAtLeast;
                    if (this.formatXLabelFromLowX) {
                        int i3 = (int) f;
                        if (i3 != 0) {
                            i3++;
                        }
                        dCeil = i3;
                    }
                    if (f < this.mXAxis.getAxisMinimum()) {
                        dCeil = f;
                    }
                    if (this.mAxis.isCenterAxisLabelsEnabled()) {
                        dCeil -= dCoerceAtLeast;
                    }
                    double dNextUp = dCoerceAtLeast == AudioStats.AUDIO_AMPLITUDE_NONE ? 0.0d : Utils.nextUp(Math.floor(max / dCoerceAtLeast) * dCoerceAtLeast);
                    if (this.formatXLabelFromLowX) {
                        dNextUp = (int) max;
                    }
                    if (max > this.mXAxis.getAxisMaximum()) {
                        dNextUp = this.mXAxis.getAxisMaximum();
                    }
                    if (dCoerceAtLeast != AudioStats.AUDIO_AMPLITUDE_NONE) {
                        double d = dCeil;
                        IsCenterAxisLabelsEnabled = IsCenterAxisLabelsEnabled;
                        while (d <= dNextUp) {
                            d += dCoerceAtLeast;
                            IsCenterAxisLabelsEnabled++;
                        }
                    }
                    labelCount = IsCenterAxisLabelsEnabled;
                    AxisBase axisBase3 = this.mAxis;
                    axisBase3.mEntryCount = labelCount;
                    float[] fArr2 = axisBase3.mEntries;
                    if (fArr2.length < labelCount || fArr2.length > labelCount * 3) {
                        axisBase3.mEntries = new float[labelCount];
                    }
                    for (int i4 = 0; i4 < labelCount; i4++) {
                        if (dCeil == AudioStats.AUDIO_AMPLITUDE_NONE) {
                            dCeil = 0.0d;
                        }
                        this.mAxis.mEntries[i4] = (float) dCeil;
                        dCeil += dCoerceAtLeast;
                    }
                }
                if (dCoerceAtLeast < 1.0d) {
                    this.mAxis.mDecimals = (int) Math.ceil(-Math.log10(dCoerceAtLeast));
                } else {
                    this.mAxis.mDecimals = 0;
                }
                if (this.mAxis.isCenterAxisLabelsEnabled()) {
                    AxisBase axisBase4 = this.mAxis;
                    if (axisBase4.mCenteredEntries.length < labelCount) {
                        axisBase4.mCenteredEntries = new float[labelCount];
                    }
                    float f2 = ((float) dCoerceAtLeast) / 2.0f;
                    for (int i5 = 0; i5 < labelCount; i5++) {
                        AxisBase axisBase5 = this.mAxis;
                        axisBase5.mCenteredEntries[i5] = axisBase5.mEntries[i5] + f2;
                    }
                }
                AxisBase axisBase6 = this.mAxis;
                f2b.c(RecordCombinedLineChart.TAG, "mXAxis entries length:" + axisBase6.mEntries.length + ",axis min:" + axisBase6.mAxisMinimum + ",max:" + axisBase6.mAxisMaximum);
                computeSize();
            }
        };
    }

    private final HealthLineDataSet set100mPaceData(List<RecordTimeStampedData> timeStampedDataList, float minValue, float maxValue) {
        float f = 60;
        float fFloor = ((int) Math.floor(minValue / f)) * 60.0f;
        List<Entry> listConvertData = convertData(timeStampedDataList, transformYUnit(fFloor, ((int) (maxValue / f)) * 60.0f), fFloor);
        HealthLineDataSet healthLineDataSet = new HealthLineDataSet(listConvertData, KEY_100M_PACE);
        buildDataSet(healthLineDataSet, listConvertData.size() == 1);
        return healthLineDataSet;
    }

    private final HealthLineDataSet setAltitudeLineDataSetData(List<RecordTimeStampedData> timeStampedDataList, float minValue, float maxValue) {
        float f = (((int) maxValue) / 10) * 10.0f;
        if (f != maxValue && maxValue > 0.0f) {
            f += 10.0f;
        }
        float f2 = (((int) minValue) / 10) * 10.0f;
        if (f2 != minValue && minValue < 0.0f) {
            f2 -= 10.0f;
        }
        if (maxValue - minValue <= 30.0f) {
            float f3 = 20;
            f += f3;
            f2 -= f3;
        }
        List<Entry> listConvertData = convertData(timeStampedDataList, transformYUnit(f2, f), f2);
        HealthLineDataSet healthLineDataSet = new HealthLineDataSet(listConvertData, "elevation");
        buildDataSet(healthLineDataSet, listConvertData.size() == 1);
        return healthLineDataSet;
    }

    private final HealthLineDataSet setClimbSpeedData(List<RecordTimeStampedData> timeStampedDataList, float maxValue) {
        List<Entry> listConvertData = convertData(timeStampedDataList, transformYUnit(0.0f, maxValue > 10.0f ? (float) (Math.ceil(maxValue / 10) * 10) : 10.0f), 0.0f);
        HealthLineDataSet healthLineDataSet = new HealthLineDataSet(listConvertData, KEY_CLIMB_SPEED);
        buildDataSet(healthLineDataSet, listConvertData.size() == 1);
        return healthLineDataSet;
    }

    private final HealthLineDataSet setHeartRateData(List<RecordTimeStampedData> timeStampedDataList, float maxValue) {
        float f = 200.0f;
        if (maxValue > 200.0f) {
            f = 220.0f;
        } else if (maxValue <= 160.0f) {
            f = 100.0f;
            if (maxValue > 100.0f) {
                f = 160.0f;
            }
        }
        List<Entry> listConvertData = convertData(timeStampedDataList, transformYUnit(40.0f, f), 40.0f);
        HealthLineDataSet healthLineDataSet = new HealthLineDataSet(listConvertData, KEY_HEART_RATE);
        buildDataSet(healthLineDataSet, listConvertData.size() == 1);
        return healthLineDataSet;
    }

    private final HealthLineDataSet setPaceData(List<RecordTimeStampedData> timeStampedDataList, float minValue, float maxValue) {
        float f = 60;
        float fFloor = ((int) Math.floor(minValue / f)) * 60.0f;
        List<Entry> listConvertData = convertData(timeStampedDataList, transformYUnit(fFloor, ((int) (maxValue / f)) * 60.0f), fFloor);
        HealthLineDataSet healthLineDataSet = new HealthLineDataSet(listConvertData, KEY_PACE);
        buildDataSet(healthLineDataSet, listConvertData.size() == 1);
        return healthLineDataSet;
    }

    private final HealthLineDataSet setRealTimeSpeedData(List<RecordTimeStampedData> timeStampedDataList, float maxValue) {
        float f = 20.0f;
        if (maxValue > 20.0f) {
            f = 40.0f;
            if (maxValue > 40.0f) {
                f = 70.0f;
                if (maxValue > 70.0f) {
                    f = 100.0f;
                    if (maxValue > 100.0f) {
                        f = 200.0f;
                        if (maxValue > 200.0f) {
                            f = 300.0f;
                        }
                    }
                }
            }
        }
        List<Entry> listConvertData = convertData(timeStampedDataList, transformYUnit(0.0f, f), 0.0f);
        HealthLineDataSet healthLineDataSet = new HealthLineDataSet(listConvertData, KEY_REAL_TIME_SPEED);
        buildDataSet(healthLineDataSet, listConvertData.size() == 1);
        return healthLineDataSet;
    }

    private final HealthLineDataSet setSpeedData(List<RecordTimeStampedData> timeStampedDataList, float maxValue) {
        List<Entry> listConvertData = convertData(timeStampedDataList, transformYUnit(0.0f, maxValue > 10.0f ? (float) (Math.ceil(maxValue / 10) * 10) : 10.0f), 0.0f);
        HealthLineDataSet healthLineDataSet = new HealthLineDataSet(listConvertData, KEY_SPEED);
        buildDataSet(healthLineDataSet, listConvertData.size() == 1);
        return healthLineDataSet;
    }

    private final HealthLineDataSet setStepCadenceData(List<RecordTimeStampedData> timeStampedDataList, float maxValue) {
        float f = 200.0f;
        if (maxValue > 200.0f) {
            f = 300.0f;
        } else if (maxValue <= 150.0f) {
            f = 150.0f;
        }
        List<Entry> listConvertData = convertData(timeStampedDataList, transformYUnit(0.0f, f), 0.0f);
        HealthLineDataSet healthLineDataSet = new HealthLineDataSet(listConvertData, KEY_STEP_CADENCE);
        buildDataSet(healthLineDataSet, listConvertData.size() == 1);
        return healthLineDataSet;
    }

    private final HealthLineDataSet setStrideData(List<RecordTimeStampedData> timeStampedDataList, float maxValue) {
        List<Entry> listConvertData = convertData(timeStampedDataList, transformYUnit(0.0f, maxValue > 100.0f ? 100.0f * ((int) Math.ceil(maxValue / 100)) : 100.0f), 0.0f);
        HealthLineDataSet healthLineDataSet = new HealthLineDataSet(listConvertData, KEY_STRIDE);
        buildDataSet(healthLineDataSet, listConvertData.size() == 1);
        return healthLineDataSet;
    }

    private final HealthLineDataSet setStrokeFreqData(List<RecordTimeStampedData> timeStampedDataList, float maxValue) {
        List<Entry> listConvertData = convertData(timeStampedDataList, transformYUnit(0.0f, RangesKt.coerceAtLeast(((float) Math.ceil(maxValue / 10)) * 10.0f, 10.0f)), 0.0f);
        HealthLineDataSet healthLineDataSet = new HealthLineDataSet(listConvertData, KEY_STROKE_FREQ);
        buildDataSet(healthLineDataSet, listConvertData.size() == 1);
        return healthLineDataSet;
    }

    private final float transformYUnit(float minY, float maxY) {
        float f = maxY - minY;
        float f2 = 1000.0f / f;
        f2b.o(TAG, "transformYUnit dataYRange:" + f + " ,chartYRange:1000.0 ,yUnit:" + f2);
        return f2;
    }

    @Override // com.heytap.health.core.widget.charts.HealthLineChart
    public void config() {
        super.config();
        setDragEnabled(true);
        setScaleXEnabled(true);
        setTouchEnabled(true);
        setXAxisMinimum(0.0f);
        this.xAxisTimeUnit = TimeUnit.SECOND;
        getAxisRight().setEnabled(true);
        getAxisRight().setAxisMinimum(0.0f);
        getAxisRight().setAxisMaximum(1000.0f);
        getAxisRight().setDrawLabels(false);
        getAxisRight().setLabelCount(2);
        setShowYAxisStartLine(true);
        getAxisLeft().setEnabled(false);
        getAxisLeft().setAxisMinimum(0.0f);
        getAxisLeft().setAxisMaximum(1000.0f);
        setExtraTopOffset(54.0f);
        setExtraLeftOffset(0.0f);
        setExtraRightOffset(0.0f);
        setExtraBottomOffset(0.0f);
        customOffsetsEnabled(true, false, true, false);
        setOffsets(24.0f, 0.0f, 36.0f, 0.0f);
        setHighlighter(new HealthBaseChartHighlighter(this, getAxisLeft().isEnabled(), getAxisRight().isEnabled()));
        this.marKerIndicatorLineZero = true;
        DataRenderer dataRenderer = this.mRenderer;
        Intrinsics.checkNotNull(dataRenderer, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.HealthLineChartRenderer2");
        ((HealthLineChartRenderer2) dataRenderer).setOuterCircleColor(Integer.valueOf(ContextCompat.getColor(getContext(), R$color.lib_core_charts_heart_rate_day_line_circle_color)));
    }

    @NotNull
    public final HashMap<String, Boolean> getLineShowModelMap() {
        return this.lineShowModelMap;
    }

    @Override // com.heytap.health.core.widget.charts.HealthLineChart, com.heytap.health.core.widget.charts.ControllableOffsetLineChart, com.github.mikephil.charting.charts.LineChart, com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.charts.Chart
    public void init() {
        super.init();
        this.mRenderer = new HealthLineChartRenderer2(this, this.mAnimator, this.mViewPortHandler);
        initXAxisRenderer();
    }

    public final void refresh(@NotNull String animationShowType, boolean select) {
        Intrinsics.checkNotNullParameter(animationShowType, "animationShowType");
        LineData lineData = getLineData();
        Iterable<ILineDataSet> dataSets = lineData != null ? lineData.getDataSets() : null;
        if (dataSets != null) {
            for (ILineDataSet iLineDataSet : dataSets) {
                if (iLineDataSet instanceof HealthLineDataSet) {
                    HealthLineDataSet healthLineDataSet = (HealthLineDataSet) iLineDataSet;
                    healthLineDataSet.setAnimationEnable(false);
                    healthLineDataSet.setAnimationFadeOut(false);
                    if (TextUtils.equals(animationShowType, healthLineDataSet.getLabel())) {
                        healthLineDataSet.setAnimationEnable(true);
                        healthLineDataSet.setVisible(true);
                        this.lineShowModelMap.put(healthLineDataSet.getLabel(), Boolean.valueOf(select));
                        healthLineDataSet.setAnimationFadeOut(!select);
                    } else {
                        healthLineDataSet.setVisible(Intrinsics.areEqual(this.lineShowModelMap.get(healthLineDataSet.getLabel()), Boolean.TRUE));
                    }
                }
            }
        }
        IMarker iMarker = this.mMarker;
        if (iMarker != null && (iMarker instanceof TopMarkerView)) {
            ((TopMarkerView) iMarker).setCurrentEntry(null);
        }
        highlightValue(null);
        if (getAnimator() instanceof CustomChartAnimator) {
            ChartAnimator animator = getAnimator();
            Intrinsics.checkNotNull(animator, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.animator.CustomChartAnimator");
            ((CustomChartAnimator) animator).makeChartVisible();
        }
        animateWaveY();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:54:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0181  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void setChartData(@NotNull List<RecordCombinedData> chartDataList) {
        HealthLineDataSet climbSpeedData;
        int i;
        Drawable drawable;
        Intrinsics.checkNotNullParameter(chartDataList, "chartDataList");
        if (chartDataList.isEmpty()) {
            clear();
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (RecordCombinedData recordCombinedData : chartDataList) {
            String type = recordCombinedData.getType();
            switch (type.hashCode()) {
                case -2048123946:
                    if (type.equals(KEY_100M_PACE)) {
                        climbSpeedData = set100mPaceData(recordCombinedData.getTimeStampedDataList(), recordCombinedData.getMinValue(), recordCombinedData.getMaxValue());
                        i = this.paceLineColor;
                        drawable = this.paceFillDrawable;
                        climbSpeedData.setCircleColor(i);
                        climbSpeedData.setColor(i);
                        if (Intrinsics.areEqual(this.defaultShowType, recordCombinedData.getType())) {
                            climbSpeedData.setAnimationEnable(true);
                            if (drawable != null) {
                                climbSpeedData.setDrawFilled(true);
                                climbSpeedData.setFillFormatter(this);
                                climbSpeedData.setFillDrawable(drawable);
                            }
                        }
                        Boolean bool = this.lineShowModelMap.get(recordCombinedData.getType());
                        climbSpeedData.setVisible(bool == null ? bool.booleanValue() : false);
                        arrayList.add(climbSpeedData);
                        break;
                    } else {
                        break;
                    }
                case -1759080899:
                    if (type.equals(KEY_CLIMB_SPEED)) {
                        climbSpeedData = setClimbSpeedData(recordCombinedData.getTimeStampedDataList(), recordCombinedData.getMaxValue());
                        i = this.speedLineColor;
                        drawable = this.paceFillDrawable;
                        climbSpeedData.setCircleColor(i);
                        climbSpeedData.setColor(i);
                        if (Intrinsics.areEqual(this.defaultShowType, recordCombinedData.getType())) {
                        }
                        Boolean bool2 = this.lineShowModelMap.get(recordCombinedData.getType());
                        climbSpeedData.setVisible(bool2 == null ? bool2.booleanValue() : false);
                        arrayList.add(climbSpeedData);
                        break;
                    } else {
                        break;
                    }
                    break;
                case -891986215:
                    if (type.equals(KEY_STRIDE)) {
                        climbSpeedData = setStrideData(recordCombinedData.getTimeStampedDataList(), recordCombinedData.getMaxValue());
                        i = this.strideLineColor;
                        drawable = this.strideFillDrawable;
                        climbSpeedData.setCircleColor(i);
                        climbSpeedData.setColor(i);
                        if (Intrinsics.areEqual(this.defaultShowType, recordCombinedData.getType())) {
                        }
                        Boolean bool22 = this.lineShowModelMap.get(recordCombinedData.getType());
                        climbSpeedData.setVisible(bool22 == null ? bool22.booleanValue() : false);
                        arrayList.add(climbSpeedData);
                        break;
                    } else {
                        break;
                    }
                    break;
                case -70023844:
                    if (type.equals(KEY_STEP_CADENCE)) {
                        climbSpeedData = setStepCadenceData(recordCombinedData.getTimeStampedDataList(), recordCombinedData.getMaxValue());
                        i = this.stepCadenceLineColor;
                        drawable = this.stepCadenceFillDrawable;
                        climbSpeedData.setCircleColor(i);
                        climbSpeedData.setColor(i);
                        if (Intrinsics.areEqual(this.defaultShowType, recordCombinedData.getType())) {
                        }
                        Boolean bool222 = this.lineShowModelMap.get(recordCombinedData.getType());
                        climbSpeedData.setVisible(bool222 == null ? bool222.booleanValue() : false);
                        arrayList.add(climbSpeedData);
                        break;
                    } else {
                        break;
                    }
                    break;
                case -4379043:
                    if (type.equals("elevation")) {
                        climbSpeedData = setAltitudeLineDataSetData(recordCombinedData.getTimeStampedDataList(), recordCombinedData.getMinValue(), recordCombinedData.getMaxValue());
                        i = this.altitudeLineColor;
                        drawable = this.altitudeFillDrawable;
                        climbSpeedData.setCircleColor(i);
                        climbSpeedData.setColor(i);
                        if (Intrinsics.areEqual(this.defaultShowType, recordCombinedData.getType())) {
                        }
                        Boolean bool2222 = this.lineShowModelMap.get(recordCombinedData.getType());
                        climbSpeedData.setVisible(bool2222 == null ? bool2222.booleanValue() : false);
                        arrayList.add(climbSpeedData);
                        break;
                    } else {
                        break;
                    }
                    break;
                case 3432979:
                    if (type.equals(KEY_PACE)) {
                        climbSpeedData = setPaceData(recordCombinedData.getTimeStampedDataList(), recordCombinedData.getMinValue(), recordCombinedData.getMaxValue());
                        i = this.paceLineColor;
                        drawable = this.paceFillDrawable;
                        climbSpeedData.setCircleColor(i);
                        climbSpeedData.setColor(i);
                        if (Intrinsics.areEqual(this.defaultShowType, recordCombinedData.getType())) {
                        }
                        Boolean bool22222 = this.lineShowModelMap.get(recordCombinedData.getType());
                        climbSpeedData.setVisible(bool22222 == null ? bool22222.booleanValue() : false);
                        arrayList.add(climbSpeedData);
                        break;
                    } else {
                        break;
                    }
                    break;
                case 109641799:
                    if (type.equals(KEY_SPEED)) {
                        climbSpeedData = setSpeedData(recordCombinedData.getTimeStampedDataList(), recordCombinedData.getMaxValue());
                        i = this.speedLineColor;
                        drawable = this.speedSpeedFillDrawable;
                        climbSpeedData.setCircleColor(i);
                        climbSpeedData.setColor(i);
                        if (Intrinsics.areEqual(this.defaultShowType, recordCombinedData.getType())) {
                        }
                        Boolean bool222222 = this.lineShowModelMap.get(recordCombinedData.getType());
                        climbSpeedData.setVisible(bool222222 == null ? bool222222.booleanValue() : false);
                        arrayList.add(climbSpeedData);
                        break;
                    } else {
                        break;
                    }
                    break;
                case 200416838:
                    if (type.equals(KEY_HEART_RATE)) {
                        climbSpeedData = setHeartRateData(recordCombinedData.getTimeStampedDataList(), recordCombinedData.getMaxValue());
                        i = this.heartRateLineColor;
                        drawable = this.heartRateFillDrawable;
                        climbSpeedData.setCircleColor(i);
                        climbSpeedData.setColor(i);
                        if (Intrinsics.areEqual(this.defaultShowType, recordCombinedData.getType())) {
                        }
                        Boolean bool2222222 = this.lineShowModelMap.get(recordCombinedData.getType());
                        climbSpeedData.setVisible(bool2222222 == null ? bool2222222.booleanValue() : false);
                        arrayList.add(climbSpeedData);
                        break;
                    } else {
                        break;
                    }
                    break;
                case 1130304918:
                    if (type.equals(KEY_REAL_TIME_SPEED)) {
                        climbSpeedData = setRealTimeSpeedData(recordCombinedData.getTimeStampedDataList(), recordCombinedData.getMaxValue());
                        i = this.realTimeSpeedLineColor;
                        drawable = this.realTimeSpeedFillDrawable;
                        climbSpeedData.setCircleColor(i);
                        climbSpeedData.setColor(i);
                        if (Intrinsics.areEqual(this.defaultShowType, recordCombinedData.getType())) {
                        }
                        Boolean bool22222222 = this.lineShowModelMap.get(recordCombinedData.getType());
                        climbSpeedData.setVisible(bool22222222 == null ? bool22222222.booleanValue() : false);
                        arrayList.add(climbSpeedData);
                        break;
                    } else {
                        break;
                    }
                    break;
                case 1931377695:
                    if (type.equals(KEY_STROKE_FREQ)) {
                        climbSpeedData = setStrokeFreqData(recordCombinedData.getTimeStampedDataList(), recordCombinedData.getMaxValue());
                        i = this.strokeSpeedLineColor;
                        drawable = this.strokeSpeedFillDrawable;
                        climbSpeedData.setCircleColor(i);
                        climbSpeedData.setColor(i);
                        if (Intrinsics.areEqual(this.defaultShowType, recordCombinedData.getType())) {
                        }
                        Boolean bool222222222 = this.lineShowModelMap.get(recordCombinedData.getType());
                        climbSpeedData.setVisible(bool222222222 == null ? bool222222222.booleanValue() : false);
                        arrayList.add(climbSpeedData);
                        break;
                    } else {
                        break;
                    }
                    break;
            }
        }
        if (arrayList.isEmpty()) {
            clear();
        } else {
            setData((RecordCombinedLineChart) new LineData(arrayList));
            animateWaveY();
        }
    }

    public final void setDefaultShowType(@NotNull String defaultShowType) {
        Intrinsics.checkNotNullParameter(defaultShowType, "defaultShowType");
        this.defaultShowType = defaultShowType;
        this.lineShowModelMap.put(defaultShowType, Boolean.TRUE);
    }

    public final void setFillDrawable(@Nullable Drawable heartRateFillDrawable, @Nullable Drawable paceFillDrawable, @Nullable Drawable strideFillDrawable, @Nullable Drawable stepCadenceFillDrawable, @Nullable Drawable altitudeFillDrawable, @Nullable Drawable realTimeSpeedFillDrawable, @Nullable Drawable speedSpeedFillDrawable, @Nullable Drawable strokeSpeedFillDrawable) {
        this.heartRateFillDrawable = heartRateFillDrawable;
        this.paceFillDrawable = paceFillDrawable;
        this.strideFillDrawable = strideFillDrawable;
        this.stepCadenceFillDrawable = stepCadenceFillDrawable;
        this.altitudeFillDrawable = altitudeFillDrawable;
        this.realTimeSpeedFillDrawable = realTimeSpeedFillDrawable;
        this.speedSpeedFillDrawable = speedSpeedFillDrawable;
        this.strokeSpeedFillDrawable = strokeSpeedFillDrawable;
    }

    public final void setHighlightLineBean(@NotNull HighlightLineBean highlightLineBean) {
        Intrinsics.checkNotNullParameter(highlightLineBean, "highlightLineBean");
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof HealthLineChartRenderer2) {
            Intrinsics.checkNotNull(dataRenderer, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.HealthLineChartRenderer2");
            ((HealthLineChartRenderer2) dataRenderer).setHighlightLineBean(highlightLineBean);
            invalidate();
        }
    }

    public final void setLineColor(int heartRateLineColor, int paceLineColor, int strideLineColor, int stepCadenceLineColor, int altitudeLineColor, int realTimeSpeedLineColor, int speedLineColor, int strokeSpeedLineColor) {
        this.heartRateLineColor = heartRateLineColor;
        this.paceLineColor = paceLineColor;
        this.strideLineColor = strideLineColor;
        this.stepCadenceLineColor = stepCadenceLineColor;
        this.altitudeLineColor = altitudeLineColor;
        this.realTimeSpeedLineColor = realTimeSpeedLineColor;
        this.speedLineColor = speedLineColor;
        this.strokeSpeedLineColor = strokeSpeedLineColor;
    }

    @Override // com.heytap.health.core.widget.charts.HealthLineChart
    public void setXAxisMaximum(float xMaximum) {
        super.setXAxisMaximum(xMaximum);
        TimeUnit timeUnit = TimeUnit.MINUTE;
        float unit = (float) ((2 * timeUnit.getUnit()) / this.xAxisTimeUnit.getUnit());
        setVisibleXRangeMinimum(xMaximum < unit ? xMaximum : unit);
        double d = xMaximum;
        setXAxisLabelCount(d < (((double) 6) * timeUnit.getUnit()) / this.xAxisTimeUnit.getUnit() ? ((int) (d / (timeUnit.getUnit() / this.xAxisTimeUnit.getUnit()))) + 1 : 6);
        String str = String.format("setXAxisMaximum xMaximum:%.2f minXRange:%.2f xScale:%.2f xLabelCount: %d", Arrays.copyOf(new Object[]{Float.valueOf(xMaximum), Float.valueOf(unit), Float.valueOf(getViewPortHandler().getMaxScaleX()), Integer.valueOf(this.xAxisLabelCount)}, 4));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        f2b.o(TAG, str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordCombinedLineChart(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.defaultShowType = KEY_HEART_RATE;
        Boolean bool = Boolean.FALSE;
        this.lineShowModelMap = MapsKt.hashMapOf(TuplesKt.to(KEY_HEART_RATE, bool), TuplesKt.to(KEY_PACE, bool), TuplesKt.to(KEY_STRIDE, bool), TuplesKt.to(KEY_STEP_CADENCE, bool), TuplesKt.to("elevation", bool));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordCombinedLineChart(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.defaultShowType = KEY_HEART_RATE;
        Boolean bool = Boolean.FALSE;
        this.lineShowModelMap = MapsKt.hashMapOf(TuplesKt.to(KEY_HEART_RATE, bool), TuplesKt.to(KEY_PACE, bool), TuplesKt.to(KEY_STRIDE, bool), TuplesKt.to(KEY_STEP_CADENCE, bool), TuplesKt.to("elevation", bool));
    }
}
