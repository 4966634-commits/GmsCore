package com.heytap.health.core.widget.charts.slice.task.factory;

import com.heytap.health.core.widget.charts.slice.SliceParam;
import com.heytap.health.core.widget.charts.slice.task.task.BaseDataTask;
import com.heytap.health.core.widget.charts.slice.task.task.DeleteChartDataTask;
import java.util.Map;

/* loaded from: classes10.dex */
public class DeleteChartDataFactory implements SliceTaskFactory {
    @Override // com.heytap.health.core.widget.charts.slice.task.factory.SliceTaskFactory
    public BaseDataTask createTask(SliceParam sliceParam, Map map) {
        return new DeleteChartDataTask(sliceParam, map);
    }
}
