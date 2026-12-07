package com.heytap.health.stress.ui;

import android.R;
import android.content.res.Resources;
import android.graphics.DashPathEffect;
import android.text.format.DateFormat;
import android.view.View;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.github.mikephil.charting.renderer.XAxisRenderer;
import com.heytap.databaseengine.apiv3.data.Element;
import com.heytap.databaseengine.model.stress.StressDataStat;
import com.heytap.health.base.R$string;
import com.heytap.health.base.livedata.OLiveData;
import com.heytap.health.core.widget.charts.HeartRateBarChart;
import com.heytap.health.core.widget.charts.components.markerview.CommonMarkerView;
import com.heytap.health.core.widget.charts.data.ChartScrollState;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter;
import com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener;
import com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.HealthXAxisRenderer;
import com.heytap.health.stress.R$color;
import com.heytap.health.stress.bean.StressBean;
import com.heytap.health.stress.ui.StressHistoryWeekFragment;
import com.heytap.health.stress.util.ChartType;
import com.heytap.health.stress.util.StressChartTouchListener;
import com.oplus.aiunit.vision.bpl;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.eil;
import com.oplus.aiunit.vision.i55;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.rnl;
import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjuster;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0010\u0010\u0003J\u0019\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00072\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u0003J\u0017\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010\"\u001a\u00020\u00072\b\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0007H\u0002¢\u0006\u0004\b$\u0010\u0003J\u0017\u0010&\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u0004H\u0002¢\u0006\u0004\b&\u0010'R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020 0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001c\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001a\u00102\u001a\b\u0012\u0004\u0012\u0002000,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010.R\u0014\u00105\u001a\u00020\u001c8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u0014\u00109\u001a\u0002068TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b7\u00108R\u0014\u0010<\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;R\u0014\u0010>\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b=\u0010;¨\u0006?"}, d2 = {"Lcom/heytap/health/stress/ui/StressHistoryWeekFragment;", "Lcom/heytap/health/stress/ui/StressHistoryBaseFragment;", "<init>", "()V", "", "startTime", "endTime", "", "c4", "(JJ)V", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;)V", "initData", "m3", "v1", "Lcom/heytap/health/stress/bean/StressBean;", "stressBean", "s3", "(Lcom/heytap/health/stress/bean/StressBean;)V", "", "Lcom/heytap/databaseengine/model/stress/StressDataStat;", "statList", "q3", "(Ljava/util/List;)V", "z2", "x2", "Ljava/time/LocalDate;", "date", "B2", "(Ljava/time/LocalDate;)V", "", Element.ELEMENT_NAME_AVERAGE, "b4", "(Ljava/lang/String;)V", "Z3", "timestamp", "P3", "(J)J", "Lcom/heytap/health/base/livedata/OLiveData;", "h0", "Lcom/heytap/health/base/livedata/OLiveData;", "averageLiveData", "Landroidx/lifecycle/Observer;", "i0", "Landroidx/lifecycle/Observer;", "averageObserver", "", "j0", "setChartDataObserver", "I0", "()Ljava/time/LocalDate;", "chartCurrentStartTime", "Lcom/heytap/health/stress/util/ChartType;", "L0", "()Lcom/heytap/health/stress/util/ChartType;", "chartType", "O3", "()J", "currentStartTime", "M3", "currentEndTime", "stress_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class StressHistoryWeekFragment extends StressHistoryBaseFragment {

    /* renamed from: h0, reason: from kotlin metadata */
    @NotNull
    public final OLiveData<String> averageLiveData = new OLiveData<>();

    /* renamed from: i0, reason: from kotlin metadata */
    @NotNull
    public final Observer<String> averageObserver = new Observer() { // from class: com.oplus.aiunit.vision.gnl
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            StressHistoryWeekFragment.F3(this.i, (String) obj);
        }
    };

    /* renamed from: j0, reason: from kotlin metadata */
    @NotNull
    public final Observer<Boolean> setChartDataObserver = new Observer() { // from class: com.oplus.aiunit.vision.hnl
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            StressHistoryWeekFragment.a4(this.i, ((Boolean) obj).booleanValue());
        }
    };

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/stress/ui/StressHistoryWeekFragment$a", "Lcom/heytap/health/core/widget/charts/listener/SimpleChartGestureListener;", "Lcom/heytap/health/core/widget/charts/data/ChartScrollState;", "state", "", "onScrollStateChanged", "(Lcom/heytap/health/core/widget/charts/data/ChartScrollState;)V", "stress_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends SimpleChartGestureListener {
        public a() {
        }

        @Override // com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener
        public void onScrollStateChanged(ChartScrollState state) {
            Intrinsics.checkNotNullParameter(state, "state");
            rnl.c(StressHistoryWeekFragment.this.getTAG(), "week onScrollStateChanged: " + state.name());
            if (state == ChartScrollState.IDLE) {
                long lowestVisibleValueX = (long) ((StressHistoryWeekFragment.this.W0().getLowestVisibleValueX() + StressHistoryWeekFragment.this.W0().getBarWidth()) * StressHistoryWeekFragment.this.W0().getXAxisTimeUnit().getUnit());
                long highestVisibleValueX = (long) (StressHistoryWeekFragment.this.W0().getHighestVisibleValueX() * StressHistoryWeekFragment.this.W0().getXAxisTimeUnit().getUnit());
                long epochMilli = LocalDateTime.ofInstant(Instant.ofEpochMilli(lowestVisibleValueX), ZoneId.systemDefault()).toLocalDate().atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
                long epochMilli2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(highestVisibleValueX), ZoneId.systemDefault()).toLocalDate().atStartOfDay().plusDays(1L).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() - 1;
                rnl.c(StressHistoryWeekFragment.this.getTAG(), "chart gesture startTime: " + ((Object) DateFormat.format("yyyy/MM/dd:HH:mm:ss", epochMilli)) + ",endTime: " + ((Object) DateFormat.format("yyyy/MM/dd:HH:mm:ss", epochMilli2)));
                if (StressHistoryWeekFragment.this.getMLastStartTime() == epochMilli && StressHistoryWeekFragment.this.getMLastEndTime() == epochMilli2) {
                    return;
                }
                StressHistoryWeekFragment.this.S2(epochMilli);
                StressHistoryWeekFragment.this.P2(epochMilli2);
                StressHistoryWeekFragment.this.Z3();
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/heytap/health/stress/ui/StressHistoryWeekFragment$b", "Lcom/github/mikephil/charting/listener/OnChartValueSelectedListener;", "Lcom/github/mikephil/charting/data/Entry;", "e", "Lcom/github/mikephil/charting/highlight/Highlight;", CmcdData.STREAMING_FORMAT_HLS, "", "onValueSelected", "(Lcom/github/mikephil/charting/data/Entry;Lcom/github/mikephil/charting/highlight/Highlight;)V", "onNothingSelected", "()V", "stress_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements OnChartValueSelectedListener {
        public b() {
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onNothingSelected() {
            StressHistoryWeekFragment.this.g3(null);
            StressHistoryWeekFragment.this.u3();
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onValueSelected(Entry e, Highlight h) {
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(h, "h");
            StressHistoryWeekFragment.this.g3(e);
            StressHistoryWeekFragment.this.u3();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/heytap/health/stress/ui/StressHistoryWeekFragment$c", "Lcom/heytap/health/core/widget/charts/formatter/MarkerViewValueFormatter;", "Lcom/github/mikephil/charting/data/Entry;", "entry", "", "getTitleLabel", "(Lcom/github/mikephil/charting/data/Entry;)Ljava/lang/String;", "getContentLabel", "stress_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends MarkerViewValueFormatter {
        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getContentLabel(Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            Object data = entry.getData();
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.stress.bean.StressCandleData");
            eil eilVar = (eil) data;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(Locale.getDefault(), "%d-%d", Arrays.copyOf(new Object[]{Integer.valueOf(eilVar.getMinimum()), Integer.valueOf(eilVar.getMaximum())}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getTitleLabel(Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            Object data = entry.getData();
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.stress.bean.StressCandleData");
            return op9.d(((eil) data).getTimestamp(), "yyyyMMMd");
        }
    }

    public static final void F3(StressHistoryWeekFragment stressHistoryWeekFragment, String str) {
        stressHistoryWeekFragment.b4(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String Q3(int i, double d) {
        return i == 0 ? "" : c3d.h((int) d);
    }

    public static final String V3(StressHistoryWeekFragment stressHistoryWeekFragment, int i, double d) {
        long unit = (long) (d * stressHistoryWeekFragment.W0().getXAxisTimeUnit().getUnit());
        return op9.b(unit, System.currentTimeMillis()) ? stressHistoryWeekFragment.getString(R$string.lib_base_chart_today) : op9.a(stressHistoryWeekFragment.requireActivity(), unit);
    }

    public static final void Y3(StressHistoryWeekFragment stressHistoryWeekFragment) {
        if (stressHistoryWeekFragment.W0().getRendererXAxis() instanceof HealthXAxisRenderer) {
            float width = stressHistoryWeekFragment.W0().getWidth() - oth.a(stressHistoryWeekFragment.getContext(), 34.0f);
            XAxisRenderer rendererXAxis = stressHistoryWeekFragment.W0().getRendererXAxis();
            Intrinsics.checkNotNull(rendererXAxis, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.HealthXAxisRenderer");
            ((HealthXAxisRenderer) rendererXAxis).setGridLinePos(new float[]{0.0f, width / 2, width});
        }
    }

    public static final void a4(StressHistoryWeekFragment stressHistoryWeekFragment, boolean z) {
        if (z) {
            rnl.a(stressHistoryWeekFragment.getTAG(), "set data success");
            stressHistoryWeekFragment.S2(stressHistoryWeekFragment.P3(stressHistoryWeekFragment.getMDefaultEndTime()));
            stressHistoryWeekFragment.P2(stressHistoryWeekFragment.Q0(stressHistoryWeekFragment.getMLastStartTime()));
            stressHistoryWeekFragment.c4(stressHistoryWeekFragment.getMLastStartTime(), stressHistoryWeekFragment.getMLastEndTime());
            stressHistoryWeekFragment.t2(stressHistoryWeekFragment.W0().getXAxisTimeUnit().timeStampToUnitDouble(stressHistoryWeekFragment.getMLastStartTime()) - stressHistoryWeekFragment.W0().getBarWidth());
        }
    }

    private final void c4(long startTime, long endTime) {
        String strD;
        String strD2;
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(1);
        calendar.setTimeInMillis(startTime);
        int i2 = calendar.get(1);
        calendar.setTimeInMillis(endTime);
        int i3 = calendar.get(1);
        if (i == i2 && i == i3) {
            strD = op9.d(startTime, "MMMdd");
            Intrinsics.checkNotNullExpressionValue(strD, "localeDateFormat(...)");
            strD2 = op9.d(endTime, "MMMdd");
            Intrinsics.checkNotNullExpressionValue(strD2, "localeDateFormat(...)");
        } else {
            strD = op9.d(startTime, "yyyyMMMdd");
            Intrinsics.checkNotNullExpressionValue(strD, "localeDateFormat(...)");
            strD2 = op9.d(endTime, "yyyyMMMdd");
            Intrinsics.checkNotNullExpressionValue(strD2, "localeDateFormat(...)");
        }
        q1().setText(getResources().getString(com.heytap.health.stress.R$string.health_stress_format_date, strD, strD2));
    }

    @Override // com.heytap.health.stress.ui.StressHistoryBaseFragment
    public void B2(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        rnl.c(getTAG(), "Stress History Week");
        long jP3 = P3(date.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli());
        if (jP3 == ((long) ((W0().getLowestVisibleValueX() + W0().getBarWidth()) * W0().getXAxisTimeUnit().getUnit()))) {
            return;
        }
        S2(jP3);
        P2(Q0(jP3));
        if (getMLastStartTime() < getMStartTime()) {
            S2(getMStartTime());
            P2(LocalDateTime.ofInstant(Instant.ofEpochMilli(getMLastStartTime()), ZoneId.systemDefault()).plusDays(7L).toLocalDate().atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli());
        }
        W0().moveToDataX(W0().getXAxisTimeUnit().timeStampToUnitDouble(jP3) - W0().getBarWidth());
        Z3();
        A0();
    }

    @Override // com.heytap.health.stress.ui.StressHistoryBaseFragment
    @NotNull
    public LocalDate I0() {
        LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli((long) ((W0().getLowestVisibleValueX() + W0().getBarWidth()) * W0().getXAxisTimeUnit().getUnit())), ZoneId.systemDefault()).toLocalDate();
        Intrinsics.checkNotNullExpressionValue(localDate, "toLocalDate(...)");
        return localDate;
    }

    @Override // com.heytap.health.stress.ui.StressHistoryBaseFragment
    @NotNull
    public ChartType L0() {
        return ChartType.WEEK;
    }

    public final long M3() {
        return LocalDateTime.ofInstant(Instant.ofEpochMilli((long) (W0().getHighestVisibleValueX() * W0().getXAxisTimeUnit().getUnit())), ZoneId.systemDefault()).toLocalDate().atStartOfDay().plusDays(1L).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() - 1;
    }

    public final long O3() {
        return LocalDateTime.ofInstant(Instant.ofEpochMilli((long) ((W0().getLowestVisibleValueX() + W0().getBarWidth()) * W0().getXAxisTimeUnit().getUnit())), ZoneId.systemDefault()).toLocalDate().atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    public final long P3(long timestamp) {
        LocalDateTime localDateTimeWith = s2(timestamp).with((TemporalAdjuster) DayOfWeek.MONDAY);
        Intrinsics.checkNotNullExpressionValue(localDateTimeWith, "with(...)");
        return h2(localDateTimeWith);
    }

    public final void Z3() {
        l3("week queryWeekData lastStartTime: ", getMLastStartTime());
        l3("week queryWeekData lastEndTime: ", getMLastEndTime());
        B0(k1(), getMLastStartTime(), getMLastEndTime());
        D0(V0(), getMLastStartTime(), getMLastEndTime());
        c4(getMLastStartTime(), getMLastEndTime());
        t3(getMEndTime());
    }

    public final void b4(String average) {
        c1().h(com.heytap.health.stress.R$string.health_stress_average, String.valueOf(average));
    }

    @Override // com.heytap.health.stress.ui.StressHistoryBaseFragment, com.heytap.health.base.base.BaseFragment
    public void initData() {
        super.initData();
        W0().getObservableChartData().observe(this, this.setChartDataObserver);
    }

    @Override // com.heytap.health.stress.ui.StressHistoryBaseFragment, com.heytap.health.base.base.BaseFragment
    public void initView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.initView(view);
        t1().setText(com.heytap.health.stress.R$string.health_stress_range1);
        c1().h(com.heytap.health.stress.R$string.health_stress_average, "- -");
        c1().j(com.heytap.health.stress.R$string.health_stress_max, "- -");
        c1().k(com.heytap.health.stress.R$string.health_stress_assess, "- -");
        n1().setTitle(com.heytap.health.stress.R$string.health_stress_percent);
        this.averageLiveData.observe(this, this.averageObserver);
    }

    @Override // com.heytap.health.stress.ui.StressHistoryBaseFragment
    public void m3() {
        rnl.c(getTAG(), "week startFetchData");
        F0(Z0(), 4, getMStartTime(), getMEndTime(), getMStartTime(), L0());
        S2(getMDefaultStartTime());
        P2(getMDefaultEndTime());
        Z3();
    }

    @Override // com.heytap.health.stress.ui.StressHistoryBaseFragment
    public void q3(@Nullable List<? extends StressDataStat> statList) {
        Intrinsics.checkNotNull(statList);
        if (statList.isEmpty()) {
            h3();
            return;
        }
        StressDataStat stressDataStat = statList.get(0);
        if (bpl.e(stressDataStat)) {
            h3();
            return;
        }
        n1().setData(stressDataStat);
        c1().h(com.heytap.health.stress.R$string.health_stress_average, String.valueOf(stressDataStat.getAverageStress()));
        c1().j(com.heytap.health.stress.R$string.health_stress_max, String.valueOf(stressDataStat.getMaxStress()));
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.getDefault(), "%d-%d", Arrays.copyOf(new Object[]{Integer.valueOf(stressDataStat.getMinStress()), Integer.valueOf(stressDataStat.getMaxStress())}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        t1().setVisibility(0);
        s1().setText(str);
        s1().setVisibility(0);
        r1().setVisibility(8);
        r1().setText("");
    }

    @Override // com.heytap.health.stress.ui.StressHistoryBaseFragment
    public void s3(@Nullable StressBean stressBean) throws Resources.NotFoundException {
        d3(true);
        Intrinsics.checkNotNull(stressBean);
        if (!stressBean.isShowEmptyChart()) {
            d3(false);
        }
        X0().clear();
        List<eil> listX0 = X0();
        List<eil> stressCandleDataList = stressBean.getStressCandleDataList();
        Intrinsics.checkNotNullExpressionValue(stressCandleDataList, "getStressCandleDataList(...)");
        listX0.addAll(stressCandleDataList);
        W0().setXAxisMinimum(W0().getXAxisTimeUnit().timeStampToUnitDouble(getMStartTime()));
        W0().setXAxisMaximum(W0().getXAxisTimeUnit().timeStampToUnitDouble(getMEndTime()));
        W0().moveToDataX(W0().getXAxisTimeUnit().timeStampToUnitDouble(bpl.d()));
        W0().setVisibleXRange(6.0f, 6.0f);
        W0().setStressCandleData(stressBean.getStressCandleDataList());
    }

    @Override // com.heytap.health.stress.ui.StressHistoryBaseFragment
    public void v1() {
        W0().setStyle(HeartRateBarChart.Style.WEEK);
        W0().setXAxisTimeUnit(TimeUnit.DAY);
        W0().setBarWidth(0.5f);
        W0().setRadius(2.0f);
        W0().setXAxisLabelCount(7);
        W0().setYAxisValues(new float[]{0.0f, 30.0f, 60.0f, 80.0f, 100.0f});
        W0().setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.inl
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return StressHistoryWeekFragment.Q3(i, d);
            }
        });
        W0().setYAxisMinimum(0.0f);
        W0().setYAxisMaximum(100.0f);
        W0().setForceRadiusHalfBarWidth(false);
        W0().setShowYAxisStartLine(true);
        W0().setShowYAxisEndLine(true);
        W0().getXAxis().setGranularity(1.0f);
        W0().setBarColor(requireActivity().getColor(R$color.health_stress_relax));
        W0().setBarGradientColor(null);
        W0().setForceCandleHeightBiggerThanWidth(false);
        DashPathEffect dashPathEffect = new DashPathEffect(new float[]{oth.a(jf8.a(), 3.0f), oth.a(jf8.a(), 3.0f)}, 0.0f);
        W0().getAxisRight().setGridDashedLine(dashPathEffect);
        W0().setGridLineStartPos(BaseYAxisRenderer.LinePosition.CUSTOM_DP, 0.0f);
        W0().setGridLineEndPos(BaseYAxisRenderer.LinePosition.END, 0.0f);
        W0().setUseDefaultLabelPosition(true);
        W0().getAxisRight().setYOffset(10.0f);
        W0().getAxisRight().setXOffset(6.5f);
        W0().setLeftOffset(0.0f);
        W0().setRightOffset(45.0f);
        W0().setExtraTopOffset(78.0f);
        XAxis xAxis = W0().getXAxis();
        xAxis.setDrawAxisLine(true);
        xAxis.setAxisLineColor(R.color.transparent);
        xAxis.setGranularity(1.0f);
        xAxis.setDrawGridLines(true);
        xAxis.setGridDashedLine(dashPathEffect);
        xAxis.setGridLineWidth(0.6f);
        W0().setBarMinHeight(oth.a(jf8.a(), 2.0f));
        W0().setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.jnl
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return StressHistoryWeekFragment.V3(this.a, i, d);
            }
        });
        W0().setOnTouchListener((ChartTouchListener) new StressChartTouchListener(this, W0(), W0().getViewPortHandler().getMatrixTouch(), 3.0f, 0));
        W0().setOnChartGestureListener(new a());
        W0().setMarker(new CommonMarkerView(requireActivity(), new c()));
        W0().setOnChartValueSelectedListener(new b());
        W0().post(new Runnable() { // from class: com.oplus.aiunit.vision.knl
            @Override // java.lang.Runnable
            public final void run() {
                StressHistoryWeekFragment.Y3(this.i);
            }
        });
        W0().setVisibility(4);
    }

    @Override // com.heytap.health.stress.ui.StressHistoryBaseFragment
    public void x2() {
        rnl.c(getTAG(), "week next, startTime:" + getMLastStartTime() + ", endTime: " + getMLastEndTime());
        long jO3 = O3();
        long jM3 = M3();
        l3("week current startTime:", jO3);
        l3("week current endTime: ", jM3);
        long jP3 = i55.j(jO3) != 1 ? P3(jM3) : 1 + jM3;
        l3("week next startTime", jP3);
        S2(jP3);
        P2(Q0(jP3));
        W0().moveToDataX(W0().getXAxisTimeUnit().timeStampToUnitDouble(jP3) - W0().getBarWidth());
        Z3();
        A0();
    }

    @Override // com.heytap.health.stress.ui.StressHistoryBaseFragment
    public void z2() {
        long jO3 = O3();
        l3("week current startTime:", jO3);
        long jP3 = i55.j(jO3) != 1 ? P3(jO3) : (jO3 - 1) - getWEEK_TIME();
        l3("week previous startTime", jP3);
        S2(jP3);
        P2(Q0(jP3));
        if (getMLastStartTime() < getMStartTime()) {
            S2(getMStartTime());
            P2(LocalDateTime.ofInstant(Instant.ofEpochMilli(getMLastStartTime()), ZoneId.systemDefault()).plusDays(7L).toLocalDate().atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli());
        }
        W0().moveToDataX(W0().getXAxisTimeUnit().timeStampToUnitDouble(getMLastStartTime()) - W0().getBarWidth());
        Z3();
        A0();
    }
}
