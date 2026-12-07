package com.heytap.health.bloodoxygen.ui;

import android.text.format.DateFormat;
import android.view.View;
import android.widget.LinearLayout;
import com.github.mikephil.charting.data.Entry;
import com.heytap.databaseengine.model.bloodoxygensaturation.BloodOxygenSaturationDataStat;
import com.heytap.health.base.R$string;
import com.heytap.health.bloodoxygen.ui.BloodOxygenWeekFragment;
import com.heytap.health.core.widget.charts.components.markerview.CommonMarkerView;
import com.heytap.health.core.widget.charts.data.ChartScrollState;
import com.heytap.health.core.widget.charts.data.HeartRateData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.i55;
import com.oplus.aiunit.vision.ny0;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.oy0;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u00072\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0010\u0010\tJ\u0019\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001cH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001cH\u0014¢\u0006\u0004\b \u0010\u001fJ\u000f\u0010!\u001a\u00020\u0016H\u0016¢\u0006\u0004\b!\u0010\"R\u001c\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/heytap/health/bloodoxygen/ui/BloodOxygenWeekFragment;", "Lcom/heytap/health/bloodoxygen/ui/BloodOxygenHistoryBaseFragment;", "<init>", "()V", "", "Lcom/heytap/health/core/widget/charts/data/HeartRateData;", "chartDataList", "", "b3", "(Ljava/util/List;)V", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;)V", "Lcom/heytap/databaseengine/model/bloodoxygensaturation/BloodOxygenSaturationDataStat;", "dataList", "Y1", "Lcom/heytap/health/core/widget/charts/data/ChartScrollState;", "state", "Z1", "(Lcom/heytap/health/core/widget/charts/data/ChartScrollState;)V", "Lkotlin/Pair;", "", "U0", "()Lkotlin/Pair;", "Ljava/time/LocalDate;", "W0", "()Ljava/time/LocalDate;", "", "time", "k1", "(J)J", "j1", "M0", "()I", "", "", "e0", "[Ljava/lang/String;", "formatterStringArray", "blood_oxygen_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class BloodOxygenWeekFragment extends BloodOxygenHistoryBaseFragment {

    /* renamed from: e0, reason: from kotlin metadata */
    @NotNull
    public final String[] formatterStringArray;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/heytap/health/bloodoxygen/ui/BloodOxygenWeekFragment$a", "Lcom/heytap/health/core/widget/charts/formatter/MarkerViewValueFormatter;", "Lcom/github/mikephil/charting/data/Entry;", "entry", "", "getTitleLabel", "(Lcom/github/mikephil/charting/data/Entry;)Ljava/lang/String;", "getContentLabel", "blood_oxygen_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends MarkerViewValueFormatter {
        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getContentLabel(Entry entry) {
            if (entry == null || entry.getData() == null) {
                return null;
            }
            Object data = entry.getData();
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.HeartRateData");
            HeartRateData heartRateData = (HeartRateData) data;
            return (heartRateData.getMinimum() > 0 || heartRateData.getMaximum() > 0) ? heartRateData.getMinimum() == heartRateData.getMaximum() ? c3d.f(heartRateData.getMinimum()) : c3d.a(heartRateData.getMinimum(), heartRateData.getMaximum()) : "--";
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getTitleLabel(Entry entry) {
            if (entry == null || entry.getData() == null) {
                return null;
            }
            Object data = entry.getData();
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.HeartRateData");
            return op9.d(((HeartRateData) data).getTimestamp(), "yyyMMMd");
        }
    }

    public BloodOxygenWeekFragment() {
        J2("BloodOxygenHistory-Week");
        this.formatterStringArray = new String[8];
    }

    public static final String a3(BloodOxygenWeekFragment bloodOxygenWeekFragment, int i, double d) {
        if (i > 10) {
            return null;
        }
        long unit = (long) (d * bloodOxygenWeekFragment.T0().getXAxisTimeUnit().getUnit());
        boolean zB = op9.b(unit, System.currentTimeMillis());
        int value = zB ? 0 : ny0.INSTANCE.e(unit).getDayOfWeek().getValue();
        String str = bloodOxygenWeekFragment.formatterStringArray[value];
        if (str != null) {
            return str;
        }
        String string = zB ? bloodOxygenWeekFragment.getString(R$string.lib_base_chart_today) : op9.a(bloodOxygenWeekFragment.T0().getContext(), unit);
        bloodOxygenWeekFragment.formatterStringArray[value] = string;
        return string;
    }

    private final void b3(List<? extends HeartRateData> chartDataList) {
        oy0.c(getTAG(), "week fill data startTime:" + i55.a(getChartStartTime(), "yyyy-MM-dd HH:mm:ss"));
        oy0.c(getTAG(), "week fill data endTime:" + i55.a(getChartEndTime(), "yyyy-MM-dd HH:mm:ss"));
        T0().setXAxisMinimum(T0().getXAxisTimeUnit().timeStampToUnitDouble(getChartStartTime()));
        T0().setXAxisMaximum(T0().getXAxisTimeUnit().timeStampToUnitDouble(getChartEndTime()));
        T0().setMarker(getMarkerView());
        T0().setVisibleXRange(6.0f, 6.0f);
        T0().setHeartRateData(chartDataList);
        T0().moveToDataX(T0().getXAxisTimeUnit().timeStampToUnitDouble(a1()) - T0().getBarWidth());
        T0().setYAxisLabel(o1(a1(), Z0()));
        T0().setVisibility(0);
        LinearLayout linearLayoutE1 = getMLoadingLayout();
        Intrinsics.checkNotNull(linearLayoutE1);
        linearLayoutE1.setVisibility(8);
    }

    @Override // com.heytap.health.bloodoxygen.ui.BloodOxygenHistoryBaseFragment
    public int M0() {
        return 0;
    }

    @Override // com.heytap.health.bloodoxygen.ui.BloodOxygenHistoryBaseFragment
    @NotNull
    public Pair<Integer, Integer> U0() {
        int value = W0().getDayOfWeek().getValue();
        int i = value == 1 ? -7 : -(value - 1);
        int i2 = value == 1 ? 7 : 8 - value;
        oy0.a(getTAG(), "getChangeDateOffset startDayOfWeek=" + value + ";startOffset=" + i + "; endOffset=" + i2 + "; ");
        return TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2));
    }

    @Override // com.heytap.health.bloodoxygen.ui.BloodOxygenHistoryBaseFragment
    @NotNull
    public LocalDate W0() {
        return ny0.INSTANCE.e(T0().getLowestVisibleTime());
    }

    @Override // com.heytap.health.bloodoxygen.ui.BloodOxygenHistoryBaseFragment
    public void Y1(@Nullable List<? extends BloodOxygenSaturationDataStat> dataList) {
        if (dataList == null || dataList.isEmpty()) {
            b3(CollectionsKt.listOf(new HeartRateData(getChartEndTime() - 1000, 0, 0)));
            x2(true);
            return;
        }
        x2(false);
        ArrayList arrayList = new ArrayList(dataList.size());
        for (BloodOxygenSaturationDataStat bloodOxygenSaturationDataStat : dataList) {
            arrayList.add(new HeartRateData(h55.a(bloodOxygenSaturationDataStat.getDate()), bloodOxygenSaturationDataStat.getMinBloodOxygenSaturation(), bloodOxygenSaturationDataStat.getMaxBloodOxygenSaturation()));
        }
        b3(arrayList);
    }

    @Override // com.heytap.health.bloodoxygen.ui.BloodOxygenHistoryBaseFragment
    public void Z1(@Nullable ChartScrollState state) {
        ny0.Companion companion = ny0.INSTANCE;
        long jG = companion.g(companion.e(T0().getLowestVisibleTime()));
        LocalDate localDatePlusDays = companion.e(jG).plusDays(7L);
        Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
        long jG2 = companion.g(localDatePlusDays) - 1000;
        oy0.c(getTAG(), "chart gesture startTime: " + ((Object) DateFormat.format("yyyy/MM/dd:HH:mm:ss", jG)) + ",endTime: " + ((Object) DateFormat.format("yyyy/MM/dd:HH:mm:ss", jG2)));
        if (getLastStartTime() == jG && getLastEndTime() == jG2) {
            return;
        }
        E2(jG);
        B2(jG2);
        T0().setYAxisLabel(o1(jG, jG2));
        U1(jG, jG2);
        T2(jG, jG2);
    }

    @Override // com.heytap.health.bloodoxygen.ui.BloodOxygenHistoryBaseFragment, com.heytap.health.base.base.BaseFragment
    public void initView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.initView(view);
        T0().setXAxisTimeUnit(TimeUnit.DAY);
        T0().setRadius(2.0f);
        T0().enableFormatXLabelFromLowX();
        H2(new CommonMarkerView(T0().getContext(), new a()));
        CommonMarkerView commonMarkerViewF1 = getMarkerView();
        Intrinsics.checkNotNull(commonMarkerViewF1);
        commonMarkerViewF1.setOffsetTop(UIUtil.dip(requireActivity(), 20.0f));
        T0().setBarWidth(0.49122804f);
        T0().setRightOffset(44.0f);
        T0().setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.qt1
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return BloodOxygenWeekFragment.a3(this.a, i, d);
            }
        });
        T0().setXAxisLabelCount(7);
        T0().getXAxis().setGranularity(1.0f);
    }

    @Override // com.heytap.health.bloodoxygen.ui.BloodOxygenHistoryBaseFragment
    public long j1(long time) {
        ny0.Companion companion = ny0.INSTANCE;
        LocalDate localDatePlusDays = companion.e(time).plusDays(7 - r5.getDayOfWeek().getValue()).plusDays(1L);
        Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
        return companion.g(localDatePlusDays) - 1000;
    }

    @Override // com.heytap.health.bloodoxygen.ui.BloodOxygenHistoryBaseFragment
    public long k1(long time) {
        ny0.Companion companion = ny0.INSTANCE;
        LocalDate localDateMinusDays = companion.e(time).minusDays(companion.f(time).getDayOfWeek().getValue() - 1);
        Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
        return companion.g(localDateMinusDays);
    }
}
