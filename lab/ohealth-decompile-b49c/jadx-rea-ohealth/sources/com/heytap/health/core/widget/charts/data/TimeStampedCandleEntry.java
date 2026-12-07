package com.heytap.health.core.widget.charts.data;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes10.dex */
public class TimeStampedCandleEntry {
    private long endTimestamp;
    private float high;
    private float low;
    private long middleEndTime;
    private long middleEndTimeV2;
    private float middleHigh;
    private float middleHighV2;
    private float middleLow;
    private float middleLowV2;
    private long middleStartTime;
    private long middleStartTimeV2;
    private int middleType;
    private int middleTypeV2;
    private long timestamp;

    public TimeStampedCandleEntry() {
    }

    public long getEndTimestamp() {
        return this.endTimestamp;
    }

    public float getHigh() {
        return this.high;
    }

    public float getLow() {
        return this.low;
    }

    public long getMiddleEndTime() {
        return this.middleEndTime;
    }

    public long getMiddleEndTimeV2() {
        return this.middleEndTimeV2;
    }

    public float getMiddleHigh() {
        return this.middleHigh;
    }

    public float getMiddleHighV2() {
        return this.middleHighV2;
    }

    public float getMiddleLow() {
        return this.middleLow;
    }

    public float getMiddleLowV2() {
        return this.middleLowV2;
    }

    public long getMiddleStartTime() {
        return this.middleStartTime;
    }

    public long getMiddleStartTimeV2() {
        return this.middleStartTimeV2;
    }

    public int getMiddleType() {
        return this.middleType;
    }

    public int getMiddleTypeV2() {
        return this.middleTypeV2;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public void setEndTimestamp(long j) {
        this.endTimestamp = j;
    }

    public void setHigh(float f) {
        this.high = f;
    }

    public void setLow(float f) {
        this.low = f;
    }

    public void setMiddleEndTime(long j) {
        this.middleEndTime = j;
    }

    public void setMiddleEndTimeV2(long j) {
        this.middleEndTimeV2 = j;
    }

    public void setMiddleHigh(float f) {
        this.middleHigh = f;
    }

    public void setMiddleHighV2(float f) {
        this.middleHighV2 = f;
    }

    public void setMiddleLow(float f) {
        this.middleLow = f;
    }

    public void setMiddleLowV2(float f) {
        this.middleLowV2 = f;
    }

    public void setMiddleStartTime(long j) {
        this.middleStartTime = j;
    }

    public void setMiddleStartTimeV2(long j) {
        this.middleStartTimeV2 = j;
    }

    public void setMiddleType(int i) {
        this.middleType = i;
    }

    public void setMiddleTypeV2(int i) {
        this.middleTypeV2 = i;
    }

    public void setTimestamp(long j) {
        this.timestamp = j;
    }

    public String toString() {
        return "TimeStampedCandleEntry{timestamp=" + this.timestamp + ", endTimestamp=" + this.endTimestamp + ", low=" + this.low + ", high=" + this.high + ", middleHigh=" + this.middleHigh + ", middleLow=" + this.middleLow + ", middleStartTime=" + this.middleStartTime + ", middleEndTime=" + this.middleEndTime + ", middleType=" + this.middleType + ", middleHighV2=" + this.middleHighV2 + ", middleLowV2=" + this.middleLowV2 + ", middleStartTimeV2=" + this.middleStartTimeV2 + ", middleEndTimeV2=" + this.middleEndTimeV2 + ", middleTypeV2=" + this.middleTypeV2 + AbstractJsonLexerKt.END_OBJ;
    }

    public TimeStampedCandleEntry(long j, float f, float f2, float f3, float f4) {
        this.timestamp = j;
        this.low = f2;
        this.high = f;
        this.middleHigh = f3;
        this.middleLow = f4;
    }

    public TimeStampedCandleEntry(long j, float f, float f2, float f3, float f4, float f5, float f6) {
        this.timestamp = j;
        this.low = f2;
        this.high = f;
        this.middleHigh = f3;
        this.middleLow = f4;
        this.middleHighV2 = f5;
        this.middleLowV2 = f6;
    }
}
