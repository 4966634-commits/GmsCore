package com.oplus.aiunit.vision;

import java.util.HashMap;

/* loaded from: classes2.dex */
public class y2b {
    public Object b;
    public String c;
    public byte d;
    public String e;
    public HashMap<String, String> f;
    public Boolean g = null;
    public long a = System.currentTimeMillis();

    public y2b(String str, Object obj, byte b, String str2, HashMap<String, String> map, msa msaVar) {
        this.b = obj;
        this.e = str;
        this.d = b;
        this.c = str2;
        this.f = map;
    }

    public HashMap<String, String> a() {
        return this.f;
    }

    public Object b() {
        return this.b;
    }

    public byte c() {
        return this.d;
    }

    public String d() {
        return this.e;
    }

    public String e() {
        return this.c;
    }
}
