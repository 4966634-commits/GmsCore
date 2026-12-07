package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.DashPathEffect;
import android.view.MotionEvent;
import androidx.core.content.ContextCompat;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.interfaces.datasets.IBarDataSet;
import com.github.mikephil.charting.renderer.XAxisRenderer;
import com.github.mikephil.charting.utils.MPPointD;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.core.widget.charts.HealthTimeXBarChart;
import com.heytap.health.core.widget.charts.components.markerview.CommonMarkerView;
import com.heytap.health.core.widget.charts.data.ChartScrollState;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter;
import com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener;
import com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer;
import com.heytap.health.daily.utils.ScrollMode;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.u45;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\t\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u0000 A2\u00020\u0001:\u000216B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JQ\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2*\u0010\u000e\u001a&\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\n¢\u0006\u0004\b\u000f\u0010\u0010JQ\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2*\u0010\u000e\u001a&\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\n¢\u0006\u0004\b\u0011\u0010\u0010JQ\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2*\u0010\u000e\u001a&\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\n¢\u0006\u0004\b\u0012\u0010\u0010J\u0015\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\r¢\u0006\u0004\b\u0017\u0010\u0018J_\u0010\u001e\u001a\u00020\r2$\u0010\u000e\u001a \u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u00192\u0018\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r0\u001a2\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\b¢\u0006\u0004\b \u0010!J\u001d\u0010$\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u000b¢\u0006\u0004\b$\u0010%J%\u0010'\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u000b¢\u0006\u0004\b'\u0010(J\u001f\u0010)\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u000bH\u0002¢\u0006\u0004\b)\u0010*J\u001f\u0010/\u001a\u00020+2\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b/\u00100R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u0010\u0005R\"\u0010<\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010@\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u00107\u001a\u0004\b>\u00109\"\u0004\b?\u0010;¨\u0006B"}, d2 = {"Lcom/oplus/aiunit/vision/w21;", "", "Lcom/heytap/health/core/widget/charts/HealthTimeXBarChart;", "chart", "<init>", "(Lcom/heytap/health/core/widget/charts/HealthTimeXBarChart;)V", "Ljava/time/LocalDate;", "minDate", "", TtmlNode.LEFT, "Lkotlin/Function5;", "", "", "", "onChartSlide", "w", "(Lcom/heytap/health/core/widget/charts/HealthTimeXBarChart;Ljava/time/LocalDate;ZLkotlin/jvm/functions/Function5;)V", "v", "x", "Lcom/oplus/aiunit/vision/w21$a;", "chartStat", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/w21$a;)V", CmcdData.STREAM_TYPE_LIVE, "()V", "Lkotlin/Function4;", "Lkotlin/Function2;", "onChartSingleTap", "Lkotlin/Function0;", "onLongPressed", "k", "(Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", TtmlNode.TAG_P, "()Z", "pointX", "pointY", "q", "(FF)Z", "range", CmcdData.STREAMING_FORMAT_SS, "(FFF)F", "r", "(FF)F", "", "index", "Lcom/github/mikephil/charting/interfaces/datasets/IBarDataSet;", "dataSet", CmcdData.STREAMING_FORMAT_HLS, "(ILcom/github/mikephil/charting/interfaces/datasets/IBarDataSet;)I", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/core/widget/charts/HealthTimeXBarChart;", "e", "()Lcom/heytap/health/core/widget/charts/HealthTimeXBarChart;", "setChart", "b", "J", "g", "()J", "u", "(J)V", "lastStartTime", "c", "f", "t", "lastEndTime", "d", "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class w21 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public HealthTimeXBarChart chart;

    /* renamed from: b, reason: from kotlin metadata */
    public long lastStartTime;

    /* renamed from: c, reason: from kotlin metadata */
    public long lastEndTime;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0012\"\u0004\b\u001f\u0010 R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010\u0012\"\u0004\b#\u0010 R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010$\u001a\u0004\b!\u0010%\"\u0004\b&\u0010'R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b\u001c\u0010*\"\u0004\b+\u0010,R\"\u0010\u000b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0018\u001a\u0004\b(\u0010\u0019\"\u0004\b-\u0010\u001b¨\u0006."}, d2 = {"Lcom/oplus/aiunit/vision/w21$a;", "", "", "barWidth", "", "xLabelCount", "yLabelCount", "Lcom/heytap/health/core/widget/charts/data/TimeUnit;", "timeUnit", "Lcom/heytap/health/daily/utils/ScrollMode;", "chartType", "xOffsetInYAxis", "<init>", "(FIILcom/heytap/health/core/widget/charts/data/TimeUnit;Lcom/heytap/health/daily/utils/ScrollMode;F)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, UserInfo.SEX_FEMALE, "()F", "setBarWidth", "(F)V", "b", "I", "d", "setXLabelCount", "(I)V", "c", "f", "setYLabelCount", "Lcom/heytap/health/core/widget/charts/data/TimeUnit;", "()Lcom/heytap/health/core/widget/charts/data/TimeUnit;", "setTimeUnit", "(Lcom/heytap/health/core/widget/charts/data/TimeUnit;)V", "e", "Lcom/heytap/health/daily/utils/ScrollMode;", "()Lcom/heytap/health/daily/utils/ScrollMode;", "setChartType", "(Lcom/heytap/health/daily/utils/ScrollMode;)V", "setXOffsetInYAxis", "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.w21$a, reason: from toString */
    public static final /* data */ class ChartStat {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public float barWidth;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public int xLabelCount;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public int yLabelCount;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public TimeUnit timeUnit;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public ScrollMode chartType;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public float xOffsetInYAxis;

        public ChartStat() {
            this(0.0f, 0, 0, null, null, 0.0f, 63, null);
        }

        /* renamed from: a, reason: from getter */
        public final float getBarWidth() {
            return this.barWidth;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final ScrollMode getChartType() {
            return this.chartType;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final TimeUnit getTimeUnit() {
            return this.timeUnit;
        }

        /* renamed from: d, reason: from getter */
        public final int getXLabelCount() {
            return this.xLabelCount;
        }

        /* renamed from: e, reason: from getter */
        public final float getXOffsetInYAxis() {
            return this.xOffsetInYAxis;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChartStat)) {
                return false;
            }
            ChartStat chartStat = (ChartStat) other;
            return Float.compare(this.barWidth, chartStat.barWidth) == 0 && this.xLabelCount == chartStat.xLabelCount && this.yLabelCount == chartStat.yLabelCount && this.timeUnit == chartStat.timeUnit && this.chartType == chartStat.chartType && Float.compare(this.xOffsetInYAxis, chartStat.xOffsetInYAxis) == 0;
        }

        /* renamed from: f, reason: from getter */
        public final int getYLabelCount() {
            return this.yLabelCount;
        }

        public int hashCode() {
            return (((((((((Float.hashCode(this.barWidth) * 31) + Integer.hashCode(this.xLabelCount)) * 31) + Integer.hashCode(this.yLabelCount)) * 31) + this.timeUnit.hashCode()) * 31) + this.chartType.hashCode()) * 31) + Float.hashCode(this.xOffsetInYAxis);
        }

        @NotNull
        public String toString() {
            return "ChartStat(barWidth=" + this.barWidth + ", xLabelCount=" + this.xLabelCount + ", yLabelCount=" + this.yLabelCount + ", timeUnit=" + this.timeUnit + ", chartType=" + this.chartType + ", xOffsetInYAxis=" + this.xOffsetInYAxis + ")";
        }

        public ChartStat(float f, int i, int i2, @NotNull TimeUnit timeUnit, @NotNull ScrollMode chartType, float f2) {
            Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
            Intrinsics.checkNotNullParameter(chartType, "chartType");
            this.barWidth = f;
            this.xLabelCount = i;
            this.yLabelCount = i2;
            this.timeUnit = timeUnit;
            this.chartType = chartType;
            this.xOffsetInYAxis = f2;
        }

        public /* synthetic */ ChartStat(float f, int i, int i2, TimeUnit timeUnit, ScrollMode scrollMode, float f2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? 0.5f : f, (i3 & 2) != 0 ? 7 : i, (i3 & 4) != 0 ? 3 : i2, (i3 & 8) != 0 ? TimeUnit.DAY : timeUnit, (i3 & 16) != 0 ? ScrollMode.WEEK : scrollMode, (i3 & 32) != 0 ? 3.0f : f2);
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"com/oplus/aiunit/vision/w21$c", "Lcom/heytap/health/core/widget/charts/listener/SimpleChartGestureListener;", "Lcom/heytap/health/core/widget/charts/data/ChartScrollState;", "state", "", "onScrollStateChanged", "(Lcom/heytap/health/core/widget/charts/data/ChartScrollState;)V", "Landroid/view/MotionEvent;", "motionEvent", "onChartSingleTapped", "(Landroid/view/MotionEvent;)V", "onChartLongPressed", "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends SimpleChartGestureListener {
        public final /* synthetic */ HealthTimeXBarChart a;
        public final /* synthetic */ w21 b;
        public final /* synthetic */ Function4<Float, Float, Long, Long, Unit> c;
        public final /* synthetic */ Function2<Float, Float, Unit> d;
        public final /* synthetic */ Function0<Unit> e;

        /* JADX WARN: Multi-variable type inference failed */
        public c(HealthTimeXBarChart healthTimeXBarChart, w21 w21Var, Function4<? super Float, ? super Float, ? super Long, ? super Long, Unit> function4, Function2<? super Float, ? super Float, Unit> function2, Function0<Unit> function0) {
            this.a = healthTimeXBarChart;
            this.b = w21Var;
            this.c = function4;
            this.d = function2;
            this.e = function0;
        }

        @Override // com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener, com.github.mikephil.charting.listener.OnChartGestureListener
        public void onChartLongPressed(MotionEvent motionEvent) {
            if (!this.b.p()) {
                Function0<Unit> function0 = this.e;
                if (function0 != null) {
                    function0.invoke();
                }
                this.b.getChart().setHighlightPerTapEnabled(true);
                super.onChartLongPressed(motionEvent);
            }
            f2b.o("BarChartAttrHelper", "onLongPressed has invoke");
        }

        @Override // com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener, com.github.mikephil.charting.listener.OnChartGestureListener
        public void onChartSingleTapped(MotionEvent motionEvent) {
            if (motionEvent != null) {
                this.d.invoke(Float.valueOf(motionEvent.getX()), Float.valueOf(motionEvent.getY()));
            }
            super.onChartSingleTapped(motionEvent);
        }

        @Override // com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener
        public void onScrollStateChanged(ChartScrollState state) {
            Intrinsics.checkNotNullParameter(state, "state");
            if (state == ChartScrollState.IDLE) {
                float f = 2;
                long jRoundToInt = (long) (MathKt.roundToInt(this.a.getLowestVisibleValueX() + (this.a.getBarWidth() / f) + this.b.getChart().getExtraXAxisSpace()) * this.a.getXAxisTimeUnit().getUnit());
                long jRoundToInt2 = (long) (MathKt.roundToInt((this.a.getHighestVisibleValueX() - (this.a.getBarWidth() / f)) - this.b.getChart().getExtraXAxisSpace()) * this.a.getXAxisTimeUnit().getUnit());
                f2b.o("BarChartAttrHelper", "initChartGestureListener onScrollStateChanged startDate:" + jRoundToInt + "，endTime:" + jRoundToInt2);
                u45.Companion companion = u45.INSTANCE;
                long jD = companion.d(jRoundToInt);
                long jC = companion.c(jRoundToInt2);
                if (Intrinsics.compare(this.b.getLastStartTime(), jD) == 0 && Intrinsics.compare(this.b.getLastEndTime(), jC) == 0) {
                    return;
                }
                this.c.invoke(Float.valueOf((float) ((this.a.getLowestVisibleValueX() - this.a.getxStart()) + (this.a.getBarWidth() / f) + this.b.getChart().getExtraXAxisSpace())), Float.valueOf((float) (((this.a.getHighestVisibleValueX() - this.a.getxStart()) - (this.a.getBarWidth() / f)) - this.b.getChart().getExtraXAxisSpace())), Long.valueOf(jD), Long.valueOf(jC));
                this.b.u(jD);
                this.b.t(jC);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/oplus/aiunit/vision/w21$d", "Lcom/heytap/health/core/widget/charts/formatter/MarkerViewValueFormatter;", "Lcom/github/mikephil/charting/data/Entry;", "entry", "", "getTitleLabel", "(Lcom/github/mikephil/charting/data/Entry;)Ljava/lang/String;", "getContentLabel", "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d extends MarkerViewValueFormatter {
        public final /* synthetic */ HealthTimeXBarChart a;

        public d(HealthTimeXBarChart healthTimeXBarChart) {
            this.a = healthTimeXBarChart;
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getContentLabel(Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            if (!(entry.getData() instanceof TimeStampedData)) {
                return null;
            }
            Object data = entry.getData();
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedData");
            int iCoerceAtMost = RangesKt.coerceAtMost((int) (((TimeStampedData) data).getY() / 1000.0f), 2400);
            if (fwk.K()) {
                return this.a.getContext().getResources().getQuantityString(com.heytap.health.daily.R$plurals.health_daily_activity_kilojoule, iCoerceAtMost, Integer.valueOf(iCoerceAtMost));
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String strF = xt7.f(com.heytap.health.daily.R$string.health_daily_calorie);
            Intrinsics.checkNotNullExpressionValue(strF, "findString(...)");
            String str = String.format(strF, Arrays.copyOf(new Object[]{c3d.h(iCoerceAtMost)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getTitleLabel(Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            if (!(entry.getData() instanceof TimeStampedData)) {
                return null;
            }
            Object data = entry.getData();
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedData");
            TimeStampedData timeStampedData = (TimeStampedData) data;
            String strD = op9.d(timeStampedData.getTimestamp() + 1800000, "HH:mm");
            return op9.d(timeStampedData.getTimestamp(), "HH:mm") + "-" + strD;
        }
    }

    public w21(@NotNull HealthTimeXBarChart chart) {
        Intrinsics.checkNotNullParameter(chart, "chart");
        this.chart = chart;
        this.lastStartTime = System.currentTimeMillis();
        this.lastEndTime = System.currentTimeMillis();
    }

    public static final void j(HealthTimeXBarChart healthTimeXBarChart) {
        if (healthTimeXBarChart.getRendererXAxis() instanceof LineCombinedXAxisRenderer) {
            float[] fArr = {healthTimeXBarChart.getViewPortHandler().contentLeft(), healthTimeXBarChart.getViewPortHandler().contentRight()};
            float[] fArr2 = {healthTimeXBarChart.getViewPortHandler().contentLeft(), healthTimeXBarChart.getViewPortHandler().contentRight()};
            XAxisRenderer rendererXAxis = healthTimeXBarChart.getRendererXAxis();
            Intrinsics.checkNotNull(rendererXAxis, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer");
            ((LineCombinedXAxisRenderer) rendererXAxis).setGridLinePos(fArr);
            XAxisRenderer rendererXAxis2 = healthTimeXBarChart.getRendererXAxis();
            Intrinsics.checkNotNull(rendererXAxis2, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer");
            ((LineCombinedXAxisRenderer) rendererXAxis2).setAxisLineStartEndPos(fArr2);
        }
    }

    public static final String m(HealthTimeXBarChart healthTimeXBarChart, int i, double d2) {
        return c3d.h((int) (d2 - healthTimeXBarChart.getxStart()));
    }

    public static final String n(int i, double d2) {
        return c3d.h(MathKt.roundToInt(d2 / 1000.0f));
    }

    public static final void o(HealthTimeXBarChart healthTimeXBarChart) {
        if (healthTimeXBarChart.getRendererXAxis() instanceof LineCombinedXAxisRenderer) {
            float[] fArr = {healthTimeXBarChart.getViewPortHandler().contentLeft(), healthTimeXBarChart.getViewPortHandler().contentRight()};
            float[] fArr2 = {healthTimeXBarChart.getViewPortHandler().contentLeft(), healthTimeXBarChart.getViewPortHandler().contentRight()};
            XAxisRenderer rendererXAxis = healthTimeXBarChart.getRendererXAxis();
            Intrinsics.checkNotNull(rendererXAxis, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer");
            ((LineCombinedXAxisRenderer) rendererXAxis).setGridLinePos(fArr);
            XAxisRenderer rendererXAxis2 = healthTimeXBarChart.getRendererXAxis();
            Intrinsics.checkNotNull(rendererXAxis2, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer");
            ((LineCombinedXAxisRenderer) rendererXAxis2).setAxisLineStartEndPos(fArr2);
        }
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final HealthTimeXBarChart getChart() {
        return this.chart;
    }

    /* renamed from: f, reason: from getter */
    public final long getLastEndTime() {
        return this.lastEndTime;
    }

    /* renamed from: g, reason: from getter */
    public final long getLastStartTime() {
        return this.lastStartTime;
    }

    public final int h(int index, IBarDataSet dataSet) {
        return RangesKt.coerceAtMost(RangesKt.coerceAtLeast(index, 0), dataSet.getEntryCount() - 1);
    }

    public final void i(@NotNull ChartStat chartStat) {
        Intrinsics.checkNotNullParameter(chartStat, "chartStat");
        final HealthTimeXBarChart healthTimeXBarChart = this.chart;
        healthTimeXBarChart.customOffsetsEnabled(true, true, true, true);
        healthTimeXBarChart.setOffsets(0.0f, 84.0f, 34.0f, 40.0f);
        healthTimeXBarChart.getAxisRight().setYOffset(10.0f);
        healthTimeXBarChart.getAxisRight().setXOffset(chartStat.getXOffsetInYAxis());
        healthTimeXBarChart.getXAxis().setYOffset(8.0f);
        YAxis axisRight = healthTimeXBarChart.getAxisRight();
        float[] fArr = new float[2];
        for (int i = 0; i < 2; i++) {
            fArr[i] = oth.a(healthTimeXBarChart.getContext(), 3.0f);
        }
        axisRight.setGridDashedLine(new DashPathEffect(fArr, 0.0f));
        XAxis xAxis = healthTimeXBarChart.getXAxis();
        xAxis.setDrawAxisLine(true);
        if (ml0.o(this.chart.getContext())) {
            Context context = healthTimeXBarChart.getContext();
            int i2 = com.heytap.health.lib_chart.R$color.lib_core_charts_grid_line_night;
            xAxis.setGridColor(ContextCompat.getColor(context, i2));
            xAxis.setAxisLineColor(healthTimeXBarChart.getContext().getColor(i2));
        } else {
            Context context2 = healthTimeXBarChart.getContext();
            int i3 = com.heytap.health.lib_chart.R$color.lib_core_charts_grid_line;
            xAxis.setGridColor(ContextCompat.getColor(context2, i3));
            xAxis.setAxisLineColor(healthTimeXBarChart.getContext().getColor(i3));
        }
        float[] fArr2 = new float[2];
        for (int i4 = 0; i4 < 2; i4++) {
            fArr2[i4] = oth.a(healthTimeXBarChart.getContext(), 3.0f);
        }
        xAxis.setAxisLineDashedLine(new DashPathEffect(fArr2, 0.0f));
        xAxis.setAxisLineWidth(0.6f);
        healthTimeXBarChart.setExtraXAxisSpace((1 - chartStat.getBarWidth()) / 2);
        ScrollMode chartType = chartStat.getChartType();
        ScrollMode scrollMode = ScrollMode.MONTH;
        if (chartType == scrollMode) {
            healthTimeXBarChart.setNeedChangeMonthBar(true);
        }
        healthTimeXBarChart.setBarWidth(chartStat.getBarWidth(), healthTimeXBarChart.getContext());
        healthTimeXBarChart.setRadius(2.0f);
        healthTimeXBarChart.enableSkipBarWidthOffset();
        healthTimeXBarChart.setForceGranularity(chartStat.getChartType() != scrollMode);
        healthTimeXBarChart.setXAxisTimeUnit(chartStat.getTimeUnit());
        healthTimeXBarChart.getXAxis().setGranularity(chartStat.getChartType() != scrollMode ? 1.0f : 6.0f);
        healthTimeXBarChart.getXAxis().setLabelCount(chartStat.getXLabelCount(), true);
        healthTimeXBarChart.getAxisRight().setAxisMinimum(0.0f);
        healthTimeXBarChart.getAxisRight().setLabelCount(chartStat.getYLabelCount());
        healthTimeXBarChart.setForceRadiusHalfBarWidth(false);
        healthTimeXBarChart.setUseDefaultLabelPosition(true);
        healthTimeXBarChart.setGridLineEndPos(BaseYAxisRenderer.LinePosition.END, 0.0f);
        healthTimeXBarChart.setGridLineStartPos(BaseYAxisRenderer.LinePosition.CUSTOM_DP, 0.0f);
        YAxis axisRight2 = healthTimeXBarChart.getAxisRight();
        if (ml0.o(this.chart.getContext())) {
            Context context3 = healthTimeXBarChart.getContext();
            int i5 = com.heytap.health.lib_chart.R$color.lib_core_charts_grid_line_night;
            axisRight2.setGridColor(ContextCompat.getColor(context3, i5));
            axisRight2.setAxisLineColor(ContextCompat.getColor(healthTimeXBarChart.getContext(), i5));
        } else {
            Context context4 = healthTimeXBarChart.getContext();
            int i6 = com.heytap.health.lib_chart.R$color.lib_core_charts_grid_line;
            axisRight2.setGridColor(ContextCompat.getColor(context4, i6));
            axisRight2.setAxisLineColor(ContextCompat.getColor(healthTimeXBarChart.getContext(), i6));
        }
        healthTimeXBarChart.notifyDataSetChanged();
        healthTimeXBarChart.post(new Runnable() { // from class: com.oplus.aiunit.vision.v21
            @Override // java.lang.Runnable
            public final void run() {
                w21.j(healthTimeXBarChart);
            }
        });
    }

    public final void k(@NotNull Function4<? super Float, ? super Float, ? super Long, ? super Long, Unit> onChartSlide, @NotNull Function2<? super Float, ? super Float, Unit> onChartSingleTap, @Nullable Function0<Unit> onLongPressed) {
        Intrinsics.checkNotNullParameter(onChartSlide, "onChartSlide");
        Intrinsics.checkNotNullParameter(onChartSingleTap, "onChartSingleTap");
        HealthTimeXBarChart healthTimeXBarChart = this.chart;
        healthTimeXBarChart.setOnChartGestureListener(new c(healthTimeXBarChart, this, onChartSlide, onChartSingleTap, onLongPressed));
    }

    public final void l() {
        final HealthTimeXBarChart healthTimeXBarChart = this.chart;
        healthTimeXBarChart.setNoDataText("");
        healthTimeXBarChart.setXAxisLabelCount(5);
        healthTimeXBarChart.setXAxisTimeUnit(TimeUnit.HOUR);
        healthTimeXBarChart.setExtraTopOffset(54.0f);
        healthTimeXBarChart.setBarWidth(0.3f);
        healthTimeXBarChart.setXAxisMinimum(-0.35f);
        healthTimeXBarChart.setXAxisMaximum(24.35f);
        healthTimeXBarChart.customOffsetsEnabled(true, true, true, true);
        healthTimeXBarChart.setOffsets(0.0f, 84.0f, 34.0f, 40.0f);
        healthTimeXBarChart.setRadius(2.0f);
        healthTimeXBarChart.getAxisRight().setYOffset(10.0f);
        healthTimeXBarChart.getAxisRight().setXOffset(3.0f);
        healthTimeXBarChart.getXAxis().setYOffset(8.0f);
        XAxis xAxis = healthTimeXBarChart.getXAxis();
        xAxis.setDrawAxisLine(true);
        if (ml0.o(this.chart.getContext())) {
            Context context = healthTimeXBarChart.getContext();
            int i = com.heytap.health.lib_chart.R$color.lib_core_charts_grid_line_night;
            xAxis.setGridColor(ContextCompat.getColor(context, i));
            xAxis.setAxisLineColor(healthTimeXBarChart.getContext().getColor(i));
        } else {
            Context context2 = healthTimeXBarChart.getContext();
            int i2 = com.heytap.health.lib_chart.R$color.lib_core_charts_grid_line;
            xAxis.setGridColor(ContextCompat.getColor(context2, i2));
            xAxis.setAxisLineColor(healthTimeXBarChart.getContext().getColor(i2));
        }
        float[] fArr = new float[2];
        for (int i3 = 0; i3 < 2; i3++) {
            fArr[i3] = oth.a(healthTimeXBarChart.getContext(), 3.0f);
        }
        xAxis.setAxisLineDashedLine(new DashPathEffect(fArr, 0.0f));
        xAxis.setAxisLineWidth(0.6f);
        healthTimeXBarChart.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.s21
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i4, double d2) {
                return w21.m(healthTimeXBarChart, i4, d2);
            }
        });
        healthTimeXBarChart.setYAxisMinimum(0.0f);
        healthTimeXBarChart.setYAxisLabelCount(3);
        healthTimeXBarChart.setYAxisMaximum(200000.0f);
        healthTimeXBarChart.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.t21
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i4, double d2) {
                return w21.n(i4, d2);
            }
        });
        healthTimeXBarChart.enableSkipBarWidthOffset();
        healthTimeXBarChart.highlightValue(null);
        healthTimeXBarChart.setUseDefaultLabelPosition(true);
        YAxis axisRight = healthTimeXBarChart.getAxisRight();
        if (ml0.o(this.chart.getContext())) {
            Context context3 = healthTimeXBarChart.getContext();
            int i4 = com.heytap.health.lib_chart.R$color.lib_core_charts_grid_line_night;
            axisRight.setGridColor(ContextCompat.getColor(context3, i4));
            axisRight.setAxisLineColor(ContextCompat.getColor(healthTimeXBarChart.getContext(), i4));
        } else {
            Context context4 = healthTimeXBarChart.getContext();
            int i5 = com.heytap.health.lib_chart.R$color.lib_core_charts_grid_line;
            axisRight.setGridColor(ContextCompat.getColor(context4, i5));
            axisRight.setAxisLineColor(ContextCompat.getColor(healthTimeXBarChart.getContext(), i5));
        }
        YAxis axisRight2 = healthTimeXBarChart.getAxisRight();
        float[] fArr2 = new float[2];
        for (int i6 = 0; i6 < 2; i6++) {
            fArr2[i6] = oth.a(healthTimeXBarChart.getContext(), 3.0f);
        }
        axisRight2.setGridDashedLine(new DashPathEffect(fArr2, 0.0f));
        healthTimeXBarChart.setGridLineEndPos(BaseYAxisRenderer.LinePosition.END, 0.0f);
        healthTimeXBarChart.setGridLineStartPos(BaseYAxisRenderer.LinePosition.CUSTOM_DP, 0.0f);
        healthTimeXBarChart.setForceGranularity(true);
        healthTimeXBarChart.getXAxis().setGranularity(0.5f);
        healthTimeXBarChart.setForceRadiusHalfBarWidth(false);
        healthTimeXBarChart.post(new Runnable() { // from class: com.oplus.aiunit.vision.u21
            @Override // java.lang.Runnable
            public final void run() {
                w21.o(healthTimeXBarChart);
            }
        });
        healthTimeXBarChart.setMarker(new CommonMarkerView(healthTimeXBarChart.getContext(), new d(healthTimeXBarChart)));
        healthTimeXBarChart.setHighlightPerTapEnabled(true);
        healthTimeXBarChart.setHighlightPerDragEnabled(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean p() {
        IBarDataSet iBarDataSet = (IBarDataSet) ((BarData) this.chart.getData()).getDataSetByIndex(0);
        int entryCount = iBarDataSet.getEntryCount();
        for (int i = 0; i < entryCount; i++) {
            if (((BarEntry) iBarDataSet.getEntryForIndex(i)).getY() > 0.0f) {
                f2b.o("BarChartAttrHelper", "not FakeData");
                return false;
            }
        }
        f2b.o("BarChartAttrHelper", "this chart isFakeData");
        return true;
    }

    public final boolean q(float pointX, float pointY) {
        int measuredWidth = this.chart.getMeasuredWidth();
        float f = 0;
        float extraTopOffset = this.chart.getExtraTopOffset() + f + this.chart.getTopOffset();
        f2b.o("BarChartAttrHelper", "isPointInTopOffsetView:(" + pointX + Consistents.CONTACT_DOS + pointY + "),(" + measuredWidth + Consistents.CONTACT_DOS + extraTopOffset + ")");
        return pointX >= f && pointX <= ((float) measuredWidth) && pointY >= f && pointY <= extraTopOffset;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final float r(float x, float range) {
        IBarDataSet iBarDataSet = (IBarDataSet) ((BarData) this.chart.getData()).getDataSetByIndex(0);
        BarEntry barEntry = (BarEntry) iBarDataSet.getEntryForXValue(x, 0.0f);
        if (barEntry == null || barEntry.getY() > 0.0f) {
            if (barEntry == null || Math.abs(barEntry.getX() - x) > range || barEntry.getY() <= 0.0f) {
                return -1.0f;
            }
            return barEntry.getX();
        }
        int entryIndex = iBarDataSet.getEntryIndex(barEntry);
        if (entryIndex != -1) {
            int i = (int) range;
            Intrinsics.checkNotNull(iBarDataSet);
            int iH = h(entryIndex - i, iBarDataSet);
            int iH2 = h(entryIndex + i, iBarDataSet);
            if (iH <= iH2) {
                while (true) {
                    BarEntry barEntry2 = (BarEntry) iBarDataSet.getEntryForIndex(iH);
                    if (Math.abs(barEntry2.getX() - x) < range && barEntry2.getY() > 0.0f) {
                        f2b.o("BarChartAttrHelper", "find temp entry,x:" + barEntry2.getX() + ",y:" + barEntry2.getY());
                        return barEntry2.getX();
                    }
                    if (iH == iH2) {
                        break;
                    }
                    iH++;
                }
            }
        }
        return -1.0f;
    }

    public final float s(float pointX, float pointY, float range) {
        MPPointD valuesByTouchPoint = this.chart.getTransformer(YAxis.AxisDependency.RIGHT).getValuesByTouchPoint(pointX, pointY);
        Intrinsics.checkNotNullExpressionValue(valuesByTouchPoint, "getValuesByTouchPoint(...)");
        float fR = r((float) valuesByTouchPoint.x, range);
        f2b.g("BarChartAttrHelper", "isValidPointInChart, touchPointX:" + valuesByTouchPoint.x + ",validX:" + fR);
        return fR;
    }

    public final void t(long j) {
        this.lastEndTime = j;
    }

    public final void u(long j) {
        this.lastStartTime = j;
    }

    public final void v(@NotNull HealthTimeXBarChart chart, @NotNull LocalDate minDate, boolean left, @NotNull Function5<? super Boolean, ? super Float, ? super Float, ? super Long, ? super Long, Unit> onChartSlide) {
        Intrinsics.checkNotNullParameter(chart, "chart");
        Intrinsics.checkNotNullParameter(minDate, "minDate");
        Intrinsics.checkNotNullParameter(onChartSlide, "onChartSlide");
        LocalDateTime lowestVisiableDate = chart.getLowestVisiableDate();
        Intrinsics.checkNotNullExpressionValue(lowestVisiableDate, "getLowestVisiableDate(...)");
        u45.Companion companion = u45.INSTANCE;
        LocalDate localDate = lowestVisiableDate.toLocalDate();
        Intrinsics.checkNotNullExpressionValue(localDate, "toLocalDate(...)");
        LocalDate localDate2 = (LocalDate) RangesKt.coerceAtLeast(companion.e(localDate, left), minDate);
        LocalDateTime localDateTimeAtStartOfDay = localDate2.atStartOfDay();
        Intrinsics.checkNotNullExpressionValue(localDateTimeAtStartOfDay, "atStartOfDay(...)");
        long jP = companion.p(localDate2);
        LocalDate localDatePlusDays = localDate2.plusDays(30L);
        Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
        long jP2 = companion.p(localDatePlusDays);
        float fDate2XAxisOffset = chart.date2XAxisOffset(localDateTimeAtStartOfDay);
        float barWidth = 30 + fDate2XAxisOffset + (chart.getBarWidth() / 2) + chart.getExtraXAxisSpace();
        chart.moveViewToX(fDate2XAxisOffset);
        chart.animateWaveY(Float.valueOf(fDate2XAxisOffset), Float.valueOf(barWidth));
        onChartSlide.invoke(Boolean.valueOf(left), Float.valueOf(fDate2XAxisOffset), Float.valueOf(barWidth), Long.valueOf(jP), Long.valueOf(jP2));
    }

    public final void w(@NotNull HealthTimeXBarChart chart, @NotNull LocalDate minDate, boolean left, @NotNull Function5<? super Boolean, ? super Float, ? super Float, ? super Long, ? super Long, Unit> onChartSlide) {
        Intrinsics.checkNotNullParameter(chart, "chart");
        Intrinsics.checkNotNullParameter(minDate, "minDate");
        Intrinsics.checkNotNullParameter(onChartSlide, "onChartSlide");
        LocalDateTime lowestVisiableDate = chart.getLowestVisiableDate();
        Intrinsics.checkNotNullExpressionValue(lowestVisiableDate, "getLowestVisiableDate(...)");
        u45.Companion companion = u45.INSTANCE;
        LocalDate localDate = lowestVisiableDate.toLocalDate();
        Intrinsics.checkNotNullExpressionValue(localDate, "toLocalDate(...)");
        Comparable comparableCoerceAtLeast = RangesKt.coerceAtLeast(companion.m(localDate, left), minDate);
        LocalDate localDateMinusDays = companion.r().minusDays(6L);
        Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
        LocalDate localDate2 = (LocalDate) RangesKt.coerceAtMost((LocalDate) comparableCoerceAtLeast, localDateMinusDays);
        LocalDateTime localDateTimeAtStartOfDay = localDate2.atStartOfDay();
        Intrinsics.checkNotNullExpressionValue(localDateTimeAtStartOfDay, "atStartOfDay(...)");
        long jP = companion.p(localDate2);
        LocalDate localDatePlusDays = localDate2.plusDays(6L);
        Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
        long jP2 = companion.p(localDatePlusDays);
        float fDate2XAxisOffset = chart.date2XAxisOffset(localDateTimeAtStartOfDay);
        float barWidth = 6 + fDate2XAxisOffset + (chart.getBarWidth() / 2) + chart.getExtraXAxisSpace();
        f2b.o("BarChartAttrHelper", "switchToStandardWeek move to startX:" + fDate2XAxisOffset);
        chart.moveViewToX(fDate2XAxisOffset);
        chart.animateWaveY(Float.valueOf(fDate2XAxisOffset), Float.valueOf(barWidth));
        onChartSlide.invoke(Boolean.valueOf(left), Float.valueOf(fDate2XAxisOffset), Float.valueOf(barWidth), Long.valueOf(jP), Long.valueOf(jP2));
    }

    public final void x(@NotNull HealthTimeXBarChart chart, @NotNull LocalDate minDate, boolean left, @NotNull Function5<? super Boolean, ? super Float, ? super Float, ? super Long, ? super Long, Unit> onChartSlide) {
        Intrinsics.checkNotNullParameter(chart, "chart");
        Intrinsics.checkNotNullParameter(minDate, "minDate");
        Intrinsics.checkNotNullParameter(onChartSlide, "onChartSlide");
        float f = 2;
        LocalDate localDatePlusMonths = minDate.withDayOfMonth(1).plusMonths(MathKt.roundToInt(chart.getLowestVisibleX() + (chart.getBarWidth() / f)));
        u45.Companion companion = u45.INSTANCE;
        Intrinsics.checkNotNull(localDatePlusMonths);
        LocalDate localDateT = companion.t(localDatePlusMonths, left);
        if (localDateT.isBefore(minDate)) {
            localDateT = minDate;
        }
        if (localDateT.isAfter(companion.u().withDayOfMonth(1).minusMonths(11L))) {
            localDateT = companion.u().withDayOfMonth(1).minusMonths(11L);
            Intrinsics.checkNotNullExpressionValue(localDateT, "minusMonths(...)");
        }
        float fB = companion.b(minDate, localDateT);
        float barWidth = 11 + fB + (chart.getBarWidth() / f) + chart.getExtraXAxisSpace();
        long jP = companion.p(localDateT);
        LocalDate localDatePlusMonths2 = localDateT.plusMonths(11L);
        Intrinsics.checkNotNullExpressionValue(localDatePlusMonths2, "plusMonths(...)");
        long jP2 = companion.p(companion.i((LocalDate) RangesKt.coerceAtMost(localDatePlusMonths2, companion.u())));
        chart.moveViewToX((fB - (chart.getBarWidth() / f)) - chart.getExtraXAxisSpace());
        chart.animateWaveY(Float.valueOf(fB), Float.valueOf(barWidth));
        onChartSlide.invoke(Boolean.valueOf(left), Float.valueOf(fB), Float.valueOf(barWidth), Long.valueOf(jP), Long.valueOf(jP2));
    }
}
