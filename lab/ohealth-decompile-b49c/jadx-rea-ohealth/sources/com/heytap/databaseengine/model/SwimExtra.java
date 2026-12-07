package com.heytap.databaseengine.model;

import androidx.annotation.Keep;

@Keep
/* loaded from: classes8.dex */
public class SwimExtra {
    private int activeDuration;
    private long bsPoolLength;
    private long bsSwimDistance;
    private int lap;
    private String lapDetail;
    private int poolLength;
    private int stroke;
    private String swimType;

    public int getActiveDuration() {
        return this.activeDuration;
    }

    public long getBsPoolLength() {
        return this.bsPoolLength;
    }

    public long getBsSwimDistance() {
        return this.bsSwimDistance;
    }

    public int getLap() {
        return this.lap;
    }

    public String getLapDetail() {
        String str = this.lapDetail;
        return str == null ? "" : str;
    }

    public int getPoolLength() {
        return this.poolLength;
    }

    public int getStroke() {
        return this.stroke;
    }

    public String getSwimType() {
        return this.swimType;
    }

    public void setActiveDuration(int i) {
        this.activeDuration = i;
    }

    public void setBsPoolLength(long j) {
        this.bsPoolLength = j;
    }

    public void setBsSwimDistance(long j) {
        this.bsSwimDistance = j;
    }

    public void setLap(int i) {
        this.lap = i;
    }

    public void setLapDetail(String str) {
        this.lapDetail = str;
    }

    public void setPoolLength(int i) {
        this.poolLength = i;
    }

    public void setStroke(int i) {
        this.stroke = i;
    }

    public void setSwimType(String str) {
        this.swimType = str;
    }
}
