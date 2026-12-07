package com.heytap.health.heartrate.ui.card;

import android.content.Context;
import android.graphics.Color;
import android.text.format.DateFormat;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.formatter.IFillFormatter;
import com.github.mikephil.charting.interfaces.dataprovider.LineDataProvider;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;
import com.github.mikephil.charting.renderer.DataRenderer;
import com.heytap.health.core.widget.charts.HealthLineChart;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.renderer.HealthLineChartRenderer;
import com.heytap.health.core.widget.charts.utils.AnimatorUtil;
import com.heytap.health.heartrate.R$drawable;
import com.heytap.health.heartrate.R$id;
import com.heytap.health.heartrate.R$layout;
import com.heytap.health.heartrate.R$string;
import com.heytap.health.heartrate.ui.card.BaseChartCard;
import com.heytap.health.heartrate.utils.ChartTimeUnit;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.q49;
import com.oplus.aiunit.vision.u79;
import com.oplus.aiunit.vision.vgp;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u001d\b&\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJG\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\r¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b!\u0010\"J\u0019\u0010$\u001a\u00020\u00152\b\u0010#\u001a\u0004\u0018\u00010\u0018H&¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H&¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\rH\u0002¢\u0006\u0004\b)\u0010\u001dJ;\u0010-\u001a\u00020,2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\f\u0010*\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002¢\u0006\u0004\b-\u0010.J+\u00102\u001a\b\u0012\u0004\u0012\u0002010\u001f2\u0006\u0010/\u001a\u00020\u00102\f\u00100\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002¢\u0006\u0004\b2\u00103J\u001f\u00106\u001a\u0002052\u0006\u0010/\u001a\u00020\u00102\u0006\u00104\u001a\u00020\u0010H\u0002¢\u0006\u0004\b6\u00107J\u001f\u0010;\u001a\u00020\r2\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u00020\u0006H\u0002¢\u0006\u0004\b;\u0010<R\"\u0010C\u001a\u00020=8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b!\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010F\u001a\u00020=8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b6\u0010>\u001a\u0004\bD\u0010@\"\u0004\bE\u0010BR\u0016\u0010I\u001a\u00020G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010HR\u0016\u0010J\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010>R\u0016\u0010K\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010>R$\u0010Q\u001a\u0004\u0018\u00010\n8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b)\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\u0018\u0010T\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010W\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010Z\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010[\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010YR\"\u0010`\u001a\u00020\u00108\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010Y\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\"\u0010c\u001a\u00020\u00108\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b;\u0010Y\u001a\u0004\ba\u0010]\"\u0004\bb\u0010_¨\u0006d"}, d2 = {"Lcom/heytap/health/heartrate/ui/card/BaseChartCard;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/oplus/aiunit/vision/u79;", "heartRateMinuteDataBean", "mode", "", CmcdData.STREAMING_FORMAT_SS, "(Lcom/oplus/aiunit/vision/u79;I)V", "", "beforeStartTime", "beforeEndTime", "afterStartTime", "afterEndTime", "", "beforeTimeRangeStr", "afterTimeRangeStr", "Lcom/oplus/aiunit/vision/q49;", "dataStatus", "r", "(JJJJLjava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/q49;)V", CmcdData.STREAM_TYPE_LIVE, "()V", "dataBean", "", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/u79;)Ljava/util/List;", "statusBean", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/oplus/aiunit/vision/q49;)Ljava/lang/String;", "", "k", "()[F", "n", "beforeHRList", "afterHRList", "Lcom/github/mikephil/charting/data/LineData;", "g", "(JJLjava/util/List;Ljava/util/List;)Lcom/github/mikephil/charting/data/LineData;", "startTime", "restHRList", "Lcom/github/mikephil/charting/data/Entry;", "u", "(JLjava/util/List;)Ljava/util/List;", "timestamp", "", "j", "(JJ)F", "Lcom/github/mikephil/charting/data/LineDataSet;", "lineDataSet", "lineColor", "t", "(Lcom/github/mikephil/charting/data/LineDataSet;I)V", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "getMTitleTv", "()Landroid/widget/TextView;", "setMTitleTv", "(Landroid/widget/TextView;)V", "mTitleTv", "getMStatusTv", "setMStatusTv", "mStatusTv", "Lcom/heytap/health/core/widget/charts/HealthLineChart;", "Lcom/heytap/health/core/widget/charts/HealthLineChart;", "mChartView", "mBeforeTv", "mAfterTv", "Lcom/oplus/aiunit/vision/u79;", "getMBean", "()Lcom/oplus/aiunit/vision/u79;", "setMBean", "(Lcom/oplus/aiunit/vision/u79;)V", "mBean", "o", "Lcom/oplus/aiunit/vision/q49;", "mStatus", TtmlNode.TAG_P, "I", "mMode", "q", "J", "mBeforeStartTimestamp", "mBeforeEndTimestamp", "getMAfterStartTimestamp", "()J", "setMAfterStartTimestamp", "(J)V", "mAfterStartTimestamp", "getMAfterEndTimestamp", "setMAfterEndTimestamp", "mAfterEndTimestamp", "heartrate_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseChartCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseChartCard.kt\ncom/heytap/health/heartrate/ui/card/BaseChartCard\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,305:1\n254#2:306\n774#3:307\n865#3,2:308\n774#3:310\n865#3,2:311\n1563#3:313\n1634#3,3:314\n*S KotlinDebug\n*F\n+ 1 BaseChartCard.kt\ncom/heytap/health/heartrate/ui/card/BaseChartCard\n*L\n108#1:306\n116#1:307\n116#1:308,2\n120#1:310\n120#1:311,2\n272#1:313\n272#1:314,3\n*E\n"})
/* loaded from: classes10.dex */
public abstract class BaseChartCard extends FrameLayout {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public TextView mTitleTv;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public TextView mStatusTv;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public HealthLineChart mChartView;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public TextView mBeforeTv;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public TextView mAfterTv;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public u79 mBean;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public q49 mStatus;

