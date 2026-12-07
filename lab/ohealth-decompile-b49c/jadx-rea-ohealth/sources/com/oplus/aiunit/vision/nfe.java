package com.oplus.aiunit.vision;

/* loaded from: classes7.dex */
public class nfe {
    public String a;
    public String b;
    public String c;
    public String d;
    public int e;

    public synchronized void a(String str) {
        this.a = str;
    }

    public synchronized void b(String str) {
        this.b = str;
    }

    public synchronized void c(String str) {
        this.d = str;
    }

    public synchronized void d(String str) {
        this.c = str;
    }

    public synchronized void e(int i) {
        this.e = i;
    }

    public String toString() {
        return "PhoneMessage [brand=" + this.a + ", model=" + this.b + ", product=" + this.c + ", osVersion=" + this.d + ", sdkVersion=" + this.e + "]";
    }
}
