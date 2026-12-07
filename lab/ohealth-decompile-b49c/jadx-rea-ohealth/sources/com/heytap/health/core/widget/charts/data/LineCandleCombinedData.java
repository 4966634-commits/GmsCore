package com.heytap.health.core.widget.charts.data;

import com.github.mikephil.charting.data.CandleData;
import com.github.mikephil.charting.data.CandleDataSet;
import com.github.mikephil.charting.data.CandleEntry;
import com.github.mikephil.charting.data.CombinedData;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class LineCandleCombinedData extends CombinedData {
    private CandleDataSet candleDataSet;
    private LineDataSet lineDataSet;

    public LineCandleCombinedData() {
    }

    public CandleDataSet getCandleDataSet() {
        return this.candleDataSet;
    }

    public LineDataSet getLineDataSet() {
        return this.lineDataSet;
    }

    public void setCandleDataSet(TimeUnit timeUnit, double d, List<TimeStampedCandleEntry> list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            TimeStampedCandleEntry timeStampedCandleEntry = list.get(i);
            arrayList.add(new HeartRateCandleEntry((float) (timeUnit.timeStampToUnitDouble(timeStampedCandleEntry.getTimestamp()) - d), timeStampedCandleEntry.getHigh(), timeStampedCandleEntry.getLow(), timeStampedCandleEntry.getMiddleHigh(), timeStampedCandleEntry.getMiddleLow(), timeStampedCandleEntry.getMiddleHighV2(), timeStampedCandleEntry.getMiddleLowV2(), timeStampedCandleEntry));
        }
        setCandleDataSet(new CandleDataSet(arrayList, ""));
    }

    public void setLineDataSet(TimeUnit timeUnit, double d, List<TimeStampedData> list, float f) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            TimeStampedData timeStampedData = list.get(i);
            arrayList.add(new Entry((float) (timeUnit.timeStampToUnitDouble(timeStampedData.getTimestamp()) - d), timeStampedData.getY(), timeStampedData));
        }
        LineDataSet lineDataSet = new LineDataSet(arrayList, "");
        lineDataSet.setCircleRadius(f);
        lineDataSet.setDrawCircleHole(false);
        setLineDataSet(lineDataSet);
    }

    public LineCandleCombinedData(List<Entry> list, List<CandleEntry> list2) {
        this.lineDataSet = new LineDataSet(list, "");
        this.candleDataSet = new CandleDataSet(list2, "");
        LineData lineData = new LineData();
        lineData.addDataSet(this.lineDataSet);
        CandleData candleData = new CandleData();
        candleData.addDataSet(this.candleDataSet);
        setData(candleData);
        setData(lineData);
    }

    public void setLineDataSet(List<Entry> list, float f) {
        LineDataSet lineDataSet = new LineDataSet(list, "");
        lineDataSet.setCircleRadius(f);
        lineDataSet.setDrawCircleHole(false);
        setLineDataSet(lineDataSet);
    }

    public void setCandleDataSet(List<CandleEntry> list) {
        setCandleDataSet(new CandleDataSet(list, ""));
    }

    public void setCandleDataSet(CandleDataSet candleDataSet) {
        this.candleDataSet = candleDataSet;
        setData(new CandleData(candleDataSet));
    }

    public void setLineDataSet(LineDataSet lineDataSet) {
        this.lineDataSet = lineDataSet;
        setData(new LineData(lineDataSet));
    }
}
