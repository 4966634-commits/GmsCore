package com.heytap.health.hrv.hrv;

import android.content.Context;
import android.text.format.DateFormat;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.heytap.health.core.widget.charts.components.markerview.CommonMarkerView;
import com.heytap.health.core.widget.charts.data.ChartScrollState;
import com.heytap.health.core.widget.charts.data.TimeStampedCandleData;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter;
import com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener;
import com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer;
import com.heytap.health.core.widget.charts.utils.SlicePageUtil;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.health.family.FamilyMoreDataDetailConfigBean;
import com.heytap.health.healthbase.util.HealthFrgType;
import com.heytap.health.hrv.R$string;
import com.heytap.health.hrv.hrv.HrvWeekFragment;
import com.heytap.health.hrv.hrv.listener.HrvChartTouchListener;
import com.heytap.health.hrv.hrv.model.HrvSameViewModel;
import com.heytap.health.hrv.hrv.model.HrvSharedDayStatViewModel;
import com.heytap.health.hrv.hrv.model.HrvWeekViewModel;
import com.heytap.health.hrv.hrv.view.HrvChart;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.mi9;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.ss8;
import com.oplus.aiunit.vision.vgp;
import com.oplus.aiunit.vision.wv8;
import com.oplus.aiunit.vision.xk9;
import com.oplus.aiunit.vision.zh9;
import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.TemporalAdjuster;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\u0003J\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\u0003R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006("}, d2 = {"Lcom/heytap/health/hrv/hrv/HrvWeekFragment;", "Lcom/heytap/health/hrv/hrv/HrvBaseFragment;", "<init>", "()V", "", "startTime", "endTime", "", "n2", "(JJ)V", "U0", "initData", "", "Lcom/oplus/aiunit/vision/ss8;", "G0", "()Ljava/util/List;", "Ljava/time/LocalDate;", "date", "i1", "(Ljava/time/LocalDate;)V", "", "moveToXvalue", "", "y0", "(F)Ljava/lang/String;", "Y1", "Lcom/heytap/health/hrv/hrv/model/HrvWeekViewModel;", "Z", "Lcom/heytap/health/hrv/hrv/model/HrvWeekViewModel;", "viewModel", "Lcom/heytap/health/hrv/hrv/model/HrvSameViewModel;", "d0", "Lcom/heytap/health/hrv/hrv/model/HrvSameViewModel;", "sameViewModel", "Lcom/oplus/aiunit/vision/zh9;", "e0", "Lcom/oplus/aiunit/vision/zh9;", "hrvAnalyzeCard", "f0", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class HrvWeekFragment extends HrvBaseFragment {
    public static final int g0 = 8;

    /* renamed from: Z, reason: from kotlin metadata */
    public HrvWeekViewModel viewModel;

    /* renamed from: d0, reason: from kotlin metadata */
    public HrvSameViewModel sameViewModel;

    /* renamed from: e0, reason: from kotlin metadata */
    public zh9 hrvAnalyzeCard;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/hrv/hrv/HrvWeekFragment$b", "Lcom/heytap/health/core/widget/charts/listener/SimpleChartGestureListener;", "Lcom/heytap/health/core/widget/charts/data/ChartScrollState;", "state", "", "onScrollStateChanged", "(Lcom/heytap/health/core/widget/charts/data/ChartScrollState;)V", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends SimpleChartGestureListener {
        public b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c() {
            pqc.a().a("moduleid", 4).a("position1", 2).a("element", "周视图").b();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d() {
            pqc.a().a("moduleid", 4).a("position1", 1).a("element", "周视图").b();
            return Unit.INSTANCE;
        }

        @Override // com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener
        public void onScrollStateChanged(ChartScrollState state) {
            Intrinsics.checkNotNullParameter(state, "state");
            if (!HrvWeekFragment.this.getIsNotData() && state == ChartScrollState.IDLE) {
                long lowestVisibleValueX = (long) ((HrvWeekFragment.this.H0().getLowestVisibleValueX() + HrvWeekFragment.this.H0().getBarWidth() + HrvWeekFragment.this.H0().getExtraXAxisSpace()) * HrvWeekFragment.this.H0().getXAxisTimeUnit().getUnit());
                long highestVisibleValueX = (long) (HrvWeekFragment.this.H0().getHighestVisibleValueX() * HrvWeekFragment.this.H0().getXAxisTimeUnit().getUnit());
                Instant instantOfEpochMilli = Instant.ofEpochMilli(lowestVisibleValueX);
                wv8 wv8Var = wv8.a;
                long epochMilli = LocalDateTime.ofInstant(instantOfEpochMilli, wv8Var.c()).toLocalDate().atStartOfDay().atZone(wv8Var.c()).toInstant().toEpochMilli();
                long epochMilli2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(highestVisibleValueX), wv8Var.c()).toLocalDate().atStartOfDay().plusDays(1L).atZone(wv8Var.c()).toInstant().toEpochMilli() - 1000;
                f2b.o("HrvWeekFragment", "chart gesture startTime: " + ((Object) DateFormat.format("yyyy/MM/dd HH:mm:ss", epochMilli)) + ",endTime: " + ((Object) DateFormat.format("yyyy/MM/dd HH:mm:ss", epochMilli2)));
                if (HrvWeekFragment.this.getChartLowestVisibleTime() == epochMilli && HrvWeekFragment.this.getChartHighestVisibleTime() == epochMilli2) {
                    return;
                }
                if (HrvWeekFragment.this.getChartLowestVisibleTime() > 0 && !HrvWeekFragment.this.getClickChangeDate()) {
                    if (HrvWeekFragment.this.getChartLowestVisibleTime() < epochMilli) {
                        HrvWeekFragment.this.S0().ta(new Function0() { // from class: com.oplus.aiunit.vision.bl9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return HrvWeekFragment.b.c();
                            }
                        });
                    } else if (HrvWeekFragment.this.getChartLowestVisibleTime() > epochMilli) {
                        HrvWeekFragment.this.S0().ta(new Function0() { // from class: com.oplus.aiunit.vision.cl9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return HrvWeekFragment.b.d();
                            }
                        });
                    }
                }
                HrvWeekFragment.this.u1(false);
                HrvWeekFragment.this.s1(epochMilli);
                HrvWeekFragment.this.r1(epochMilli2);
                HrvWeekFragment.this.N1();
                HrvWeekFragment.this.Y1();
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/heytap/health/hrv/hrv/HrvWeekFragment$c", "Lcom/heytap/health/core/widget/charts/formatter/MarkerViewValueFormatter;", "Lcom/github/mikephil/charting/data/Entry;", "entry", "", "getTitleLabel", "(Lcom/github/mikephil/charting/data/Entry;)Ljava/lang/String;", "getContentLabel", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends MarkerViewValueFormatter {
        public c() {
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getContentLabel(Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            if ((entry.getData() instanceof TimeStampedCandleData) && HrvWeekFragment.this.getContext() != null) {
                Object data = entry.getData();
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedCandleData");
                TimeStampedCandleData timeStampedCandleData = (TimeStampedCandleData) data;
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String string = HrvWeekFragment.this.getString(R$string.health_hrv_charts_marker_content_format);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String str = String.format(string, Arrays.copyOf(new Object[]{String.valueOf((int) timeStampedCandleData.getLow()), String.valueOf((int) timeStampedCandleData.getHigh())}, 2));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return str;
            }
            if (!(entry.getData() instanceof TimeStampedData)) {
                return String.valueOf((int) entry.getY());
            }
            Object data2 = entry.getData();
            Intrinsics.checkNotNull(data2, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedData");
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            Context context = HrvWeekFragment.this.getContext();
            Intrinsics.checkNotNull(context);
            String string2 = context.getString(R$string.health_hrv_charts_line_marker_content_format);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String str2 = String.format(string2, Arrays.copyOf(new Object[]{String.valueOf((int) ((TimeStampedData) data2).getY())}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return str2;
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getTitleLabel(Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            Object data = entry.getData();
            if (data instanceof TimeStampedData) {
                Object data2 = entry.getData();
                Intrinsics.checkNotNull(data2, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedData");
                String strD = op9.d(((TimeStampedData) data2).getTimestamp(), "yyyMMMd");
                Intrinsics.checkNotNull(strD);
                return strD;
            }
            if (!(data instanceof TimeStampedCandleData)) {
                return "anything";
            }
            Object data3 = entry.getData();
            Intrinsics.checkNotNull(data3, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedCandleData");
            String strD2 = op9.d(((TimeStampedCandleData) data3).getTimestamp(), "yyyMMMd");
            Intrinsics.checkNotNull(strD2);
            return strD2;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public d(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    public static final String Z1(HrvWeekFragment hrvWeekFragment, int i, double d2) {
        long unit = (long) (d2 * hrvWeekFragment.H0().getXAxisTimeUnit().getUnit());
        return wv8.a.m(unit, System.currentTimeMillis()) <= 0 ? hrvWeekFragment.getString(com.heytap.health.base.R$string.lib_base_chart_today) : vgp.e(unit);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String h2(int i, double d2) {
        return String.valueOf((int) d2);
    }

    public static final Unit m2(HrvWeekFragment hrvWeekFragment, mi9 mi9Var) {
        hrvWeekFragment.z1(mi9Var);
        hrvWeekFragment.o1(mi9Var.getChartStartTime());
        hrvWeekFragment.n1(mi9Var.getChartEndTime());
        hrvWeekFragment.s1(mi9Var.getChartLowestVisibleTime());
        hrvWeekFragment.r1(mi9Var.getChartHighestVisibleTime());
        hrvWeekFragment.B1(mi9Var.getIsShowNullChart());
        hrvWeekFragment.H0().setVisibility(0);
        HrvChart hrvChartH0 = hrvWeekFragment.H0();
        hrvChartH0.setExtraXAxisSpace((1 - hrvChartH0.getBarWidth()) / 2);
        hrvChartH0.setTimeXAxisMinimum(mi9Var.getChartStartTime());
        hrvChartH0.setTimeXAxisMaximum(mi9Var.getChartEndTime());
        hrvChartH0.setVisibleXRange(6.0f, 6.0f);
        hrvChartH0.moveToDataX((hrvWeekFragment.H0().getXAxisTimeUnit().timeStampToUnitDouble(mi9Var.getChartLowestVisibleTime()) - hrvChartH0.getExtraXAxisSpace()) - (hrvChartH0.getBarWidth() / r5));
        hrvChartH0.setEntryData(mi9Var.g(), mi9Var.e());
        hrvChartH0.setVisibility(0);
        BaseYAxisRenderer.LinePosition linePosition = BaseYAxisRenderer.LinePosition.CUSTOM_DP;
        hrvChartH0.setGridLineStartPos(linePosition, 0.0f);
        hrvChartH0.setGridLineEndPos(linePosition, 26.0f);
        hrvChartH0.setGridLinePos(new float[]{UIUtil.dip(hrvChartH0.getContext(), 0.0f), oth.e(hrvChartH0.getContext()) - UIUtil.dip(hrvChartH0.getContext(), 59.0f)});
        hrvWeekFragment.R0().setVisibility(8);
        hrvWeekFragment.Y1();
        return Unit.INSTANCE;
    }

    private final void n2(long startTime, long endTime) {
        Instant instantOfEpochMilli = Instant.ofEpochMilli(startTime);
        wv8 wv8Var = wv8.a;
        if (LocalDateTime.ofInstant(instantOfEpochMilli, wv8Var.c()).toLocalDate().getYear() == LocalDateTime.ofInstant(Instant.ofEpochMilli(System.currentTimeMillis()), wv8Var.c()).toLocalDate().getYear()) {
            v1(startTime, endTime, wv8Var.x(startTime, "MMM-dd") + "-" + wv8Var.x(endTime, "MMM-dd"));
            return;
        }
        v1(startTime, endTime, wv8Var.x(startTime, "yyy-MMM-dd") + "-" + wv8Var.x(endTime, "yyy-MMM-dd"));
    }

    @Override // com.heytap.health.hrv.hrv.HrvBaseFragment
    @NotNull
    public List<ss8> G0() {
        this.hrvAnalyzeCard = new zh9(HealthFrgType.WEEK, getHrvDataType());
        ArrayList arrayList = new ArrayList();
        zh9 zh9Var = this.hrvAnalyzeCard;
        if (zh9Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hrvAnalyzeCard");
            zh9Var = null;
        }
        arrayList.add(zh9Var);
        return arrayList;
    }

    @Override // com.heytap.health.hrv.hrv.HrvBaseFragment
    public void U0() {
        CommonMarkerView commonMarkerView = new CommonMarkerView(H0().getContext(), new c());
        H0().setMarker(commonMarkerView);
        commonMarkerView.setChartView(H0());
        t1(new HrvChartTouchListener(this, H0(), H0().getViewPortHandler().getMatrixTouch(), 3.0f, HealthFrgType.WEEK));
        HrvChart hrvChartH0 = H0();
        hrvChartH0.initLifecycle(this);
        H0().setOnTouchListener((ChartTouchListener) M0());
        hrvChartH0.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.zk9
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d2) {
                return HrvWeekFragment.Z1(this.a, i, d2);
            }
        });
        hrvChartH0.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.al9
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d2) {
                return HrvWeekFragment.h2(i, d2);
            }
        });
        hrvChartH0.getXAxis().setYOffset(8.0f);
        hrvChartH0.setRightYAxisValueOffsets(-5.0f, 5.0f);
        hrvChartH0.setShowYAxisStartLine(true);
        hrvChartH0.setDrawZeroGridLine(true);
        hrvChartH0.setDrawMode(true, false);
        hrvChartH0.setNeedChangeMonthBar(false);
        hrvChartH0.setUseDefaultLabelPosition(true);
        hrvChartH0.enableSkipBarWidthOffset();
        hrvChartH0.getXAxis().setLabelCount(7, false);
        hrvChartH0.setXAxisTimeUnit(TimeUnit.DAY);
        hrvChartH0.getXAxis().setGranularity(1.0f);
        hrvChartH0.getAxisRight().setAxisMinimum(2.0f);
        hrvChartH0.getAxisRight().setAxisMaximum(10.0f);
        hrvChartH0.setOffsets(0.0f, 55.0f, 27.0f, 30.0f);
        hrvChartH0.customOffsetsEnabled(true, true, true, true);
        hrvChartH0.setBarWidth2(0.47619048f);
        H0().setOnChartGestureListener(new b());
    }

    public final void Y1() {
        HrvSameViewModel hrvSameViewModel;
        n2(getChartLowestVisibleTime(), getChartHighestVisibleTime());
        if (getGluChartDataBean() != null) {
            HrvSameViewModel hrvSameViewModel2 = this.sameViewModel;
            zh9 zh9Var = null;
            if (hrvSameViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sameViewModel");
                hrvSameViewModel = null;
            } else {
                hrvSameViewModel = hrvSameViewModel2;
            }
            long chartLowestVisibleTime = getChartLowestVisibleTime();
            long chartHighestVisibleTime = getChartHighestVisibleTime();
            mi9 gluChartDataBean = getGluChartDataBean();
            Intrinsics.checkNotNull(gluChartDataBean);
            xk9 xk9VarO = hrvSameViewModel.o(chartLowestVisibleTime, chartHighestVisibleTime, gluChartDataBean.f(), HealthFrgType.WEEK, getHrvDataType());
            k1(xk9VarO, true);
            zh9 zh9Var2 = this.hrvAnalyzeCard;
            if (zh9Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hrvAnalyzeCard");
            } else {
                zh9Var = zh9Var2;
            }
            zh9Var.q(xk9VarO.getHrvAnalyzeDataBean());
        }
    }

    @Override // com.heytap.health.hrv.hrv.HrvBaseFragment
    public void i1(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        LocalDateTime localDateTimeAtStartOfDay = date.with((TemporalAdjuster) DayOfWeek.MONDAY).atStartOfDay();
        wv8 wv8Var = wv8.a;
        s1(localDateTimeAtStartOfDay.atZone(wv8Var.c()).toInstant().toEpochMilli());
        r1(LocalDateTime.ofInstant(Instant.ofEpochMilli(getChartLowestVisibleTime()), wv8Var.c()).toLocalDate().atStartOfDay().plusDays(7L).atZone(wv8Var.c()).toInstant().toEpochMilli() - 1000);
        H0().moveToDataX((H0().getXAxisTimeUnit().timeStampToUnitDouble(getChartLowestVisibleTime()) - H0().getExtraXAxisSpace()) - (H0().getBarWidth() / 2));
        f2b.c("HrvWeekFragment", "onClickDateCallBack:Lowest:" + wv8Var.x(getChartLowestVisibleTime(), "yyyy/MM/dd HH:mm:ss") + "Highest:" + wv8Var.x(getChartHighestVisibleTime(), "yyyy/MM/dd HH:mm:ss"));
        Y1();
    }

    @Override // com.heytap.health.hrv.hrv.HrvBaseFragment, com.heytap.health.base.base.BaseFragment
    public void initData() {
        R0().setVisibility(0);
        H0().setVisibility(4);
        o1(SlicePageUtil.CHART_DETAILS_START_TIME);
        n1(System.currentTimeMillis());
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.viewModel = (HrvWeekViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(HrvWeekViewModel.class);
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
        this.sameViewModel = (HrvSameViewModel) new ViewModelProvider(fragmentActivityRequireActivity2).get(HrvSameViewModel.class);
        FragmentActivity fragmentActivityRequireActivity3 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity3, "requireActivity(...)");
        HrvSharedDayStatViewModel hrvSharedDayStatViewModel = (HrvSharedDayStatViewModel) new ViewModelProvider(fragmentActivityRequireActivity3).get(HrvSharedDayStatViewModel.class);
        HrvWeekViewModel hrvWeekViewModel = null;
        if (S0().ya()) {
            FamilyMoreDataDetailConfigBean familyDetailConfig = S0().getFamilyDetailConfig();
            hrvSharedDayStatViewModel.r(familyDetailConfig != null ? familyDetailConfig.getSsoid() : null);
        }
        HrvWeekViewModel hrvWeekViewModel2 = this.viewModel;
        if (hrvWeekViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            hrvWeekViewModel2 = null;
        }
        hrvWeekViewModel2.s().observe(requireActivity(), new d(new Function1() { // from class: com.oplus.aiunit.vision.yk9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HrvWeekFragment.m2(this.i, (mi9) obj);
            }
        }));
        HrvWeekViewModel hrvWeekViewModel3 = this.viewModel;
        if (hrvWeekViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            hrvWeekViewModel = hrvWeekViewModel3;
        }
        hrvWeekViewModel.r(S0().ua(), getHrvDataType(), hrvSharedDayStatViewModel);
    }

    @Override // com.heytap.health.hrv.hrv.HrvBaseFragment
    @NotNull
    public String y0(float moveToXvalue) {
        long xStart = (long) ((moveToXvalue + H0().getXStart() + H0().getBarWidth() + H0().getExtraXAxisSpace()) * H0().getXAxisTimeUnit().getUnit());
        Instant instantOfEpochMilli = Instant.ofEpochMilli(xStart);
        wv8 wv8Var = wv8.a;
        long epochMilli = LocalDateTime.ofInstant(instantOfEpochMilli, wv8Var.c()).toLocalDate().atStartOfDay().plusDays(7L).atZone(wv8Var.c()).toInstant().toEpochMilli() - 1000;
        if (LocalDateTime.ofInstant(Instant.ofEpochMilli(xStart), wv8Var.c()).toLocalDate().getYear() == LocalDateTime.ofInstant(Instant.ofEpochMilli(System.currentTimeMillis()), wv8Var.c()).toLocalDate().getYear()) {
            return wv8Var.x(xStart, "MMM-dd") + "-" + wv8Var.x(epochMilli, "MMM-dd");
        }
        return wv8Var.x(xStart, "yyy-MMM-dd") + "-" + wv8Var.x(epochMilli, "yyy-MMM-dd");
    }
}
