package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.gy4;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

/* loaded from: classes8.dex */
public class qk7 {
    public final a b;
    public final int c;
    public final String a = "Data-Sync";
    public final Set<nk7> d = new HashSet();
    public final LinkedList<nk7> e = new LinkedList<>();
    public final Object f = new Object();

    public interface a {
        void a(ok7 ok7Var);
    }

    public qk7(a aVar, int i) {
        this.b = aVar;
        this.c = i;
    }

    public void b() {
        synchronized (this.f) {
            this.d.clear();
            this.e.clear();
        }
    }

    public void c(nk7 nk7Var) {
        synchronized (this.f) {
            try {
                if (j(nk7Var)) {
                    this.e.add(nk7Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        e();
    }

    public void d(List<nk7> list) {
        Iterator<nk7> it = list.iterator();
        while (it.hasNext()) {
            c(it.next());
        }
    }

    public final void e() {
        synchronized (this.f) {
            try {
                if (this.e.size() == 0) {
                    f2b.c("Data-Sync", "Waiting fetch queue is empty");
                    return;
                }
                if (this.d.size() >= this.c) {
                    return;
                }
                final nk7 nk7VarRemoveFirst = this.e.removeFirst();
                if (h(nk7VarRemoveFirst)) {
                    f2b.c("Data-Sync", "Fetch request is in fetching, request=" + nk7VarRemoveFirst);
                    this.e.add(nk7VarRemoveFirst);
                    return;
                }
                gy4 gy4VarA = rk7.a(nk7VarRemoveFirst);
                if (gy4VarA != null) {
                    this.d.add(nk7VarRemoveFirst);
                    gy4VarA.s(new gy4.a() { // from class: com.oplus.aiunit.vision.pk7
                        @Override // com.oplus.aiunit.vision.gy4.a
                        public final void a(gy4 gy4Var, int i) {
                            this.a.i(nk7VarRemoveFirst, gy4Var, i);
                        }
                    });
                    gy4VarA.w();
                    f2b.c("Data-Sync", "Start data fetch, request=" + nk7VarRemoveFirst);
                } else {
                    f2b.c("Data-Sync", "Create fetcher error, error request=" + nk7VarRemoveFirst);
                    a aVar = this.b;
                    if (aVar != null) {
                        aVar.a(new ok7(nk7VarRemoveFirst, 3));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public List<Integer> f() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f) {
            try {
                Iterator<nk7> it = this.d.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(it.next().a));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public final void i(nk7 nk7Var, gy4 gy4Var, int i) {
        ok7 ok7Var;
        f2b.c("Data-Sync", "Data fetch complete, request=" + nk7Var + ", resultCode=" + i);
        synchronized (this.f) {
            this.d.remove(nk7Var);
        }
        if (this.b != null) {
            if (i == 1) {
                ok7Var = new ok7(nk7Var, gy4Var.p() ? 1 : 2);
            } else {
                ok7Var = new ok7(nk7Var, 3);
            }
            ok7Var.e(gy4Var.o());
            ok7Var.d(gy4Var.n());
            this.b.a(ok7Var);
        }
        e();
    }

    public final boolean h(nk7 nk7Var) {
        Iterator<nk7> it = this.d.iterator();
        while (it.hasNext()) {
            if (it.next().a == nk7Var.a) {
                return true;
            }
        }
        return false;
    }

    public final boolean j(nk7 nk7Var) {
        if (this.d.contains(nk7Var)) {
            f2b.c("Data-Sync", "Fetch request is in fetching, request=" + nk7Var);
            return false;
        }
        if (!this.e.contains(nk7Var)) {
            return true;
        }
        f2b.c("Data-Sync", "Fetch request is in waiting queue, request=" + nk7Var);
        return false;
    }
}
