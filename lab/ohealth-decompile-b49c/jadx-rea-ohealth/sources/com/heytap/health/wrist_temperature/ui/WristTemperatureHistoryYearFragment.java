package com.heytap.health.wrist_temperature.ui;

import android.view.View;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.heytap.databaseengine.model.wristtemperature.WristTemperatureStat;
import com.heytap.health.core.widget.charts.components.markerview.CommonMarkerView;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter;
import com.heytap.health.wrist_temperature.R$string;
import com.heytap.health.wrist_temperature.ui.WristTemperatureHistoryYearFragment;
import com.heytap.health.wrist_temperature.util.ChartType;
import com.heytap.health.wrist_temperature.view.WristHistoryChartTouchListener;
import com.oplus.aiunit.vision.a1o;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.i55;
import com.oplus.aiunit.vision.iwp;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.wv8;
import com.oplus.aiunit.vision.z45;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjusters;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\f\u0018\u0000 &2\u00020\u0001:\u0001'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0015\u0010\u0003J\u001f\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b \u0010!R\u001e\u0010%\u001a\n \"*\u0004\u0018\u00010\u000e0\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006("}, d2 = {"Lcom/heytap/health/wrist_temperature/ui/WristTemperatureHistoryYearFragment;", "Lcom/heytap/health/wrist_temperature/ui/WristTemperatureHistoryBaseFragment;", "<init>", "()V", "Landroid/view/View;", "view", "", "initView", "(Landroid/view/View;)V", "", "Lcom/heytap/databaseengine/model/wristtemperature/WristTemperatureStat;", "dataList", "h3", "(Ljava/util/List;)V", "Ljava/time/LocalDate;", "A0", "()Ljava/time/LocalDate;", "B1", "Lcom/heytap/health/wrist_temperature/util/ChartType;", "B0", "()Lcom/heytap/health/wrist_temperature/util/ChartType;", "d3", "", "startTime", "endTime", "w2", "(JJ)V", "time", "", "n3", "(J)F", "date", "s2", "(Ljava/time/LocalDate;)V", "kotlin.jvm.PlatformType", "Z", "Ljava/time/LocalDate;", "currentDate", "d0", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "wrist_temperature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class WristTemperatureHistoryYearFragment extends WristTemperatureHistoryBaseFragment {

    /* renamed from: Z, reason: from kotlin metadata */
    public LocalDate currentDate = m2(M0(System.currentTimeMillis())).toLocalDate();

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/heytap/health/wrist_temperature/ui/WristTemperatureHistoryYearFragment$b", "Lcom/heytap/health/core/widget/charts/formatter/MarkerViewValueFormatter;", "Lcom/github/mikephil/charting/data/Entry;", "entry", "", "getTitleLabel", "(Lcom/github/mikephil/charting/data/Entry;)Ljava/lang/String;", "getContentLabel", "wrist_temperature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends MarkerViewValueFormatter {
        public b() {
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getContentLabel(Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            if (a1o.a.b()) {
                return iwp.INSTANCE.f(entry.getY(), WristTemperatureHistoryYearFragment.this.getContext()) + WristTemperatureHistoryYearFragment.this.getString(R$string.health_wrist_temperature_unit_f);
            }
            return iwp.INSTANCE.f(entry.getY(), WristTemperatureHistoryYearFragment.this.getContext()) + WristTemperatureHistoryYearFragment.this.getString(R$string.health_wrist_temperature_unit);
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getTitleLabel(Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            if (!(entry.getData() instanceof WristTemperatureStat)) {
                return "anything";
            }
            wv8 wv8Var = wv8.a;
            Object data = entry.getData();
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.databaseengine.model.wristtemperature.WristTemperatureStat");
            String strD = op9.d(wv8Var.f(((WristTemperatureStat) data).getDate()), "yyyMMM");
            Intrinsics.checkNotNull(strD);
            return strD;
        }
    }

    public static final String m3(WristTemperatureHistoryYearFragment wristTemperatureHistoryYearFragment, int i, double d) {
        int i2 = (int) d;
        if (i2 < 0 || wristTemperatureHistoryYearFragment.U0().size() <= i2) {
            return "";
        }
        long jF = wv8.a.f(wristTemperatureHistoryYearFragment.U0().get(i2).getDate());
        return i == 0 ? op9.d(jF, "MMM") : c3d.h(LocalDateTime.ofInstant(Instant.ofEpochMilli(jF), ZoneId.systemDefault()).toLocalDate().getMonthValue());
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
        return ChartType.YEAR;
    }

    @Override // com.heytap.health.wrist_temperature.ui.WristTemperatureHistoryBaseFragment
    public void B1() {
        T0().getXAxis().setLabelCount(12);
        T0().setExtraSpace(0.5f);
        T0().setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.oyp
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return WristTemperatureHistoryYearFragment.m3(this.a, i, d);
            }
        });
        CommonMarkerView commonMarkerView = new CommonMarkerView(T0().getContext(), new b());
        T0().setMarker(commonMarkerView);
        commonMarkerView.setChartView(T0());
        Y2(new WristHistoryChartTouchListener(this, T0(), T0().getViewPortHandler().getMatrixTouch(), 3.0f, 2, 0, 32, null));
        T0().setOnTouchListener((ChartTouchListener) o1());
    }

    @Override // com.heytap.health.wrist_temperature.ui.WristTemperatureHistoryBaseFragment
    public void d3() {
        f2b.o("WTYearFragment", "mStartTime:" + getMStartTime() + " mEndTime:" + getMEndTime() + " mLastDataTime:" + getMLastDataTime());
        n1().y(V0(), getMStartTime(), getMEndTime());
    }

    @Override // com.heytap.health.wrist_temperature.ui.WristTemperatureHistoryBaseFragment
    public void h3(@NotNull List<WristTemperatureStat> dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        f2b.o("WTYearFragment", "year updateChart list:" + dataList);
        T0().setTimeXAxisMinimum(0L);
        T0().setXAxisMaximum((double) (dataList.size() + (-1)));
        T0().setVisibleXRange(12.0f, 12.0f);
        E2(dataList);
        T0().setEntryDataYeat(dataList);
        T0().moveViewToX(n3(M0(getMLastDataTime())));
        w2(M0(getMLastDataTime()), L0(getMLastDataTime()));
    }

    @Override // com.heytap.health.wrist_temperature.ui.WristTemperatureHistoryBaseFragment, com.heytap.health.base.base.BaseFragment
    public void initView(@Nullable View view) {
        super.initView(view);
        w2(LocalDate.now().with(TemporalAdjusters.firstDayOfYear()).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli(), LocalDate.now().with(TemporalAdjusters.lastDayOfYear()).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli());
    }

    public final float n3(long time) {
        List<WristTemperatureStat> listU0 = U0();
        if (listU0 != null && !listU0.isEmpty()) {
            int size = U0().size();
            for (int i = 0; i < size; i++) {
                if (time <= wv8.a.f(U0().get(i).getDate())) {
                    return i - T0().getExtraXAxisSpace();
                }
            }
        }
        return 0.0f;
    }

    @Override // com.heytap.health.wrist_temperature.ui.WristTemperatureHistoryBaseFragment
    public void s2(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        long jM0 = M0(h2(z45.v(date)));
        long jL0 = L0(h2(z45.v(date)));
        T0().moveViewToX(n3(jM0));
        w2(jM0, jL0);
        t2(jM0, jL0);
    }

    @Override // com.heytap.health.wrist_temperature.ui.WristTemperatureHistoryBaseFragment
    public void w2(long startTime, long endTime) {
        this.currentDate = m2(G0(startTime)).toLocalDate();
        if (i55.q(startTime) == i55.q(endTime)) {
            W0().setText(op9.d(startTime, "yyyy"));
        } else {
            W0().setText(getResources().getString(R$string.health_wrist_temperature_format_date, op9.d(startTime, "yyyyMMM"), op9.d(endTime, "yyyyMMM")));
        }
        if (startTime <= getMStartTime()) {
            i1().setVisibility(8);
        } else {
            i1().setVisibility(0);
        }
        if (endTime >= getMEndTime()) {
            f1().setVisibility(8);
        } else {
            f1().setVisibility(0);
        }
    }
}
