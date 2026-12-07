package com.heytap.health.daily.view;

import android.content.Context;
import android.util.AttributeSet;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.heytap.health.core.widget.charts.HealthTimeXBarChart;
import com.heytap.health.core.widget.charts.data.HealthSingleBarEntry;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.daily.bean.ConsumptionCompareData;
import com.heytap.health.daily.utils.ScrollMode;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.i55;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class DailyCustBarChart extends HealthTimeXBarChart {
    public static String i = "DailyCustBarChart";

    public DailyCustBarChart(Context context) {
        super(context);
    }

    public List<HealthSingleBarEntry> c(List<ConsumptionCompareData> list) {
        if (list == null || list.isEmpty()) {
            clear();
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            ConsumptionCompareData consumptionCompareData = list.get(i2);
            if (this.xAxisTimeUnit == TimeUnit.ORIGINAL) {
                arrayList.add(new HealthSingleBarEntry((float) (i2 - this.xStart), consumptionCompareData.getY(), consumptionCompareData, consumptionCompareData.getColor(), consumptionCompareData.getGradientColor()));
            } else {
                arrayList.add(new HealthSingleBarEntry((float) (this.xAxisTimeUnit.timeStampToUnitDouble(consumptionCompareData.getTimestamp()) - this.xStart), consumptionCompareData.getY(), consumptionCompareData, consumptionCompareData.getColor(), consumptionCompareData.getGradientColor()));
            }
        }
        return arrayList;
    }

    public void d(float f) {
        setYAxisLabelCount(3);
        float f2 = f / 1000.0f;
        float f3 = 20.0f;
        if (f2 <= 0.0f) {
            f2 = 20.0f;
        }
        if (f2 > 80.0f && f2 <= 400.0f) {
            f3 = 50.0f;
        } else if (f2 > 400.0f) {
            f3 = 100.0f;
        }
        float fCeil = f3 * ((float) Math.ceil(f2 / f3));
        setYAxisValues(new float[]{0.0f, (fCeil / 2.0f) * 1000.0f, fCeil * 1000.0f}, false);
    }

    public float e(long j, long j2, float f, ScrollMode scrollMode) {
        float f2 = f(j, j2);
        if (scrollMode == ScrollMode.DAY) {
            d(f2);
            return f2;
        }
        g(f, f2);
        return f2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public float f(long j, long j2) {
        f2b.o(i, "getVisibleXMaxBarIndex startTime" + i55.a(j, "yyyy-MM-dd HH:mm:ss") + "endTime:" + i55.a(j2, "yyyy-MM-dd HH:mm:ss"));
        BarData barData = getBarData();
        float f = 0.0f;
        if (barData != null && barData.getDataSetCount() >= 1) {
            if (barData.getDataSetByIndex(0) instanceof BarDataSet) {
                BarDataSet barDataSet = (BarDataSet) barData.getDataSetByIndex(0);
                if (barDataSet.getEntryCount() <= 0) {
                    return 0.0f;
                }
                for (int i2 = 0; i2 < barDataSet.getEntryCount(); i2++) {
                    TimeStampedData timeStampedData = (TimeStampedData) ((BarEntry) barDataSet.getEntryForIndex(i2)).getData();
                    if (timeStampedData.getTimestamp() >= j && timeStampedData.getTimestamp() <= j2) {
                        float y = timeStampedData.getY();
                        if (y >= f) {
                            f = y;
                        }
                    }
                }
            }
        }
        return f;
    }

    public void g(float f, float f2) {
        float fMax = Math.max(f, f2) / 1000.0f;
        float f3 = 100.0f;
        if (fMax < 100.0f) {
            fMax = 100.0f;
        }
        if (fMax <= 200.0f) {
            if (fMax > 100.0f) {
                fMax = 200.0f;
            }
            f3 = 50.0f;
        } else if (fMax <= 2000.0f) {
            if (fMax > 1200.0f) {
                fMax = 2000.0f;
            }
            f3 = 200.0f;
        }
        float fCeil = f3 * ((float) Math.ceil(fMax / f3));
        getAxisRight().setLabelCount(3, true);
        setYAxisValues(new float[]{0.0f, (fCeil / 2.0f) * 1000.0f, fCeil * 1000.0f}, false);
    }

    public void setConsumptionData(List<ConsumptionCompareData> list) {
        setEntryList(c(list));
    }

    public DailyCustBarChart(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public DailyCustBarChart(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }
}