    /* renamed from: p, reason: from kotlin metadata */
    public int mMode;

    /* renamed from: q, reason: from kotlin metadata */
    public long mBeforeStartTimestamp;

    /* renamed from: r, reason: from kotlin metadata */
    public long mBeforeEndTimestamp;

    /* renamed from: s, reason: from kotlin metadata */
    public long mAfterStartTimestamp;

    /* renamed from: t, reason: from kotlin metadata */
    public long mAfterEndTimestamp;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BaseChartCard(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final String f(int i, double d) {
        return c3d.h((int) d);
    }

    public static final float h(BaseChartCard baseChartCard, ILineDataSet iLineDataSet, LineDataProvider lineDataProvider) {
        return baseChartCard.mChartView.getAxisRight().getAxisMinimum();
    }

    public static final String o(BaseChartCard baseChartCard, int i, double d) {
        long unit = (long) ((d * baseChartCard.mChartView.getXAxisTimeUnit().getUnit()) + baseChartCard.mBeforeStartTimestamp);
        return i == 0 ? vgp.e(unit) : vgp.c(unit);
    }

    public static final String p(BaseChartCard baseChartCard, int i, double d) {
        long unit = (long) ((d * baseChartCard.mChartView.getXAxisTimeUnit().getUnit()) + baseChartCard.mAfterStartTimestamp);
        return i == 0 ? op9.d(unit, "d") : DateFormat.format("d", new Date(unit)).toString();
    }

    public static final String q(BaseChartCard baseChartCard, int i, double d) {
        LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(baseChartCard.mBeforeStartTimestamp), ZoneId.systemDefault());
        return i == 0 ? op9.d(localDateTimeOfInstant.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli(), "MMM") : c3d.h(localDateTimeOfInstant.toLocalDate().plusMonths(i).getMonthValue());
    }

