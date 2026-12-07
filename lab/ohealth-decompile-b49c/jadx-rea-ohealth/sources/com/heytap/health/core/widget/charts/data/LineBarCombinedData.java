package com.heytap.health.core.widget.charts.data;

import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.CombinedData;
import com.github.mikephil.charting.data.LineDataSet;
import java.util.List;

/* loaded from: classes10.dex */
public class LineBarCombinedData extends CombinedData {
    private final BarDataSet barDataSet;
    private final List<LineDataSet> lineDataSets;

    public LineBarCombinedData(BarDataSet barDataSet, List<LineDataSet> list) {
        this.barDataSet = barDataSet;
        this.lineDataSets = list;
    }

    public BarDataSet getBarDataSet() {
        return this.barDataSet;
    }

    public List<LineDataSet> getLineDataSets() {
        return this.lineDataSets;
    }
}
