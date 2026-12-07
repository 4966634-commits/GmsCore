package com.heytap.health.hrv.ui.chart;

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
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.CombinedData;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.interfaces.datasets.IBarLineScatterCandleBubbleDataSet;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.model.GradientColor;
import com.github.mikephil.charting.renderer.DataRenderer;
import com.github.mikephil.charting.renderer.XAxisRenderer;
import com.github.mikephil.charting.renderer.YAxisRenderer;
import com.github.mikephil.charting.utils.MPPointD;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.band.cities.CityBean;
import com.heytap.health.core.widget.charts.ControllableOffsetCombinedChart;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.listener.HealthBarLineChartTouchListener;
import com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.LineCombinedChartYAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer;
import com.heytap.health.hrv.R$color;
import com.heytap.health.hrv.constant.HrvStatusType;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.b53;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.uk9;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b+\b\u0007\u0018\u0000 \u0090\u00012\u00020\u0001:\u0002\u0091\u0001B\u0013\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ/\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001b\u001a\u00020\u00112\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001f\u001a\u00020\u001e2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\b\u001f\u0010 J!\u0010\"\u001a\u00020\f*\u00020\u001e2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\b\"\u0010#J\u001d\u0010$\u001a\u00020\u00112\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\b$\u0010\u001cJ\u001d\u0010%\u001a\u00020\u001e2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\b%\u0010 J\u001f\u0010(\u001a\u00020\u00162\u0006\u0010&\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u0016H\u0002¢\u0006\u0004\b(\u0010)J\u001f\u0010,\u001a\u00020\t2\u0006\u0010*\u001a\u00020\t2\u0006\u0010+\u001a\u00020\u001eH\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\fH\u0014¢\u0006\u0004\b.\u0010\u000eJ\u0015\u00100\u001a\u00020\f2\u0006\u0010/\u001a\u00020\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\fH\u0000¢\u0006\u0004\b2\u0010\u000eJ\u0015\u00105\u001a\u00020\f2\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J\u0015\u00107\u001a\u00020\f2\u0006\u00104\u001a\u000203¢\u0006\u0004\b7\u00106J\u0015\u0010:\u001a\u00020\f2\u0006\u00109\u001a\u000208¢\u0006\u0004\b:\u0010;J\u001b\u0010<\u001a\u00020\f2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b<\u0010=J%\u0010>\u001a\u00020\f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b>\u0010?J\u001b\u0010@\u001a\u00020\f2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b@\u0010=J\u001b\u0010A\u001a\u00020\f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\bA\u0010=J\u0015\u0010D\u001a\u00020\f2\u0006\u0010C\u001a\u00020B¢\u0006\u0004\bD\u0010EJ\u0017\u0010H\u001a\u00020\f2\b\u0010G\u001a\u0004\u0018\u00010F¢\u0006\u0004\bH\u0010IJ\u0015\u0010K\u001a\u00020\f2\u0006\u0010J\u001a\u00020\t¢\u0006\u0004\bK\u0010LJ\u0015\u0010N\u001a\u00020\f2\u0006\u0010M\u001a\u00020B¢\u0006\u0004\bN\u0010EJ\u001b\u0010P\u001a\u00020\f2\f\u0010O\u001a\b\u0012\u0004\u0012\u00020\t0\u0013¢\u0006\u0004\bP\u0010=J\u0015\u0010R\u001a\u00020\f2\u0006\u0010Q\u001a\u00020\t¢\u0006\u0004\bR\u0010LJ\u001d\u0010U\u001a\u00020B2\u0006\u0010S\u001a\u00020\u00162\u0006\u0010T\u001a\u00020\u0016¢\u0006\u0004\bU\u0010VJ%\u0010W\u001a\u00020\u00162\u0006\u0010S\u001a\u00020\u00162\u0006\u0010T\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u0016¢\u0006\u0004\bW\u0010XJ\r\u0010Y\u001a\u00020B¢\u0006\u0004\bY\u0010ZR\"\u0010_\u001a\u0002088\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010;R\"\u0010f\u001a\u00020`8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bW\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR$\u0010m\u001a\u0004\u0018\u00010g8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR$\u0010p\u001a\u0004\u0018\u00010g8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010h\u001a\u0004\bn\u0010j\"\u0004\bo\u0010lR\"\u0010t\u001a\u00020B8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010q\u001a\u0004\br\u0010Z\"\u0004\bs\u0010ER\"\u0010z\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bu\u0010v\u001a\u0004\bw\u0010x\"\u0004\by\u0010LR\"\u0010\u007f\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010{\u001a\u0004\b|\u0010}\"\u0004\b~\u00101R&\u0010\u0083\u0001\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0080\u0001\u0010{\u001a\u0005\b\u0081\u0001\u0010}\"\u0005\b\u0082\u0001\u00101R&\u0010\u0087\u0001\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0084\u0001\u0010{\u001a\u0005\b\u0085\u0001\u0010}\"\u0005\b\u0086\u0001\u00101R&\u0010\u008b\u0001\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0088\u0001\u0010{\u001a\u0005\b\u0089\u0001\u0010}\"\u0005\b\u008a\u0001\u00101R&\u0010\u008f\u0001\u001a\u00020B8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u008c\u0001\u0010q\u001a\u0005\b\u008d\u0001\u0010Z\"\u0005\b\u008e\u0001\u0010E¨\u0006\u0092\u0001"}, d2 = {"Lcom/heytap/health/hrv/ui/chart/BaseChart;", "Lcom/heytap/health/core/widget/charts/ControllableOffsetCombinedChart;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", DBTableConstants.BreathRateTable.CONFIG, "()V", "initXAxisFormatter", "initYAxisFormatter", "Lcom/github/mikephil/charting/data/BarDataSet;", "barDataSet", "", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "barDatas", "", "barWidth", CmcdData.STREAM_TYPE_LIVE, "(Lcom/github/mikephil/charting/data/BarDataSet;Ljava/util/List;F)V", "barData", "b", "(Ljava/util/List;)Lcom/github/mikephil/charting/data/BarDataSet;", "lineData", "Lcom/github/mikephil/charting/data/LineDataSet;", "d", "(Ljava/util/List;)Lcom/github/mikephil/charting/data/LineDataSet;", "dataList", "o", "(Lcom/github/mikephil/charting/data/LineDataSet;Ljava/util/List;)V", "c", "e", "x", "range", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(FF)F", "index", "dataSet", "f", "(ILcom/github/mikephil/charting/data/LineDataSet;)I", "init", "extraSpace", "setExtraSpace", "(F)V", "k", "", "timestamp", "setTimeXAxisMinimum", "(J)V", "setTimeXAxisMaximum", "", "xMaximum", "setXAxisMaximum", "(D)V", "setEntryData", "(Ljava/util/List;)V", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/util/List;F)V", "setEntryDataYear", "setBarEntryDataYear", "", "drawZeroGridLine", "setDrawZeroGridLine", "(Z)V", "", CityBean.POS, "setGridLinePos", "([F)V", "type", "setChartType", "(I)V", "draw", "setIfDrawMask", "baselines", "setBaseLines", "maskColor", "setMaskColor", "pointX", "pointY", CmcdData.STREAMING_FORMAT_HLS, "(FF)Z", "j", "(FFF)F", "g", "()Z", "D", "getXStart", "()D", "setXStart", "xStart", "Lcom/heytap/health/core/widget/charts/data/TimeUnit;", "Lcom/heytap/health/core/widget/charts/data/TimeUnit;", "getXAxisTimeUnit", "()Lcom/heytap/health/core/widget/charts/data/TimeUnit;", "setXAxisTimeUnit", "(Lcom/heytap/health/core/widget/charts/data/TimeUnit;)V", "xAxisTimeUnit", "Lcom/heytap/health/core/widget/charts/formatter/AxisValueFormatter;", "Lcom/heytap/health/core/widget/charts/formatter/AxisValueFormatter;", "getXAxisValueFormatter", "()Lcom/heytap/health/core/widget/charts/formatter/AxisValueFormatter;", "setXAxisValueFormatter", "(Lcom/heytap/health/core/widget/charts/formatter/AxisValueFormatter;)V", "xAxisValueFormatter", "getYAxisValueFormatter", "setYAxisValueFormatter", "yAxisValueFormatter", "Z", "getShowYAxisStartLine", "setShowYAxisStartLine", "showYAxisStartLine", "n", "I", "getLineColor", "()I", "setLineColor", "lineColor", UserInfo.SEX_FEMALE, "getExtraXAxisSpace", "()F", "setExtraXAxisSpace", "extraXAxisSpace", TtmlNode.TAG_P, "getLineStrokeWidth", "setLineStrokeWidth", "lineStrokeWidth", "q", "getCircleStrokeHoleRadius", "setCircleStrokeHoleRadius", "circleStrokeHoleRadius", "r", "getCircleStrokeRadius", "setCircleStrokeRadius", "circleStrokeRadius", CmcdData.STREAMING_FORMAT_SS, "getIfIntercept", "setIfIntercept", "ifIntercept", "t", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseChart.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseChart.kt\ncom/heytap/health/hrv/ui/chart/BaseChart\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,623:1\n1869#2,2:624\n1869#2,2:626\n*S KotlinDebug\n*F\n+ 1 BaseChart.kt\ncom/heytap/health/hrv/ui/chart/BaseChart\n*L\n320#1:624,2\n432#1:626,2\n*E\n"})
/* loaded from: classes10.dex */
public final class BaseChart extends ControllableOffsetCombinedChart {
    public static final int u = 8;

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
    public float lineStrokeWidth;

    /* renamed from: q, reason: from kotlin metadata */
    public float circleStrokeHoleRadius;

    /* renamed from: r, reason: from kotlin metadata */
    public float circleStrokeRadius;

    /* renamed from: s, reason: from kotlin metadata */
    public boolean ifIntercept;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"com/heytap/health/hrv/ui/chart/BaseChart$b", "Lcom/github/mikephil/charting/formatter/ValueFormatter;", "", "value", "Lcom/github/mikephil/charting/components/AxisBase;", "axis", "", "getAxisLabel", "(FLcom/github/mikephil/charting/components/AxisBase;)Ljava/lang/String;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/Map;", "labelCache", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"com/heytap/health/hrv/ui/chart/BaseChart$c", "Lcom/github/mikephil/charting/formatter/ValueFormatter;", "", "value", "Lcom/github/mikephil/charting/components/AxisBase;", "axis", "", "getAxisLabel", "(FLcom/github/mikephil/charting/components/AxisBase;)Ljava/lang/String;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/Map;", "labelCache", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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
        this.lineColor = ContextCompat.getColor(getContext(), R$color.health_hrv_stress_normal);
        this.lineStrokeWidth = 4.0f;
        this.circleStrokeHoleRadius = 2.0f;
        this.circleStrokeRadius = 2.0f;
        config();
    }

    private final void config() {
        setExtraTopOffset(81.0f);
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
        setYAxisRightValues(new float[]{0.0f, 50.0f, 100.0f});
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
            DataRenderer dataRenderer = this.mRenderer;
            Intrinsics.checkNotNull(dataRenderer, "null cannot be cast to non-null type com.heytap.health.hrv.ui.chart.ChartRenderer");
            b53 b53Var = (b53) dataRenderer;
            Context context2 = getContext();
            int i2 = R$color.health_hrv_stress_excellent_75;
            GradientColor gradientColor = new GradientColor(ContextCompat.getColor(context2, i2), ContextCompat.getColor(getContext(), i2));
            Context context3 = getContext();
            int i3 = R$color.health_hrv_stress_good_75;
            GradientColor gradientColor2 = new GradientColor(ContextCompat.getColor(context3, i3), ContextCompat.getColor(getContext(), i3));
            Context context4 = getContext();
            int i4 = R$color.health_hrv_stress_normal_75;
            GradientColor gradientColor3 = new GradientColor(ContextCompat.getColor(context4, i4), ContextCompat.getColor(getContext(), i4));
            Context context5 = getContext();
            int i5 = R$color.health_hrv_stress_over_75;
            b53Var.c(gradientColor, gradientColor2, gradientColor3, new GradientColor(ContextCompat.getColor(context5, i5), ContextCompat.getColor(getContext(), i5)), getContext().getColor(com.heytap.health.lib_chart.R$color.lib_chart_wrist_back));
            return;
        }
        XAxis xAxis2 = getXAxis();
        Context context6 = getContext();
        int i6 = com.heytap.health.lib_chart.R$color.lib_core_charts_axis_label;
        xAxis2.setTextColor(ContextCompat.getColor(context6, i6));
        getAxisRight().setTextColor(ContextCompat.getColor(getContext(), i6));
        DataRenderer dataRenderer2 = this.mRenderer;
        Intrinsics.checkNotNull(dataRenderer2, "null cannot be cast to non-null type com.heytap.health.hrv.ui.chart.ChartRenderer");
        b53 b53Var2 = (b53) dataRenderer2;
        Context context7 = getContext();
        int i7 = R$color.health_hrv_stress_excellent;
        GradientColor gradientColor4 = new GradientColor(ContextCompat.getColor(context7, i7), ContextCompat.getColor(getContext(), i7));
        Context context8 = getContext();
        int i8 = R$color.health_hrv_stress_good;
        GradientColor gradientColor5 = new GradientColor(ContextCompat.getColor(context8, i8), ContextCompat.getColor(getContext(), i8));
        Context context9 = getContext();
        int i9 = R$color.health_hrv_stress_normal;
        GradientColor gradientColor6 = new GradientColor(ContextCompat.getColor(context9, i9), ContextCompat.getColor(getContext(), i9));
        Context context10 = getContext();
        int i10 = R$color.health_hrv_stress_over;
        b53Var2.c(gradientColor4, gradientColor5, gradientColor6, new GradientColor(ContextCompat.getColor(context10, i10), ContextCompat.getColor(getContext(), i10)), getContext().getColor(com.heytap.health.lib_chart.R$color.lib_chart_wrist_back));
    }

    public static /* synthetic */ void n(BaseChart baseChart, List list, float f, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 0.85f;
        }
        baseChart.m(list, f);
    }

    public final BarDataSet b(List<? extends TimeStampedData> barData) {
        ArrayList arrayList = new ArrayList();
        int size = barData.size();
        for (int i = 0; i < size; i++) {
            TimeStampedData timeStampedData = barData.get(i);
            arrayList.add(new BarEntry((float) (this.xAxisTimeUnit.timeStampToUnitDouble(timeStampedData.getTimestamp()) - this.xStart), timeStampedData.getY(), timeStampedData));
        }
        BarDataSet barDataSet = new BarDataSet(arrayList, "");
        barDataSet.setColor(this.lineColor);
        return barDataSet;
    }

    public final BarDataSet c(List<? extends TimeStampedData> barData) {
        ArrayList arrayList = new ArrayList();
        int size = barData.size();
        for (int i = 0; i < size; i++) {
            TimeStampedData timeStampedData = barData.get(i);
            arrayList.add(new BarEntry(i, timeStampedData.getY(), timeStampedData));
        }
        BarDataSet barDataSet = new BarDataSet(arrayList, "");
        barDataSet.setColor(this.lineColor);
        return barDataSet;
    }

    public final LineDataSet d(List<? extends TimeStampedData> lineData) {
        ArrayList arrayList = new ArrayList();
        int size = lineData.size();
        for (int i = 0; i < size; i++) {
            TimeStampedData timeStampedData = lineData.get(i);
            arrayList.add(new Entry((float) (this.xAxisTimeUnit.timeStampToUnitDouble(timeStampedData.getTimestamp()) - this.xStart), timeStampedData.getY(), timeStampedData));
        }
        LineDataSet lineDataSet = new LineDataSet(arrayList, "");
        lineDataSet.setMode(LineDataSet.Mode.LINEAR);
        lineDataSet.setColor(this.lineColor);
        lineDataSet.setCircleRadius(this.circleStrokeRadius);
        lineDataSet.setCircleHoleRadius(this.circleStrokeHoleRadius);
        lineDataSet.setLineWidth(this.lineStrokeWidth);
        o(lineDataSet, lineData);
        lineDataSet.setDrawFilled(false);
        return lineDataSet;
    }

    public final LineDataSet e(List<? extends TimeStampedData> lineData) {
        ArrayList arrayList = new ArrayList();
        int size = lineData.size();
        for (int i = 0; i < size; i++) {
            TimeStampedData timeStampedData = lineData.get(i);
            arrayList.add(new Entry(i, timeStampedData.getY(), timeStampedData));
        }
        LineDataSet lineDataSet = new LineDataSet(arrayList, "");
        lineDataSet.setMode(LineDataSet.Mode.LINEAR);
        lineDataSet.setColor(this.lineColor);
        lineDataSet.setCircleRadius(this.circleStrokeRadius);
        lineDataSet.setCircleHoleRadius(this.circleStrokeHoleRadius);
        lineDataSet.setLineWidth(this.lineStrokeWidth);
        o(lineDataSet, lineData);
        lineDataSet.setDrawFilled(false);
        return lineDataSet;
    }

    public final int f(int index, LineDataSet dataSet) {
        return RangesKt.coerceAtMost(RangesKt.coerceAtLeast(index, 0), dataSet.getEntryCount() - 1);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    public final boolean g() {
        IBarLineScatterCandleBubbleDataSet iBarLineScatterCandleBubbleDataSet = (IBarLineScatterCandleBubbleDataSet) ((CombinedData) this.mData).getDataSetByIndex(0);
        int entryCount = iBarLineScatterCandleBubbleDataSet.getEntryCount();
        for (int i = 0; i < entryCount; i++) {
            if (iBarLineScatterCandleBubbleDataSet.getEntryForIndex(i).getY() > 0.0f) {
                return false;
            }
        }
        return true;
    }

    public final float getCircleStrokeHoleRadius() {
        return this.circleStrokeHoleRadius;
    }

    public final float getCircleStrokeRadius() {
        return this.circleStrokeRadius;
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

    public final float getLineStrokeWidth() {
        return this.lineStrokeWidth;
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

    public final boolean h(float pointX, float pointY) {
        int measuredWidth = getMeasuredWidth();
        float f = 0;
        float extraTopOffset = getExtraTopOffset() + f + this.topOffset;
        f2b.o("BaseChart", "isPointInTopOffsetView:(" + pointX + Consistents.CONTACT_DOS + pointY + "),(" + measuredWidth + Consistents.CONTACT_DOS + extraTopOffset + ")");
        return pointX >= f && pointX <= ((float) measuredWidth) && pointY >= f && pointY <= extraTopOffset;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final float i(float x, float range) {
        String str;
        T dataSetByIndex = ((CombinedData) this.mData).getDataSetByIndex(0);
        Intrinsics.checkNotNull(dataSetByIndex, "null cannot be cast to non-null type com.github.mikephil.charting.data.LineDataSet");
        LineDataSet lineDataSet = (LineDataSet) dataSetByIndex;
        Entry entryForXValue = lineDataSet.getEntryForXValue(x, 0.0f);
        if (entryForXValue == null || entryForXValue.getY() > 0.0f) {
            if (entryForXValue != null) {
                str = "x:" + entryForXValue.getX() + ",y:" + entryForXValue.getY() + ",roundedX:" + x;
            } else {
                str = "entry == null";
            }
            f2b.o("BaseChart", "find valid entry:" + str);
            if (entryForXValue == null || Math.abs(entryForXValue.getX() - x) > range || entryForXValue.getY() <= 0.0f) {
                return -1.0f;
            }
            return entryForXValue.getX();
        }
        int entryIndex = lineDataSet.getEntryIndex(entryForXValue);
        if (entryIndex != -1) {
            int i = (int) range;
            int iF = f(entryIndex - i, lineDataSet);
            int iF2 = f(entryIndex + i, lineDataSet);
            if (iF <= iF2) {
                while (true) {
                    Entry entryForIndex = lineDataSet.getEntryForIndex(iF);
                    if (Math.abs(entryForIndex.getX() - x) < range && entryForIndex.getY() > 0.0f) {
                        f2b.o("BaseChart", "find temp entry,x:" + entryForIndex.getX() + ",y:" + entryForIndex.getY());
                        return entryForIndex.getX();
                    }
                    if (iF == iF2) {
                        break;
                    }
                    iF++;
                }
            }
        }
        return -1.0f;
    }

    @Override // com.heytap.health.core.widget.charts.ControllableOffsetCombinedChart, com.github.mikephil.charting.charts.CombinedChart, com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.charts.Chart
    public void init() {
        super.init();
        this.mDrawOrder = new CombinedChart.DrawOrder[]{CombinedChart.DrawOrder.BAR, CombinedChart.DrawOrder.CANDLE, CombinedChart.DrawOrder.LINE, CombinedChart.DrawOrder.BUBBLE, CombinedChart.DrawOrder.SCATTER};
        ChartAnimator mAnimator = this.mAnimator;
        Intrinsics.checkNotNullExpressionValue(mAnimator, "mAnimator");
        ViewPortHandler mViewPortHandler = this.mViewPortHandler;
        Intrinsics.checkNotNullExpressionValue(mViewPortHandler, "mViewPortHandler");
        this.mRenderer = new b53(this, mAnimator, mViewPortHandler);
        this.mAxisRendererRight = new LineCombinedChartYAxisRenderer(this, this.mViewPortHandler, this.mAxisRight, this.mRightAxisTransformer);
        this.mXAxisRenderer = new LineCombinedXAxisRenderer(this.mViewPortHandler, this.mXAxis, this.mLeftAxisTransformer);
        setOnTouchListener((ChartTouchListener) new HealthBarLineChartTouchListener(this, this.mViewPortHandler.getMatrixTouch(), 3.0f));
        setGridLineEndPos(BaseYAxisRenderer.LinePosition.CUSTOM_PERCENT, 0.9f);
        setGridLineStartPos(BaseYAxisRenderer.LinePosition.END, 0.0f);
    }

    public final void initXAxisFormatter() {
        getXAxis().setValueFormatter(new b());
    }

    public final void initYAxisFormatter() {
        getAxisRight().setValueFormatter(new c());
    }

    public final float j(float pointX, float pointY, float range) {
        MPPointD valuesByTouchPoint = getTransformer(YAxis.AxisDependency.RIGHT).getValuesByTouchPoint(pointX, pointY);
        Intrinsics.checkNotNullExpressionValue(valuesByTouchPoint, "getValuesByTouchPoint(...)");
        float fI = i((float) valuesByTouchPoint.x, range);
        f2b.g("BaseChart", "isValidPointInChart, touchPointX:" + valuesByTouchPoint.x + ",validX:" + fI);
        return fI;
    }

    public final void k() {
        customOffsetsEnabled(false, false, false, true);
        setBottomOffset(22.0f);
    }

    public final void l(BarDataSet barDataSet, List<? extends TimeStampedData> barDatas, float barWidth) {
        barDataSet.setDrawValues(false);
        barDataSet.setDrawIcons(false);
        barDataSet.setAxisDependency(YAxis.AxisDependency.RIGHT);
        barDataSet.setHighLightAlpha(0);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = barDatas.iterator();
        while (it.hasNext()) {
            int iB = uk9.b(Integer.valueOf((int) ((TimeStampedData) it.next()).getY()));
            if (iB == 1) {
                arrayList.add(Integer.valueOf(ml0.o(getContext()) ? getContext().getColor(R$color.health_hrv_stress_over_75) : getContext().getColor(R$color.health_hrv_stress_over)));
            } else if (iB == 2) {
                arrayList.add(Integer.valueOf(ml0.o(getContext()) ? getContext().getColor(R$color.health_hrv_stress_normal_75) : getContext().getColor(R$color.health_hrv_stress_normal)));
            } else if (iB == 3) {
                arrayList.add(Integer.valueOf(ml0.o(getContext()) ? getContext().getColor(R$color.health_hrv_stress_good_75) : getContext().getColor(R$color.health_hrv_stress_good)));
            } else if (iB != 4) {
                arrayList.add(Integer.valueOf(getContext().getColor(R$color.health_hrv_stress_excellent)));
            } else {
                arrayList.add(Integer.valueOf(ml0.o(getContext()) ? getContext().getColor(R$color.health_hrv_stress_excellent_75) : getContext().getColor(R$color.health_hrv_stress_excellent)));
            }
        }
        barDataSet.setColors(arrayList);
        CombinedData combinedData = new CombinedData();
        BarData barData = new BarData(barDataSet);
        barData.setBarWidth(barWidth);
        combinedData.setData(barData);
        setData(combinedData);
        invalidate();
    }

    public final void m(@NotNull List<? extends TimeStampedData> barDatas, float barWidth) {
        Intrinsics.checkNotNullParameter(barDatas, "barDatas");
        l(b(barDatas), barDatas, barWidth);
    }

    public final void o(LineDataSet lineDataSet, List<? extends TimeStampedData> list) {
        lineDataSet.setAxisDependency(YAxis.AxisDependency.RIGHT);
        lineDataSet.setDrawIcons(false);
        lineDataSet.setDrawValues(false);
        lineDataSet.setDrawHighlightIndicators(false);
        ArrayList arrayList = new ArrayList();
        Context contextA = jf8.a();
        List listListOf = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(contextA.getColor(R$color.health_hrv_stress_excellent)), Integer.valueOf(contextA.getColor(R$color.health_hrv_stress_good)), Integer.valueOf(contextA.getColor(R$color.health_hrv_stress_normal)), Integer.valueOf(contextA.getColor(R$color.health_hrv_stress_over)), Integer.valueOf(contextA.getColor(R$color.health_hrv_stress_default))});
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            int heartRateType = ((TimeStampedData) it.next()).getHeartRateType();
            if (heartRateType == HrvStatusType.GOOD.getType()) {
                arrayList.add(listListOf.get(0));
            } else if (heartRateType == HrvStatusType.RELAX.getType()) {
                arrayList.add(listListOf.get(1));
            } else if (heartRateType == HrvStatusType.NORMAL.getType()) {
                arrayList.add(listListOf.get(2));
            } else if (heartRateType == HrvStatusType.REST.getType()) {
                arrayList.add(listListOf.get(3));
            } else if (heartRateType == HrvStatusType.DEFAULT.getType()) {
                arrayList.add(listListOf.get(4));
            }
        }
        lineDataSet.setDrawCircles(!arrayList.isEmpty());
        lineDataSet.setCircleColors(arrayList);
        lineDataSet.setDrawCircleHole(true);
        lineDataSet.setCircleHoleColor(contextA.getColor(com.heytap.health.health_base.R$color.health_base_white_50alpha));
    }

    public final void setBarEntryDataYear(@NotNull List<? extends TimeStampedData> barDatas) {
        Intrinsics.checkNotNullParameter(barDatas, "barDatas");
        l(c(barDatas), barDatas, 0.5f);
    }

    public final void setBaseLines(@NotNull List<Integer> baselines) {
        Intrinsics.checkNotNullParameter(baselines, "baselines");
        DataRenderer dataRenderer = this.mRenderer;
        Intrinsics.checkNotNull(dataRenderer, "null cannot be cast to non-null type com.heytap.health.hrv.ui.chart.ChartRenderer");
        ((b53) dataRenderer).a(baselines);
        invalidate();
    }

    public final void setChartType(int type) {
        DataRenderer dataRenderer = this.mRenderer;
        Intrinsics.checkNotNull(dataRenderer, "null cannot be cast to non-null type com.heytap.health.hrv.ui.chart.ChartRenderer");
        ((b53) dataRenderer).b(type);
    }

    public final void setCircleStrokeHoleRadius(float f) {
        this.circleStrokeHoleRadius = f;
    }

    public final void setCircleStrokeRadius(float f) {
        this.circleStrokeRadius = f;
    }

    public final void setDrawZeroGridLine(boolean drawZeroGridLine) {
        YAxisRenderer yAxisRenderer = this.mAxisRendererRight;
        if (yAxisRenderer instanceof LineCombinedChartYAxisRenderer) {
            Intrinsics.checkNotNull(yAxisRenderer, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.LineCombinedChartYAxisRenderer");
            ((LineCombinedChartYAxisRenderer) yAxisRenderer).setDrawZeroGridLine(drawZeroGridLine);
        }
    }

    public final void setEntryData(@NotNull List<? extends TimeStampedData> lineData) {
        Intrinsics.checkNotNullParameter(lineData, "lineData");
        LineDataSet lineDataSetD = d(lineData);
        CombinedData combinedData = new CombinedData();
        combinedData.setData(new LineData(lineDataSetD));
        setData(combinedData);
        invalidate();
    }

    public final void setEntryDataYear(@NotNull List<? extends TimeStampedData> lineData) {
        Intrinsics.checkNotNullParameter(lineData, "lineData");
        LineDataSet lineDataSetE = e(lineData);
        CombinedData combinedData = new CombinedData();
        combinedData.setData(new LineData(lineDataSetE));
        setData(combinedData);
        invalidate();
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

    public final void setIfDrawMask(boolean draw) {
        DataRenderer dataRenderer = this.mRenderer;
        Intrinsics.checkNotNull(dataRenderer, "null cannot be cast to non-null type com.heytap.health.hrv.ui.chart.ChartRenderer");
        ((b53) dataRenderer).d(draw);
        invalidate();
    }

    public final void setIfIntercept(boolean z) {
        this.ifIntercept = z;
    }

    public final void setLineColor(int i) {
        this.lineColor = i;
    }

    public final void setLineStrokeWidth(float f) {
        this.lineStrokeWidth = f;
    }

    public final void setMaskColor(int maskColor) {
        DataRenderer dataRenderer = this.mRenderer;
        Intrinsics.checkNotNull(dataRenderer, "null cannot be cast to non-null type com.heytap.health.hrv.ui.chart.ChartRenderer");
        ((b53) dataRenderer).setMaskColor(maskColor);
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
        this.lineColor = ContextCompat.getColor(getContext(), R$color.health_hrv_stress_normal);
        this.lineStrokeWidth = 4.0f;
        this.circleStrokeHoleRadius = 2.0f;
        this.circleStrokeRadius = 2.0f;
        config();
    }

    public BaseChart(@Nullable Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.xAxisTimeUnit = TimeUnit.ORIGINAL;
        this.showYAxisStartLine = true;
        this.lineColor = ContextCompat.getColor(getContext(), R$color.health_hrv_stress_normal);
        this.lineStrokeWidth = 4.0f;
        this.circleStrokeHoleRadius = 2.0f;
        this.circleStrokeRadius = 2.0f;
        config();
    }
}
