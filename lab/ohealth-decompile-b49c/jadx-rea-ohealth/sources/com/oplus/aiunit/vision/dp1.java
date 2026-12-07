package com.oplus.aiunit.vision;

import com.heytap.databaseengine.model.Spo2Warning;
import com.heytap.databaseengine.model.bloodoxygensaturation.BloodOxygenSaturation;
import com.heytap.health.core.widget.charts.data.HeartRateData;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.healthbase.bean.HealthChartDayBean;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class dp1 extends HealthChartDayBean {
    public int a = 0;
    public List<HeartRateData> b = new ArrayList();
    public List<Spo2Warning> c = new ArrayList();
    public List<TimeStampedData> d = new ArrayList();
    public final List<HeartRateData> e = new ArrayList();
    public int f;
    public int g;
    public long h;
    public long i;
    public BloodOxygenSaturation j;

    public List<HeartRateData> a() {
        return this.b;
    }

    public long b() {
        return this.h;
    }

    public long c() {
        return this.i;
    }

    public long d() {
        return this.h;
    }

    public BloodOxygenSaturation e() {
        return this.j;
    }

    public int f() {
        return this.f;
    }

    public int g() {
        return this.g;
    }

    public long getChartEndTime() {
        return this.i;
    }

    public List<HeartRateData> getUndueDataList() {
        return this.e;
    }

    public List<TimeStampedData> h() {
        return this.d;
    }

    public List<Spo2Warning> i() {
        return this.c;
    }

    public void insertUndueDataList(long j, long j2) {
        this.h = j;
        this.i = j2;
        this.e.clear();
        this.e.add(new HeartRateData(j, 0, 0));
        this.e.add(new HeartRateData(j2, 0, 0));
        this.curPageTimestamp = j;
    }

    public boolean isEmptyData() {
        if (bwa.a(this.b)) {
            return true;
        }
        return this.b.size() == 2 && this.b.get(0).getMaximum() <= 0 && this.b.get(1).getMaximum() <= 0;
    }

    public boolean isUndue() {
        return this.a == 1;
    }

    public boolean j() {
        return (isUndue() || isEmptyData()) ? false : true;
    }

    public void k(List<HeartRateData> list) {
        this.b = list;
    }

    public void l(BloodOxygenSaturation bloodOxygenSaturation) {
        this.j = bloodOxygenSaturation;
    }

    public void m(int i) {
        this.f = i;
    }

    public void n(int i) {
        this.g = i;
    }

    public void o(List<TimeStampedData> list) {
        this.d = list;
    }

    public void p(List<Spo2Warning> list) {
        this.c = list;
    }
}
