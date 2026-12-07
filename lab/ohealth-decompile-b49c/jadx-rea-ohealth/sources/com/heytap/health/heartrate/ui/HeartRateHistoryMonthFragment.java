package com.heytap.health.heartrate.ui;

import android.text.format.DateFormat;
import android.view.MotionEvent;
import android.view.View;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.heytap.health.base.R$string;
import com.heytap.health.core.widget.charts.components.markerview.CommonMarkerView;
import com.heytap.health.core.widget.charts.data.ChartScrollState;
import com.heytap.health.core.widget.charts.data.HeartRateCandleEntry;
import com.heytap.health.core.widget.charts.data.TimeStampedCandleEntry;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter;
import com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener;
import com.heytap.health.healthbase.util.HealthFrgType;
import com.heytap.health.heartrate.ui.HeartRateHistoryMonthFragment;
import com.heytap.health.heartrate.utils.ChartTimeUnit;
import com.heytap.health.heartrate.viewmodel.HeartRateCardViewModel;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.u79;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjusters;
import java.util.Arrays;
import java.util.Date;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0018\u0010\u0016J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010 \u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\rH\u0016¢\u0006\u0004\b \u0010\u001fJ'\u0010#\u001a\u00020\"2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010!\u001a\u00020\u0010H\u0016¢\u0006\u0004\b#\u0010$J\u001f\u0010%\u001a\u00020\"2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0019H\u0016¢\u0006\u0004\b'\u0010\u001bJ\u000f\u0010(\u001a\u00020\u0006H\u0002¢\u0006\u0004\b(\u0010\u0003J\u001f\u0010)\u001a\u00020\"2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b)\u0010&J\u001f\u0010*\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b*\u0010+R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020-0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00061"}, d2 = {"Lcom/heytap/health/heartrate/ui/HeartRateHistoryMonthFragment;", "Lcom/heytap/health/heartrate/ui/HeartRateNonDayBaseFragment;", "<init>", "()V", "Landroid/view/View;", "view", "", "initView", "(Landroid/view/View;)V", "z2", "Lcom/heytap/health/heartrate/viewmodel/HeartRateCardViewModel;", "w0", "()Lcom/heytap/health/heartrate/viewmodel/HeartRateCardViewModel;", "", "startTime", "endTime", "", "skip", "z1", "(JJZ)V", "timestamp", "A0", "(J)J", "W0", "i1", "", "y0", "()I", "curStartTime", "curEndTime", "T2", "(JJ)J", "S2", "isCurrent", "", "U2", "(JJZ)Ljava/lang/String;", "v3", "(JJ)Ljava/lang/String;", "V0", "r4", "m4", "C4", "(JJ)V", "Landroidx/lifecycle/Observer;", "Lcom/oplus/aiunit/vision/u79;", "o0", "Landroidx/lifecycle/Observer;", "mObserverDetailData", "heartrate_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class HeartRateHistoryMonthFragment extends HeartRateNonDayBaseFragment {

    /* renamed from: o0, reason: from kotlin metadata */
    @NotNull
    public final Observer<u79> mObserverDetailData = new Observer() { // from class: com.oplus.aiunit.vision.o69
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            HeartRateHistoryMonthFragment.z4(this.i, (u79) obj);
        }
    };

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/heytap/health/heartrate/ui/HeartRateHistoryMonthFragment$a", "Lcom/heytap/health/core/widget/charts/listener/SimpleChartGestureListener;", "Lcom/heytap/health/core/widget/charts/data/ChartScrollState;", "state", "", "onScrollStateChanged", "(Lcom/heytap/health/core/widget/charts/data/ChartScrollState;)V", "Landroid/view/MotionEvent;", "motionEvent", "onChartSingleTapped", "(Landroid/view/MotionEvent;)V", "heartrate_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends SimpleChartGestureListener {
        public a() {
        }

        @Override // com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener, com.github.mikephil.charting.listener.OnChartGestureListener
        public void onChartSingleTapped(MotionEvent motionEvent) {
            if (motionEvent != null) {
                HeartRateHistoryMonthFragment heartRateHistoryMonthFragment = HeartRateHistoryMonthFragment.this;
                Entry entryByTouchPoint = heartRateHistoryMonthFragment.c3().getEntryByTouchPoint(motionEvent.getX(), motionEvent.getY());
                if (entryByTouchPoint != null) {
                    Object data = entryByTouchPoint.getData();
                    if (data instanceof TimeStampedCandleEntry) {
                        LocalDateTime lowestVisiableDate = heartRateHistoryMonthFragment.c3().getLowestVisiableDate();
                        LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(((TimeStampedCandleEntry) data).getTimestamp()), ZoneId.systemDefault());
                        if (lowestVisiableDate.getDayOfMonth() != 1 || lowestVisiableDate.getMonthValue() == localDateTimeOfInstant.getMonthValue()) {
                            return;
                        }
                        heartRateHistoryMonthFragment.c3().highlightValue((Highlight) null, true);
                    }
                }
            }
        }

        @Override // com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener
        public void onScrollStateChanged(ChartScrollState state) {
            Intrinsics.checkNotNullParameter(state, "state");
            if (state == ChartScrollState.IDLE && !HeartRateHistoryMonthFragment.this.getIsNotData()) {
                long lowestVisibleX = (long) ((HeartRateHistoryMonthFragment.this.c3().getLowestVisibleX() + HeartRateHistoryMonthFragment.this.c3().getXStart() + HeartRateHistoryMonthFragment.this.c3().getBarWidth() + HeartRateHistoryMonthFragment.this.c3().getExtraXAxisSpace()) * HeartRateHistoryMonthFragment.this.c3().getXAxisTimeUnit().getUnit());
                long highestVisibleX = (long) (((HeartRateHistoryMonthFragment.this.c3().getHighestVisibleX() + HeartRateHistoryMonthFragment.this.c3().getXStart()) - HeartRateHistoryMonthFragment.this.c3().getExtraXAxisSpace()) * HeartRateHistoryMonthFragment.this.c3().getXAxisTimeUnit().getUnit());
                long epochMilli = LocalDateTime.ofInstant(Instant.ofEpochMilli(lowestVisibleX), ZoneId.systemDefault()).toLocalDate().atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
                long epochMilli2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(highestVisibleX), ZoneId.systemDefault()).toLocalDate().atStartOfDay().plusDays(1L).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() - 1000;
                if (HeartRateHistoryMonthFragment.this.getMLastStartTime() == epochMilli && HeartRateHistoryMonthFragment.this.getMLastEndTime() == epochMilli2) {
                    return;
                }
                HeartRateHistoryMonthFragment heartRateHistoryMonthFragment = HeartRateHistoryMonthFragment.this;
                heartRateHistoryMonthFragment.A1(epochMilli < heartRateHistoryMonthFragment.getMLastStartTime());
                HeartRateHistoryMonthFragment.this.z1(epochMilli, epochMilli2, false);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/heytap/health/heartrate/ui/HeartRateHistoryMonthFragment$b", "Lcom/heytap/health/core/widget/charts/formatter/MarkerViewValueFormatter;", "Lcom/github/mikephil/charting/data/Entry;", "entry", "", "getTitleLabel", "(Lcom/github/mikephil/charting/data/Entry;)Ljava/lang/String;", "getContentLabel", "heartrate_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends MarkerViewValueFormatter {
        public b() {
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getContentLabel(Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            if (!(entry instanceof HeartRateCandleEntry) || !HeartRateHistoryMonthFragment.this.c3().isCandleMode()) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format(HeartRateHistoryMonthFragment.this.a3(), Arrays.copyOf(new Object[]{Integer.valueOf((int) entry.getY())}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return str;
            }
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            HeartRateCandleEntry heartRateCandleEntry = (HeartRateCandleEntry) entry;
            String str2 = String.format(HeartRateHistoryMonthFragment.this.Y2(), Arrays.copyOf(new Object[]{Integer.valueOf((int) heartRateCandleEntry.getLow()), Integer.valueOf((int) heartRateCandleEntry.getHigh())}, 2));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return str2;
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getTitleLabel(Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            if (entry.getData() instanceof TimeStampedData) {
                Object data = entry.getData();
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedData");
                String strD = op9.d(((TimeStampedData) data).getTimestamp(), "yyyMMMd");
                Intrinsics.checkNotNullExpressionValue(strD, "localeDateFormat(...)");
                return strD;
            }
            if (!(entry.getData() instanceof TimeStampedCandleEntry)) {
                return "";
            }
            Object data2 = entry.getData();
            Intrinsics.checkNotNull(data2, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedCandleEntry");
            String strD2 = op9.d(((TimeStampedCandleEntry) data2).getTimestamp(), "yyyMMMd");
            Intrinsics.checkNotNullExpressionValue(strD2, "localeDateFormat(...)");
            return strD2;
        }
    }

    public static final String w4(HeartRateHistoryMonthFragment heartRateHistoryMonthFragment, int i, double d) {
        long unit = (long) (d * heartRateHistoryMonthFragment.c3().getXAxisTimeUnit().getUnit());
        return i == 0 ? op9.d(unit, "d") : op9.b(unit, System.currentTimeMillis()) ? heartRateHistoryMonthFragment.getString(R$string.lib_base_chart_today) : DateFormat.format("d", new Date(unit)).toString();
    }

    public static final String x4(int i, double d) {
        return c3d.h((int) d);
    }

    public static final void z4(HeartRateHistoryMonthFragment heartRateHistoryMonthFragment, u79 heartRateChartDataBean) {
        Intrinsics.checkNotNullParameter(heartRateChartDataBean, "heartRateChartDataBean");
        heartRateHistoryMonthFragment.h4(heartRateChartDataBean.h());
        heartRateHistoryMonthFragment.R1(heartRateChartDataBean.b());
        heartRateHistoryMonthFragment.C4(heartRateHistoryMonthFragment.getMLastStartTime(), heartRateHistoryMonthFragment.getMLastEndTime());
        heartRateHistoryMonthFragment.c3().setBarWidth(0.5f);
        heartRateHistoryMonthFragment.c3().setExtraXAxisSpace((1 - heartRateHistoryMonthFragment.c3().getBarWidth()) / 2);
        heartRateHistoryMonthFragment.c3().setTimeXAxisMinimum(heartRateHistoryMonthFragment.getMBorderStartTime());
        heartRateHistoryMonthFragment.c3().setTimeXAxisMaximum(heartRateHistoryMonthFragment.getMEndTime());
        heartRateHistoryMonthFragment.c3().setVisibleXRange(30.0f, 30.0f);
        heartRateHistoryMonthFragment.c3().setEntryData(CollectionsKt.emptyList(), heartRateChartDataBean.f(), true);
        if (!heartRateHistoryMonthFragment.getMSelected()) {
            heartRateHistoryMonthFragment.P3();
        }
        heartRateHistoryMonthFragment.M3(heartRateHistoryMonthFragment.c3().getXAxisTimeUnit().timeStampToUnitDouble(heartRateHistoryMonthFragment.getMDefaultShowStartTime()));
        heartRateHistoryMonthFragment.m3().s(heartRateChartDataBean, heartRateHistoryMonthFragment.y0());
        heartRateHistoryMonthFragment.q3().s(heartRateChartDataBean, heartRateHistoryMonthFragment.y0());
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateHistoryBaseFragment
    public long A0(long timestamp) {
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault()).with(TemporalAdjusters.firstDayOfMonth()).plusDays(31L).toLocalDate().atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli() - 1000;
    }

    public final void C4(long startTime, long endTime) {
        N1(m4(startTime, endTime), startTime > getMBorderStartTime(), endTime < getMEndTime());
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateNonDayBaseFragment
    public long S2(long curStartTime, long curEndTime) {
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(curStartTime), ZoneId.systemDefault()).toLocalDate().atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli() - 1000;
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateNonDayBaseFragment
    public long T2(long curStartTime, long curEndTime) {
        LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(curStartTime), ZoneId.systemDefault());
        return localDateTimeOfInstant.getDayOfMonth() == localDateTimeOfInstant.with(TemporalAdjusters.firstDayOfMonth()).getDayOfMonth() ? localDateTimeOfInstant.minusMonths(1L).toLocalDate().atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli() : localDateTimeOfInstant.minusMonths(1L).toLocalDate().atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateNonDayBaseFragment
    @NotNull
    public String U2(long startTime, long endTime, boolean isCurrent) {
        LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(startTime), ZoneId.systemDefault()).toLocalDate();
        if (localDate.getDayOfMonth() != localDate.with(TemporalAdjusters.firstDayOfMonth()).getDayOfMonth()) {
            return v3(startTime, endTime);
        }
        String strD = op9.d(startTime, "MMM");
        Intrinsics.checkNotNullExpressionValue(strD, "localeDateFormat(...)");
        return strD;
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateHistoryBaseFragment
    public int V0() {
        return 3;
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateHistoryBaseFragment
    public long W0(long timestamp) {
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault()).with(TemporalAdjusters.firstDayOfMonth()).toLocalDate().atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateHistoryBaseFragment
    public long i1(long timestamp) {
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault()).toLocalDate().with(TemporalAdjusters.firstDayOfMonth()).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateNonDayBaseFragment, com.heytap.health.heartrate.ui.HeartRateHistoryBaseFragment, com.heytap.health.base.base.BaseFragment
    public void initView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.initView(view);
        b3().setHealthFrgType(HealthFrgType.MONTH);
        r4();
    }

    public final String m4(long startTime, long endTime) {
        LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(startTime), ZoneId.systemDefault()).toLocalDate();
        if (localDate.getDayOfMonth() == localDate.with(TemporalAdjusters.firstDayOfMonth()).getDayOfMonth()) {
            String strD = op9.d(startTime, "yyyMMM");
            Intrinsics.checkNotNullExpressionValue(strD, "localeDateFormat(...)");
            return strD;
        }
        String str = localDate.getYear() != LocalDate.now(ZoneId.systemDefault()).getYear() ? "yyyMMMd" : "MMMd";
        return op9.d(startTime, str) + "-" + op9.d(endTime, str);
    }

    public final void r4() {
        c3().setXAxisTimeUnit(TimeUnit.DAY);
        CommonMarkerView commonMarkerView = new CommonMarkerView(c3().getContext(), new b());
        c3().setMarker(commonMarkerView);
        commonMarkerView.setChartView(c3());
        c3().setNeedChangeMonthBar(true);
        c3().setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.m69
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return HeartRateHistoryMonthFragment.w4(this.a, i, d);
            }
        });
        c3().setForceGranularity(true);
        c3().setXAxisLabelCount(5, true);
        c3().getXAxis().setGranularity(7.0f);
        c3().setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.n69
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return HeartRateHistoryMonthFragment.x4(i, d);
            }
        });
        c3().setOnChartGestureListener(new a());
        c3().setOnlyDrawLine(false, true);
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateNonDayBaseFragment
    @NotNull
    public String v3(long startTime, long endTime) {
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

    @Override // com.heytap.health.heartrate.ui.HeartRateHistoryBaseFragment
    @NotNull
    public HeartRateCardViewModel w0() {
        return (HeartRateCardViewModel) ViewModelProviders.of(requireActivity()).get(HeartRateCardViewModel.class);
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateHistoryBaseFragment
    public int y0() {
        return ChartTimeUnit.MONTH.getTimeUnit();
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateHistoryBaseFragment
    public void z1(long startTime, long endTime, boolean skip) {
        c3().highlightValue((Highlight) null, true);
        m2(startTime);
        h2(endTime);
        if (getMFirstHighestYValueCount() >= 2) {
            if (c3().getHighestYValueInCandle() >= c3().getLowestYValueInCandle()) {
                c3().c((int) c3().getLowestYValueInCandle(), (int) c3().getHighestYValueInCandle());
            } else {
                c3().setYAxisRightValues(new float[]{40.0f, 80.0f, 120.0f});
            }
        }
        C4(startTime, endTime);
        U0().D(startTime, endTime).observe(this, h3());
        b3().e(startTime, endTime);
        if (skip) {
            float f = 2;
            c3().moveToDataX((c3().getXAxisTimeUnit().timeStampToUnitDouble(getMLastStartTime()) - (c3().getBarWidth() / f)) - c3().getExtraXAxisSpace());
            c3().animateWaveY(Float.valueOf((float) (((c3().getXAxisTimeUnit().timeStampToUnitDouble(startTime) - c3().getXStart()) - (c3().getBarWidth() / f)) - c3().getExtraXAxisSpace())), Float.valueOf((float) ((c3().getXAxisTimeUnit().timeStampToUnitDouble(endTime) - c3().getXStart()) + (c3().getBarWidth() / f) + c3().getExtraXAxisSpace())));
        }
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateHistoryBaseFragment
    public void z2() {
        m2(getMDefaultShowStartTime());
        h2(getMDefaultShowEndTime());
        U0().F().observe(this, this.mObserverDetailData);
        U0().C(getMStartTime(), getMEndTime(), 4, getMDefaultEmptyChartStartTime(), HealthFrgType.MONTH);
        U0().D(getMLastStartTime(), getMLastEndTime()).observe(this, h3());
        b3().e(getMLastStartTime(), getMLastEndTime());
        C4(getMLastStartTime(), getMLastEndTime());
    }
}
