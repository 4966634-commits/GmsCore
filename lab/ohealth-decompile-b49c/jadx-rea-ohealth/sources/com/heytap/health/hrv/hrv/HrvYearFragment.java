package com.heytap.health.hrv.hrv;

import android.content.Context;
import android.text.format.DateFormat;
import androidx.camera.video.AudioStats;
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
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter;
import com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener;
import com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer;
import com.heytap.health.core.widget.charts.utils.SlicePageUtil;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.health.family.FamilyMoreDataDetailConfigBean;
import com.heytap.health.healthbase.util.HealthFrgType;
import com.heytap.health.hrv.R$string;
import com.heytap.health.hrv.hrv.HrvYearFragment;
import com.heytap.health.hrv.hrv.listener.HrvChartTouchListener;
import com.heytap.health.hrv.hrv.model.HrvSameViewModel;
import com.heytap.health.hrv.hrv.model.HrvSharedDayStatViewModel;
import com.heytap.health.hrv.hrv.model.HrvYearViewModel;
import com.heytap.health.hrv.hrv.util.HrvDataType;
import com.heytap.health.hrv.hrv.view.HrvChart;
import com.oplus.aiunit.vision.ai9;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ll9;
import com.oplus.aiunit.vision.mi9;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.ss8;
import com.oplus.aiunit.vision.wv8;
import com.oplus.aiunit.vision.zh9;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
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
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 *2\u00020\u0001:\u0001+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u001f\u0010\t\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\u0003J\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006,"}, d2 = {"Lcom/heytap/health/hrv/hrv/HrvYearFragment;", "Lcom/heytap/health/hrv/hrv/HrvBaseFragment;", "<init>", "()V", "", "Z1", "", "startTime", "endTime", "s2", "(JJ)V", "U0", "initData", "", "Lcom/oplus/aiunit/vision/ss8;", "G0", "()Ljava/util/List;", "Ljava/time/LocalDate;", "date", "i1", "(Ljava/time/LocalDate;)V", "", "moveToXvalue", "", "y0", "(F)Ljava/lang/String;", "Lcom/heytap/health/hrv/hrv/model/HrvYearViewModel;", "Z", "Lcom/heytap/health/hrv/hrv/model/HrvYearViewModel;", "viewModel", "Lcom/heytap/health/hrv/hrv/model/HrvSameViewModel;", "d0", "Lcom/heytap/health/hrv/hrv/model/HrvSameViewModel;", "sameViewModel", "Lcom/heytap/health/hrv/hrv/model/HrvSharedDayStatViewModel;", "e0", "Lcom/heytap/health/hrv/hrv/model/HrvSharedDayStatViewModel;", "sharedDayStatViewModel", "Lcom/oplus/aiunit/vision/zh9;", "f0", "Lcom/oplus/aiunit/vision/zh9;", "hrvAnalyzeCard", "g0", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class HrvYearFragment extends HrvBaseFragment {
    public static final int h0 = 8;

    /* renamed from: Z, reason: from kotlin metadata */
    public HrvYearViewModel viewModel;

    /* renamed from: d0, reason: from kotlin metadata */
    public HrvSameViewModel sameViewModel;

    /* renamed from: e0, reason: from kotlin metadata */
    public HrvSharedDayStatViewModel sharedDayStatViewModel;

    /* renamed from: f0, reason: from kotlin metadata */
    public zh9 hrvAnalyzeCard;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/hrv/hrv/HrvYearFragment$b", "Lcom/heytap/health/core/widget/charts/listener/SimpleChartGestureListener;", "Lcom/heytap/health/core/widget/charts/data/ChartScrollState;", "state", "", "onScrollStateChanged", "(Lcom/heytap/health/core/widget/charts/data/ChartScrollState;)V", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends SimpleChartGestureListener {
        public b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c() {
            pqc.a().a("moduleid", 4).a("position1", 2).a("element", "年视图").b();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d() {
            pqc.a().a("moduleid", 4).a("position1", 1).a("element", "年视图").b();
            return Unit.INSTANCE;
        }

        @Override // com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener
        public void onScrollStateChanged(ChartScrollState state) {
            Intrinsics.checkNotNullParameter(state, "state");
            if (!HrvYearFragment.this.getIsNotData() && state == ChartScrollState.IDLE) {
                int iRoundToInt = MathKt.roundToInt((float) (HrvYearFragment.this.H0().getLowestVisibleValueX() + HrvYearFragment.this.H0().getBarWidth() + HrvYearFragment.this.H0().getExtraXAxisSpace()));
                mi9 gluChartDataBean = HrvYearFragment.this.getGluChartDataBean();
                Intrinsics.checkNotNull(gluChartDataBean);
                Instant instantOfEpochMilli = Instant.ofEpochMilli(gluChartDataBean.e().get(iRoundToInt).getTimestamp());
                wv8 wv8Var = wv8.a;
                long epochMilli = LocalDateTime.ofInstant(instantOfEpochMilli, wv8Var.c()).toLocalDate().with(TemporalAdjusters.firstDayOfMonth()).atStartOfDay().atZone(wv8Var.c()).toInstant().toEpochMilli();
                long jA = ll9.INSTANCE.a(epochMilli);
                f2b.o("HrvYearFragment", "chart gesture startTime: " + ((Object) DateFormat.format("yyyy/MM/dd:HH:mm:ss", epochMilli)) + ",endTime: " + ((Object) DateFormat.format("yyyy/MM/dd:HH:mm:ss", jA)));
                if (HrvYearFragment.this.getChartLowestVisibleTime() == epochMilli && HrvYearFragment.this.getChartHighestVisibleTime() == jA) {
                    return;
                }
                if (HrvYearFragment.this.getChartLowestVisibleTime() > 0 && !HrvYearFragment.this.getClickChangeDate()) {
                    if (HrvYearFragment.this.getChartLowestVisibleTime() < epochMilli) {
                        HrvYearFragment.this.S0().ta(new Function0() { // from class: com.oplus.aiunit.vision.jl9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return HrvYearFragment.b.c();
                            }
                        });
                    } else if (HrvYearFragment.this.getChartLowestVisibleTime() > epochMilli) {
                        HrvYearFragment.this.S0().ta(new Function0() { // from class: com.oplus.aiunit.vision.kl9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return HrvYearFragment.b.d();
                            }
                        });
                    }
                }
                HrvYearFragment.this.u1(false);
                HrvYearFragment.this.s1(epochMilli);
                HrvYearFragment.this.r1(jA);
                HrvYearFragment.this.N1();
                HrvYearFragment.this.Z1();
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/heytap/health/hrv/hrv/HrvYearFragment$c", "Lcom/heytap/health/core/widget/charts/formatter/MarkerViewValueFormatter;", "Lcom/github/mikephil/charting/data/Entry;", "entry", "", "getTitleLabel", "(Lcom/github/mikephil/charting/data/Entry;)Ljava/lang/String;", "getContentLabel", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends MarkerViewValueFormatter {
        public c() {
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getContentLabel(Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            if ((entry.getData() instanceof TimeStampedCandleData) && HrvYearFragment.this.getContext() != null) {
                Object data = entry.getData();
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedCandleData");
                TimeStampedCandleData timeStampedCandleData = (TimeStampedCandleData) data;
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String string = HrvYearFragment.this.getString(R$string.health_hrv_charts_marker_content_format);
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
            Context context = HrvYearFragment.this.getContext();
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
                String strD = op9.d(((TimeStampedData) data2).getTimestamp(), "yyyMMM");
                Intrinsics.checkNotNull(strD);
                return strD;
            }
            if (!(data instanceof TimeStampedCandleData)) {
                return "anything";
            }
            Object data3 = entry.getData();
            Intrinsics.checkNotNull(data3, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedCandleData");
            String strD2 = op9.d(((TimeStampedCandleData) data3).getTimestamp(), "yyyMMM");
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
    public final void Z1() {
        HrvSameViewModel hrvSameViewModel;
        HrvYearViewModel hrvYearViewModel;
        HrvSharedDayStatViewModel hrvSharedDayStatViewModel;
        if (getGluChartDataBean() != null) {
            s2(getChartLowestVisibleTime(), getChartHighestVisibleTime());
        }
        if (getGluChartDataBean() != null) {
            HrvSameViewModel hrvSameViewModel2 = this.sameViewModel;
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
            k1(hrvSameViewModel.o(chartLowestVisibleTime, chartHighestVisibleTime, gluChartDataBean.f(), HealthFrgType.YEAR, getHrvDataType()), true);
            HrvYearViewModel hrvYearViewModel2 = this.viewModel;
            if (hrvYearViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                hrvYearViewModel = null;
            } else {
                hrvYearViewModel = hrvYearViewModel2;
            }
            long chartLowestVisibleTime2 = getChartLowestVisibleTime();
            long chartHighestVisibleTime2 = getChartHighestVisibleTime();
            HrvDataType hrvDataType = getHrvDataType();
            HrvSharedDayStatViewModel hrvSharedDayStatViewModel2 = this.sharedDayStatViewModel;
            if (hrvSharedDayStatViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sharedDayStatViewModel");
                hrvSharedDayStatViewModel = null;
            } else {
                hrvSharedDayStatViewModel = hrvSharedDayStatViewModel2;
            }
            hrvYearViewModel.u(chartLowestVisibleTime2, chartHighestVisibleTime2, hrvDataType, hrvSharedDayStatViewModel);
        }
    }

    public static final String h2(HrvYearFragment hrvYearFragment, int i, double d2) {
        int i2 = (int) d2;
        if (i2 < 0) {
            return "";
        }
        mi9 gluChartDataBean = hrvYearFragment.getGluChartDataBean();
        Intrinsics.checkNotNull(gluChartDataBean);
        if (gluChartDataBean.e().size() <= i2) {
            return "";
        }
        mi9 gluChartDataBean2 = hrvYearFragment.getGluChartDataBean();
        Intrinsics.checkNotNull(gluChartDataBean2);
        long timestamp = gluChartDataBean2.e().get(i2).getTimestamp();
        return i == 0 ? wv8.a.q(timestamp, "MMM") : c3d.h(LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), wv8.a.c()).toLocalDate().getMonthValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String m2(int i, double d2) {
        return String.valueOf((int) d2);
    }

    public static final Unit n2(HrvYearFragment hrvYearFragment, mi9 mi9Var) {
        hrvYearFragment.z1(mi9Var);
        hrvYearFragment.o1(mi9Var.getChartStartTime());
        hrvYearFragment.n1(mi9Var.getChartEndTime());
        hrvYearFragment.s1(mi9Var.getChartLowestVisibleTime());
        hrvYearFragment.r1(mi9Var.getChartHighestVisibleTime());
        hrvYearFragment.B1(mi9Var.getIsShowNullChart());
        hrvYearFragment.H0().setVisibility(0);
        HrvChart hrvChartH0 = hrvYearFragment.H0();
        hrvChartH0.setExtraXAxisSpace((1 - hrvChartH0.getBarWidth()) / 2);
        hrvChartH0.setXAxisMinimum(AudioStats.AUDIO_AMPLITUDE_NONE);
        hrvChartH0.setXAxisMaximum(mi9Var.e().size() - 1);
        hrvChartH0.setVisibleXRange(11.0f, 11.0f);
        hrvChartH0.moveToDataX((mi9Var.getValidLastDataIndex() - hrvChartH0.getExtraXAxisSpace()) - (hrvChartH0.getBarWidth() / r5));
        hrvChartH0.c(mi9Var.g(), mi9Var.getChartStartTime());
        hrvChartH0.setVisibility(0);
        BaseYAxisRenderer.LinePosition linePosition = BaseYAxisRenderer.LinePosition.CUSTOM_DP;
        hrvChartH0.setGridLineStartPos(linePosition, 0.0f);
        hrvChartH0.setGridLineEndPos(linePosition, 26.0f);
        hrvChartH0.setGridLinePos(new float[]{UIUtil.dip(hrvChartH0.getContext(), 0.0f), oth.e(hrvChartH0.getContext()) - UIUtil.dip(hrvChartH0.getContext(), 59.0f)});
        hrvYearFragment.R0().setVisibility(8);
        hrvYearFragment.Z1();
        return Unit.INSTANCE;
    }

    public static final Unit p2(HrvYearFragment hrvYearFragment, ai9 ai9Var) {
        zh9 zh9Var = hrvYearFragment.hrvAnalyzeCard;
        if (zh9Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hrvAnalyzeCard");
            zh9Var = null;
        }
        zh9Var.q(ai9Var);
        return Unit.INSTANCE;
    }

    private final void s2(long startTime, long endTime) {
        Instant instantOfEpochMilli = Instant.ofEpochMilli(startTime);
        wv8 wv8Var = wv8.a;
        if (LocalDateTime.ofInstant(instantOfEpochMilli, wv8Var.c()).toLocalDate().getYear() == LocalDateTime.ofInstant(Instant.ofEpochMilli(endTime), wv8Var.c()).toLocalDate().getYear()) {
            v1(startTime, endTime, wv8Var.x(startTime, "yyy"));
            return;
        }
        v1(startTime, endTime, wv8Var.x(startTime, "yyyMMM") + "-" + wv8Var.x(endTime, "yyyMMM"));
    }

    @Override // com.heytap.health.hrv.hrv.HrvBaseFragment
    @NotNull
    public List<ss8> G0() {
        this.hrvAnalyzeCard = new zh9(HealthFrgType.YEAR, getHrvDataType());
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
        t1(new HrvChartTouchListener(this, H0(), H0().getViewPortHandler().getMatrixTouch(), 3.0f, HealthFrgType.YEAR));
        HrvChart hrvChartH0 = H0();
        hrvChartH0.initLifecycle(this);
        H0().setOnTouchListener((ChartTouchListener) M0());
        hrvChartH0.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.hl9
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d2) {
                return HrvYearFragment.h2(this.a, i, d2);
            }
        });
        hrvChartH0.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.il9
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d2) {
                return HrvYearFragment.m2(i, d2);
            }
        });
        hrvChartH0.resetMaskColor();
        hrvChartH0.getXAxis().setYOffset(8.0f);
        hrvChartH0.setRightYAxisValueOffsets(-5.0f, 5.0f);
        hrvChartH0.setShowYAxisStartLine(true);
        hrvChartH0.setDrawZeroGridLine(true);
        hrvChartH0.setDrawMode(true, false);
        hrvChartH0.setNeedChangeMonthBar(false);
        hrvChartH0.setUseDefaultLabelPosition(true);
        hrvChartH0.enableSkipBarWidthOffset();
        hrvChartH0.getXAxis().setLabelCount(12, false);
        hrvChartH0.getXAxis().setGranularity(1.0f);
        hrvChartH0.getAxisRight().setAxisMinimum(2.0f);
        hrvChartH0.getAxisRight().setAxisMaximum(10.0f);
        hrvChartH0.setOffsets(0.0f, 55.0f, 27.0f, 30.0f);
        hrvChartH0.customOffsetsEnabled(true, true, true, true);
        hrvChartH0.setBarWidth2(0.5416667f);
        H0().setOnChartGestureListener(new b());
    }

    @Override // com.heytap.health.hrv.hrv.HrvBaseFragment
    public void i1(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        LocalDateTime localDateTimeAtStartOfDay = date.atStartOfDay();
        wv8 wv8Var = wv8.a;
        s1(wv8Var.u(localDateTimeAtStartOfDay.atZone(wv8Var.c()).toInstant().toEpochMilli()));
        r1(ll9.INSTANCE.a(getChartLowestVisibleTime()));
        int iE = wv8Var.e(wv8Var.i(getBorderStartTime()), wv8Var.i(getChartLowestVisibleTime()));
        H0().moveToDataX((iE - H0().getExtraXAxisSpace()) - (H0().getBarWidth() / 2));
        f2b.o("HrvYearFragment", "onClickDateCallBack:Lowest:" + wv8Var.x(getChartLowestVisibleTime(), "yyyy/MM/dd HH:mm:ss") + "Highest:" + wv8Var.x(getChartHighestVisibleTime(), "yyyy/MM/dd HH:mm:ss") + "index:" + iE);
        Z1();
    }

    @Override // com.heytap.health.hrv.hrv.HrvBaseFragment, com.heytap.health.base.base.BaseFragment
    public void initData() {
        HrvYearViewModel hrvYearViewModel;
        T0().setVisibility(8);
        R0().setVisibility(0);
        H0().setVisibility(4);
        o1(SlicePageUtil.CHART_DETAILS_START_TIME);
        n1(System.currentTimeMillis());
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.viewModel = (HrvYearViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(HrvYearViewModel.class);
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
        this.sameViewModel = (HrvSameViewModel) new ViewModelProvider(fragmentActivityRequireActivity2).get(HrvSameViewModel.class);
        FragmentActivity fragmentActivityRequireActivity3 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity3, "requireActivity(...)");
        this.sharedDayStatViewModel = (HrvSharedDayStatViewModel) new ViewModelProvider(fragmentActivityRequireActivity3).get(HrvSharedDayStatViewModel.class);
        if (S0().ya()) {
            FamilyMoreDataDetailConfigBean familyDetailConfig = S0().getFamilyDetailConfig();
            String ssoid = familyDetailConfig != null ? familyDetailConfig.getSsoid() : null;
            HrvYearViewModel hrvYearViewModel2 = this.viewModel;
            if (hrvYearViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                hrvYearViewModel2 = null;
            }
            hrvYearViewModel2.A(ssoid);
            HrvSharedDayStatViewModel hrvSharedDayStatViewModel = this.sharedDayStatViewModel;
            if (hrvSharedDayStatViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sharedDayStatViewModel");
                hrvSharedDayStatViewModel = null;
            }
            hrvSharedDayStatViewModel.r(ssoid);
        }
        HrvYearViewModel hrvYearViewModel3 = this.viewModel;
        if (hrvYearViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            hrvYearViewModel3 = null;
        }
        hrvYearViewModel3.v().observe(requireActivity(), new d(new Function1() { // from class: com.oplus.aiunit.vision.fl9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HrvYearFragment.n2(this.i, (mi9) obj);
            }
        }));
        HrvYearViewModel hrvYearViewModel4 = this.viewModel;
        if (hrvYearViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            hrvYearViewModel4 = null;
        }
        hrvYearViewModel4.x().observe(requireActivity(), new d(new Function1() { // from class: com.oplus.aiunit.vision.gl9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HrvYearFragment.p2(this.i, (ai9) obj);
            }
        }));
        HrvYearViewModel hrvYearViewModel5 = this.viewModel;
        if (hrvYearViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            hrvYearViewModel = null;
        } else {
            hrvYearViewModel = hrvYearViewModel5;
        }
        hrvYearViewModel.t(SlicePageUtil.CHART_DETAILS_START_TIME, System.currentTimeMillis(), S0().ua(), getHrvDataType());
    }

    @Override // com.heytap.health.hrv.hrv.HrvBaseFragment
    @NotNull
    public String y0(float moveToXvalue) {
        if (getGluChartDataBean() == null) {
            return "";
        }
        int iRoundToInt = MathKt.roundToInt(moveToXvalue + (H0().getBarWidth() / 2) + H0().getExtraXAxisSpace());
        mi9 gluChartDataBean = getGluChartDataBean();
        Intrinsics.checkNotNull(gluChartDataBean);
        if (gluChartDataBean.e().size() <= iRoundToInt) {
            return "";
        }
        mi9 gluChartDataBean2 = getGluChartDataBean();
        Intrinsics.checkNotNull(gluChartDataBean2);
        return wv8.a.x(gluChartDataBean2.e().get(iRoundToInt).getTimestamp(), "yyy");
    }
}
