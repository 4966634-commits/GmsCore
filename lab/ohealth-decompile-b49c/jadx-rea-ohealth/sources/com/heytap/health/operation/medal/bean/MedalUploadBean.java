package com.heytap.health.operation.medal.bean;

import androidx.annotation.Keep;

@Keep
/* loaded from: classes10.dex */
public class MedalUploadBean {
    private int ackStatus = 1;
    private int breakRecordTimes;
    private String code;
    private int flag;
    private int obtainStatus;
    private long obtainTime;
    private long recordDuration;
    private String remark;
    private String ssoid;

    public int getAckStatus() {
        return this.ackStatus;
    }

    public long getAcquisitionDate() {
        return this.obtainTime;
    }

    public int getBreakRecordTimes() {
        return this.breakRecordTimes;
    }

    public String getCode() {
        return this.code;
    }

    public int getGetResult() {
        return this.obtainStatus;
    }

    public int getMedalFlag() {
        return this.flag;
    }

    public long getRecordDuration() {
        return this.recordDuration;
    }

    public String getRemark() {
        return this.remark;
    }

    public String getSsoid() {
        return this.ssoid;
    }

    public void setAckStatus(int i) {
        this.ackStatus = i;
    }

    public void setAcquisitionDate(long j) {
        this.obtainTime = j;
    }

    public void setBreakRecordTimes(int i) {
        this.breakRecordTimes = i;
    }

    public void setCode(String str) {
        this.code = str;
    }

    public void setGetResult(int i) {
        this.obtainStatus = i;
    }

    public void setMedalFlag(int i) {
        this.flag = i;
    }

    public void setRecordDuration(long j) {
        this.recordDuration = j;
    }

    public void setRemark(String str) {
        this.remark = str;
    }

    public void setSsoid(String str) {
        this.ssoid = str;
    }
}
