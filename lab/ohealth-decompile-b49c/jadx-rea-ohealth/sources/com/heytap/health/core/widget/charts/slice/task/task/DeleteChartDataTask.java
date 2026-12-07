package com.heytap.health.core.widget.charts.slice.task.task;

import com.github.mikephil.charting.data.DataSet;
import com.github.mikephil.charting.data.Entry;
import com.heytap.health.core.widget.charts.slice.SliceParam;
import com.heytap.health.core.widget.charts.slice.constant.SliceConstant;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.f2b;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public class DeleteChartDataTask extends BaseDataTask {
    private static String TAG = "SliceDelTask";

    public DeleteChartDataTask(SliceParam sliceParam, Map map) {
        super(sliceParam, map);
    }

    private void deleteData() {
        f2b.o(TAG, "deleteData");
        List<Entry> values = ((DataSet) this.map.get(SliceConstant.TEMP_DATASET)).getValues();
        boolean zBooleanValue = ((Boolean) this.map.get(SliceConstant.DIRECTION)).booleanValue();
        float fFloatValue = ((Float) this.map.get(SliceConstant.DELETE_START)).floatValue();
        float fFloatValue2 = ((Float) this.map.get(SliceConstant.DELETE_END)).floatValue();
        f2b.o(TAG, "before remove data size:" + values.size());
        if (values.size() > 0) {
            if (zBooleanValue) {
                deleteData(values, fFloatValue2, true);
            } else {
                deleteData(values, fFloatValue, false);
            }
        }
    }

    private String printValues(List<Entry> list) {
        if (list == null || list.size() <= 0) {
            return "values == null!!";
        }
        StringBuilder sb = new StringBuilder();
        for (Entry entry : list) {
            sb.append("(");
            sb.append(entry.getX());
            sb.append(Consistents.CONTACT_DOS);
            sb.append(entry.getY());
            sb.append(")");
        }
        return sb.toString();
    }

    @Override // java.lang.Runnable
    public void run() {
        Map map = this.map;
        if (map == null) {
            f2b.g(TAG, "get data map == null!!");
            return;
        }
        if (map.get(SliceConstant.DELETE_START) == null || this.map.get(SliceConstant.DELETE_END) == null) {
            f2b.g(TAG, "delStart == null || delEnd == null!");
        } else if (this.map.get(SliceConstant.DIRECTION) == null) {
            f2b.g(TAG, "direction == null!!");
        } else {
            deleteData();
        }
    }

    private void deleteData(List<Entry> list, float f, boolean z) {
        f2b.o(TAG, "target:" + f + ",left:" + z);
        if (list.size() > 0) {
            Iterator<Entry> it = list.iterator();
            int i = 0;
            while (it.hasNext()) {
                Entry next = it.next();
                if (z && next.getX() <= f) {
                    it.remove();
                } else if (!z && next.getX() >= f) {
                    it.remove();
                }
                i++;
            }
            if (i == 0) {
                f2b.o(TAG, "did not deleteData!!");
                return;
            }
            f2b.o(TAG, "remove " + i + " entry,after remove data values.size:" + list.size());
        }
    }
}
