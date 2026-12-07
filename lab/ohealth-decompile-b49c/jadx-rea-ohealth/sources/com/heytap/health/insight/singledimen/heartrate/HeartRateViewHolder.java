package com.heytap.health.insight.singledimen.heartrate;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.format.DateFormat;
import android.view.View;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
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
import com.heytap.health.health.impl.R$id;
import com.heytap.health.health.insight.HeartRate;
import com.heytap.health.heartrate.R$drawable;
import com.heytap.health.heartrate.R$string;
import com.heytap.health.heartrate.utils.ChartTimeUnit;
import com.heytap.health.insight.singledimen.base.TrendViewHolder;
import com.heytap.health.insight.singledimen.heartrate.HeartRateViewHolder;
import com.oplus.aiunit.vision.HrDateRangeStat;
import com.oplus.aiunit.vision.RelativeDateRange;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.ph9;
import com.oplus.aiunit.vision.q49;
import com.oplus.aiunit.vision.r51;
import com.oplus.aiunit.vision.th9;
import com.oplus.aiunit.vision.uh9;
import com.oplus.aiunit.vision.vgp;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.z2b;
import com.oplus.aiunit.vision.z45;
import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0014\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 W2\u00020\u0001:\u0001XB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010 \u001a\u00020\u001d2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0018H\u0002¢\u0006\u0004\b \u0010!JK\u0010(\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u00182\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#2\u0006\u0010&\u001a\u00020\u00182\f\u0010'\u001a\b\u0012\u0004\u0012\u00020$0#2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020+2\u0006\u0010*\u001a\u00020\u000bH\u0002¢\u0006\u0004\b,\u0010-J;\u00103\u001a\u0002022\u0006\u0010.\u001a\u00020\u00182\u0006\u0010/\u001a\u00020\u00182\f\u00100\u001a\b\u0012\u0004\u0012\u00020$0#2\f\u00101\u001a\b\u0012\u0004\u0012\u00020$0#H\u0002¢\u0006\u0004\b3\u00104J+\u00107\u001a\b\u0012\u0004\u0012\u0002060#2\u0006\u0010\u0019\u001a\u00020\u00182\f\u00105\u001a\b\u0012\u0004\u0012\u00020$0#H\u0002¢\u0006\u0004\b7\u00108J\u001f\u0010;\u001a\u00020:2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u00109\u001a\u00020\u0018H\u0002¢\u0006\u0004\b;\u0010<J\u001f\u0010@\u001a\u00020\b2\u0006\u0010>\u001a\u00020=2\u0006\u0010?\u001a\u00020\u0012H\u0002¢\u0006\u0004\b@\u0010AR#\u0010H\u001a\n C*\u0004\u0018\u00010B0B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR#\u0010K\u001a\n C*\u0004\u0018\u00010B0B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u0010E\u001a\u0004\bJ\u0010GR#\u0010P\u001a\n C*\u0004\u0018\u00010L0L8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bM\u0010E\u001a\u0004\bN\u0010OR#\u0010S\u001a\n C*\u0004\u0018\u00010B0B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bQ\u0010E\u001a\u0004\bR\u0010GR#\u0010V\u001a\n C*\u0004\u0018\u00010B0B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bT\u0010E\u001a\u0004\bU\u0010G¨\u0006Y"}, d2 = {"Lcom/heytap/health/insight/singledimen/heartrate/HeartRateViewHolder;", "Lcom/heytap/health/insight/singledimen/base/TrendViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Lcom/oplus/aiunit/vision/r51;", "contentLogic", "", "G", "(Lcom/oplus/aiunit/vision/r51;)V", "Lcom/oplus/aiunit/vision/z2b;", "logicType", "n0", "(Lcom/oplus/aiunit/vision/z2b;)V", "Lcom/oplus/aiunit/vision/ph9;", "l0", "(Lcom/oplus/aiunit/vision/ph9;)V", "", "mode", "Lcom/oplus/aiunit/vision/srg;", "dateRange", "m0", "(ILcom/oplus/aiunit/vision/srg;)V", "", "startTime", "endTime", "", "isCurrent", "", "c0", "(IJJZ)Ljava/lang/String;", "f0", "(IJJ)Ljava/lang/String;", "beforeStartTimestamp", "", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "beforeDatas", "afterStartTimestamp", "afterDatas", "i0", "(Lcom/oplus/aiunit/vision/ph9;JLjava/util/List;JLjava/util/List;I)V", "type", "", "Y", "(Lcom/oplus/aiunit/vision/z2b;)[F", "beforeStartTime", "afterStartTime", "beforeHRList", "afterHRList", "Lcom/github/mikephil/charting/data/LineData;", "U", "(JJLjava/util/List;Ljava/util/List;)Lcom/github/mikephil/charting/data/LineData;", "restHRList", "Lcom/github/mikephil/charting/data/Entry;", "q0", "(JLjava/util/List;)Ljava/util/List;", "timestamp", "", "X", "(JJ)F", "Lcom/github/mikephil/charting/data/LineDataSet;", "lineDataSet", "lineColor", "o0", "(Lcom/github/mikephil/charting/data/LineDataSet;I)V", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/Lazy;", "g0", "()Landroid/widget/TextView;", "titleTv", "j", "e0", "descTv", "Lcom/heytap/health/core/widget/charts/HealthLineChart;", "k", "d0", "()Lcom/heytap/health/core/widget/charts/HealthLineChart;", "chartView", CmcdData.STREAM_TYPE_LIVE, "b0", "beforeTv", CmcdData.OBJECT_TYPE_MANIFEST, "a0", "afterTv", "n", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHeartRateViewHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeartRateViewHolder.kt\ncom/heytap/health/insight/singledimen/heartrate/HeartRateViewHolder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,426:1\n1563#2:427\n1634#2,3:428\n1563#2:431\n1634#2,3:432\n774#2:436\n865#2,2:437\n774#2:439\n865#2,2:440\n1563#2:442\n1634#2,3:443\n1#3:435\n*S KotlinDebug\n*F\n+ 1 HeartRateViewHolder.kt\ncom/heytap/health/insight/singledimen/heartrate/HeartRateViewHolder\n*L\n98#1:427\n98#1:428,3\n99#1:431\n99#1:432,3\n282#1:436\n282#1:437,2\n283#1:439\n283#1:440,2\n401#1:442\n401#1:443,3\n*E\n"})
/* loaded from: classes10.dex */
public final class HeartRateViewHolder extends TrendViewHolder {
    public static final int o = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy titleTv;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy descTv;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy chartView;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy beforeTv;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Lazy afterTv;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeartRateViewHolder(@NotNull final View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.titleTv = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.t99
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HeartRateViewHolder.p0(itemView);
            }
        });
        this.descTv = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.u99
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HeartRateViewHolder.Z(itemView);
            }
        });
        this.chartView = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.v99
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HeartRateViewHolder.W(itemView);
            }
        });
        this.beforeTv = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.w99
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HeartRateViewHolder.T(itemView);
            }
        });
        this.afterTv = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.x99
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HeartRateViewHolder.S(itemView);
            }
        });
        d0().setShowYAxisStartLine(true, false);
        d0().setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.y99
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return HeartRateViewHolder.R(i, d);
            }
        });
        DataRenderer renderer = d0().getRenderer();
        Intrinsics.checkNotNull(renderer, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.HealthLineChartRenderer");
        ((HealthLineChartRenderer) renderer).setDisConnectStyle(HealthLineChartRenderer.DisConnectStyle.DOTTED);
    }

    public static final String R(int i, double d) {
        return c3d.h((int) d);
    }

    public static final TextView S(View view) {
        return (TextView) view.findViewById(R$id.after_text);
    }

    public static final TextView T(View view) {
        return (TextView) view.findViewById(R$id.before_text);
    }

    public static final float V(HeartRateViewHolder heartRateViewHolder, ILineDataSet iLineDataSet, LineDataProvider lineDataProvider) {
        return heartRateViewHolder.d0().getAxisRight().getAxisMinimum();
    }

    public static final HealthLineChart W(View view) {
        return (HealthLineChart) view.findViewById(R$id.chart_view);
    }

    public static final TextView Z(View view) {
        return (TextView) view.findViewById(R$id.card_desc);
    }

    private final TextView g0() {
        return (TextView) this.titleTv.getValue();
    }

    public static final TimeStampedData h0(r51 r51Var, q49 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        TimeStampedData timeStampedData = new TimeStampedData();
        timeStampedData.setTimestamp(it.o());
        ph9 ph9Var = (ph9) r51Var;
        if (ph9Var instanceof th9) {
            timeStampedData.setY(it.n());
            timeStampedData.setHeartRateType(1);
            return timeStampedData;
        }
        if (ph9Var instanceof uh9) {
            timeStampedData.setY(it.a());
            timeStampedData.setHeartRateType(5);
        }
        return timeStampedData;
    }

    public static final String j0(HeartRateViewHolder heartRateViewHolder, long j, int i, double d) {
        long unit = (long) ((d * heartRateViewHolder.d0().getXAxisTimeUnit().getUnit()) + j);
        return i == 0 ? vgp.e(unit) : vgp.c(unit);
    }

    public static final String k0(HeartRateViewHolder heartRateViewHolder, long j, int i, double d) {
        long unit = (long) ((d * heartRateViewHolder.d0().getXAxisTimeUnit().getUnit()) + j);
        return i == 0 ? op9.d(unit, "d") : DateFormat.format("d", new Date(unit)).toString();
    }

    public static final TextView p0(View view) {
        return (TextView) view.findViewById(R$id.card_title);
    }

    @Override // com.heytap.health.insight.singledimen.base.TrendViewHolder
    public void G(@NotNull final r51 contentLogic) {
        Intrinsics.checkNotNullParameter(contentLogic, "contentLogic");
        if (!(contentLogic instanceof ph9) || contentLogic.getFinalVisibleType() == null) {
            return;
        }
        if (contentLogic.a() || contentLogic.g()) {
            f2b.o("HeartRateViewHolder", "show HeartRateViewHolder");
            int timeUnit = (contentLogic.a() ? ChartTimeUnit.MONTH : ChartTimeUnit.WEEK).getTimeUnit();
            ph9 ph9Var = (ph9) contentLogic;
            HrDateRangeStat hrDateRangeStatK = ph9Var.k();
            z2b finalVisibleType = contentLogic.getFinalVisibleType();
            Intrinsics.checkNotNull(finalVisibleType);
            n0(finalVisibleType);
            l0(ph9Var);
            Function1 function1 = new Function1() { // from class: com.oplus.aiunit.vision.s99
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HeartRateViewHolder.h0(contentLogic, (q49) obj);
                }
            };
            List<q49> listF = hrDateRangeStatK.f();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listF, 10));
            Iterator<T> it = listF.iterator();
            while (it.hasNext()) {
                arrayList.add(function1.invoke(it.next()));
            }
            List<q49> listD = hrDateRangeStatK.d();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listD, 10));
            Iterator<T> it2 = listD.iterator();
            while (it2.hasNext()) {
                arrayList2.add(function1.invoke(it2.next()));
            }
            i0(ph9Var, hrDateRangeStatK.g().getTimestamp(), arrayList, hrDateRangeStatK.e().getTimestamp(), arrayList2, timeUnit);
            RelativeDateRange finalDateRange = contentLogic.getFinalDateRange();
            if (finalDateRange != null) {
                m0(timeUnit, finalDateRange);
            }
        }
    }

    public final LineData U(long beforeStartTime, long afterStartTime, List<? extends TimeStampedData> beforeHRList, List<? extends TimeStampedData> afterHRList) {
        LineDataSet lineDataSet = new LineDataSet(q0(beforeStartTime, beforeHRList), "");
        LineDataSet lineDataSet2 = new LineDataSet(q0(afterStartTime, afterHRList), "");
        o0(lineDataSet, Color.parseColor("#B2B2B2"));
        o0(lineDataSet2, Color.parseColor("#EC3E3E"));
        lineDataSet2.setFillFormatter(new IFillFormatter() { // from class: com.oplus.aiunit.vision.ba9
            @Override // com.github.mikephil.charting.formatter.IFillFormatter
            public final float getFillLinePosition(ILineDataSet iLineDataSet, LineDataProvider lineDataProvider) {
                return HeartRateViewHolder.V(this.i, iLineDataSet, lineDataProvider);
            }
        });
        lineDataSet2.setFillDrawable(jf8.a().getDrawable(R$drawable.health_heart_rate_line_chart_fill));
        lineDataSet2.setDrawFilled(true);
        LineData lineData = new LineData();
        lineData.addDataSet(lineDataSet);
        lineData.addDataSet(lineDataSet2);
        return lineData;
    }

    public final float X(long startTime, long timestamp) {
        return (float) ((timestamp - startTime) / TimeUnit.DAY.getUnit());
    }

    public final float[] Y(z2b type) {
        return (type == HeartRate.HR_SLEEP_BASE_WEEK || type == HeartRate.HR_SLEEP_BASE_MONTH || type == HeartRate.HR_REST_WEEK || type == HeartRate.HR_REST_MONTH) ? new float[]{50.0f, 60.0f} : (type == HeartRate.HR_WALK_WEEK || type == HeartRate.HR_WALK_MONTH) ? new float[]{100.0f, 120.0f} : new float[]{50.0f, 60.0f};
    }

    public final TextView a0() {
        return (TextView) this.afterTv.getValue();
    }

    public final TextView b0() {
        return (TextView) this.beforeTv.getValue();
    }

    public final String c0(int mode, long startTime, long endTime, boolean isCurrent) {
        if (mode != ChartTimeUnit.WEEK.getTimeUnit()) {
            if (mode != ChartTimeUnit.MONTH.getTimeUnit()) {
                return "";
            }
            LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(startTime), ZoneId.systemDefault()).toLocalDate();
            if (localDate.getDayOfMonth() != localDate.with(TemporalAdjusters.firstDayOfMonth()).getDayOfMonth()) {
                return f0(mode, startTime, endTime);
            }
            String strD = op9.d(startTime, "MMM");
            Intrinsics.checkNotNullExpressionValue(strD, "localeDateFormat(...)");
            return strD;
        }
        LocalDate localDate2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(startTime), ZoneId.systemDefault()).toLocalDate();
        if (localDate2.getDayOfWeek().getValue() != localDate2.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY)).getDayOfWeek().getValue()) {
            return f0(mode, startTime, endTime);
        }
        if (isCurrent) {
            String string = this.itemView.getContext().getString(R$string.health_heart_rate_current_week);
            Intrinsics.checkNotNull(string);
            return string;
        }
        String string2 = this.itemView.getContext().getString(R$string.health_heart_rate_last_week);
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    public final HealthLineChart d0() {
        return (HealthLineChart) this.chartView.getValue();
    }

    public final TextView e0() {
        return (TextView) this.descTv.getValue();
    }

    public final String f0(int mode, long startTime, long endTime) {
        if (mode == ChartTimeUnit.WEEK.getTimeUnit()) {
            if (LocalDateTime.ofInstant(Instant.ofEpochMilli(startTime), ZoneId.systemDefault()).getYear() != LocalDateTime.ofInstant(Instant.ofEpochMilli(endTime), ZoneId.systemDefault()).getYear()) {
                return op9.d(startTime, "yyyMMMd") + "-" + op9.d(endTime, "yyyMMMd");
            }
            return op9.d(startTime, "MMMd") + "-" + op9.d(endTime, "MMMd");
        }
        if (mode != ChartTimeUnit.MONTH.getTimeUnit()) {
            return "";
        }
        LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(startTime), ZoneId.systemDefault()).toLocalDate();
        if (localDate.getDayOfMonth() == localDate.with(TemporalAdjusters.firstDayOfMonth()).getDayOfMonth()) {
            String strD = op9.d(startTime, "yyyMMM");
            Intrinsics.checkNotNullExpressionValue(strD, "localeDateFormat(...)");
            return strD;
        }
        LocalDate localDate2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(endTime), ZoneId.systemDefault()).toLocalDate();
        if (localDate.getYear() != localDate2.getYear()) {
            return op9.d(startTime, "yyyMMMd") + "-" + op9.d(endTime, "yyyMMMd");
        }
        if (localDate.getMonth() == localDate2.getMonth()) {
            String strD2 = op9.d(startTime, "yyyMMM");
            Intrinsics.checkNotNull(strD2);
            return strD2;
        }
        return op9.d(startTime, "MMMd") + "-" + op9.d(endTime, "MMMd");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i0(ph9 contentLogic, long beforeStartTimestamp, List<? extends TimeStampedData> beforeDatas, long afterStartTimestamp, List<? extends TimeStampedData> afterDatas, int mode) {
        float y;
        final long j;
        final long j2;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = beforeDatas.iterator();
        while (true) {
            y = 0.0f;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((TimeStampedData) next).getY() > 0.0f) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : afterDatas) {
            if (((TimeStampedData) obj).getY() > 0.0f) {
                arrayList2.add(obj);
            }
        }
        if (mode != ChartTimeUnit.WEEK.getTimeUnit()) {
            j = beforeStartTimestamp;
            if (mode == ChartTimeUnit.MONTH.getTimeUnit()) {
                d0().setXAxisTimeUnit(TimeUnit.DAY);
                d0().getXAxis().setAxisMinimum(0.0f);
                d0().getXAxis().setAxisMaximum(30.0f);
                d0().getXAxis().setLabelCount(5, true);
                d0().getXAxis().setGranularity(7.0f);
                j2 = afterStartTimestamp;
                d0().setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.aa9
                    @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                    public final String getAxisLabel(int i, double d) {
                        return HeartRateViewHolder.k0(this.a, j2, i, d);
                    }
                });
            }
            float y2 = 1000.0f;
            for (TimeStampedData timeStampedData : arrayList) {
                if (timeStampedData.getY() > y) {
                    y = timeStampedData.getY();
                }
                if (timeStampedData.getY() < y2) {
                    y2 = timeStampedData.getY();
                }
            }
            for (TimeStampedData timeStampedData2 : arrayList2) {
                if (timeStampedData2.getY() > y) {
                    y = timeStampedData2.getY();
                }
                if (timeStampedData2.getY() < y2) {
                    y2 = timeStampedData2.getY();
                }
            }
            if (d0().getYAxisRenderer() != null) {
                z2b finalVisibleType = contentLogic.getFinalVisibleType();
                Intrinsics.checkNotNull(finalVisibleType);
                float[] fArrY = Y(finalVisibleType);
                float f = 2;
                float fCoerceAtMost = RangesKt.coerceAtMost(fArrY[0], y2 - f);
                float fCoerceAtLeast = RangesKt.coerceAtLeast(fArrY[1], y + f);
                d0().getAxisRight().setAxisMinimum(fCoerceAtMost);
                d0().getAxisRight().setAxisMaximum(fCoerceAtLeast);
                d0().getYAxisRenderer().setYAxisValues(new float[]{fCoerceAtMost, fCoerceAtLeast});
                d0().getAxisRight().setLabelCount(2, true);
            }
            if (d0().getRenderer() instanceof HealthLineChartRenderer) {
                DataRenderer renderer = d0().getRenderer();
                Intrinsics.checkNotNull(renderer, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.HealthLineChartRenderer");
                ((HealthLineChartRenderer) renderer).setDrawSingleDataCircle(true);
                DataRenderer renderer2 = d0().getRenderer();
                Intrinsics.checkNotNull(renderer2, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.HealthLineChartRenderer");
                ((HealthLineChartRenderer) renderer2).setXCutInterval(1.0f);
            }
            d0().setData((HealthLineChart) U(j, j2, arrayList, arrayList2));
            d0().notifyDataSetChanged();
            d0().invalidate();
        }
        d0().setXAxisTimeUnit(TimeUnit.DAY);
        d0().getXAxis().setAxisMinimum(0.0f);
        d0().getXAxis().setAxisMaximum(6.0f);
        d0().getXAxis().setGranularity(1.0f);
        d0().getXAxis().setLabelCount(7, true);
        j = beforeStartTimestamp;
        d0().setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.z99
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return HeartRateViewHolder.j0(this.a, j, i, d);
            }
        });
        j2 = afterStartTimestamp;
        float y22 = 1000.0f;
        while (r1.hasNext()) {
        }
        while (r1.hasNext()) {
        }
        if (d0().getYAxisRenderer() != null) {
        }
        if (d0().getRenderer() instanceof HealthLineChartRenderer) {
        }
        d0().setData((HealthLineChart) U(j, j2, arrayList, arrayList2));
        d0().notifyDataSetChanged();
        d0().invalidate();
    }

    public final void l0(ph9 contentLogic) {
        e0().setText(contentLogic.m());
    }

    public final void m0(int mode, RelativeDateRange dateRange) {
        String strC0 = c0(mode, z45.x(dateRange.f()), z45.x(dateRange.e()), false);
        String strC02 = c0(mode, z45.x(dateRange.h()), z45.x(dateRange.g()), true);
        b0().setText(strC0);
        a0().setText(strC02);
    }

    public final void n0(z2b logicType) {
        String string;
        Context context = this.itemView.getContext();
        if (logicType == HeartRate.HR_SLEEP_BASE_MONTH || logicType == HeartRate.HR_SLEEP_BASE_WEEK) {
            string = context.getString(com.heytap.health.health.impl.R$string.health_insight_sleep_base_hr);
            Intrinsics.checkNotNull(string);
        } else if (logicType == HeartRate.HR_WALK_MONTH || logicType == HeartRate.HR_WALK_WEEK) {
            string = context.getString(com.heytap.health.health.impl.R$string.health_insight_walk_hr);
            Intrinsics.checkNotNull(string);
        } else if (logicType == HeartRate.HR_REST_MONTH || logicType == HeartRate.HR_REST_WEEK) {
            string = context.getString(com.heytap.health.health.impl.R$string.health_insight_rest_hr);
            Intrinsics.checkNotNull(string);
        } else {
            string = "";
        }
        g0().setText(string);
        g0().setCompoundDrawablesWithIntrinsicBounds(this.itemView.getContext().getDrawable(com.heytap.health.health.impl.R$drawable.health_insight_heart_rate_icon), (Drawable) null, (Drawable) null, (Drawable) null);
        g0().setCompoundDrawablePadding(w0h.b(6.0f));
    }

    public final void o0(LineDataSet lineDataSet, int lineColor) {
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

    public final List<Entry> q0(long startTime, List<? extends TimeStampedData> restHRList) {
        List<? extends TimeStampedData> list = restHRList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (TimeStampedData timeStampedData : list) {
            arrayList.add(new Entry(X(startTime, timeStampedData.getTimestamp()), timeStampedData.getY()));
        }
        return arrayList;
    }
}
