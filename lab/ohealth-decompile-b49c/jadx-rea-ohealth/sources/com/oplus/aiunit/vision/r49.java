package com.oplus.aiunit.vision;

import com.heytap.health.core.widget.charts.data.TimeStampedCandleEntry;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.healthbase.bean.HealthChartDayBean;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class r49 extends HealthChartDayBean {
    public List<TimeStampedData> a = new ArrayList();
    public List<TimeStampedData> b = new ArrayList();
    public List<TimeStampedCandleEntry> c = new ArrayList();
    public int d = 0;
    public List<TimeStampedData> e = new ArrayList();
    public List<TimeStampedCandleEntry> f = new ArrayList();
    public int g;
    public float h;
    public int i;
    public float j;
    public float k;
    public float l;
    public int m;
    public float n;
    public int o;
    public float p;
    public int q;
    public long r;
    public long s;
    public q49 t;
    public boolean u;
    public TimeStampedData v;

    public void A(int i) {
        this.o = i;
    }

    public void B(float f) {
        this.p = f;
    }

    public void C(int i) {
        this.q = i;
    }

    public void D(float f) {
        this.l = f;
    }

    public void E(int i) {
        this.m = i;
    }

    public void F(List<TimeStampedData> list) {
        this.b = list;
    }

    public void G(List<TimeStampedCandleEntry> list) {
        this.c = list;
    }

    public void H(List<TimeStampedData> list) {
        this.a = list;
    }

    public int a() {
        q49 q49Var = this.t;
        if (q49Var != null) {
            return q49Var.a();
        }
        return 0;
    }

    public float b() {
        return this.j;
    }

    public float c() {
        return this.k;
    }

    public long d() {
        return this.s;
    }

    public q49 e() {
        return this.t;
    }

    public TimeStampedData f() {
        return this.v;
    }

    public int g() {
        q49 q49Var = this.t;
        if (q49Var != null) {
            return q49Var.n();
        }
        return 0;
    }

    public long h() {
        return this.r;
    }

    public List<TimeStampedCandleEntry> i() {
        return this.c;
    }

    public boolean isUndue() {
        return this.d == 1;
    }

    public List<TimeStampedData> j() {
        return this.a;
    }

    public List<TimeStampedCandleEntry> k() {
        return this.f;
    }

    public List<TimeStampedData> l() {
        return this.e;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [java.time.ZonedDateTime] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.time.ZonedDateTime] */
    public void m() {
        LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(System.currentTimeMillis()), ZoneId.systemDefault()).toLocalDate();
        long epochMilli = localDate.atStartOfDay().atZone(ZoneId.systemDefault()).withHour(0).withMinute(0).withSecond(0).withNano(0).toInstant().toEpochMilli();
        long epochMilli2 = localDate.atStartOfDay().plusDays(1L).atZone(ZoneId.systemDefault()).withHour(0).withMinute(0).withSecond(0).withNano(0).toInstant().toEpochMilli() - 1000;
        o(epochMilli, epochMilli2);
        n(epochMilli, epochMilli2);
        p(epochMilli, epochMilli2);
    }

    public void n(long j, long j2) {
        this.c.clear();
        this.c.add(new TimeStampedCandleEntry(j, -10.0f, -10.0f, -10.0f, -10.0f));
        this.c.add(new TimeStampedCandleEntry(j2, -10.0f, -10.0f, -10.0f, -10.0f));
    }

    public void o(long j, long j2) {
        this.a.clear();
        this.a.add(new TimeStampedData(j, -10.0f));
        this.a.add(new TimeStampedData(j2, -10.0f));
    }

    public void p(long j, long j2) {
        this.e.clear();
        this.e.add(new TimeStampedData(j, -10.0f));
        this.e.add(new TimeStampedData(j2, -10.0f));
        this.f.clear();
        this.f.add(new TimeStampedCandleEntry(j, -10.0f, -10.0f, -10.0f, -10.0f));
        this.f.add(new TimeStampedCandleEntry(j2, -10.0f, -10.0f, -10.0f, -10.0f));
        this.curPageTimestamp = j;
        this.r = j;
        this.s = j2 + 1000;
    }

    public boolean q() {
        return this.u;
    }

    public void r(int i) {
        this.i = i;
    }

    public void s(float f) {
        this.j = f;
    }

    public void t(float f) {
        this.k = f;
    }

    public void u(boolean z) {
        this.u = z;
    }

    public void v(q49 q49Var) {
        this.t = q49Var;
    }

    public void w(TimeStampedData timeStampedData) {
        this.v = timeStampedData;
    }

    public void x(int i) {
        this.g = i;
    }

    public void y(float f) {
        this.h = f;
    }

    public void z(float f) {
        this.n = f;
    }
}
