package com.oplus.aiunit.vision;

import java.util.ArrayList;

/* loaded from: classes9.dex */
public class v87 {
    public static ArrayList<v87> e = new ArrayList<>(5);
    public int a;
    public int b;
    public int c;
    public int d;

    public static v87 a() {
        synchronized (e) {
            if (e.size() <= 0) {
                return new v87();
            }
            v87 v87VarRemove = e.remove(0);
            v87VarRemove.d();
            return v87VarRemove;
        }
    }

    public static v87 b(int i, int i2, int i3, int i4) {
        v87 v87VarA = a();
        v87VarA.d = i;
        v87VarA.a = i2;
        v87VarA.b = i3;
        v87VarA.c = i4;
        return v87VarA;
    }

    public void c() {
        synchronized (e) {
            try {
                if (e.size() < 5) {
                    e.add(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        this.a = 0;
        this.b = 0;
        this.c = 0;
        this.d = 0;
    }
}
