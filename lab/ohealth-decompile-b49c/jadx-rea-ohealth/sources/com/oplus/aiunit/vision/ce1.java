package com.oplus.aiunit.vision;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes9.dex */
public class ce1 {
    public final v3l c;
    public final Map<String, p3l> a = new HashMap();
    public final Set<p3l> b = new CopyOnWriteArraySet();
    public final CopyOnWriteArraySet<y3l> d = new CopyOnWriteArraySet<>();
    public boolean e = true;

    public ce1(v3l v3lVar) {
        if (v3lVar == null) {
            throw new IllegalArgumentException("springLooper is required");
        }
        this.c = v3lVar;
        v3lVar.a(this);
    }

    public void a(String str) {
        p3l p3lVar = this.a.get(str);
        if (p3lVar == null) {
            throw new IllegalArgumentException("springId " + str + " does not reference a registered spring");
        }
        this.b.add(p3lVar);
        if (d()) {
            this.e = false;
            this.c.b();
        }
    }

    public void b(double d) {
        for (p3l p3lVar : this.b) {
            if (p3lVar.q()) {
                p3lVar.b(d / 1000.0d);
            } else {
                this.b.remove(p3lVar);
            }
        }
    }

    public p3l c() {
        p3l p3lVar = new p3l(this);
        f(p3lVar);
        return p3lVar;
    }

    public boolean d() {
        return this.e;
    }

    public void e(double d) {
        Iterator<y3l> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().b(this);
        }
        b(d);
        if (this.b.isEmpty()) {
            this.e = true;
        }
        Iterator<y3l> it2 = this.d.iterator();
        while (it2.hasNext()) {
            it2.next().a(this);
        }
        if (this.e) {
            this.c.c();
        }
    }

    public void f(p3l p3lVar) {
        if (p3lVar == null) {
            throw new IllegalArgumentException("spring is required");
        }
        if (this.a.containsKey(p3lVar.f())) {
            throw new IllegalArgumentException("spring is already registered");
        }
        this.a.put(p3lVar.f(), p3lVar);
    }
}
