package com.heytap.health.main.bean;

import androidx.annotation.Keep;

@Keep
/* loaded from: classes10.dex */
public class SportRecordCardBean {
    private String courseId;
    private String courseName;
    private String courseValue;
    private long endTime;
    private long startTime;
    private String valueUnit;

    public String getCourseId() {
        return this.courseId;
    }

    public String getCourseName() {
        return this.courseName;
    }

    public String getCourseValue() {
        return this.courseValue;
    }

    public long getEndTime() {
        return this.endTime;
    }

    public long getStartTime() {
        return this.startTime;
    }

    public String getValueUnit() {
        return this.valueUnit;
    }

    public void setCourseId(String str) {
        this.courseId = str;
    }

    public void setCourseName(String str) {
        this.courseName = str;
    }

    public void setCourseValue(String str) {
        this.courseValue = str;
    }

    public void setEndTime(long j) {
        this.endTime = j;
    }

    public void setStartTime(long j) {
        this.startTime = j;
    }

    public void setValueUnit(String str) {
        this.valueUnit = str;
    }
}
