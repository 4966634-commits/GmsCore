package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.CombinedData;
import com.github.mikephil.charting.data.Entry;
import com.heytap.health.core.widget.charts.FiveKiloCombinedChart;
import com.heytap.health.core.widget.charts.data.FiveKiloCombinedData;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/ov7;", "", "<init>", "()V", "Landroid/view/View;", "view", "", "f", "(Landroid/view/View;)V", "Landroid/content/Context;", "context", "Lcom/heytap/health/core/widget/charts/FiveKiloCombinedChart;", "combinedChart", "d", "(Landroid/content/Context;Lcom/heytap/health/core/widget/charts/FiveKiloCombinedChart;)V", "", "Lcom/github/mikephil/charting/data/Entry;", "b", "()Ljava/util/List;", "", "Lcom/github/mikephil/charting/data/BarEntry;", "c", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ov7 {

    @NotNull
    public static final ov7 a = new ov7();

    public static final String e(Context context, int i, double d) {
        if (i != 0) {
            return c3d.h((int) d);
        }
        return c3d.h((int) d) + context.getString(com.heytap.sports.R$string.sports_kilometer);
    }

    public final List<Entry> b() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 51; i++) {
            arrayList.add(new Entry(i / 10.0f, (float) ((Math.random() * 7) + 4)));
        }
        return arrayList;
    }

    public final List<BarEntry> c() {
        return CollectionsKt.mutableListOf(new BarEntry(0.0f, new float[]{6.0f, 8.0f}), new BarEntry(1.0f, new float[]{3.0f, 9.0f}), new BarEntry(2.0f, new float[]{5.0f, 6.0f}), new BarEntry(3.0f, new float[]{2.0f, 5.0f}), new BarEntry(4.0f, new float[]{4.0f, 7.0f}), new BarEntry(5.0f, new float[]{4.0f, 7.0f}));
    }

    public final void d(final Context context, FiveKiloCombinedChart combinedChart) {
        combinedChart.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.nv7
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return ov7.e(context, i, d);
            }
        });
        if (ml0.o(context)) {
            combinedChart.setLineColor(ContextCompat.getColor(context, com.heytap.sports.R$color.sports_health_charts_line_color_night));
            combinedChart.setFillDrawable(ContextCompat.getDrawable(context, com.heytap.sports.R$drawable.sports_health_five_km_fill_night));
            combinedChart.setXAxisGridLineColor(ContextCompat.getColor(context, com.heytap.sports.R$color.sports_health_charts_grid_line_color_night));
            combinedChart.setFillBarColor(ContextCompat.getColor(context, com.heytap.sports.R$color.sports_health_charts_fill_bar_color_night));
        } else {
            combinedChart.setLineColor(ContextCompat.getColor(context, com.heytap.sports.R$color.sports_health_charts_line_color));
            combinedChart.setFillDrawable(ContextCompat.getDrawable(context, com.heytap.sports.R$drawable.sports_health_five_km_fill));
            combinedChart.setXAxisGridLineColor(ContextCompat.getColor(context, com.heytap.sports.R$color.sports_health_charts_grid_line_color));
            combinedChart.setFillBarColor(ContextCompat.getColor(context, com.heytap.sports.R$color.sports_health_charts_fill_bar_color));
        }
        FiveKiloCombinedData fiveKiloCombinedData = new FiveKiloCombinedData(c(), b());
        combinedChart.setYAxisMinimum(fiveKiloCombinedData, 2.0f);
        combinedChart.setYAxisMaximum(fiveKiloCombinedData, 2.0f);
        combinedChart.setXAxisMinimum(0.0f);
        combinedChart.setXAxisMaximum(5.0f);
        combinedChart.setXAxisGranularity(1);
        combinedChart.setXAxisLabelCount(6);
        float yMin = fiveKiloCombinedData.getLineDataSet().getYMin();
        if (yMin > fiveKiloCombinedData.getFillBarDataSet().getYMin()) {
            yMin = fiveKiloCombinedData.getFillBarDataSet().getYMin();
        }
        float yMax = fiveKiloCombinedData.getLineDataSet().getYMax();
        if (yMax < fiveKiloCombinedData.getFillBarDataSet().getYMax()) {
            yMax = fiveKiloCombinedData.getFillBarDataSet().getYMax();
        }
        float f = 60;
        combinedChart.addLimitLine(yMin, yyk.p((long) (yMin * f)));
        combinedChart.addLimitLine(yMax, yyk.p((long) (f * yMax)));
        combinedChart.setData((CombinedData) fiveKiloCombinedData);
    }

    public final void f(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        int i = com.heytap.sports.R$id.chart_view;
        FiveKiloCombinedChart fiveKiloCombinedChart = (FiveKiloCombinedChart) view.findViewById(i);
        fiveKiloCombinedChart.getXAxis().setAvoidFirstLastClipping(true);
        if (ml0.o(view.getContext())) {
            fiveKiloCombinedChart.setLineColor(ContextCompat.getColor(fiveKiloCombinedChart.getContext(), com.heytap.sports.R$color.sports_health_charts_line_color_night));
            fiveKiloCombinedChart.setFillDrawable(ContextCompat.getDrawable(fiveKiloCombinedChart.getContext(), com.heytap.sports.R$color.sports_health_charts_grid_line_color_night));
            fiveKiloCombinedChart.setFillBarColor(ContextCompat.getColor(fiveKiloCombinedChart.getContext(), com.heytap.sports.R$color.sports_health_charts_fill_bar_color_night));
            TextView textView = (TextView) view.findViewById(com.heytap.sports.R$id.tv_fk_realtime_pace);
            if (textView != null) {
                textView.setTextColor(ContextCompat.getColor(textView.getContext(), com.heytap.health.lib_chart.R$color.lib_core_charts_axis_label_night));
            }
            TextView textView2 = (TextView) view.findViewById(com.heytap.sports.R$id.tv_fk_pace_range);
            if (textView2 != null) {
                textView2.setTextColor(ContextCompat.getColor(textView2.getContext(), com.heytap.health.lib_chart.R$color.lib_core_charts_axis_label_night));
            }
        } else {
            fiveKiloCombinedChart.setLineColor(ContextCompat.getColor(fiveKiloCombinedChart.getContext(), com.heytap.sports.R$color.sports_health_charts_line_color));
            fiveKiloCombinedChart.setFillDrawable(ContextCompat.getDrawable(fiveKiloCombinedChart.getContext(), com.heytap.sports.R$drawable.sports_health_five_km_fill));
            fiveKiloCombinedChart.setXAxisGridLineColor(ContextCompat.getColor(fiveKiloCombinedChart.getContext(), com.heytap.sports.R$color.sports_health_charts_grid_line_color));
            fiveKiloCombinedChart.setFillBarColor(ContextCompat.getColor(fiveKiloCombinedChart.getContext(), com.heytap.sports.R$color.sports_health_charts_fill_bar_color_night));
            TextView textView3 = (TextView) view.findViewById(com.heytap.sports.R$id.tv_fk_realtime_pace);
            if (textView3 != null) {
                textView3.setTextColor(ContextCompat.getColor(textView3.getContext(), com.heytap.health.lib_chart.R$color.lib_core_charts_axis_label));
            }
            TextView textView4 = (TextView) view.findViewById(com.heytap.sports.R$id.tv_fk_pace_range);
            if (textView4 != null) {
                textView4.setTextColor(ContextCompat.getColor(textView4.getContext(), com.heytap.health.lib_chart.R$color.lib_core_charts_axis_label));
            }
        }
        TextView textView5 = (TextView) view.findViewById(com.heytap.sports.R$id.sports_textview49);
        if (textView5 != null) {
            textView5.setText(fgl.a(com.heytap.sports.R$string.sports_health_record_five_km_evaluation_march_percent));
        }
        TextView textView6 = (TextView) view.findViewById(com.heytap.sports.R$id.sports_textview47);
        if (textView6 != null) {
            textView6.setText(fgl.a(com.heytap.sports.R$string.sports_health_record_five_km_evaluation_complet_percent));
        }
        TextView textView7 = (TextView) view.findViewById(com.heytap.sports.R$id.sports_textview48);
        if (textView7 != null) {
            textView7.setText(fgl.a(com.heytap.sports.R$string.sports_health_record_five_km_evaluation_seg_pace));
        }
        FiveKiloCombinedChart fiveKiloCombinedChart2 = (FiveKiloCombinedChart) view.findViewById(i);
        if (fiveKiloCombinedChart2 != null) {
            ov7 ov7Var = a;
            Context context = fiveKiloCombinedChart2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ov7Var.d(context, fiveKiloCombinedChart2);
        }
    }
}
