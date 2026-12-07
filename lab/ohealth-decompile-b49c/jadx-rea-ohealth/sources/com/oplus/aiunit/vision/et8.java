package com.oplus.aiunit.vision;

import com.heytap.health.healthbase.bean.HealthChartDayBean;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* loaded from: classes10.dex */
public abstract class et8<T> {
    public long b;
    public int c;
    public long d;
    public long e;
    public long f;
    public long g;
    public long h;
    public long i;
    public int k;
    public int l;
    public int m;
    public ct8 o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public int u;
    public boolean v;
    public final String a = "ViewpagePagin";
    public int j = 10;
    public List<T> n = new ArrayList();
    public final int t = 30;

    public et8(int i, long j, ct8 ct8Var) {
        this.c = i >= 24 ? 0 : i;
        this.o = ct8Var;
        this.b = j;
        b();
    }

    public static /* synthetic */ int a(Object obj, Object obj2) {
        if ((obj instanceof HealthChartDayBean) && (obj2 instanceof HealthChartDayBean)) {
            return Long.compare(((HealthChartDayBean) obj).getCurPageTimestamp(), ((HealthChartDayBean) obj2).getCurPageTimestamp());
        }
        return 0;
    }

    public final void b() {
        f2b.o("ViewpagePagin", "chart last data time:" + this.b + "/" + i55.a(this.b, "yyyy-MM-dd HH:mm:ss"));
        LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(this.b), ZoneId.systemDefault());
        int i = this.c;
        if (i == 0) {
            this.f = localDateTimeOfInstant.withHour(i).withMinute(0).withSecond(0).withNano(0).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
            this.g = localDateTimeOfInstant.plusDays(1L).withHour(this.c).withMinute(0).withSecond(0).withNano(0).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() - 1000;
        } else {
            this.f = localDateTimeOfInstant.minusDays(1L).withHour(this.c).withMinute(0).withSecond(0).withNano(0).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
            this.g = localDateTimeOfInstant.withHour(this.c).withMinute(0).withSecond(0).withNano(0).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() - 1000;
        }
    }

    public final void c() {
        this.p = false;
        this.q = false;
        int i = this.l;
        int i2 = this.k;
        if (i >= i2) {
            this.l = i2;
            this.p = true;
        }
        if (this.m <= 0) {
            this.m = 0;
            this.q = true;
        }
    }

    public final void d() {
        f2b.o("ViewpagePagin", "computeOffsetTime /pagingCount:" + this.j + "/maxCount:" + this.k + "/curStartOffIndex:" + this.l + "/curEndOffIndex:" + this.m);
        c();
        LocalDateTime localDateTimeMinusDays = LocalDateTime.ofInstant(Instant.ofEpochMilli(this.f), ZoneId.systemDefault()).minusDays((long) this.l);
        LocalDateTime localDateTimeMinusDays2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(this.g), ZoneId.systemDefault()).minusDays((long) this.m);
        this.h = localDateTimeMinusDays.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
        long epochMilli = localDateTimeMinusDays2.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
        this.i = epochMilli;
        long j = this.h;
        long j2 = this.d;
        if (j < j2) {
            this.h = j2;
        }
        long j3 = this.e;
        if (epochMilli > j3) {
            this.i = j3;
        }
    }

    public int e() {
        return this.u;
    }

    public List<T> f() {
        return this.n;
    }

    public void g(int i, long j) {
        f2b.o("ViewpagePagin", "onPageSelected:" + i55.a(j, "yyyy-MM-dd HH:mm:ss"));
        int i2 = this.k;
        if (i2 <= this.j) {
            f2b.o("ViewpagePagin", "already load all data");
            return;
        }
        if (this.v) {
            f2b.o("ViewpagePagin", "lock ing ...");
            return;
        }
        this.u = i;
        if (this.l >= i2 && i <= 0) {
            f2b.o("ViewpagePagin", "slide to left end");
            return;
        }
        if (this.m <= 0 && ((i >= 29 || this.n.size() < 30) && i > 0)) {
            f2b.o("ViewpagePagin", "slide to right end");
            return;
        }
        if (i == this.n.size() - 1 && this.n.size() < 30) {
            f2b.o("ViewpagePagin", "slide to right end 2");
            return;
        }
        if (i == 0) {
            int iH = h(j);
            if (iH <= 0) {
                f2b.o("ViewpagePagin", "slide to left end v3");
                return;
            }
            this.v = true;
            this.l = this.j + iH;
            this.m = iH + 1;
            this.r = true;
            f2b.o("ViewpagePagin", "loading left data");
            i();
            return;
        }
        if (i == this.n.size() - 1) {
            int iH2 = h(j);
            if (iH2 <= 0) {
                f2b.o("ViewpagePagin", "slide to right end v3");
                return;
            }
            this.v = true;
            this.l = iH2 - 1;
            this.m = iH2 - this.j;
            this.s = true;
            f2b.o("ViewpagePagin", "loading right data");
            i();
        }
    }

    public final int h(long j) {
        int epochDay = (int) (LocalDateTime.ofInstant(Instant.ofEpochMilli(this.f), ZoneId.systemDefault()).toLocalDate().toEpochDay() - LocalDateTime.ofInstant(Instant.ofEpochMilli(j), ZoneId.systemDefault()).toLocalDate().toEpochDay());
        if (epochDay <= 1) {
            this.q = true;
            return epochDay;
        }
        if (epochDay >= this.k) {
            this.p = true;
        }
        return epochDay;
    }

    public final void i() {
        d();
        if (this.o != null) {
            f2b.o("ViewpagePagin", "requestCallback loadLeft:" + this.r + "/loadRight:" + this.s + "leftEnd:" + this.p + "rightEnd:" + this.q + "/sendStartTimestamp:" + i55.a(this.h, "yyyy-MM-dd HH:mm:ss") + "/sendEndTimestamp:" + i55.a(this.i, "yyyy-MM-dd HH:mm:ss"));
            this.o.a(this.h, this.i);
        }
    }

    public abstract void j();

    public void k(long j, boolean z) {
        LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(j), ZoneId.systemDefault());
        this.d = (localDateTimeOfInstant.getHour() >= this.c ? LocalDateTime.of(localDateTimeOfInstant.toLocalDate(), LocalTime.MIN).withHour(this.c).withMinute(0).withSecond(0).withNano(0) : LocalDateTime.of(localDateTimeOfInstant.toLocalDate().minusDays(1L), LocalTime.MIN).withHour(this.c).withMinute(0).withSecond(0).withNano(0)).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
        f2b.o("ViewpagePagin", "first:" + i55.a(this.d, "yyyy-MM-dd HH:mm:ss") + "/time:" + this.d);
        this.e = this.g;
        int epochDay = (int) (LocalDateTime.ofInstant(Instant.ofEpochMilli(this.e), ZoneId.systemDefault()).toLocalDate().toEpochDay() - LocalDateTime.ofInstant(Instant.ofEpochMilli(this.d), ZoneId.systemDefault()).toLocalDate().toEpochDay());
        this.k = epochDay;
        if (z) {
            this.k = epochDay - 1;
        }
        int i = this.j;
        int i2 = this.k;
        if (i > i2) {
            this.j = i2;
        }
        this.l += this.j;
        this.m = 0;
        this.r = true;
        i();
    }

    public void l(long j) {
        this.b = j;
        b();
    }

    public final void m(int i) {
        if (this.n.size() <= 0) {
            this.u = i - 1;
        } else if (this.r) {
            this.u = i;
        } else if (this.s) {
            this.u = 29 - i;
        }
        f2b.o("ViewpagePagin", "setCurrentItemIndex currentItemIndex:" + this.u);
    }

    public List<T> n(List<T> list) {
        m(list.size());
        j();
        this.n.addAll(list);
        Collections.sort(this.n, new Comparator() { // from class: com.oplus.aiunit.vision.dt8
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return et8.a(obj, obj2);
            }
        });
        if (this.n.size() > 30) {
            if (this.r) {
                while (30 < this.n.size()) {
                    this.n.remove(30);
                }
            } else if (this.s) {
                while (this.n.size() - 30 > 0) {
                    this.n.remove(0);
                }
            }
        }
        p();
        this.r = false;
        this.s = false;
        this.v = false;
        f2b.o("ViewpagePagin", "setData pageDataList size:" + list.size() + "/mDataList size:" + this.n.size());
        return this.n;
    }

    public void o(int i) {
        this.j = i;
    }

    public abstract void p();
}
