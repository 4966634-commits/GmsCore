package com.heytap.health.stress.bean;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.heytap.databaseengine.model.stress.StressDataStat;
import com.heytap.health.healthbase.bean.HealthChartDayBean;
import com.oplus.aiunit.vision.bpl;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes11.dex */
public class StressDayBean extends HealthChartDayBean {
    private float balance;
    private int lastStress;
    private int maxStressIndex;
    private long startTime;
    private int style = 0;
    private List<StressDataStat> halfHourData = new ArrayList();
    private List<StressTSData> dataList = new ArrayList();
    private List<StressTSData> undueDataList = new ArrayList();

    public float getBalance() {
        return this.balance;
    }

    public long getChartEndTime() {
        if (isUndue() && this.undueDataList.size() > 0) {
            return this.undueDataList.get(r2.size() - 1).getTimestamp();
        }
        if (this.dataList.size() <= 0) {
            return 0L;
        }
        return this.dataList.get(r2.size() - 1).getTimestamp();
    }

    public List<StressTSData> getDataList() {
        return this.dataList;
    }

    public List<StressDataStat> getHalfHourData() {
        return this.halfHourData;
    }

    public int getLastStress() {
        return this.lastStress;
    }

    public int getMaxStressIndex() {
        return this.maxStressIndex;
    }

    public long getStartTime() {
        return this.startTime;
    }

    public int getStyle() {
        return this.style;
    }

    public List<StressTSData> getUndueDataList() {
        return this.undueDataList;
    }

    public StressDayBean insertCurTimeEmptyData() {
        long jD = bpl.d();
        long jC = bpl.c();
        this.dataList.add(new StressTSData(jD, 0.0f));
        this.dataList.add(new StressTSData(jC, 0.0f));
        this.curPageTimestamp = jD;
        return this;
    }

    public void insertEmptyData(long j, long j2) {
        this.dataList.clear();
        this.dataList.add(new StressTSData(j, 0.0f));
        this.dataList.add(new StressTSData(j2, 0.0f));
    }

    public void insertUndueDataList(long j, long j2) {
        this.undueDataList.clear();
        this.undueDataList.add(new StressTSData(j, 0.0f));
        this.undueDataList.add(new StressTSData(j2, 0.0f));
        this.curPageTimestamp = j;
    }

    public boolean isEmptyData() {
        if (this.dataList.isEmpty()) {
            return true;
        }
        return this.dataList.size() == 2 && this.dataList.get(0).getY() <= 0.0f && this.dataList.get(1).getY() <= 0.0f;
    }

    public boolean isUndue() {
        return this.style == 1;
    }

    public void setBalance(float f) {
        this.balance = f;
    }

    public void setDataList(List<StressTSData> list) {
        this.dataList = list;
        if (list.isEmpty()) {
            return;
        }
        this.lastStress = (int) this.dataList.get(r2.size() - 1).getY();
    }

    public void setHalfHourData(List<StressDataStat> list) {
        this.halfHourData = list;
    }

    public void setLastStress(int i) {
        this.lastStress = i;
    }

    public void setMaxStressIndex(int i) {
        this.maxStressIndex = i;
    }

    public void setStartTime(long j) {
        this.startTime = j;
    }

    public void setStyle(int i) {
        this.style = i;
    }

    @NonNull
    public String toString() {
        return "StressDayBean{style=" + this.style + ", startTime=" + this.startTime + ", halfHourData=" + this.halfHourData + ", dataList=" + this.dataList + ", undueDataList=" + this.undueDataList + ", lastStress=" + this.lastStress + ", maxStressIndex=" + this.maxStressIndex + ", balance=" + this.balance + AbstractJsonLexerKt.END_OBJ;
    }
}
