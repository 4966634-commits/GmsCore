package com.heytap.health.sleep.disturb.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.lifecycle.MutableLiveData;
import com.github.mikephil.charting.data.LineDataSet;
import com.heytap.health.core.widget.charts.LineBarCombinedChart;
import com.heytap.health.core.widget.charts.data.LineBarCombinedData;
import com.heytap.health.sleep.disturb.bean.DisturbCombinedData;
import com.heytap.health.sleep.disturb.ui.card.TendencyCard;
import com.oplus.aiunit.vision.uc6;
import java.util.List;

/* loaded from: classes11.dex */
public class DisturbCombinedChart extends LineBarCombinedChart {
    public final MutableLiveData<Boolean> i;
    public TendencyCard.Type j;
    public long k;
    public long l;

    public DisturbCombinedChart(Context context) {
        super(context);
        this.i = new MutableLiveData<>();
        this.j = TendencyCard.Type.FALL_SLEEP;
    }

    public final float b(LineBarCombinedData lineBarCombinedData) {
        List<T> values;
        float y = 0.0f;
        if (lineBarCombinedData.getBarDataSet() != null && (values = lineBarCombinedData.getBarDataSet().getValues()) != 0) {
            for (T t : values) {
                if (t.getY() > y) {
                    y = t.getY();
                }
            }
        }
        if (lineBarCombinedData.getLineDataSets() != null) {
            float fC = c(this.j == TendencyCard.Type.FALL_SLEEP ? lineBarCombinedData.getLineDataSets().get(0) : lineBarCombinedData.getLineDataSets().get(1));
            if (fC > y) {
                y = fC;
            }
        }
        return uc6.o((int) y);
    }

    public final float c(LineDataSet lineDataSet) {
        List<T> values;
        float y = 0.0f;
        if (lineDataSet != null && (values = lineDataSet.getValues()) != 0) {
            for (T t : values) {
                if (t.getY() > y) {
                    y = t.getY();
                }
            }
        }
        return y;
    }

    public final void d(LineBarCombinedData lineBarCombinedData) {
        e(b(lineBarCombinedData));
    }

    public final void e(float f) {
        getAxisRight().removeAllLimitLines();
        setYAxisRightValues(new float[]{0.0f, f / 2.0f, f});
    }

    public long getFullSleepMax() {
        return this.l;
    }

    public long getFullSleepMin() {
        return this.k;
    }

    public MutableLiveData<Boolean> getUpdateChartLiveData() {
        return this.i;
    }

    @Override // com.heytap.health.core.widget.charts.LineBarCombinedChart
    public void setCombinedData(LineBarCombinedData lineBarCombinedData) {
        super.setCombinedData(lineBarCombinedData);
        this.i.postValue(Boolean.TRUE);
        d(lineBarCombinedData);
    }

    public void setDisturbCombinedData(DisturbCombinedData disturbCombinedData) {
        this.k = disturbCombinedData.getFallSleepMin();
        this.l = disturbCombinedData.getFallSleepMax();
        setCombinedData(disturbCombinedData);
    }

    public void setType(TendencyCard.Type type) {
        this.j = type;
        TendencyCard.Type type2 = TendencyCard.Type.FALL_SLEEP;
        setLineSelectDataIndex(type == type2 ? 0 : 1);
        getAxisLeft().setEnabled(type == type2);
    }

    public DisturbCombinedChart(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = new MutableLiveData<>();
        this.j = TendencyCard.Type.FALL_SLEEP;
    }

    public DisturbCombinedChart(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = new MutableLiveData<>();
        this.j = TendencyCard.Type.FALL_SLEEP;
    }
}
