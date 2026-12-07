package com.heytap.health.bloodoxygen.ui;

import android.text.format.DateFormat;
import android.view.View;
import android.widget.LinearLayout;
import com.github.mikephil.charting.data.Entry;
import com.heytap.databaseengine.model.bloodoxygensaturation.BloodOxygenSaturationDataStat;
import com.heytap.health.base.R$string;
import com.heytap.health.bloodoxygen.ui.BloodOxygenMonthFragment;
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
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00062\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0014¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010!\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020 0\tH\u0002¢\u0006\u0004\b!\u0010\rR0\u0010'\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020#0\"j\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020#`$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/heytap/health/bloodoxygen/ui/BloodOxygenMonthFragment;", "Lcom/heytap/health/bloodoxygen/ui/BloodOxygenHistoryBaseFragment;", "<init>", "()V", "Landroid/view/View;", "view", "", "initView", "(Landroid/view/View;)V", "", "Lcom/heytap/databaseengine/model/bloodoxygensaturation/BloodOxygenSaturationDataStat;", "dataList", "Y1", "(Ljava/util/List;)V", "Lkotlin/Pair;", "", "U0", "()Lkotlin/Pair;", "Lcom/heytap/health/core/widget/charts/data/ChartScrollState;", "state", "Z1", "(Lcom/heytap/health/core/widget/charts/data/ChartScrollState;)V", "", "time", "k1", "(J)J", "j1", "M0", "()I", "Ljava/time/LocalDate;", "W0", "()Ljava/time/LocalDate;", "Lcom/heytap/health/core/widget/charts/data/HeartRateData;", "b3", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "e0", "Ljava/util/HashMap;", "formatterStringArray", "blood_oxygen_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBloodOxygenMonthFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BloodOxygenMonthFragment.kt\ncom/heytap/health/bloodoxygen/ui/BloodOxygenMonthFragment\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,205:1\n382#2,7:206\n382#2,7:213\n*S KotlinDebug\n*F\n+ 1 BloodOxygenMonthFragment.kt\ncom/heytap/health/bloodoxygen/ui/BloodOxygenMonthFragment\n*L\n87#1:206,7\n91#1:213,7\n*E\n"})
/* loaded from: classes8.dex */
public final class BloodOxygenMonthFragment extends BloodOxygenHistoryBaseFragment {

    /* renamed from: e0, reason: from kotlin metadata */
    @NotNull
    public final HashMap<Integer, String> formatterStringArray;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/heytap/health/bloodoxygen/ui/BloodOxygenMonthFragment$a", "Lcom/heytap/health/core/widget/charts/formatter/MarkerViewValueFormatter;", "Lcom/github/mikephil/charting/data/Entry;", "entry", "", "getTitleLabel", "(Lcom/github/mikephil/charting/data/Entry;)Ljava/lang/String;", "getContentLabel", "blood_oxygen_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public BloodOxygenMonthFragment() {
        J2("BloodOxygenHistory-Month");
        this.formatterStringArray = new HashMap<>();
    }

    public static final String a3(BloodOxygenMonthFragment bloodOxygenMonthFragment, int i, double d) {
        long unit = (long) (d * bloodOxygenMonthFragment.T0().getXAxisTimeUnit().getUnit());
        LocalDate localDateE = ny0.INSTANCE.e(unit);
        if (i == 0) {
            return op9.d(unit, "d");
        }
        if (localDateE.toEpochDay() - LocalDate.now().toEpochDay() == 0) {
            HashMap<Integer, String> map = bloodOxygenMonthFragment.formatterStringArray;
            String string = map.get(0);
            if (string == null) {
                string = bloodOxygenMonthFragment.getString(R$string.lib_base_chart_today);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                map.put(0, string);
            }
            return string;
        }
        HashMap<Integer, String> map2 = bloodOxygenMonthFragment.formatterStringArray;
        Integer numValueOf = Integer.valueOf(localDateE.getDayOfMonth());
        String string2 = map2.get(numValueOf);
        if (string2 == null) {
            string2 = DateFormat.format("d", new Date(unit)).toString();
            map2.put(numValueOf, string2);
        }
        return string2;
    }

    @Override // com.heytap.health.bloodoxygen.ui.BloodOxygenHistoryBaseFragment
    public int M0() {
        return 1;
    }

