package com.oplus.aiunit.vision;

import java.text.SimpleDateFormat;

/* loaded from: classes7.dex */
public class s3 {
    public long a;
    public int b;
    public String c;
    public String d;
    public int e;
    public int f;

    public void a(int i) {
        this.b = i;
    }

    public void b(String str) {
        this.c = str;
    }

    public void c(int i) {
        this.f = i;
    }

    public void d(int i) {
        this.e = i;
    }

    public void e(long j) {
        this.a = j;
        this.d = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(Long.valueOf(j * 1000));
    }

    public String toString() {
        return "ATLogItem [utc=" + this.a + ", date=" + this.d + ", errorCode=" + this.b + ", len=" + this.e + ", invertLen=" + this.f + ", errorContent=" + this.c + "]";
    }
}
