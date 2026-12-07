package com.heytap.health.core.widget.charts.slice.task.task;

import com.github.mikephil.charting.charts.BarLineChartBase;
import com.github.mikephil.charting.data.DataSet;
import com.heytap.health.core.widget.charts.slice.SliceParam;
import com.heytap.health.core.widget.charts.slice.constant.SliceConstant;
import com.oplus.aiunit.vision.f2b;
import java.util.Map;

/* loaded from: classes10.dex */
public class UpdateChartViewTask extends BaseDataTask {
    private static String TAG = "SlicePageUtilExtra";

    public UpdateChartViewTask(SliceParam sliceParam, Map map) {
        super(sliceParam, map);
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [com.github.mikephil.charting.data.ChartData] */
    /* JADX WARN: Type inference failed for: r3v5, types: [com.github.mikephil.charting.data.ChartData] */
    private void updateChart() {
        BarLineChartBase barLineChartBase = (BarLineChartBase) this.map.get(SliceConstant.CHART);
        if (barLineChartBase.getData() == 0) {
            return;
        }
        DataSet dataSet = (DataSet) this.map.get(SliceConstant.TEMP_DATASET);
        DataSet dataSet2 = (DataSet) barLineChartBase.getData().getDataSetByIndex(0);
        dataSet2.setValues(dataSet.getValues());
        dataSet2.notifyDataSetChanged();
        barLineChartBase.getData().notifyDataChanged();
        barLineChartBase.notifyDataSetChanged();
        barLineChartBase.postInvalidate();
        f2b.o(TAG, "update chart end");
    }

    @Override // java.lang.Runnable
    public void run() {
        Map map = this.map;
        if (map == null || map.get(SliceConstant.CHART) == null || this.map.get(SliceConstant.TEMP_DATASET) == null) {
            return;
        }
        updateChart();
    }
}