    public final LineData g(long beforeStartTime, long afterStartTime, List<? extends TimeStampedData> beforeHRList, List<? extends TimeStampedData> afterHRList) {
        LineDataSet lineDataSet = new LineDataSet(u(beforeStartTime, beforeHRList), "");
        LineDataSet lineDataSet2 = new LineDataSet(u(afterStartTime, afterHRList), "");
        t(lineDataSet, Color.parseColor("#B2B2B2"));
        t(lineDataSet2, Color.parseColor("#EC3E3E"));
        lineDataSet2.setFillFormatter(new IFillFormatter() { // from class: com.oplus.aiunit.vision.l51
            @Override // com.github.mikephil.charting.formatter.IFillFormatter
            public final float getFillLinePosition(ILineDataSet iLineDataSet, LineDataProvider lineDataProvider) {
                return BaseChartCard.h(this.i, iLineDataSet, lineDataProvider);
            }
        });
        lineDataSet2.setFillDrawable(getContext().getDrawable(R$drawable.health_heart_rate_line_chart_fill));
        lineDataSet2.setDrawFilled(true);
        LineData lineData = new LineData();
        lineData.addDataSet(lineDataSet);
        lineData.addDataSet(lineDataSet2);
        return lineData;
    }

    public final long getMAfterEndTimestamp() {
        return this.mAfterEndTimestamp;
    }

    public final long getMAfterStartTimestamp() {
        return this.mAfterStartTimestamp;
    }

    @Nullable
    public final u79 getMBean() {
        return this.mBean;
    }

    @NotNull
    public final TextView getMStatusTv() {
        return this.mStatusTv;
    }

    @NotNull
    public final TextView getMTitleTv() {
        return this.mTitleTv;
    }

    @NotNull
    public abstract List<TimeStampedData> i(@Nullable u79 dataBean);

