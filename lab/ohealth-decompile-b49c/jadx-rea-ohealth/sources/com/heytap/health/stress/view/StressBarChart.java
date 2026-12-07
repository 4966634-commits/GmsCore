package com.heytap.health.stress.view;

import android.content.Context;
import android.util.AttributeSet;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.heytap.health.core.widget.charts.HealthTimeXBarChart;
import com.heytap.health.core.widget.charts.animator.CustomChartAnimator;
import com.heytap.health.core.widget.charts.data.HealthSingleBarEntry;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.stress.bean.StressTSData;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.add;
import com.oplus.aiunit.vision.i55;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import com.oplus.aiunit.vision.rnl;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public class StressBarChart extends HealthTimeXBarChart {
    public StressBarChart(Context context) {
        super(context);
    }

    public final List<HealthSingleBarEntry> e(List<StressTSData> list) {
        if (list == null || list.isEmpty()) {
            clear();
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            StressTSData stressTSData = list.get(i);
            arrayList.add(new HealthSingleBarEntry((int) ((stressTSData.getTimestamp() - i55.k(stressTSData.getTimestamp())) / (TimeUnit.HOUR.getUnit() / 2.0d)), stressTSData.getY(), stressTSData, stressTSData.getColor(), stressTSData.getGradientColor()));
        }
        return arrayList;
    }

    public final /* synthetic */ void f(List list, add addVar) throws Throwable {
        addVar.onNext(e(list));
        addVar.onComplete();
    }

    public final /* synthetic */ void g(Throwable th) throws Throwable {
        rnl.c("StressBarChart", "setStressBarData failed, " + th.toString());
        setEntryList(Collections.EMPTY_LIST);
    }

    @Override // com.heytap.health.core.widget.charts.HealthTimeXBarChart
    public List<HealthSingleBarEntry> getEntryList(List<TimeStampedData> list) {
        return new ArrayList();
    }

    @Override // com.heytap.health.core.widget.charts.ControllableOffsetBarChart
    public void reset() {
        ChartAnimator chartAnimator = this.mAnimator;
        if (chartAnimator instanceof CustomChartAnimator) {
            ((CustomChartAnimator) chartAnimator).resetChartYAxisToZeroState();
        }
    }

    @Override // com.heytap.health.core.widget.charts.HealthTimeXBarChart, com.heytap.health.core.widget.charts.HealthBarChart
    public void setBarData(List<TimeStampedData> list) {
    }

    public void setStressBarData(final List<StressTSData> list) {
        rnl.a("StressBarChart", "setStressBarData");
        ocd.q(new odd() { // from class: com.oplus.aiunit.vision.uhl
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.f(list, addVar);
            }
        }).D0(mqh.f()).h0(oc0.b()).b(new a04() { // from class: com.oplus.aiunit.vision.vhl
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                this.i.setEntryList((List) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.whl
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.g((Throwable) obj);
            }
        });
    }

    public StressBarChart(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public StressBarChart(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
