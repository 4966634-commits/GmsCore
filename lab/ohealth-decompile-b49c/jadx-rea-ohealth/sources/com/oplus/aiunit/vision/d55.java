package com.oplus.aiunit.vision;

import com.garmin.fit.Fit;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes9.dex */
public class d55 implements Comparable<d55> {
    public static final long k = Fit.y.longValue();
    public static final Map<Long, String> l;
    public long i;
    public double j;

    static {
        HashMap map = new HashMap();
        l = map;
        map.put(268435456L, "MIN");
    }

    public d55(Date date) {
        this.i = (date.getTime() - 631065600000L) / 1000;
        this.j = ((date.getTime() - 631065600000L) % 1000) / 1000.0d;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(d55 d55Var) {
        return this.i == d55Var.h().longValue() ? Double.compare(this.j, d55Var.f().doubleValue()) : this.i > d55Var.h().longValue() ? 1 : -1;
    }

    public Date c() {
        return new Date((this.i * 1000) + Math.round(this.j * 1000.0d) + 631065600000L);
    }

    public Double f() {
        return new Double(this.j);
    }

    public Long h() {
        return new Long(this.i);
    }

    public String toString() {
        return c().toString();
    }
}
