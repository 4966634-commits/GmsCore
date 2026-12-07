package com.oplus.aiunit.vision;

import com.heytap.health.core.widget.charts.data.TimeStampedCandleEntry;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class u79 {
    public List<TimeStampedData> a = new ArrayList();
    public List<TimeStampedCandleEntry> b = new ArrayList();
    public List<TimeStampedData> c = new ArrayList();
    public List<TimeStampedData> d = new ArrayList();
    public boolean e;
    public long f;
    public long g;

    public u79 a(long j) {
        f2b.v("HeartRateCardViewModel", "addNullChartData:" + i55.a(j, "yyyy-MM-dd HH:mm:ss"));
        long j2 = j - 1000;
        TimeStampedCandleEntry timeStampedCandleEntry = new TimeStampedCandleEntry();
        timeStampedCandleEntry.setMiddleEndTime(j2);
        timeStampedCandleEntry.setMiddleStartTime(j2);
        timeStampedCandleEntry.setMiddleLow(-10.0f);
        timeStampedCandleEntry.setMiddleHigh(-10.0f);
        timeStampedCandleEntry.setLow(-10.0f);
        timeStampedCandleEntry.setHigh(-10.0f);
        timeStampedCandleEntry.setTimestamp(j2);
        this.b.add(timeStampedCandleEntry);
        return this;
    }

    public long b() {
        return this.f;
    }

    public long c() {
        return this.g;
    }

    public List<TimeStampedData> d() {
        return this.a;
    }

    public List<TimeStampedData> e() {
        return this.d;
    }

    public List<TimeStampedCandleEntry> f() {
        return this.b;
    }

    public List<TimeStampedData> g() {
        return this.c;
    }

    public boolean h() {
        return this.e;
    }

    public void i(long j) {
        this.f = j;
    }

    public void j(long j) {
        this.g = j;
    }

    public void k(List<TimeStampedData> list) {
        this.a = list;
    }

    public void l(boolean z) {
        this.e = z;
    }

    public void m(List<TimeStampedData> list) {
        this.d = list;
    }

    public void n(List<TimeStampedCandleEntry> list) {
        this.b = list;
    }

    public void o(List<TimeStampedData> list) {
        this.c = list;
    }
}
