package com.heytap.health.core.widget.charts.data;

import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import java.util.List;

/* loaded from: classes10.dex */
public class FillBarDataSet extends BarDataSet {
    public FillBarDataSet(List<BarEntry> list, String str) {
        super(list, str);
    }

    private void getRealValues() {
        List<T> values = getValues();
        for (int i = 0; i < values.size(); i++) {
            ((BarEntry) values.get(i)).setVals(new float[]{((BarEntry) values.get(i)).getYVals()[0], ((BarEntry) values.get(i)).getYVals()[1] - ((BarEntry) values.get(i)).getYVals()[0]});
        }
        setValues(values);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public float getXByY(float f) {
        float x = 0.0f;
        for (int i = 0; i < getEntryCount(); i++) {
            if (((BarEntry) getEntryForIndex(i)).getYVals()[1] == f && ((BarEntry) getEntryForIndex(i)).getX() > x) {
                x = ((BarEntry) getEntryForIndex(i)).getX();
            }
        }
        return x;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.github.mikephil.charting.data.DataSet, com.github.mikephil.charting.interfaces.datasets.IDataSet
    public float getYMin() {
        float f = ((BarEntry) getEntryForIndex(0)).getYVals()[0];
        for (int i = 0; i < getEntryCount(); i++) {
            if (((BarEntry) getEntryForIndex(i)).getYVals()[0] < f) {
                f = ((BarEntry) getEntryForIndex(i)).getYVals()[0];
            }
        }
        return f;
    }

    public FillBarDataSet(List<BarEntry> list) {
        this(list, "");
        getRealValues();
    }
}
