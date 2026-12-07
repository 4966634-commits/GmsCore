package com.heytap.sports.record.details.cards;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.camera.video.AudioStats;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.exifinterface.media.ExifInterface;
import com.github.mikephil.charting.data.DataSet;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.health.core.widget.charts.HealthLineChart;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.formatter.ValueFormatter;
import com.heytap.sports.R$color;
import com.heytap.sports.R$drawable;
import com.heytap.sports.R$layout;
import com.heytap.sports.R$string;
import com.heytap.sports.record.details.vm.SportChartDataViewModel;
import com.oplus.aiunit.vision.SportChartOriginData;
import com.oplus.aiunit.vision.bwa;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.d3d;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.yyk;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000e\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0016\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001d\u001a\u00020\r2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010 \u001a\u00020\r2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\u001aH\u0002¢\u0006\u0004\b \u0010!J\u001d\u0010\"\u001a\u00020\r2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\u001aH\u0002¢\u0006\u0004\b\"\u0010!J\u001f\u0010$\u001a\u00020\r2\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\u001aH\u0002¢\u0006\u0004\b$\u0010!J\u001f\u0010&\u001a\u00020\u00062\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\u001aH\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020)2\u0006\u0010(\u001a\u00020\u0006H\u0002¢\u0006\u0004\b*\u0010+J\u001f\u0010,\u001a\u00020\u00062\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\u001aH\u0002¢\u0006\u0004\b,\u0010'R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100¨\u00061"}, d2 = {"Lcom/heytap/sports/record/details/cards/r;", "Lcom/heytap/sports/record/details/cards/s;", "Lcom/heytap/databaseengine/model/OneTimeSport;", "oneTimeSport", "<init>", "(Lcom/heytap/databaseengine/model/OneTimeSport;)V", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()I", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "k", "(Landroid/content/Context;Landroid/view/View;)V", ExifInterface.GPS_DIRECTION_TRUE, "(Landroid/content/Context;)V", "Lcom/heytap/health/core/widget/charts/HealthLineChart;", "healthLineChart", "", "value", "Z", "(Lcom/heytap/health/core/widget/charts/HealthLineChart;F)V", "I", "(F)F", "", "Lcom/oplus/aiunit/vision/q5k;", "dataList", "r0", "(Ljava/util/List;Landroid/view/View;)V", "minuteIndex", "w0", "(Ljava/util/List;)V", "x0", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "s0", "heartRates", "n0", "(Ljava/util/List;)I", RecordCombinedLineChart.KEY_HEART_RATE, "", "t0", "(I)Z", "m0", "H", "Lcom/heytap/databaseengine/model/OneTimeSport;", "getOneTimeSport", "()Lcom/heytap/databaseengine/model/OneTimeSport;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHeartRateRecoveryCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeartRateRecoveryCard.kt\ncom/heytap/sports/record/details/cards/HeartRateRecoveryCard\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,298:1\n1#2:299\n*E\n"})
/* loaded from: classes7.dex */
public final class r extends s {

    /* renamed from: H, reason: from kotlin metadata */
    @Nullable
    public final OneTimeSport oneTimeSport;

    public r(@Nullable OneTimeSport oneTimeSport) {
        this.oneTimeSport = oneTimeSport;
    }

    public static final String o0(int i, double d) {
        return c3d.h((int) d);
    }

    public static final String p0(HealthLineChart healthLineChart, int i, double d) {
        int unit = (int) ((d * healthLineChart.getXAxisTimeUnit().getUnit()) / 60000);
        if (i != 0) {
            return c3d.h(unit);
        }
        return c3d.h(unit) + healthLineChart.getContext().getString(R$string.sports_minute);
    }

    public static final String q0(Entry entry) {
        if (entry.getData() == null || !(entry.getData() instanceof TimeStampedData)) {
            return "";
        }
        Intrinsics.checkNotNull(entry.getData(), "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedData");
        return c3d.h((int) Math.floor(((TimeStampedData) r2).getY()));
    }

    public static final void u0(r rVar, View view) {
        rVar.D();
    }

    @Override // com.heytap.sports.record.details.cards.e0
    public int A() {
        return R$layout.sports_activity_record_details_heart_rate_recovery_card_instruction;
    }

    @Override // com.heytap.sports.record.details.cards.s
    public float I(float value) {
        return Math.min(Math.max(value, 40.0f), 220.0f);
    }

    @Override // com.heytap.sports.record.details.cards.s
    public void T(@Nullable Context context) {
        final HealthLineChart mHealthLineChart = getMHealthLineChart();
        if (mHealthLineChart != null) {
            mHealthLineChart.setXAxisMinimum(0.0f);
            mHealthLineChart.setXAxisTimeUnit(TimeUnit.SECOND);
            mHealthLineChart.setXCutInterval(300.0f);
            mHealthLineChart.setLineWidth(2.0f);
            mHealthLineChart.setFillDrawable(ContextCompat.getDrawable(mHealthLineChart.getContext(), R$drawable.sports_health_charts_orange_fill));
            mHealthLineChart.setLineMode(LineDataSet.Mode.HORIZONTAL_BEZIER);
            mHealthLineChart.setLineColor(ContextCompat.getColor(mHealthLineChart.getContext(), R$color.sports_health_charts_red));
            mHealthLineChart.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.e89
                @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                public final String getAxisLabel(int i, double d) {
                    return com.heytap.sports.record.details.cards.r.o0(i, d);
                }
            });
            mHealthLineChart.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.f89
                @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                public final String getAxisLabel(int i, double d) {
                    return com.heytap.sports.record.details.cards.r.p0(mHealthLineChart, i, d);
                }
            });
            mHealthLineChart.setValueMarkerFormatter(new ValueFormatter() { // from class: com.oplus.aiunit.vision.g89
                @Override // com.heytap.health.core.widget.charts.formatter.ValueFormatter
                public final String getFormattedValue(Object obj) {
                    return com.heytap.sports.record.details.cards.r.q0((Entry) obj);
                }
            });
        }
    }

    @Override // com.heytap.sports.record.details.cards.s
    public void Z(@Nullable HealthLineChart healthLineChart, float value) {
        super.Z(healthLineChart, value);
        if (healthLineChart != null) {
            if (value > 200.0f) {
                healthLineChart.setYAxisMaximum(220.0f);
            } else if (value > 160.0f) {
                healthLineChart.setYAxisMaximum(200.0f);
            } else if (value > 100.0f) {
                healthLineChart.setYAxisMaximum(160.0f);
            } else {
                healthLineChart.setYAxisMaximum(100.0f);
            }
            healthLineChart.setYAxisMinimum(40.0f);
            healthLineChart.setYAxisLabelCount(2);
            healthLineChart.setShowYAxisStartLine(true);
        }
    }

    @Override // com.heytap.sports.record.details.cards.s, com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    public void k(@Nullable Context context, @Nullable View cardView) {
        String string;
        super.k(context, cardView);
        if (this.oneTimeSport == null) {
            if (cardView != null) {
                cardView.setVisibility(8);
            }
            l(false);
            return;
        }
        SportChartDataViewModel viewModel = getViewModel();
        List<SportChartOriginData> listR = viewModel != null ? viewModel.R(this.oneTimeSport.getData()) : null;
        if (listR == null || listR.isEmpty()) {
            if (cardView != null) {
                cardView.setVisibility(8);
            }
            l(false);
            return;
        }
        Context mContext = getMContext();
        if (mContext == null || (string = mContext.getString(R$string.sports_record_heart_rate_recovery_card_title)) == null) {
            string = "";
        }
        e0(string);
        ImageView ivTitleInfo = getIvTitleInfo();
        if (ivTitleInfo != null) {
            ivTitleInfo.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.d89
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.heytap.sports.record.details.cards.r.u0(this.i, view);
                }
            });
        }
        d0(true);
        T(context);
        if (cardView != null) {
            r0(listR, cardView);
        }
    }

    public final int m0(List<? extends TimeStampedData> heartRates) {
        int y = 0;
        if (heartRates != null && !heartRates.isEmpty()) {
            y = (int) heartRates.get(0).getY();
            if (!t0(y)) {
                int size = heartRates.size();
                for (int i = 1; i < size; i++) {
                    if (t0((int) heartRates.get(i).getY())) {
                        return (int) heartRates.get(i).getY();
                    }
                }
            }
        }
        return y;
    }

    public final int n0(List<? extends TimeStampedData> heartRates) {
        int y = 0;
        if (heartRates != null && !heartRates.isEmpty()) {
            long timestamp = heartRates.get(0).getTimestamp();
            int size = heartRates.size();
            int i = 1;
            while (true) {
                if (i >= size) {
                    break;
                }
                TimeStampedData timeStampedData = heartRates.get(i);
                if (timeStampedData.getTimestamp() - timestamp > 70000) {
                    break;
                }
                if (timeStampedData.getTimestamp() - timestamp >= 60000 && t0((int) timeStampedData.getY())) {
                    y = (int) timeStampedData.getY();
                    break;
                }
                i++;
            }
            if (!t0(y)) {
                for (int size2 = heartRates.size() - 1; size2 > 0; size2--) {
                    TimeStampedData timeStampedData2 = heartRates.get(size2);
                    if (timeStampedData2.getTimestamp() - timestamp < 50000) {
                        break;
                    }
                    if (timeStampedData2.getTimestamp() - timestamp <= 60000 && t0((int) timeStampedData2.getY())) {
                        return (int) timeStampedData2.getY();
                    }
                }
            }
        }
        return y;
    }

    public final void r0(List<SportChartOriginData> dataList, View cardView) {
        if (bwa.a(dataList)) {
            cardView.setVisibility(8);
            return;
        }
        f2b.o("HeartRateRecoveryCard", "HEART_RATE = " + dataList.size());
        ArrayList arrayList = new ArrayList();
        long timestamp = dataList.get(0).getTimestamp();
        float data = dataList.get(0).getData();
        ArrayList arrayList2 = new ArrayList();
        int size = dataList.size();
        for (int i = 0; i < size; i++) {
            if (t0((int) dataList.get(i).getData())) {
                TimeStampedData timeStampedData = new TimeStampedData(dataList.get(i).getTimestamp(), dataList.get(i).getData());
                arrayList2.add(timeStampedData);
                f2b.c("HeartRateRecoveryCard", "timestamp:" + timeStampedData.getTimestamp());
                timeStampedData.setTimestamp(timeStampedData.getTimestamp() - timestamp);
                if (timeStampedData.getTimestamp() % 60000 == 0 || i == dataList.size() - 1) {
                    arrayList.add(Integer.valueOf(i));
                }
                if (timeStampedData.getY() > data) {
                    data = timeStampedData.getY();
                }
            }
        }
        HealthLineChart mHealthLineChart = getMHealthLineChart();
        if (mHealthLineChart != null) {
            mHealthLineChart.setData(arrayList2);
            Z(mHealthLineChart, data);
            mHealthLineChart.setXAxisLabelCount(4);
            mHealthLineChart.setXAxisMaximum(180.0f);
        }
        w0(arrayList);
        x0(arrayList);
        s0(arrayList2);
    }

    public final void s0(List<? extends TimeStampedData> dataList) {
        TextView tvSubLeftItemValue = getTvSubLeftItemValue();
        if (tvSubLeftItemValue != null) {
            tvSubLeftItemValue.setTextColor(ContextCompat.getColor(tvSubLeftItemValue.getContext(), R$color.sports_tab_running_select_text_color));
        }
        TextView tvSubRightItemValue = getTvSubRightItemValue();
        if (tvSubRightItemValue != null) {
            tvSubRightItemValue.setTextColor(ContextCompat.getColor(tvSubRightItemValue.getContext(), R$color.sports_tab_running_select_text_color));
        }
        TextView tvSubLeftItem = getTvSubLeftItem();
        if (tvSubLeftItem != null) {
            tvSubLeftItem.setText(R$string.sports_record_heart_rate_recovery_rate);
        }
        TextView tvSubRightItem = getTvSubRightItem();
        if (tvSubRightItem != null) {
            tvSubRightItem.setText(R$string.sports_record_heart_rate_recovery_value);
        }
        TextView tvSubLeftItemValue1 = getTvSubLeftItemValue1();
        if (tvSubLeftItemValue1 != null) {
            tvSubLeftItemValue1.setText("");
        }
        TextView tvSubRightItemValue1 = getTvSubRightItemValue1();
        if (tvSubRightItemValue1 != null) {
            tvSubRightItemValue1.setText(R$string.sports_running_avg_hr_unit);
        }
        int iN0 = n0(dataList);
        int iM0 = m0(dataList);
        int i = iM0 - iN0;
        double d = i / 10.0d;
        if (iM0 <= 0 || iN0 <= 0 || d <= AudioStats.AUDIO_AMPLITUDE_NONE) {
            TextView tvSubLeftItemValue2 = getTvSubLeftItemValue();
            if (tvSubLeftItemValue2 != null) {
                tvSubLeftItemValue2.setVisibility(8);
            }
            TextView tvSubLeftItem2 = getTvSubLeftItem();
            if (tvSubLeftItem2 != null) {
                tvSubLeftItem2.setMaxWidth(Integer.MAX_VALUE);
            }
            TextView tvSubLeftItem3 = getTvSubLeftItem();
            if (tvSubLeftItem3 != null) {
                tvSubLeftItem3.setText(R$string.sports_record_heart_rate_recovery_rate_err);
            }
        } else {
            TextView tvSubLeftItemValue3 = getTvSubLeftItemValue();
            if (tvSubLeftItemValue3 != null) {
                tvSubLeftItemValue3.setText(d3d.a(1, d));
            }
        }
        TextView tvSubRightItemValue2 = getTvSubRightItemValue();
        if (tvSubRightItemValue2 != null) {
            tvSubRightItemValue2.setText(yyk.i(i));
        }
        TextView tvSubRightItem2 = getTvSubRightItem();
        if (tvSubRightItem2 != null) {
            tvSubRightItem2.setVisibility(8);
        }
        TextView tvSubRightItemValue12 = getTvSubRightItemValue1();
        if (tvSubRightItemValue12 != null) {
            tvSubRightItemValue12.setVisibility(8);
        }
        TextView tvSubRightItemValue3 = getTvSubRightItemValue();
        if (tvSubRightItemValue3 != null) {
            tvSubRightItemValue3.setVisibility(8);
        }
    }

    public final boolean t0(int heartRate) {
        return heartRate > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void w0(List<Integer> minuteIndex) {
        HealthLineChart mHealthLineChart = getMHealthLineChart();
        if ((mHealthLineChart != null ? (LineData) mHealthLineChart.getData() : null) == null) {
            return;
        }
        HealthLineChart mHealthLineChart2 = getMHealthLineChart();
        LineData lineData = mHealthLineChart2 != null ? (LineData) mHealthLineChart2.getData() : null;
        if ((lineData != null ? lineData.getDataSets() : null) == null || lineData.getDataSets().isEmpty()) {
            return;
        }
        T dataSetByIndex = lineData.getDataSetByIndex(0);
        Intrinsics.checkNotNull(dataSetByIndex, "null cannot be cast to non-null type com.github.mikephil.charting.data.LineDataSet");
        DataSet<Entry> dataSetCopy = ((LineDataSet) dataSetByIndex).copy();
        Intrinsics.checkNotNull(dataSetCopy, "null cannot be cast to non-null type com.github.mikephil.charting.data.LineDataSet");
        LineDataSet lineDataSet = (LineDataSet) dataSetCopy;
        int size = lineDataSet.getValues().size() - 1;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                if (!minuteIndex.contains(Integer.valueOf(size))) {
                    lineDataSet.getValues().remove(size);
                }
                if (i < 0) {
                    break;
                } else {
                    size = i;
                }
            }
        }
        lineDataSet.setColors(ViewCompat.MEASURED_SIZE_MASK);
        lineDataSet.setDrawFilled(false);
        lineDataSet.setDrawCircles(true);
        lineDataSet.setCircleRadius(3.0f);
        lineDataSet.setCircleColor(-1428409);
        lineDataSet.setDrawCircleHole(true);
        lineDataSet.setCircleHoleRadius(2.0f);
        lineDataSet.setCircleHoleColor(-1);
        lineData.getDataSets().add(0, lineDataSet);
    }

    public final void x0(List<Integer> minuteIndex) {
        if (minuteIndex.isEmpty()) {
            return;
        }
        int[] iArr = new int[minuteIndex.size()];
        int size = minuteIndex.size();
        for (int i = 0; i < size; i++) {
            iArr[i] = i;
        }
        HealthLineChart mHealthLineChart = getMHealthLineChart();
        if (mHealthLineChart != null) {
            mHealthLineChart.setMarkedValues(iArr);
        }
    }
}
