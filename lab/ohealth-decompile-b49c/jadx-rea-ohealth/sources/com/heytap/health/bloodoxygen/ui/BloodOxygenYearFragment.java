package com.heytap.health.bloodoxygen.ui;

import android.text.format.DateFormat;
import android.view.View;
import android.widget.LinearLayout;
import androidx.camera.video.AudioStats;
import com.github.mikephil.charting.data.Entry;
import com.heytap.databaseengine.model.bloodoxygensaturation.BloodOxygenSaturationDataStat;
import com.heytap.health.bloodoxygen.ui.BloodOxygenYearFragment;
import com.heytap.health.core.widget.charts.components.markerview.CommonMarkerView;
import com.heytap.health.core.widget.charts.data.ChartScrollState;
import com.heytap.health.core.widget.charts.data.HealthCandleEntry;
import com.heytap.health.core.widget.charts.data.HeartRateData;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.i55;
import com.oplus.aiunit.vision.ny0;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.oy0;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u000f\u0010\tJ\u0019\u0010\u0012\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0014¢\u0006\u0004\b\u001f\u0010\u001eJ\u000f\u0010 \u001a\u00020\u0007H\u0016¢\u0006\u0004\b \u0010\u0003J\u000f\u0010!\u001a\u00020\u0018H\u0016¢\u0006\u0004\b!\u0010\"R\u001c\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/heytap/health/bloodoxygen/ui/BloodOxygenYearFragment;", "Lcom/heytap/health/bloodoxygen/ui/BloodOxygenHistoryBaseFragment;", "<init>", "()V", "", "Lcom/heytap/health/core/widget/charts/data/HeartRateData;", "dataList", "", "b3", "(Ljava/util/List;)V", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;)V", "Lcom/heytap/databaseengine/model/bloodoxygensaturation/BloodOxygenSaturationDataStat;", "Y1", "Lcom/heytap/health/core/widget/charts/data/ChartScrollState;", "state", "Z1", "(Lcom/heytap/health/core/widget/charts/data/ChartScrollState;)V", "Ljava/time/LocalDate;", "W0", "()Ljava/time/LocalDate;", "Lkotlin/Pair;", "", "U0", "()Lkotlin/Pair;", "", "time", "k1", "(J)J", "j1", "S2", "M0", "()I", "e0", "Ljava/util/List;", "rateData", "blood_oxygen_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class BloodOxygenYearFragment extends BloodOxygenHistoryBaseFragment {

    /* renamed from: e0, reason: from kotlin metadata */
    @NotNull
    public List<? extends HeartRateData> rateData;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/heytap/health/bloodoxygen/ui/BloodOxygenYearFragment$a", "Lcom/heytap/health/core/widget/charts/formatter/MarkerViewValueFormatter;", "Lcom/github/mikephil/charting/data/Entry;", "entry", "", "getTitleLabel", "(Lcom/github/mikephil/charting/data/Entry;)Ljava/lang/String;", "getContentLabel", "blood_oxygen_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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
            return op9.d(((HeartRateData) data).getTimestamp(), "yyyMMM");
        }
    }

    public BloodOxygenYearFragment() {
        J2("BloodOxygenHistory-Year");
        this.rateData = new ArrayList();
    }

    public static final String a3(BloodOxygenYearFragment bloodOxygenYearFragment, int i, double d) {
        int iRoundToInt = MathKt.roundToInt(d);
        oy0.a(bloodOxygenYearFragment.getTAG(), "setXAxisValueFormatter visibleIndex=" + i + " value=" + d + " index=" + iRoundToInt);
        if (iRoundToInt < 0 || bloodOxygenYearFragment.rateData.size() <= iRoundToInt) {
            return "";
        }
        long timestamp = bloodOxygenYearFragment.rateData.get(iRoundToInt).getTimestamp();
        return i == 0 ? op9.d(timestamp, "MMM") : c3d.h(ny0.INSTANCE.e(timestamp).getMonthValue());
    }

    private final void b3(List<? extends HeartRateData> dataList) {
        List<HeartRateData> mutableList = CollectionsKt.toMutableList((Collection) dataList);
        if (mutableList.isEmpty()) {
            mutableList.add(new HeartRateData(getChartEndTime(), 0, 0));
        } else {
            oy0.c(getTAG(), "year fill data startTime:" + i55.a(getChartStartTime(), "yyyy-MM-dd HH:mm:ss"));
            oy0.c(getTAG(), "year fill data endTime:" + i55.a(getChartEndTime(), "yyyy-MM-dd HH:mm:ss"));
            T0().setMarker(getMarkerView());
        }
        List<HeartRateData> listV = n1().v(getChartStartTime(), getChartEndTime(), mutableList);
        Intrinsics.checkNotNullExpressionValue(listV, "insertEmptyData(...)");
        ArrayList arrayList = new ArrayList();
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        int size = listV.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            HeartRateData heartRateData = listV.get(i2);
            arrayList.add(new HealthCandleEntry(i2, heartRateData.getMinimum(), heartRateData.getMaximum(), heartRateData));
            LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(a1()), zoneIdSystemDefault).toLocalDate();
            LocalDate localDate2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(heartRateData.getTimestamp()), zoneIdSystemDefault).toLocalDate();
            if (localDate.getYear() == localDate2.getYear() && localDate.getMonth() == localDate2.getMonth()) {
                i = i2;
            }
        }
        this.rateData = listV;
        T0().setXAxisMinimum(AudioStats.AUDIO_AMPLITUDE_NONE);
        T0().setEntryList(arrayList);
        T0().setXAxisMaximum(listV.size() - 1);
        T0().setVisibleXRange(11.0f, 11.0f);
        T0().setYAxisLabel(o1(a1(), Z0()));
        double barWidth = i - T0().getBarWidth();
        f2b.c(getTAG(), "moveX:" + barWidth + " ,validLastDataIndex:" + i + " ,barWidth:" + T0().getBarWidth());
        T0().moveToDataX(barWidth);
        T0().setVisibility(0);
        LinearLayout linearLayoutE1 = getMLoadingLayout();
        Intrinsics.checkNotNull(linearLayoutE1);
        linearLayoutE1.setVisibility(8);
    }

    @Override // com.heytap.health.bloodoxygen.ui.BloodOxygenHistoryBaseFragment
    public int M0() {
        return 2;
    }

    @Override // com.heytap.health.bloodoxygen.ui.BloodOxygenHistoryBaseFragment
    public void S2() {
        int selectedIndex = T0().getSelectedIndex();
        if (selectedIndex >= 0 && selectedIndex >= 0 && selectedIndex < this.rateData.size()) {
            HeartRateData heartRateData = this.rateData.get(selectedIndex);
            oy0.c(getTAG(), "updateRangeValueVisible: selectedIndex=" + selectedIndex + " min=" + heartRateData.getMinimum() + " max=" + heartRateData.getMaximum());
            if (heartRateData.getMaximum() == 0 && heartRateData.getMinimum() == 0) {
                T0().setSelectedIndex(-1);
            }
        }
        super.S2();
    }

    @Override // com.heytap.health.bloodoxygen.ui.BloodOxygenHistoryBaseFragment
    @NotNull
    public Pair<Integer, Integer> U0() {
        int monthValue = W0().getMonthValue();
        int i = monthValue == 1 ? -12 : -monthValue;
        int i2 = monthValue == 1 ? 12 : 13 - monthValue;
        oy0.a(getTAG(), "getChangeDateOffset startMonth=" + monthValue + "; startOffset=" + i + "; endOffset=" + i2 + "; ");
        return TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2));
    }

    @Override // com.heytap.health.bloodoxygen.ui.BloodOxygenHistoryBaseFragment
    @NotNull
    public LocalDate W0() {
        int highestVisibleValueX = ((int) T0().getHighestVisibleValueX()) - 11;
        return ny0.INSTANCE.e((highestVisibleValueX < 0 || highestVisibleValueX >= this.rateData.size()) ? k1(getChartEndTime()) : this.rateData.get(highestVisibleValueX).getTimestamp());
    }

    @Override // com.heytap.health.bloodoxygen.ui.BloodOxygenHistoryBaseFragment
    public void Y1(@Nullable List<? extends BloodOxygenSaturationDataStat> dataList) {
        if (dataList == null || dataList.size() <= 0) {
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
        long timestamp = this.rateData.get(Math.round(((float) T0().getLowestVisibleValueX()) + T0().getBarWidth())).getTimestamp();
        ny0.Companion companion = ny0.INSTANCE;
        LocalDate localDateWith = companion.e(timestamp).with(TemporalAdjusters.firstDayOfMonth());
        Intrinsics.checkNotNullExpressionValue(localDateWith, "with(...)");
        long jG = companion.g(localDateWith);
        LocalDate localDatePlusYears = companion.e(jG).plusYears(1L);
        Intrinsics.checkNotNullExpressionValue(localDatePlusYears, "plusYears(...)");
        long jG2 = companion.g(localDatePlusYears) - 1000;
        oy0.c(getTAG(), "chart gesture startTime: " + ((Object) DateFormat.format("yyyy/MM/dd:HH:mm:ss", jG)) + ",endTime: " + ((Object) DateFormat.format("yyyy/MM/dd:HH:mm:ss", jG2)));
        if (getLastStartTime() == jG && getLastEndTime() == jG2) {
            return;
        }
        E2(jG);
        B2(jG2);
        long jMin = Math.min(jG2, companion.b());
        T0().setYAxisLabel(o1(jG, jMin));
        U1(jG, jMin);
        T2(jG, jG2);
    }

    @Override // com.heytap.health.bloodoxygen.ui.BloodOxygenHistoryBaseFragment, com.heytap.health.base.base.BaseFragment
    public void initView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.initView(view);
        T0().setRadius(2.0f);
        T0().enableFormatXLabelFromLowX();
        H2(new CommonMarkerView(T0().getContext(), new a()));
        CommonMarkerView commonMarkerViewF1 = getMarkerView();
        Intrinsics.checkNotNull(commonMarkerViewF1);
        commonMarkerViewF1.setOffsetTop(UIUtil.dip(requireActivity(), 20.0f));
        T0().setBarWidth(0.5473684f);
        T0().setRightOffset(40.5f);
        T0().setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.rt1
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return BloodOxygenYearFragment.a3(this.a, i, d);
            }
        });
        T0().getXAxis().setLabelCount(12);
        T0().getXAxis().setGranularity(1.0f);
    }

    @Override // com.heytap.health.bloodoxygen.ui.BloodOxygenHistoryBaseFragment
    public long j1(long time) {
        ny0.Companion companion = ny0.INSTANCE;
        LocalDate localDatePlusDays = companion.e(time).with(TemporalAdjusters.lastDayOfYear()).plusDays(1L);
        Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
        return companion.g(localDatePlusDays) - 1000;
    }

    @Override // com.heytap.health.bloodoxygen.ui.BloodOxygenHistoryBaseFragment
    public long k1(long time) {
        ny0.Companion companion = ny0.INSTANCE;
        LocalDate localDateWith = companion.e(time).with(TemporalAdjusters.firstDayOfYear());
        Intrinsics.checkNotNullExpressionValue(localDateWith, "with(...)");
        return companion.g(localDateWith);
    }
}
