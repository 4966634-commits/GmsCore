package com.heytap.health.hrv.hrv;

import android.content.Context;
import android.text.format.DateFormat;
import android.view.MotionEvent;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.github.mikephil.charting.data.CandleEntry;
import com.github.mikephil.charting.data.CombinedData;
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
import com.heytap.health.hrv.hrv.HrvMonthFragment;
import com.heytap.health.hrv.hrv.listener.HrvChartTouchListener;
import com.heytap.health.hrv.hrv.model.HrvMonthViewModel;
import com.heytap.health.hrv.hrv.model.HrvSameViewModel;
import com.heytap.health.hrv.hrv.model.HrvSharedDayStatViewModel;
import com.heytap.health.hrv.hrv.view.HrvChart;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.mi9;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.ss8;
import com.oplus.aiunit.vision.wv8;
import com.oplus.aiunit.vision.xk9;
import com.oplus.aiunit.vision.zh9;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjusters;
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
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 -2\u00020\u0001:\u0001.B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0003J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006/"}, d2 = {"Lcom/heytap/health/hrv/hrv/HrvMonthFragment;", "Lcom/heytap/health/hrv/hrv/HrvBaseFragment;", "<init>", "()V", "Landroid/view/MotionEvent;", "motionEvent", "", "p2", "(Landroid/view/MotionEvent;)V", "", "startTime", "endTime", "", "naturalMonth", "s2", "(JJZ)V", "Z1", "(Z)V", "U0", "initData", "", "Lcom/oplus/aiunit/vision/ss8;", "G0", "()Ljava/util/List;", "Ljava/time/LocalDate;", "date", "i1", "(Ljava/time/LocalDate;)V", "", "moveToXvalue", "", "y0", "(F)Ljava/lang/String;", "Lcom/heytap/health/hrv/hrv/model/HrvMonthViewModel;", "Z", "Lcom/heytap/health/hrv/hrv/model/HrvMonthViewModel;", "viewModel", "Lcom/heytap/health/hrv/hrv/model/HrvSameViewModel;", "d0", "Lcom/heytap/health/hrv/hrv/model/HrvSameViewModel;", "sameViewModel", "Lcom/oplus/aiunit/vision/zh9;", "e0", "Lcom/oplus/aiunit/vision/zh9;", "hrvAnalyzeCard", "f0", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class HrvMonthFragment extends HrvBaseFragment {
    public static final int g0 = 8;

    /* renamed from: Z, reason: from kotlin metadata */
    public HrvMonthViewModel viewModel;

    /* renamed from: d0, reason: from kotlin metadata */
    public HrvSameViewModel sameViewModel;

    /* renamed from: e0, reason: from kotlin metadata */
    public zh9 hrvAnalyzeCard;

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"com/heytap/health/hrv/hrv/HrvMonthFragment$b", "Lcom/heytap/health/core/widget/charts/listener/SimpleChartGestureListener;", "Lcom/heytap/health/core/widget/charts/data/ChartScrollState;", "state", "", "onScrollStateChanged", "(Lcom/heytap/health/core/widget/charts/data/ChartScrollState;)V", "Landroid/view/MotionEvent;", "motionEvent", "onChartSingleTapped", "(Landroid/view/MotionEvent;)V", "onChartLongPressed", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends SimpleChartGestureListener {
        public b() {
        }

        public static final Unit c() {
            pqc.a().a("moduleid", 4).a("position1", 2).a("element", "月视图").b();
            return Unit.INSTANCE;
        }

        public static final Unit d() {
            pqc.a().a("moduleid", 4).a("position1", 1).a("element", "月视图").b();
            return Unit.INSTANCE;
        }

        @Override // com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener, com.github.mikephil.charting.listener.OnChartGestureListener
        public void onChartLongPressed(MotionEvent motionEvent) {
            super.onChartLongPressed(motionEvent);
            if (motionEvent != null) {
                HrvMonthFragment.this.p2(motionEvent);
            }
        }

        @Override // com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener, com.github.mikephil.charting.listener.OnChartGestureListener
        public void onChartSingleTapped(MotionEvent motionEvent) {
            super.onChartSingleTapped(motionEvent);
            if (motionEvent != null) {
                HrvMonthFragment.this.p2(motionEvent);
            }
        }

        @Override // com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener
        public void onScrollStateChanged(ChartScrollState state) {
            boolean z;
            Intrinsics.checkNotNullParameter(state, "state");
            if (!HrvMonthFragment.this.getIsNotData() && state == ChartScrollState.IDLE) {
                long lowestVisibleValueX = (long) ((HrvMonthFragment.this.H0().getLowestVisibleValueX() + HrvMonthFragment.this.H0().getBarWidth() + HrvMonthFragment.this.H0().getExtraXAxisSpace()) * HrvMonthFragment.this.H0().getXAxisTimeUnit().getUnit());
                long highestVisibleValueX = (long) (HrvMonthFragment.this.H0().getHighestVisibleValueX() * HrvMonthFragment.this.H0().getXAxisTimeUnit().getUnit());
                Instant instantOfEpochMilli = Instant.ofEpochMilli(lowestVisibleValueX);
                wv8 wv8Var = wv8.a;
                long epochMilli = LocalDateTime.ofInstant(instantOfEpochMilli, wv8Var.c()).toLocalDate().atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
                long epochMilli2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(highestVisibleValueX), wv8Var.c()).toLocalDate().atStartOfDay().plusDays(1L).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() - 1000;
                f2b.o("HrvMonthFragment", "chart gesture startTime: " + ((Object) DateFormat.format("yyyy/MM/dd HH:mm:ss", epochMilli)) + ",endTime: " + ((Object) DateFormat.format("yyyy/MM/dd HH:mm:ss", epochMilli2)));
                if (wv8Var.v(epochMilli)) {
                    epochMilli2 = wv8Var.k(epochMilli);
                    z = true;
                } else {
                    z = false;
                }
                if (epochMilli == HrvMonthFragment.this.getChartLowestVisibleTime() && epochMilli2 == HrvMonthFragment.this.getChartHighestVisibleTime()) {
                    return;
                }
                if (HrvMonthFragment.this.getChartLowestVisibleTime() > 0 && !HrvMonthFragment.this.getClickChangeDate()) {
                    if (HrvMonthFragment.this.getChartLowestVisibleTime() < epochMilli) {
                        HrvMonthFragment.this.S0().ta(new Function0() { // from class: com.oplus.aiunit.vision.ak9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return HrvMonthFragment.b.c();
                            }
                        });
                    } else if (HrvMonthFragment.this.getChartLowestVisibleTime() > epochMilli) {
                        HrvMonthFragment.this.S0().ta(new Function0() { // from class: com.oplus.aiunit.vision.bk9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return HrvMonthFragment.b.d();
                            }
                        });
                    }
                }
                HrvMonthFragment.this.u1(false);
                HrvMonthFragment.this.s1(epochMilli);
                HrvMonthFragment.this.r1(epochMilli2);
                HrvMonthFragment.this.N1();
                HrvMonthFragment.this.Z1(z);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/heytap/health/hrv/hrv/HrvMonthFragment$c", "Lcom/heytap/health/core/widget/charts/formatter/MarkerViewValueFormatter;", "Lcom/github/mikephil/charting/data/Entry;", "entry", "", "getTitleLabel", "(Lcom/github/mikephil/charting/data/Entry;)Ljava/lang/String;", "getContentLabel", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends MarkerViewValueFormatter {
        public c() {
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getContentLabel(Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            if ((entry.getData() instanceof TimeStampedCandleData) && HrvMonthFragment.this.getContext() != null) {
                Object data = entry.getData();
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedCandleData");
                TimeStampedCandleData timeStampedCandleData = (TimeStampedCandleData) data;
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String string = HrvMonthFragment.this.getString(R$string.health_hrv_charts_marker_content_format);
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
            Context context = HrvMonthFragment.this.getContext();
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void Z1(boolean naturalMonth) {
        HrvSameViewModel hrvSameViewModel;
        s2(getChartLowestVisibleTime(), getChartHighestVisibleTime(), naturalMonth);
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
            xk9 xk9VarO = hrvSameViewModel.o(chartLowestVisibleTime, chartHighestVisibleTime, gluChartDataBean.f(), HealthFrgType.MONTH, getHrvDataType());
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

    public static final String h2(HrvMonthFragment hrvMonthFragment, HrvChart hrvChart, int i, double d2) {
        long unit = (long) (d2 * hrvMonthFragment.H0().getXAxisTimeUnit().getUnit());
        return i == 0 ? op9.d(unit, "MMMdd") : op9.b(unit, System.currentTimeMillis()) ? hrvChart.getContext().getString(com.heytap.health.base.R$string.lib_base_chart_today) : wv8.a.q(unit, "d");
    }

    public static final String m2(int i, double d2) {
        return String.valueOf((int) d2);
    }

    public static final Unit n2(HrvMonthFragment hrvMonthFragment, mi9 mi9Var) {
        boolean z;
        hrvMonthFragment.z1(mi9Var);
        hrvMonthFragment.o1(mi9Var.getChartStartTime());
        hrvMonthFragment.n1(mi9Var.getChartEndTime());
        hrvMonthFragment.s1(mi9Var.getChartLowestVisibleTime());
        hrvMonthFragment.B1(mi9Var.getIsShowNullChart());
        wv8 wv8Var = wv8.a;
        if (wv8Var.v(hrvMonthFragment.getChartLowestVisibleTime())) {
            hrvMonthFragment.r1(wv8Var.k(hrvMonthFragment.getChartLowestVisibleTime()));
            z = true;
        } else {
            hrvMonthFragment.r1(mi9Var.getChartHighestVisibleTime());
            z = false;
        }
        hrvMonthFragment.H0().setVisibility(0);
        HrvChart hrvChartH0 = hrvMonthFragment.H0();
        hrvChartH0.setExtraXAxisSpace((1 - hrvChartH0.getBarWidth()) / 2);
        hrvChartH0.setTimeXAxisMinimum(mi9Var.getChartStartTime());
        hrvChartH0.setTimeXAxisMaximum(mi9Var.getChartEndTime());
        hrvChartH0.setVisibleXRange(30.0f, 30.0f);
        hrvChartH0.moveToDataX((hrvMonthFragment.H0().getXAxisTimeUnit().timeStampToUnitDouble(mi9Var.getChartLowestVisibleTime()) - hrvChartH0.getExtraXAxisSpace()) - (hrvChartH0.getBarWidth() / r6));
        hrvChartH0.setEntryData(mi9Var.g(), mi9Var.e());
        hrvChartH0.setVisibility(0);
        BaseYAxisRenderer.LinePosition linePosition = BaseYAxisRenderer.LinePosition.CUSTOM_DP;
        hrvChartH0.setGridLineStartPos(linePosition, 0.0f);
        hrvChartH0.setGridLineEndPos(linePosition, 26.0f);
        hrvChartH0.setGridLinePos(new float[]{UIUtil.dip(hrvChartH0.getContext(), 0.0f), oth.e(hrvChartH0.getContext()) - UIUtil.dip(hrvChartH0.getContext(), 59.0f)});
        hrvMonthFragment.R0().setVisibility(8);
        hrvMonthFragment.Z1(z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void p2(MotionEvent motionEvent) {
        LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(getChartLowestVisibleTime()), ZoneId.systemDefault()).toLocalDate();
        if (localDate != null && localDate.getDayOfMonth() == 1 && H0().getData() != 0) {
            try {
                Entry entryForHighlight = ((CombinedData) H0().getData()).getEntryForHighlight(H0().getHighlightByTouchPoint(motionEvent.getX(), motionEvent.getY()));
                if ((entryForHighlight instanceof CandleEntry) && ((CandleEntry) entryForHighlight).getData() != null) {
                    Object data = ((CandleEntry) entryForHighlight).getData();
                    Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedCandleData");
                    if (LocalDateTime.ofInstant(Instant.ofEpochMilli(((TimeStampedCandleData) data).getTimestamp()), ZoneId.systemDefault()).toLocalDate().getMonthValue() != localDate.getMonthValue()) {
                        H0().setHighlightPerTapEnabled(false);
                        return;
                    }
                }
            } catch (Exception e) {
                f2b.g("HrvMonthFragment", "processChartHighlight error:" + e.getMessage());
            }
        }
        H0().setHighlightPerTapEnabled(true);
        H0().setHighlightPerDragEnabled(false);
    }

    private final void s2(long startTime, long endTime, boolean naturalMonth) {
        if (naturalMonth) {
            Instant instantOfEpochMilli = Instant.ofEpochMilli(startTime);
            wv8 wv8Var = wv8.a;
            v1(startTime, LocalDateTime.ofInstant(instantOfEpochMilli, wv8Var.c()).toLocalDate().plusDays(31L).atStartOfDay().atZone(wv8Var.c()).toInstant().toEpochMilli() - 1, wv8Var.x(startTime, "yyyMMM"));
            return;
        }
        Instant instantOfEpochMilli2 = Instant.ofEpochMilli(startTime);
        wv8 wv8Var2 = wv8.a;
        if (LocalDateTime.ofInstant(instantOfEpochMilli2, wv8Var2.c()).toLocalDate().getYear() == LocalDateTime.ofInstant(Instant.ofEpochMilli(System.currentTimeMillis()), wv8Var2.c()).toLocalDate().getYear()) {
            v1(startTime, endTime, wv8Var2.x(startTime, "MMM-dd") + "-" + wv8Var2.x(endTime, "MMM-dd"));
            return;
        }
        v1(startTime, endTime, wv8Var2.x(startTime, "yyy-MMM-dd") + "-" + wv8Var2.x(endTime, "yyy-MMM-dd"));
    }

    @Override // com.heytap.health.hrv.hrv.HrvBaseFragment
    @NotNull
    public List<ss8> G0() {
        this.hrvAnalyzeCard = new zh9(HealthFrgType.MONTH, getHrvDataType());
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
        t1(new HrvChartTouchListener(this, H0(), H0().getViewPortHandler().getMatrixTouch(), 3.0f, HealthFrgType.MONTH));
        final HrvChart hrvChartH0 = H0();
        hrvChartH0.initLifecycle(this);
        hrvChartH0.setOnTouchListener((ChartTouchListener) M0());
        hrvChartH0.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.yj9
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d2) {
                return HrvMonthFragment.h2(this.a, hrvChartH0, i, d2);
            }
        });
        hrvChartH0.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.zj9
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d2) {
                return HrvMonthFragment.m2(i, d2);
            }
        });
        hrvChartH0.getXAxis().setYOffset(8.0f);
        hrvChartH0.setRightYAxisValueOffsets(-5.0f, 5.0f);
        hrvChartH0.setShowYAxisStartLine(true);
        hrvChartH0.setDrawZeroGridLine(true);
        hrvChartH0.setDrawMode(true, false);
        hrvChartH0.setNeedChangeMonthBar(true);
        hrvChartH0.setUseDefaultLabelPosition(true);
        hrvChartH0.enableSkipBarWidthOffset();
        hrvChartH0.getXAxis().setLabelCount(5, true);
        H0().setExtraSpace(0.5f);
        hrvChartH0.setXAxisTimeUnit(TimeUnit.DAY);
        hrvChartH0.getAxisRight().setAxisMinimum(2.0f);
        hrvChartH0.getAxisRight().setAxisMaximum(10.0f);
        hrvChartH0.setOffsets(0.0f, 55.0f, 27.0f, 30.0f);
        hrvChartH0.customOffsetsEnabled(true, true, true, true);
        hrvChartH0.setBarWidth2(0.5f);
        H0().setOnChartGestureListener(new b());
    }

    @Override // com.heytap.health.hrv.hrv.HrvBaseFragment
    public void i1(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        LocalDateTime localDateTimeAtStartOfDay = date.with(TemporalAdjusters.firstDayOfMonth()).atStartOfDay();
        wv8 wv8Var = wv8.a;
        s1(localDateTimeAtStartOfDay.atZone(wv8Var.c()).toInstant().toEpochMilli());
        r1(date.plusMonths(1L).with(TemporalAdjusters.firstDayOfMonth()).atStartOfDay().atZone(wv8Var.c()).toInstant().toEpochMilli() - 1);
        H0().moveToDataX((H0().getXAxisTimeUnit().timeStampToUnitDouble(getChartLowestVisibleTime()) - H0().getExtraXAxisSpace()) - (H0().getBarWidth() / 2));
        f2b.o("HrvMonthFragment", "onClickDateCallBack:Lowest:" + wv8Var.x(getChartLowestVisibleTime(), "yyyy/MM/dd HH:mm:ss") + "Highest:" + wv8Var.x(getChartHighestVisibleTime(), "yyyy/MM/dd HH:mm:ss"));
        Z1(wv8Var.v(getChartLowestVisibleTime()));
    }

    @Override // com.heytap.health.hrv.hrv.HrvBaseFragment, com.heytap.health.base.base.BaseFragment
    public void initData() {
        R0().setVisibility(0);
        H0().setVisibility(4);
        o1(SlicePageUtil.CHART_DETAILS_START_TIME);
        n1(System.currentTimeMillis());
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.viewModel = (HrvMonthViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(HrvMonthViewModel.class);
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
        this.sameViewModel = (HrvSameViewModel) new ViewModelProvider(fragmentActivityRequireActivity2).get(HrvSameViewModel.class);
        FragmentActivity fragmentActivityRequireActivity3 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity3, "requireActivity(...)");
        HrvSharedDayStatViewModel hrvSharedDayStatViewModel = (HrvSharedDayStatViewModel) new ViewModelProvider(fragmentActivityRequireActivity3).get(HrvSharedDayStatViewModel.class);
        HrvMonthViewModel hrvMonthViewModel = null;
        if (S0().ya()) {
            FamilyMoreDataDetailConfigBean familyDetailConfig = S0().getFamilyDetailConfig();
            hrvSharedDayStatViewModel.r(familyDetailConfig != null ? familyDetailConfig.getSsoid() : null);
        }
        HrvMonthViewModel hrvMonthViewModel2 = this.viewModel;
        if (hrvMonthViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            hrvMonthViewModel2 = null;
        }
        hrvMonthViewModel2.s().observe(requireActivity(), new d(new Function1() { // from class: com.oplus.aiunit.vision.xj9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HrvMonthFragment.n2(this.i, (mi9) obj);
            }
        }));
        HrvMonthViewModel hrvMonthViewModel3 = this.viewModel;
        if (hrvMonthViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            hrvMonthViewModel = hrvMonthViewModel3;
        }
        hrvMonthViewModel.r(S0().ua(), getHrvDataType(), hrvSharedDayStatViewModel);
    }

    @Override // com.heytap.health.hrv.hrv.HrvBaseFragment
    @NotNull
    public String y0(float moveToXvalue) {
        return wv8.a.x((long) ((moveToXvalue + H0().getXStart() + H0().getBarWidth() + H0().getExtraXAxisSpace()) * H0().getXAxisTimeUnit().getUnit()), "yyyMMM");
    }
}
