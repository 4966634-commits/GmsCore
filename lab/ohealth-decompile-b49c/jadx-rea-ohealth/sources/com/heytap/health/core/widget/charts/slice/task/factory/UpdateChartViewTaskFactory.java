package com.heytap.health.core.widget.charts.slice.task.factory;

import com.heytap.health.core.widget.charts.slice.SliceParam;
import com.heytap.health.core.widget.charts.slice.task.task.BaseDataTask;
import com.heytap.health.core.widget.charts.slice.task.task.UpdateChartViewTask;
import java.util.Map;

/* loaded from: classes10.dex */
public class UpdateChartViewTaskFactory implements SliceTaskFactory {
    @Override // com.heytap.health.core.widget.charts.slice.task.factory.SliceTaskFactory
    public BaseDataTask createTask(SliceParam sliceParam, Map map) {
        return new UpdateChartViewTask(sliceParam, map);
    }
}
