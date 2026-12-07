package com.oplus.aiunit.vision;

import com.oplus.wearable.linkservice.sdk.common.Priority;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public class wxe {
    public final Object a = new Object();
    public final List<kz0> b = new ArrayList();
    public final List<kz0> c = new ArrayList();
    public final List<kz0> d = new ArrayList();

    public void a(kz0 kz0Var) {
        if (kz0Var == null) {
            return;
        }
        synchronized (this.a) {
            try {
                if (kz0Var.d() == Priority.PRIORITY_MIDDLE.getPriority()) {
                    this.c.add(kz0Var);
                } else if (kz0Var.d() == Priority.PRIORITY_HIGH.getPriority()) {
                    this.b.add(kz0Var);
                } else if (kz0Var.d() == Priority.PRIORITY_LOW.getPriority()) {
                    this.d.add(kz0Var);
                } else {
                    r6p.b("PriorityBTCommandQueue", "add: unknown priority " + kz0Var.d());
                    this.c.add(kz0Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b() {
        synchronized (this.a) {
            this.b.clear();
            this.c.clear();
            this.d.clear();
        }
    }

    public List<kz0> c() {
        ArrayList arrayList;
        synchronized (this.a) {
            arrayList = new ArrayList();
            arrayList.addAll(this.b);
            arrayList.addAll(this.c);
            arrayList.addAll(this.d);
        }
        return arrayList;
    }

    public kz0 d() {
        synchronized (this.a) {
            try {
                if (this.b.size() > 0) {
                    return this.b.get(0);
                }
                if (this.c.size() > 0) {
                    return this.c.get(0);
                }
                if (this.d.size() <= 0) {
                    return null;
                }
                return this.d.get(0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean e() {
        return g() == 0;
    }

    public void f(kz0 kz0Var) {
        synchronized (this.a) {
            this.b.remove(kz0Var);
            this.c.remove(kz0Var);
            this.d.remove(kz0Var);
        }
    }

    public int g() {
        int size;
        synchronized (this.a) {
            size = this.b.size() + this.c.size() + this.d.size();
        }
        return size;
    }
}
