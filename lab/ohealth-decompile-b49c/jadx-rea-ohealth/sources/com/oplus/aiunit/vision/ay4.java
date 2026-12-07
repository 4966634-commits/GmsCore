package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.qk7;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes8.dex */
public class ay4 implements qk7.a {
    public final LinkedList<r35> a;
    public final qk7 b;
    public final String c;

    public static class a {
        public static ay4 a = new ay4();
    }

    public interface b {
        void a(yam yamVar);
    }

    public static ay4 c() {
        return a.a;
    }

    @Override // com.oplus.aiunit.vision.qk7.a
    public void a(ok7 ok7Var) {
        j35.k(ok7Var);
        synchronized (this.a) {
            try {
                Iterator<r35> it = this.a.iterator();
                while (it.hasNext()) {
                    r35 next = it.next();
                    next.c(ok7Var);
                    if (next.b()) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b() {
        LinkedList linkedList;
        this.b.b();
        synchronized (this.a) {
            linkedList = new LinkedList(this.a);
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            ((r35) it.next()).a();
            it.remove();
        }
    }

    public List<Integer> d() {
        return this.b.f();
    }

    public void e(List<nk7> list, b bVar) {
        if (bVar != null) {
            synchronized (this.a) {
                this.a.add(new r35(list, bVar));
            }
        }
        this.b.d(list);
    }

    public ay4() {
        this.a = new LinkedList<>();
        this.c = "Data-Sync";
        this.b = new qk7(this, 1);
    }
}
