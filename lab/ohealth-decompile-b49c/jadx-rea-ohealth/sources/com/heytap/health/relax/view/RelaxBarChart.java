package com.heytap.health.relax.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.lifecycle.MutableLiveData;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.heytap.health.core.widget.charts.HealthBarChart;
import com.heytap.health.core.widget.charts.HealthTimeXBarChart;
import com.heytap.health.core.widget.charts.data.HealthSingleBarEntry;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.renderer.BaseBarChartRenderer;
import com.heytap.health.relax.R$array;
import com.heytap.health.relax.bean.RelaxBarData;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.add;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class RelaxBarChart extends HealthTimeXBarChart {
    public final MutableLiveData<Boolean> i;
    public Style j;

    public enum Style {
        DAY,
        WEEK,
        MONTH,
        YEAR
    }

    public RelaxBarChart(Context context) {
        super(context);
        this.i = new MutableLiveData<>();
        this.j = Style.DAY;
    }

    private void setRelaxEntryData(List<BarEntry> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        BarDataSet barDataSet = new BarDataSet(new ArrayList(list), "Relax bar chart");
        barDataSet.setColors(getResources().getIntArray(R$array.health_relax_color_array));
        barDataSet.setDrawValues(false);
        barDataSet.setHighLightAlpha(0);
        barDataSet.setAxisDependency(YAxis.AxisDependency.RIGHT);
        ArrayList arrayList = new ArrayList();
        arrayList.add(barDataSet);
        BarData barData = new BarData(arrayList);
        barData.setBarWidth(((HealthBarChart) this).barWidth);
        setData(barData);
        invalidate();
    }

    @Override // com.heytap.health.core.widget.charts.HealthTimeXBarChart, com.heytap.health.core.widget.charts.HealthBarChart
    public void config() {
        super.config();
        setHighlightFullBarEnabled(true);
    }

    public final float[] f(long... jArr) {
        float[] fArr = new float[jArr.length];
        for (int i = 0; i < jArr.length; i++) {
            BigDecimal bigDecimal = new BigDecimal(jArr[i]);
            BigDecimal bigDecimal2 = new BigDecimal(60);
            RoundingMode roundingMode = RoundingMode.HALF_UP;
            fArr[i] = bigDecimal.divide(bigDecimal2, 0, roundingMode).divide(new BigDecimal(60), 4, roundingMode).floatValue();
        }
        return fArr;
    }

    public final List<BarEntry> g(List<RelaxBarData> list) {
        if (list == null || list.isEmpty()) {
            clear();
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            RelaxBarData relaxBarData = list.get(i);
            Style style = this.j;
            arrayList.add(style == Style.DAY ? new BarEntry((i * 2) + 1, f(relaxBarData.getMeditation(), relaxBarData.getBreath()), relaxBarData) : style == Style.YEAR ? new BarEntry(i, f(relaxBarData.getMeditation(), relaxBarData.getBreath()), relaxBarData) : new BarEntry((float) (this.xAxisTimeUnit.timeStampToUnitDouble(relaxBarData.getTimestamp()) - this.xStart), f(relaxBarData.getMeditation(), relaxBarData.getBreath()), relaxBarData));
        }
        return arrayList;
    }

    @Override // com.heytap.health.core.widget.charts.HealthTimeXBarChart
    public List<HealthSingleBarEntry> getEntryList(List<TimeStampedData> list) {
        return new ArrayList();
    }

    public MutableLiveData<Boolean> getUpdateChartLiveData() {
        return this.i;
    }

    public float h(float f) {
        if (f <= 0.2f) {
            return 0.2f;
        }
        if (f <= 0.4f) {
            return 0.4f;
        }
        if (f <= 0.8f) {
            return 0.8f;
        }
        if (f <= 1.0f) {
            return 1.0f;
        }
        if (f <= 2.0f) {
            return 2.0f;
        }
        if (f <= 3.0f) {
            return 3.0f;
        }
        if (f <= 4.0f) {
            return 4.0f;
        }
        if (f <= 6.0f) {
            return 6.0f;
        }
        return f <= 10.0f ? 10.0f : 18.0f;
    }

    public final float[] i(float f) {
        return new float[]{0.0f, 0.2f * f, 0.4f * f, 0.6f * f, 0.8f * f, f};
    }

    @Override // com.heytap.health.core.widget.charts.HealthBarChart, com.heytap.health.core.widget.charts.ControllableOffsetBarChart, com.github.mikephil.charting.charts.BarChart, com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.charts.Chart
    public void init() {
        super.init();
        this.mRenderer = new BaseBarChartRenderer(this, this.mAnimator, this.mViewPortHandler);
    }

    public final /* synthetic */ void j(List list, add addVar) throws Throwable {
        addVar.onNext(g(list));
    }

    public final /* synthetic */ void k(List list, List list2) throws Throwable {
        setRelaxEntryData(list2);
        this.i.postValue(Boolean.TRUE);
        if (this.j == Style.DAY) {
            long timestamp = ((RelaxBarData) list.get(0)).getTimestamp();
            m(timestamp, 86400000 + timestamp);
        }
    }

    public void l(float f, boolean z) {
        setYAxisValues(f <= 0.2f ? new float[]{0.0f, 0.1f, 0.2f} : f <= 0.4f ? new float[]{0.0f, 0.1f, 0.2f, 0.3f, 0.4f} : f <= 0.8f ? new float[]{0.0f, 0.2f, 0.4f, 0.6f, 0.8f} : f <= 1.0f ? i(1.0f) : f <= 2.0f ? i(2.0f) : f <= 3.0f ? i(3.0f) : f <= 4.0f ? i(4.0f) : f <= 6.0f ? i(6.0f) : f <= 8.0f ? i(8.0f) : f <= 16.0f ? i(16.0f) : f <= 24.0f ? i(24.0f) : f <= 36.0f ? i(36.0f) : f <= 48.0f ? i(48.0f) : i(new BigDecimal(f + 1.0f).setScale(0, RoundingMode.HALF_UP).floatValue()), z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public float m(long j, long j2) {
        BarDataSet barDataSet;
        if (j < j2 && ((BarData) getData()).getDataSets() != null && !((BarData) getData()).getDataSets().isEmpty()) {
            if ((((BarData) getData()).getDataSets().get(0) instanceof BarDataSet) && (barDataSet = (BarDataSet) ((BarData) getData()).getDataSets().get(0)) != null && barDataSet.getEntryCount() > 0) {
                long j3 = 0;
                if (((BarEntry) barDataSet.getEntryForIndex(0)).getData() instanceof RelaxBarData) {
                    int i = 0;
                    long totalDuration = 0;
                    for (int i2 = 0; i2 < barDataSet.getEntryCount(); i2++) {
                        RelaxBarData relaxBarData = (RelaxBarData) ((BarEntry) barDataSet.getEntryForIndex(i2)).getData();
                        if (relaxBarData.getTimestamp() >= j && relaxBarData.getTimestamp() <= j2 && relaxBarData.getTotalDuration() > totalDuration) {
                            totalDuration = relaxBarData.getTotalDuration();
                            i = i2;
                        }
                    }
                    if (totalDuration > 0) {
                        setSelected(i);
                    }
                    j3 = totalDuration;
                }
                return (j3 * 1000.0f) / 3600000.0f;
            }
        }
        return 0.0f;
    }

    @Override // com.heytap.health.core.widget.charts.HealthTimeXBarChart, com.heytap.health.core.widget.charts.HealthBarChart
    public void setBarData(List<TimeStampedData> list) {
    }

    public void setRelaxBarData(final List<RelaxBarData> list) {
        ocd.q(new odd() { // from class: com.oplus.aiunit.vision.vrg
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.j(list, addVar);
            }
        }).D0(mqh.f()).h0(oc0.b()).b(new a04() { // from class: com.oplus.aiunit.vision.wrg
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.k(list, (List) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.xrg
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                rtg.c("RelaxBarChart", "setRelaxBarData failed, " + ((Throwable) obj).toString());
            }
        });
    }

    public void setStyle(Style style) {
        this.j = style;
    }

    public RelaxBarChart(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = new MutableLiveData<>();
        this.j = Style.DAY;
    }

    public RelaxBarChart(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = new MutableLiveData<>();
        this.j = Style.DAY;
    }
}
