package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class wn8 {
    public static final wn8 b = new wn8();
    public List<xn8> a = new ArrayList();

    public interface a {
        void a(xn8 xn8Var);
    }

    public static wn8 a() {
        return b;
    }

    public void b(xn8 xn8Var) {
        this.a.add(xn8Var);
    }

    public void c(xn8 xn8Var) {
        if (this.a.contains(xn8Var)) {
            this.a.remove(xn8Var);
        }
    }

    public void notifyObserver(a aVar) {
        Iterator<xn8> it = this.a.iterator();
        while (it.hasNext()) {
            aVar.a(it.next());
        }
    }
}
