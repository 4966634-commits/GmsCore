package com.oplus.aiunit.vision;

import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;

/* loaded from: classes9.dex */
public class i0q implements h0q {
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public TimeZone o;
    public int p;
    public boolean q;
    public boolean r;
    public boolean s;

    public i0q() {
        this.i = 0;
        this.j = 0;
        this.k = 0;
        this.l = 0;
        this.m = 0;
        this.n = 0;
        this.o = null;
        this.q = false;
        this.r = false;
        this.s = false;
    }

    @Override // com.oplus.aiunit.vision.h0q
    public void A(int i) {
        if (i < 1) {
            this.j = 1;
        } else if (i > 12) {
            this.j = 12;
        } else {
            this.j = i;
        }
        this.q = true;
    }

    @Override // com.oplus.aiunit.vision.h0q
    public void D(int i) {
        this.l = Math.min(Math.abs(i), 23);
        this.r = true;
    }

    @Override // com.oplus.aiunit.vision.h0q
    public void E(int i) {
        this.m = Math.min(Math.abs(i), 59);
        this.r = true;
    }

    @Override // com.oplus.aiunit.vision.h0q
    public void F(int i) {
        this.i = Math.min(Math.abs(i), 9999);
        this.q = true;
    }

    @Override // com.oplus.aiunit.vision.h0q
    public void G(int i) {
        this.n = Math.min(Math.abs(i), 59);
        this.r = true;
    }

    public String a() {
        return fw9.c(this);
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        long timeInMillis = y().getTimeInMillis() - ((h0q) obj).y().getTimeInMillis();
        return (int) Math.signum(timeInMillis != 0 ? timeInMillis : this.p - r5.v());
    }

    @Override // com.oplus.aiunit.vision.h0q
    public int getDay() {
        return this.k;
    }

    @Override // com.oplus.aiunit.vision.h0q
    public int getHour() {
        return this.l;
    }

    @Override // com.oplus.aiunit.vision.h0q
    public int getMinute() {
        return this.m;
    }

    @Override // com.oplus.aiunit.vision.h0q
    public int getMonth() {
        return this.j;
    }

    @Override // com.oplus.aiunit.vision.h0q
    public int getSecond() {
        return this.n;
    }

    @Override // com.oplus.aiunit.vision.h0q
    public TimeZone getTimeZone() {
        return this.o;
    }

    @Override // com.oplus.aiunit.vision.h0q
    public int getYear() {
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.h0q
    public boolean s() {
        return this.r;
    }

    @Override // com.oplus.aiunit.vision.h0q
    public void setTimeZone(TimeZone timeZone) {
        this.o = timeZone;
        this.r = true;
        this.s = true;
    }

    @Override // com.oplus.aiunit.vision.h0q
    public boolean t() {
        return this.q;
    }

    public String toString() {
        return a();
    }

    @Override // com.oplus.aiunit.vision.h0q
    public int v() {
        return this.p;
    }

    @Override // com.oplus.aiunit.vision.h0q
    public boolean w() {
        return this.s;
    }

    @Override // com.oplus.aiunit.vision.h0q
    public void x(int i) {
        if (i < 1) {
            this.k = 1;
        } else if (i > 31) {
            this.k = 31;
        } else {
            this.k = i;
        }
        this.q = true;
    }

    @Override // com.oplus.aiunit.vision.h0q
    public Calendar y() {
        GregorianCalendar gregorianCalendar = (GregorianCalendar) Calendar.getInstance(Locale.US);
        gregorianCalendar.setGregorianChange(new Date(Long.MIN_VALUE));
        if (this.s) {
            gregorianCalendar.setTimeZone(this.o);
        }
        gregorianCalendar.set(1, this.i);
        gregorianCalendar.set(2, this.j - 1);
        gregorianCalendar.set(5, this.k);
        gregorianCalendar.set(11, this.l);
        gregorianCalendar.set(12, this.m);
        gregorianCalendar.set(13, this.n);
        gregorianCalendar.set(14, this.p / 1000000);
        return gregorianCalendar;
    }

    @Override // com.oplus.aiunit.vision.h0q
    public void z(int i) {
        this.p = i;
        this.r = true;
    }

    public i0q(Calendar calendar) {
        this.i = 0;
        this.j = 0;
        this.k = 0;
        this.l = 0;
        this.m = 0;
        this.n = 0;
        this.o = null;
        this.q = false;
        this.r = false;
        this.s = false;
        Date time = calendar.getTime();
        TimeZone timeZone = calendar.getTimeZone();
        GregorianCalendar gregorianCalendar = (GregorianCalendar) Calendar.getInstance(Locale.US);
        gregorianCalendar.setGregorianChange(new Date(Long.MIN_VALUE));
        gregorianCalendar.setTimeZone(timeZone);
        gregorianCalendar.setTime(time);
        this.i = gregorianCalendar.get(1);
        this.j = gregorianCalendar.get(2) + 1;
        this.k = gregorianCalendar.get(5);
        this.l = gregorianCalendar.get(11);
        this.m = gregorianCalendar.get(12);
        this.n = gregorianCalendar.get(13);
        this.p = gregorianCalendar.get(14) * 1000000;
        this.o = gregorianCalendar.getTimeZone();
        this.s = true;
        this.r = true;
        this.q = true;
    }
}
