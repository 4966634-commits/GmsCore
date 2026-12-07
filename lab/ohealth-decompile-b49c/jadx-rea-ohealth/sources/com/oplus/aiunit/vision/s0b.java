package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes2.dex */
public class s0b {
    public final ConcurrentLinkedQueue<rk2> a = new ConcurrentLinkedQueue<>();
    public volatile boolean b = false;
    public volatile boolean c = false;

    public boolean a(String str, String str2, byte b, boolean z) {
        if (!e() || this.a.size() >= 30) {
            return false;
        }
        rk2 rk2Var = new rk2();
        rk2Var.h(str);
        rk2Var.f(str2);
        rk2Var.e(b);
        rk2Var.g(z);
        rk2Var.i(System.currentTimeMillis());
        return this.a.offer(rk2Var);
    }

    public void b() {
        this.b = false;
        this.a.clear();
    }

    public List<rk2> c() {
        ArrayList arrayList = new ArrayList();
        while (true) {
            rk2 rk2VarPoll = this.a.poll();
            if (rk2VarPoll == null) {
                return arrayList;
            }
            arrayList.add(rk2VarPoll);
        }
    }

    public void d() {
        this.c = true;
        this.b = true;
    }

    public boolean e() {
        return this.c && this.b;
    }
}
