package com.heytap.health.wrist_temperature.ui;

import android.text.format.DateFormat;
import android.view.View;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.heytap.databaseengine.model.wristtemperature.WristTemperatureStat;
import com.heytap.health.core.widget.charts.components.markerview.CommonMarkerView;
import com.heytap.health.core.widget.charts.data.TimeStampedCandleData;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter;
import com.heytap.health.wrist_temperature.R$string;
import com.heytap.health.wrist_temperature.ui.WristTemperatureHistoryMonthFragment;
import com.heytap.health.wrist_temperature.util.ChartType;
import com.heytap.health.wrist_temperature.view.WristHistoryChartTouchListener;
import com.oplus.aiunit.vision.a1o;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.iwp;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.z45;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjusters;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000e\u0018\u0000 \"2\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0015\u0010\u0003J\u001f\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u001e\u0010!\u001a\n \u001e*\u0004\u0018\u00010\u000e0\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006$"}, d2 = {"Lcom/heytap/health/wrist_temperature/ui/WristTemperatureHistoryMonthFragment;", "Lcom/heytap/health/wrist_temperature/ui/WristTemperatureHistoryBaseFragment;", "<init>", "()V", "Landroid/view/View;", "view", "", "initView", "(Landroid/view/View;)V", "", "Lcom/heytap/databaseengine/model/wristtemperature/WristTemperatureStat;", "dataList", "h3", "(Ljava/util/List;)V", "Ljava/time/LocalDate;", "A0", "()Ljava/time/LocalDate;", "B1", "Lcom/heytap/health/wrist_temperature/util/ChartType;", "B0", "()Lcom/heytap/health/wrist_temperature/util/ChartType;", "d3", "", "startTime", "endTime", "w2", "(JJ)V", "date", "s2", "(Ljava/time/LocalDate;)V", "kotlin.jvm.PlatformType", "Z", "Ljava/time/LocalDate;", "currentDate", "d0", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "wrist_temperature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class WristTemperatureHistoryMonthFragment extends WristTemperatureHistoryBaseFragment {

    /* renamed from: Z, reason: from kotlin metadata */
    public LocalDate currentDate = LocalDate.now();

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/heytap/health/wrist_temperature/ui/WristTemperatureHistoryMonthFragment$b", "Lcom/heytap/health/core/widget/charts/formatter/MarkerViewValueFormatter;", "Lcom/github/mikephil/charting/data/Entry;", "entry", "", "getTitleLabel", "(Lcom/github/mikephil/charting/data/Entry;)Ljava/lang/String;", "getContentLabel", "wrist_temperature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends MarkerViewValueFormatter {
        public b() {
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getContentLabel(Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            if (a1o.a.b()) {
                return iwp.INSTANCE.f(entry.getY(), WristTemperatureHistoryMonthFragment.this.getContext()) + WristTemperatureHistoryMonthFragment.this.getString(R$string.health_wrist_temperature_unit_f);
            }
            return iwp.INSTANCE.f(entry.getY(), WristTemperatureHistoryMonthFragment.this.getContext()) + WristTemperatureHistoryMonthFragment.this.getString(R$string.health_wrist_temperature_unit);
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getTitleLabel(Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            Object data = entry.getData();
            if (data instanceof TimeStampedData) {
                Object data2 = entry.getData();
                Intrinsics.checkNotNull(data2, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedData");
                String strD = op9.d(((TimeStampedData) data2).getTimestamp(), "yyyMMMdd");
                Intrinsics.checkNotNull(strD);
                return strD;
            }
            if (!(data instanceof TimeStampedCandleData)) {
                return "anything";
            }
            Object data3 = entry.getData();
            Intrinsics.checkNotNull(data3, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedCandleData");
            String strD2 = op9.d(((TimeStampedCandleData) data3).getTimestamp(), "yyyMMMdd");
            Intrinsics.checkNotNull(strD2);
            return strD2;
        }
    }

    public static final String m3(WristTemperatureHistoryMonthFragment wristTemperatureHistoryMonthFragment, int i, double d) {
        long unit = (long) (d * wristTemperatureHistoryMonthFragment.T0().getXAxisTimeUnit().getUnit());
        return i == 0 ? op9.d(unit, "d") : op9.b(unit, System.currentTimeMillis()) ? wristTemperatureHistoryMonthFragment.getString(com.heytap.health.base.R$string.lib_base_chart_today) : DateFormat.format("d", new Date(unit)).toString();
    }

    @Override // com.heytap.health.wrist_temperature.ui.WristTemperatureHistoryBaseFragment
    @NotNull
    public LocalDate A0() {
        LocalDate currentDate = this.currentDate;
        Intrinsics.checkNotNullExpressionValue(currentDate, "currentDate");
        return currentDate;
    }

    @Override // com.heytap.health.wrist_temperature.ui.WristTemperatureHistoryBaseFragment
    @NotNull
    public ChartType B0() {
        return ChartType.MONTH;
    }

    @Override // com.heytap.health.wrist_temperature.ui.WristTemperatureHistoryBaseFragment
    public void B1() {
        T0().getXAxis().setLabelCount(5, true);
        T0().setExtraSpace(0.5f);
        T0().setXAxisTimeUnit(TimeUnit.DAY);
        T0().setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.iyp
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return WristTemperatureHistoryMonthFragment.m3(this.a, i, d);
            }
        });
        CommonMarkerView commonMarkerView = new CommonMarkerView(T0().getContext(), new b());
        T0().setMarker(commonMarkerView);
        commonMarkerView.setChartView(T0());
        Y2(new WristHistoryChartTouchListener(this, T0(), T0().getViewPortHandler().getMatrixTouch(), 3.0f, 1, 0, 32, null));
        T0().setOnTouchListener((ChartTouchListener) o1());
    }

    @Override // com.heytap.health.wrist_temperature.ui.WristTemperatureHistoryBaseFragment
    public void d3() {
        f2b.o("WTMonthFragment", "mStartTime:" + getMStartTime() + " mEndTime:" + getMEndTime() + " mLastDataTime:" + getMLastDataTime());
        n1().x(V0(), getMStartTime(), getMEndTime());
    }

    @Override // com.heytap.health.wrist_temperature.ui.WristTemperatureHistoryBaseFragment
    public void h3(@NotNull List<WristTemperatureStat> dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        f2b.o("WTMonthFragment", "month updateChart list:" + dataList);
        T0().setTimeXAxisMinimum(getMStartTime());
        T0().setTimeXAxisMaximum(getMEndTime());
        T0().setVisibleXRange(31.0f, 31.0f);
        E2(dataList);
        T0().setEntryData(w0(dataList));
        T0().moveViewToX(g3(G0(getMLastDataTime())));
        w2(G0(getMLastDataTime()), F0(getMLastDataTime()));
    }

    @Override // com.heytap.health.wrist_temperature.ui.WristTemperatureHistoryBaseFragment, com.heytap.health.base.base.BaseFragment
    public void initView(@Nullable View view) {
        super.initView(view);
        w2(LocalDate.now().with(TemporalAdjusters.firstDayOfMonth()).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli(), LocalDate.now().with(TemporalAdjusters.lastDayOfMonth()).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli());
    }

    @Override // com.heytap.health.wrist_temperature.ui.WristTemperatureHistoryBaseFragment
    public void s2(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        long jG0 = G0(h2(z45.v(date)));
        long jF0 = F0(h2(z45.v(date)));
        T0().moveViewToX(g3(jG0));
        w2(jG0, jF0);
        t2(jG0, jF0);
    }

    @Override // com.heytap.health.wrist_temperature.ui.WristTemperatureHistoryBaseFragment
    public void w2(long startTime, long endTime) {
        LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(startTime), ZoneId.systemDefault()).toLocalDate();
        LocalDate localDate2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(endTime), ZoneId.systemDefault()).toLocalDate();
        this.currentDate = m2(startTime).toLocalDate();
        if (localDate.getDayOfMonth() == localDate.with(TemporalAdjusters.firstDayOfMonth()).getDayOfMonth()) {
            W0().setText(op9.d(startTime, "yyyyMMM"));
        } else if (localDate.getYear() != localDate2.getYear()) {
            String strD = op9.d(startTime, "yyyyMMMdd");
            Intrinsics.checkNotNullExpressionValue(strD, "localeDateFormat(...)");
            String strD2 = op9.d(endTime, "yyyyMMMdd");
            Intrinsics.checkNotNullExpressionValue(strD2, "localeDateFormat(...)");
            W0().setText(getResources().getString(R$string.health_wrist_temperature_format_date, strD, strD2));
        } else if (localDate.getMonth() != localDate2.getMonth()) {
            String strD3 = op9.d(startTime, "MMMd");
            Intrinsics.checkNotNullExpressionValue(strD3, "localeDateFormat(...)");
            String strD4 = op9.d(endTime, "MMMd");
            Intrinsics.checkNotNullExpressionValue(strD4, "localeDateFormat(...)");
            W0().setText(getResources().getString(R$string.health_wrist_temperature_format_date, strD3, strD4));
        } else {
            W0().setText(op9.d(startTime, "yyyyMMM"));
        }
        if (startTime <= getMStartTime()) {
            i1().setVisibility(8);
        } else {
            i1().setVisibility(0);
        }
        if (endTime >= F0(System.currentTimeMillis())) {
            f1().setVisibility(8);
        } else {
            f1().setVisibility(0);
        }
    }
}