    public final float j(long startTime, long timestamp) {
        if (ChartTimeUnit.YEAR.getTimeUnit() != this.mMode) {
            return (float) ((timestamp - startTime) / TimeUnit.DAY.getUnit());
        }
        LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(startTime), ZoneId.systemDefault());
        LocalDateTime localDateTimeOfInstant2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault());
        return (((localDateTimeOfInstant2.getYear() - localDateTimeOfInstant.getYear()) * 12) + localDateTimeOfInstant2.getMonthValue()) - localDateTimeOfInstant.getMonthValue();
    }

    @NotNull
    public abstract float[] k();

    public final void l() {
        if (this.mChartView.getVisibility() == 0) {
            this.mChartView.animateY(AnimatorUtil.INSTANCE.getHomeCardAnimateDur());
        }
    }

    @NotNull
    public abstract String m(@Nullable q49 statusBean);

    public final void n() {
        float y;
        List<TimeStampedData> listI = i(this.mBean);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listI.iterator();
        while (true) {
            y = 0.0f;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            TimeStampedData timeStampedData = (TimeStampedData) next;
            long j = this.mBeforeStartTimestamp;
            long j2 = this.mBeforeEndTimestamp;
            long timestamp = timeStampedData.getTimestamp();
            if (j <= timestamp && timestamp <= j2 && timeStampedData.getY() > 0.0f) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listI) {
            TimeStampedData timeStampedData2 = (TimeStampedData) obj;
            long j3 = this.mAfterStartTimestamp;
            long j4 = this.mAfterEndTimestamp;
            long timestamp2 = timeStampedData2.getTimestamp();
            if (j3 <= timestamp2 && timestamp2 <= j4 && timeStampedData2.getY() > 0.0f) {
                arrayList2.add(obj);
            }
        }
        if (arrayList.isEmpty() && arrayList2.isEmpty()) {
            this.mChartView.setVisibility(8);
            this.mBeforeTv.setVisibility(8);
            this.mAfterTv.setVisibility(8);
            return;
        }
        this.mChartView.setVisibility(0);
        this.mBeforeTv.setVisibility(0);
        this.mAfterTv.setVisibility(0);
        int i = this.mMode;
        if (i == ChartTimeUnit.WEEK.getTimeUnit()) {
            this.mChartView.setXAxisTimeUnit(TimeUnit.DAY);
            this.mChartView.getXAxis().setAxisMinimum(0.0f);
            this.mChartView.getXAxis().setAxisMaximum(6.0f);
            this.mChartView.getXAxis().setGranularity(1.0f);
            this.mChartView.getXAxis().setLabelCount(7, true);
            this.mChartView.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.i51
                @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                public final String getAxisLabel(int i2, double d) {
                    return BaseChartCard.o(this.a, i2, d);
                }
            });
        } else if (i == ChartTimeUnit.MONTH.getTimeUnit()) {
            this.mChartView.setXAxisTimeUnit(TimeUnit.DAY);
            this.mChartView.getXAxis().setAxisMinimum(0.0f);
            this.mChartView.getXAxis().setAxisMaximum(30.0f);
            this.mChartView.getXAxis().setLabelCount(5, true);
            this.mChartView.getXAxis().setGranularity(7.0f);
            this.mChartView.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.j51
                @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                public final String getAxisLabel(int i2, double d) {
                    return BaseChartCard.p(this.a, i2, d);
                }
            });
        } else if (i == ChartTimeUnit.YEAR.getTimeUnit()) {
            this.mChartView.getXAxis().setAxisMinimum(0.0f);
            this.mChartView.getXAxis().setAxisMaximum(11.0f);
            this.mChartView.getXAxis().setGranularity(1.0f);
            this.mChartView.getXAxis().setLabelCount(12, true);
            this.mChartView.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.k51
                @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                public final String getAxisLabel(int i2, double d) {
                    return BaseChartCard.q(this.a, i2, d);
                }
            });
        }
        float y2 = 1000.0f;
        for (TimeStampedData timeStampedData3 : arrayList) {
            if (timeStampedData3.getY() > y) {
                y = timeStampedData3.getY();
            }
            if (timeStampedData3.getY() < y2) {
                y2 = timeStampedData3.getY();
            }
        }
        for (TimeStampedData timeStampedData4 : arrayList2) {
            if (timeStampedData4.getY() > y) {
                y = timeStampedData4.getY();
            }
            if (timeStampedData4.getY() < y2) {
                y2 = timeStampedData4.getY();
            }
        }
        if (this.mChartView.getYAxisRenderer() != null) {
            float[] fArrK = k();
            float f = 2;
            float fCoerceAtMost = RangesKt.coerceAtMost(fArrK[0], y2 - f);
            float fCoerceAtLeast = RangesKt.coerceAtLeast(fArrK[1], y + f);
            this.mChartView.getAxisRight().setAxisMinimum(fCoerceAtMost);
            this.mChartView.getAxisRight().setAxisMaximum(fCoerceAtLeast);
            this.mChartView.getYAxisRenderer().setYAxisValues(new float[]{fCoerceAtMost, fCoerceAtLeast});
            this.mChartView.getAxisRight().setLabelCount(2, true);
        }
        if (this.mChartView.getRenderer() instanceof HealthLineChartRenderer) {
            DataRenderer renderer = this.mChartView.getRenderer();
            Intrinsics.checkNotNull(renderer, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.HealthLineChartRenderer");
            ((HealthLineChartRenderer) renderer).setDrawSingleDataCircle(true);
            DataRenderer renderer2 = this.mChartView.getRenderer();
            Intrinsics.checkNotNull(renderer2, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.HealthLineChartRenderer");
            ((HealthLineChartRenderer) renderer2).setXCutInterval(1.0f);
        }
        this.mChartView.setData((HealthLineChart) g(this.mBeforeStartTimestamp, this.mAfterStartTimestamp, arrayList, arrayList2));
        this.mChartView.notifyDataSetChanged();
        this.mChartView.invalidate();
    }

    public final void r(long beforeStartTime, long beforeEndTime, long afterStartTime, long afterEndTime, @NotNull String beforeTimeRangeStr, @NotNull String afterTimeRangeStr, @Nullable q49 dataStatus) {
        Intrinsics.checkNotNullParameter(beforeTimeRangeStr, "beforeTimeRangeStr");
        Intrinsics.checkNotNullParameter(afterTimeRangeStr, "afterTimeRangeStr");
        this.mBeforeStartTimestamp = beforeStartTime;
        this.mBeforeEndTimestamp = beforeEndTime;
        this.mAfterStartTimestamp = afterStartTime;
        this.mAfterEndTimestamp = afterEndTime;
        this.mStatus = dataStatus;
        if (this.mBean != null) {
            n();
        }
        String strM = m(this.mStatus);
        this.mStatusTv.setVisibility(0);
        this.mStatusTv.setText(strM);
        this.mBeforeTv.setText(beforeTimeRangeStr);
        this.mAfterTv.setText(afterTimeRangeStr);
    }

    public final void s(@NotNull u79 heartRateMinuteDataBean, int mode) {
        Intrinsics.checkNotNullParameter(heartRateMinuteDataBean, "heartRateMinuteDataBean");
        this.mBean = heartRateMinuteDataBean;
        this.mMode = mode;
        if (this.mBeforeStartTimestamp == 0 || this.mBeforeEndTimestamp == 0 || this.mAfterStartTimestamp == 0 || this.mAfterEndTimestamp == 0) {
            return;
        }
        n();
    }

    public final void setMAfterEndTimestamp(long j) {
        this.mAfterEndTimestamp = j;
    }

    public final void setMAfterStartTimestamp(long j) {
        this.mAfterStartTimestamp = j;
    }

    public final void setMBean(@Nullable u79 u79Var) {
        this.mBean = u79Var;
    }

    public final void setMStatusTv(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.mStatusTv = textView;
    }

    public final void setMTitleTv(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.mTitleTv = textView;
    }

    public final void t(LineDataSet lineDataSet, int lineColor) {
        lineDataSet.setColor(lineColor);
        lineDataSet.setLineWidth(1.75f);
        lineDataSet.setCircleRadius(2.0f);
        lineDataSet.setDrawValues(false);
        lineDataSet.setDrawCircles(true);
        lineDataSet.setDrawCircleHole(false);
        lineDataSet.setCircleColor(lineColor);
        lineDataSet.setAxisDependency(YAxis.AxisDependency.RIGHT);
        lineDataSet.setMode(LineDataSet.Mode.HORIZONTAL_BEZIER);
    }

    public final List<Entry> u(long startTime, List<? extends TimeStampedData> restHRList) {
        List<? extends TimeStampedData> list = restHRList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (TimeStampedData timeStampedData : list) {
            arrayList.add(new Entry(j(startTime, timeStampedData.getTimestamp()), timeStampedData.getY()));
        }
        return arrayList;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BaseChartCard(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ BaseChartCard(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BaseChartCard(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mMode = -1;
        View.inflate(context, R$layout.health_heart_rate_base_chart_card, this);
        View viewFindViewById = findViewById(R$id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.mTitleTv = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.tv_status);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.mStatusTv = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.chart_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.mChartView = (HealthLineChart) viewFindViewById3;
        View viewFindViewById4 = findViewById(R$id.before_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.mBeforeTv = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R$id.after_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.mAfterTv = (TextView) viewFindViewById5;
        this.mStatusTv.setText(context.getString(R$string.health_heart_rate_frequency, "--"));
        this.mChartView.setShowYAxisStartLine(true, false);
        this.mChartView.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.h51
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i2, double d) {
                return BaseChartCard.f(i2, d);
            }
        });
    }
}
