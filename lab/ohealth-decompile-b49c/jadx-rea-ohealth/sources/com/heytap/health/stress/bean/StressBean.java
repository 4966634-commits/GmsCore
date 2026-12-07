package com.heytap.health.stress.bean;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.heytap.databaseengine.model.stress.StressDataStat;
import com.oplus.aiunit.vision.eil;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes11.dex */
public class StressBean {
    private long chartStartTime;
    private boolean showEmptyChart;
    private List<StressDataStat> dataStatList = new ArrayList();
    private List<eil> candleDataList = new ArrayList();

    public long getChartStartTime() {
        return this.chartStartTime;
    }

    public List<StressDataStat> getDataStatList() {
        return this.dataStatList;
    }

    public List<eil> getStressCandleDataList() {
        return this.candleDataList;
    }

    public boolean isShowEmptyChart() {
        return this.showEmptyChart;
    }

    public void setChartStartTime(long j) {
        this.chartStartTime = j;
    }

    public void setDataStatList(List<StressDataStat> list) {
        this.dataStatList = list;
    }

    public void setShowEmptyChart(boolean z) {
        this.showEmptyChart = z;
    }

    public void setStressCandleDataList(List<eil> list) {
        this.candleDataList = list;
    }

    @NonNull
    public String toString() {
        return "StressBean{chartStartTime=" + this.chartStartTime + ", showEmptyChart=" + this.showEmptyChart + ", dataStatList=" + this.dataStatList + ", candleDataList=" + this.candleDataList + AbstractJsonLexerKt.END_OBJ;
    }
}
