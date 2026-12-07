package com.heytap.health.core.widget.charts.slice.data.dataHandler;

import com.github.mikephil.charting.charts.BarLineChartBase;
import com.github.mikephil.charting.data.DataSet;
import com.heytap.health.core.widget.charts.slice.SliceParam;
import com.heytap.health.core.widget.charts.slice.constant.SliceConstant;
import com.heytap.health.core.widget.charts.slice.task.factory.AddChartDataFactory;
import com.heytap.health.core.widget.charts.slice.task.factory.DeleteChartDataFactory;
import com.heytap.health.core.widget.charts.slice.task.factory.UpdateChartViewTaskFactory;
import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes10.dex */
public class ChartDataHandler extends DataHandler {
    private static String TAG = "SlicePageUtilExtra";
    private DataSet tempDataSet;

    public ChartDataHandler(SliceParam sliceParam) {
        super(sliceParam);
    }

    private Map initAddTaskParam(boolean z, Object obj) {
        HashMap map = new HashMap();
        map.put(SliceConstant.FETCH_DATA, obj);
        map.put(SliceConstant.DIRECTION, Boolean.valueOf(z));
        map.put(SliceConstant.TEMP_DATASET, this.tempDataSet);
        return map;
    }

    private Map initDelTaskParam(boolean z, float f, float f2) {
        HashMap map = new HashMap();
        map.put(SliceConstant.TEMP_DATASET, this.tempDataSet);
        map.put(SliceConstant.DIRECTION, Boolean.valueOf(z));
        map.put(SliceConstant.DELETE_START, Float.valueOf(f));
        map.put(SliceConstant.DELETE_END, Float.valueOf(f2));
        return map;
    }

    private Map initUpdateTaskParam() {
        HashMap map = new HashMap();
        map.put(SliceConstant.CHART, this.chart);
        map.put(SliceConstant.TEMP_DATASET, this.tempDataSet);
        return map;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.github.mikephil.charting.data.ChartData] */
    @Override // com.heytap.health.core.widget.charts.slice.data.dataHandler.DataHandler
    public void init(BarLineChartBase barLineChartBase) {
        super.init(barLineChartBase);
        this.tempDataSet = ((DataSet) barLineChartBase.getData().getDataSetByIndex(0)).copy();
    }

    @Override // com.heytap.health.core.widget.charts.slice.listener.OnSliceEventListener
    public void onAddDataEventFinished(boolean z, @NotNull float[] fArr) {
        float x = this.tempDataSet.getEntryForIndex(0).getX();
        DataSet dataSet = this.tempDataSet;
        float x2 = dataSet.getEntryForIndex(dataSet.getEntryCount() - 1).getX();
        float f = fArr[0];
        if (x < f || x2 > fArr[1]) {
            commitTask(new DeleteChartDataFactory(), initDelTaskParam(z, f, fArr[1]));
        }
    }

    @Override // com.heytap.health.core.widget.charts.slice.listener.OnSliceEventListener
    public void onDelDataEventFinished() {
        commitUpdateTask(new UpdateChartViewTaskFactory(), initUpdateTaskParam());
    }

    @Override // com.heytap.health.core.widget.charts.slice.listener.OnSliceEventListener
    public void onFetchDataEventFinished(boolean z, Object obj) {
        if (obj != null) {
            commitTask(new AddChartDataFactory(), initAddTaskParam(z, obj));
        }
    }
}
