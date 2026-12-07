package com.heytap.health.core.widget.charts.data;

import androidx.annotation.NonNull;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.CombinedData;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class SleepCombinedData extends CombinedData {
    private LineDataSet heartRateLineDataSet;
    private SleepDailyDataSet sleepBarDataSet;
    private LineDataSet spo2LineDataSet;

    private float getHeightY(SleepUnitData sleepUnitData, float[] fArr) {
        if (sleepUnitData == null) {
            return 1.0f;
        }
        int type = sleepUnitData.getType();
        if (type == 1) {
            return fArr[1];
        }
        if (type == 2) {
            return fArr[3];
        }
        if (type == 3) {
            return fArr[5];
        }
        if (type != 4) {
            return 1.0f;
        }
        return fArr[7];
    }

    private float getLowY(SleepUnitData sleepUnitData, float[] fArr) {
        if (sleepUnitData == null) {
            return 0.0f;
        }
        int type = sleepUnitData.getType();
        if (type == 1) {
            return fArr[0];
        }
        if (type == 2) {
            return fArr[2];
        }
        if (type == 3) {
            return fArr[4];
        }
        if (type != 4) {
            return 0.0f;
        }
        return fArr[6];
    }

    public LineDataSet getHeartRateLineDataSet() {
        return this.heartRateLineDataSet;
    }

    public SleepDailyDataSet getSleepBarDataSet() {
        return this.sleepBarDataSet;
    }

    public LineDataSet getSpo2LineDataSet() {
        return this.spo2LineDataSet;
    }

    public void setLineDataSet(@NonNull List<TimeStampedData> list, @NonNull List<TimeStampedData> list2, TimeUnit timeUnit, double d) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            TimeStampedData timeStampedData = list.get(i);
            arrayList.add(new Entry((float) (timeUnit.timeStampToUnitDouble(timeStampedData.getTimestamp()) - d), timeStampedData.getY(), timeStampedData));
        }
        this.heartRateLineDataSet = new LineDataSet(arrayList, "");
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < list2.size(); i2++) {
            TimeStampedData timeStampedData2 = list2.get(i2);
            arrayList2.add(new Entry((float) (timeUnit.timeStampToUnitDouble(timeStampedData2.getTimestamp()) - d), timeStampedData2.getY(), timeStampedData2));
        }
        LineDataSet lineDataSet = new LineDataSet(arrayList2, "");
        this.spo2LineDataSet = lineDataSet;
        setData(new LineData(this.heartRateLineDataSet, lineDataSet));
    }

    public void setSleepBarDataSet(List<SleepUnitData> list, double d, TimeUnit timeUnit, float[] fArr) {
        if (fArr == null || fArr.length < 8) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            SleepUnitData sleepUnitData = list.get(i);
            arrayList.add(new SleepDailyEntry((float) (timeUnit.timeStampToUnitDouble(sleepUnitData.getTimestamp()) - d), (float) (sleepUnitData.getDuration() / timeUnit.getUnit()), getLowY(sleepUnitData, fArr), getHeightY(sleepUnitData, fArr), sleepUnitData));
        }
        SleepDailyDataSet sleepDailyDataSet = new SleepDailyDataSet(arrayList, "Sleep daily chart");
        this.sleepBarDataSet = sleepDailyDataSet;
        setData(new BarData(sleepDailyDataSet));
    }
}