    @Override // com.heytap.health.bloodoxygen.ui.BloodOxygenHistoryBaseFragment
    @NotNull
    public Pair<Integer, Integer> U0() {
        LocalDate localDateE = ny0.INSTANCE.e(T0().getLowestVisibleTime());
        int dayOfMonth = localDateE.getDayOfMonth();
        int iLengthOfMonth = localDateE.lengthOfMonth();
        int i = -localDateE.minusDays(1L).getDayOfMonth();
        int i2 = dayOfMonth == 1 ? iLengthOfMonth : (iLengthOfMonth - dayOfMonth) + 1;
        oy0.a(getTAG(), "getChangeDateOffset ; chartStartDay=" + dayOfMonth + "startOffset=" + i + "; endOffset=" + i2 + "; curLenOfMonth=" + iLengthOfMonth + ";");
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
        if (state == null || state == ChartScrollState.IDLE) {
            long lowestVisibleTime = T0().getLowestVisibleTime();
            ny0.Companion companion = ny0.INSTANCE;
            long jG = companion.g(companion.e(lowestVisibleTime));
            LocalDate localDatePlusDays = companion.e(jG).plusDays(31L);
            Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
            long jG2 = companion.g(localDatePlusDays) - 1000;
            oy0.c(getTAG(), "chart gesture state=" + state + "; startTime: " + ((Object) DateFormat.format("yyyy/MM/dd:HH:mm:ss", jG)) + ",endTime: " + ((Object) DateFormat.format("yyyy/MM/dd:HH:mm:ss", jG2)));
            E2(jG);
            B2(jG2);
            T0().setYAxisLabel(o1(jG, jG2));
            U1(jG, jG2);
            T2(jG, jG2);
        }
    }

    public final void b3(List<? extends HeartRateData> dataList) {
        E2(a1());
        oy0.c(getTAG(), "month fill data startTime:" + i55.a(getChartStartTime(), "yyyy-MM-dd HH:mm:ss"));
        oy0.c(getTAG(), "month fill data endTime:" + i55.a(getChartEndTime(), "yyyy-MM-dd HH:mm:ss"));
        T0().setXAxisMinimum(T0().getXAxisTimeUnit().timeStampToUnitDouble(getChartStartTime()));
        T0().setXAxisMaximum(T0().getXAxisTimeUnit().timeStampToUnitDouble(getChartEndTime()));
        T0().setMarker(getMarkerView());
        T0().setVisibleXRange(30.0f, 30.0f);
        T0().setHeartRateData(dataList);
        T0().moveToDataX(T0().getXAxisTimeUnit().timeStampToUnitDouble(a1()) - T0().getBarWidth());
        T0().setYAxisLabel(o1(a1(), Z0()));
        T0().setVisibility(0);
        LinearLayout linearLayoutE1 = getMLoadingLayout();
        Intrinsics.checkNotNull(linearLayoutE1);
        linearLayoutE1.setVisibility(8);
    }

    @Override // com.heytap.health.bloodoxygen.ui.BloodOxygenHistoryBaseFragment, com.heytap.health.base.base.BaseFragment
    public void initView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.initView(view);
        T0().setXAxisTimeUnit(TimeUnit.DAY);
        T0().setRadius(2.0f);
        T0().setNeedChangeMonthBar(true);
        T0().enableFormatXLabelFromLowX();
        H2(new CommonMarkerView(T0().getContext(), new a()));
        CommonMarkerView commonMarkerViewF1 = getMarkerView();
        Intrinsics.checkNotNull(commonMarkerViewF1);
        commonMarkerViewF1.setOffsetTop(UIUtil.dip(requireActivity(), 20.0f));
        T0().setBarWidth(0.5263158f);
        T0().setRightOffset(36.5f);
        T0().setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.ir1
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return BloodOxygenMonthFragment.a3(this.a, i, d);
            }
        });
        T0().setXAxisLabelCount(30);
        T0().getXAxis().setGranularity(3.0f);
    }

    @Override // com.heytap.health.bloodoxygen.ui.BloodOxygenHistoryBaseFragment
    public long j1(long time) {
        ny0.Companion companion = ny0.INSTANCE;
        LocalDate localDatePlusDays = companion.e(time).with(TemporalAdjusters.firstDayOfMonth()).plusDays(31L);
        Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
        return companion.g(localDatePlusDays) - 1000;
    }

    @Override // com.heytap.health.bloodoxygen.ui.BloodOxygenHistoryBaseFragment
    public long k1(long time) {
        ny0.Companion companion = ny0.INSTANCE;
        LocalDate localDateWith = companion.e(time).with(TemporalAdjusters.firstDayOfMonth());
        Intrinsics.checkNotNullExpressionValue(localDateWith, "with(...)");
        return companion.g(localDateWith);
    }
}
