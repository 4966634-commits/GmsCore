package com.heytap.health.core.widget.charts.slice.data.dataHandler;

import android.os.Handler;
import android.os.Looper;
import com.github.mikephil.charting.charts.BarLineChartBase;
import com.github.mikephil.charting.data.DataSet;
import com.heytap.health.core.widget.charts.slice.SliceParam;
import com.heytap.health.core.widget.charts.slice.constant.SliceConstant;
import com.heytap.health.core.widget.charts.slice.listener.OnSliceEventListener;
import com.heytap.health.core.widget.charts.slice.task.factory.SliceTaskFactory;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.iw8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.FutureTask;

/* loaded from: classes10.dex */
public abstract class DataHandler implements OnSliceEventListener {
    private static String TAG = "SliceBaseDataHandler";
    protected BarLineChartBase chart;
    protected SliceParam sliceParam;
    protected Handler mainHandler = new Handler(Looper.getMainLooper());
    protected ExecutorService executorService = iw8.e(TAG);
    protected List<FutureTask> futureTasks = new ArrayList();

    public DataHandler(SliceParam sliceParam) {
        this.sliceParam = sliceParam;
    }

    public void commitTask(SliceTaskFactory sliceTaskFactory, Map map) {
        FutureTask futureTask = new FutureTask(sliceTaskFactory.createTask(this.sliceParam, map), null);
        this.executorService.submit(futureTask);
        this.futureTasks.add(futureTask);
    }

    public void commitUpdateTask(SliceTaskFactory sliceTaskFactory, Map map) {
        FutureTask futureTask = new FutureTask(sliceTaskFactory.createTask(this.sliceParam, map), null);
        this.mainHandler.post(futureTask);
        this.futureTasks.add(futureTask);
    }

    public List<FutureTask> getFutureTasks() {
        return this.futureTasks;
    }

    public SliceParam getSliceParam() {
        return this.sliceParam;
    }

    public void init(BarLineChartBase barLineChartBase) {
        this.chart = barLineChartBase;
    }

    public Map initAddTaskParam(DataSet dataSet, boolean z, Object obj) {
        HashMap map = new HashMap();
        map.put(SliceConstant.FETCH_DATA, obj);
        map.put(SliceConstant.DIRECTION, Boolean.valueOf(z));
        map.put(SliceConstant.TEMP_DATASET, dataSet);
        return map;
    }

    public Map initDelTaskParam(DataSet dataSet, boolean z, float f, float f2) {
        HashMap map = new HashMap();
        map.put(SliceConstant.TEMP_DATASET, dataSet);
        map.put(SliceConstant.DIRECTION, Boolean.valueOf(z));
        map.put(SliceConstant.DELETE_START, Float.valueOf(f));
        map.put(SliceConstant.DELETE_END, Float.valueOf(f2));
        return map;
    }

    public void onDestroy() {
        if (this.futureTasks.size() != 0) {
            this.futureTasks.clear();
        }
    }

    public void waitAllTaskFinished() throws ExecutionException, InterruptedException {
        f2b.o(TAG, "=== waitAllTaskFinished ===");
        try {
            List<FutureTask> futureTasks = getFutureTasks();
            if (futureTasks == null || futureTasks.size() == 0) {
                f2b.g(TAG, "task list is null!!");
                return;
            }
            for (FutureTask futureTask : futureTasks) {
                if (!futureTask.isDone()) {
                    futureTask.get();
                }
            }
            futureTasks.clear();
        } catch (InterruptedException | ExecutionException e) {
            f2b.g(TAG, "waitAllTaskFinished error:" + e.getMessage());
        }
    }
}
