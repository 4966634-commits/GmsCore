package com.oplus.aiunit.vision;

import android.util.Pair;
import com.oplus.aiunit.vision.os9;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class dq9<Remote, Local extends os9> implements Iterator<Pair<Remote, Local>> {
    public final a<Remote, Local> i;
    public final Iterator<Remote> j;
    public final Iterator<Local> k;
    public String l;
    public Remote m;
    public Local n;

    public interface a<Remote, Local extends os9> {
        int a(Remote remote, Local local);
    }

    public dq9(String str, List<Remote> list, List<Local> list2, a<Remote, Local> aVar) {
        this.l = str;
        this.i = aVar;
        Iterator<Remote> it = list.iterator();
        this.j = it;
        Iterator<Local> it2 = list2.iterator();
        this.k = it2;
        this.m = it.hasNext() ? it.next() : null;
        this.n = it2.hasNext() ? it2.next() : null;
        l();
    }

    public abstract Local a(Remote remote);

    public abstract Remote b(Local local);

    public final Pair<Remote, Local> c(Local local) {
        Remote remoteB = b(local);
        i(remoteB, local);
        return new Pair<>(remoteB, local);
    }

    public final Pair<Remote, Local> d(Remote remote) {
        os9 os9VarA = a(remote);
        j(remote, os9VarA);
        return new Pair<>(remote, os9VarA);
    }

    public final Pair<Remote, Local> e(Remote remote, Local local) {
        k(remote, local);
        return new Pair<>(remote, local);
    }

    public String f() {
        return this.l;
    }

    public abstract boolean g(Remote remote, Local local);

    @Override // java.util.Iterator
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public Pair<Remote, Local> next() {
        Local local;
        Pair<Remote, Local> pairD;
        Remote remote = this.m;
        Local next = null;
        if (remote == null || (local = this.n) == null) {
            if (remote != null) {
                Pair<Remote, Local> pairD2 = d(remote);
                if (this.j.hasNext()) {
                    next = this.j.next();
                }
                this.m = (Remote) next;
                return pairD2;
            }
            Local local2 = this.n;
            if (local2 == null) {
                throw new RuntimeException("ICompareStrategy has not next");
            }
            Pair<Remote, Local> pairC = c(local2);
            if (this.k.hasNext()) {
                next = this.k.next();
            }
            this.n = next;
            return pairC;
        }
        int iA = this.i.a(remote, local);
        if (iA == -1) {
            pairD = d(this.m);
            if (this.j.hasNext()) {
                next = this.j.next();
            }
            this.m = (Remote) next;
        } else if (iA == 0) {
            pairD = e(this.m, this.n);
            this.m = this.j.hasNext() ? this.j.next() : null;
            if (this.k.hasNext()) {
                next = this.k.next();
            }
            this.n = next;
        } else {
            if (iA != 1) {
                throw new RuntimeException("not support comparator result except -1,0,1");
            }
            pairD = c(this.n);
            if (this.k.hasNext()) {
                next = this.k.next();
            }
            this.n = next;
        }
        l();
        return pairD;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return (this.m == null && this.n == null) ? false : true;
    }

    public void i(Remote remote, Local local) {
        local.a(3);
    }

    public void j(Remote remote, Local local) {
        local.a(2);
    }

    public void k(Remote remote, Local local) {
        local.a(2);
    }

    public final void l() {
        Local local;
        while (true) {
            Remote remote = this.m;
            if (remote == null || (local = this.n) == null || this.i.a(remote, local) != 0 || !g(this.m, this.n) || this.n.getStatus() != 0) {
                return;
            }
            Local next = null;
            this.m = this.j.hasNext() ? this.j.next() : null;
            if (this.k.hasNext()) {
                next = this.k.next();
            }
            this.n = next;
        }
    }
}
