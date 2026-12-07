package com.heytap.health.sleep.disturb.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.lifecycle.MutableLiveData;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.heytap.health.core.widget.charts.HealthBarChart;
import com.heytap.health.core.widget.charts.HealthTimeXBarChart;
import com.heytap.health.core.widget.charts.renderer.BaseBarChartRenderer;
import com.heytap.health.sleep.R$array;
import com.heytap.health.sleep.R$color;
import com.heytap.health.sleep.disturb.bean.DisturbBarData;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.add;
import com.oplus.aiunit.vision.jd6;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import com.oplus.aiunit.vision.pz8;
import com.oplus.aiunit.vision.uc6;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class DisturbBarChart extends HealthTimeXBarChart {
    public final MutableLiveData<Boolean> i;
    public Style j;

    public enum Style {
        DAY,
        WEEK
    }

    public DisturbBarChart(Context context) {
        super(context);
        this.i = new MutableLiveData<>();
        this.j = Style.DAY;
    }

    private void setEntryData(List<BarEntry> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        BarDataSet barDataSet = new BarDataSet(new ArrayList(list), "Usage bar chart");
        if (this.j == Style.DAY) {
            barDataSet.setColors(getResources().getIntArray(R$array.health_sleep_array_top_type_color));
        } else {
            barDataSet.setColor(getContext().getColor(R$color.health_sleep_disturb_category_color_1));
        }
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

    public final List<BarEntry> f(List<DisturbBarData> list) {
        if (list == null || list.isEmpty()) {
            clear();
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            DisturbBarData disturbBarData = list.get(i);
            arrayList.add(this.j == Style.DAY ? new BarEntry(i, g(disturbBarData.getDurations()), disturbBarData) : new BarEntry((float) (this.xAxisTimeUnit.timeStampToUnitDouble(disturbBarData.getTimestamp()) - this.xStart), g(disturbBarData.getDurations()), disturbBarData));
        }
        return arrayList;
    }

    public final float[] g(List<Integer> list) {
        float[] fArr = new float[list.size()];
        for (int i = 0; i < list.size(); i++) {
            Integer num = list.get(i);
            if (num == null) {
                num = 0;
            }
            fArr[i] = num.intValue();
        }
        return fArr;
    }

    public MutableLiveData<Boolean> getUpdateChartLiveData() {
        return this.i;
    }

    public final /* synthetic */ void h(List list, add addVar) throws Throwable {
        addVar.onNext(f(list));
        addVar.onComplete();
    }

    public final /* synthetic */ void i(List list, List list2) throws Throwable {
        setXAxisLabelCount(list.size());
        setEntryData(list2);
        this.i.postValue(Boolean.TRUE);
    }

    @Override // com.heytap.health.core.widget.charts.HealthBarChart, com.heytap.health.core.widget.charts.ControllableOffsetBarChart, com.github.mikephil.charting.charts.BarChart, com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.charts.Chart
    public void init() {
        super.init();
        this.mRenderer = new BaseBarChartRenderer(this, this.mAnimator, this.mViewPortHandler);
    }

    public final /* synthetic */ void j(Throwable th) throws Throwable {
        jd6.b("DisturbBarChart", "setUsageBarData failed, message : " + th.getMessage());
        this.i.postValue(Boolean.FALSE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void k() {
        int iIntValue;
        BarDataSet barDataSet;
        if (getData() == 0 || ((BarData) getData()).getDataSets() == null || ((BarData) getData()).getDataSets().isEmpty() || !(((BarData) getData()).getDataSets().get(0) instanceof BarDataSet) || (barDataSet = (BarDataSet) ((BarData) getData()).getDataSets().get(0)) == null || barDataSet.getEntryCount() <= 0 || !(((BarEntry) barDataSet.getEntryForIndex(0)).getData() instanceof DisturbBarData)) {
            iIntValue = 0;
        } else {
            iIntValue = 0;
            for (int i = 0; i < barDataSet.getEntryCount(); i++) {
                DisturbBarData disturbBarData = (DisturbBarData) ((BarEntry) barDataSet.getEntryForIndex(i)).getData();
                if (!disturbBarData.getDurations().isEmpty() && disturbBarData.getDurations().get(0).intValue() > iIntValue) {
                    iIntValue = disturbBarData.getDurations().get(0).intValue();
                }
            }
        }
        float fO = uc6.o(iIntValue);
        setYAxisValues(new float[]{0.0f, fO / 2.0f, fO});
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void l(long j, long j2) {
        int iIntValue;
        BarDataSet barDataSet;
        if (j >= j2) {
            return;
        }
        if (getData() == 0 || ((BarData) getData()).getDataSets() == null || ((BarData) getData()).getDataSets().isEmpty() || !(((BarData) getData()).getDataSets().get(0) instanceof BarDataSet) || (barDataSet = (BarDataSet) ((BarData) getData()).getDataSets().get(0)) == null || barDataSet.getEntryCount() <= 0 || !(((BarEntry) barDataSet.getEntryForIndex(0)).getData() instanceof DisturbBarData)) {
            iIntValue = 0;
        } else {
            iIntValue = 0;
            for (int i = 0; i < barDataSet.getEntryCount(); i++) {
                DisturbBarData disturbBarData = (DisturbBarData) ((BarEntry) barDataSet.getEntryForIndex(i)).getData();
                if (disturbBarData.getTimestamp() >= j && disturbBarData.getTimestamp() <= j2 && !disturbBarData.getDurations().isEmpty() && disturbBarData.getDurations().get(0).intValue() > iIntValue) {
                    iIntValue = disturbBarData.getDurations().get(0).intValue();
                }
            }
        }
        float fO = uc6.o(iIntValue);
        setYAxisValues(new float[]{0.0f, fO / 2.0f, fO});
    }

    public void setDisturbBarData(final List<DisturbBarData> list) {
        ocd.q(new odd() { // from class: com.oplus.aiunit.vision.nc6
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.h(list, addVar);
            }
        }).D0(pz8.a()).h0(oc0.b()).b(new a04() { // from class: com.oplus.aiunit.vision.oc6
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.i(list, (List) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.pc6
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.j((Throwable) obj);
            }
        });
    }

    public void setStyle(Style style) {
        this.j = style;
    }

    public DisturbBarChart(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = new MutableLiveData<>();
        this.j = Style.DAY;
    }

    public DisturbBarChart(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = new MutableLiveData<>();
        this.j = Style.DAY;
    }
}
