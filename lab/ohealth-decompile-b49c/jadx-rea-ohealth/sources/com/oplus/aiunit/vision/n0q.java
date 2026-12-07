package com.oplus.aiunit.vision;

import com.adobe.xmp.XMPException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import okhttp3.HttpUrl;

/* loaded from: classes9.dex */
public class n0q implements Comparable {
    public String i;
    public String j;
    public n0q k;
    public List l;
    public List m;
    public m1f n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;

    public class a implements Iterator {
        public final /* synthetic */ Iterator i;

        public a(Iterator it) {
            this.i = it;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.i.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            return this.i.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("remove() is not allowed due to the internal contraints");
        }
    }

    public n0q(String str, m1f m1fVar) {
        this(str, null, m1fVar);
    }

    public String B() {
        return this.i;
    }

    public m1f C() {
        if (this.n == null) {
            this.n = new m1f();
        }
        return this.n;
    }

    public n0q H() {
        return this.k;
    }

    public n0q I(int i) {
        return (n0q) J().get(i - 1);
    }

    public final List J() {
        if (this.m == null) {
            this.m = new ArrayList(0);
        }
        return this.m;
    }

    public int K() {
        List list = this.m;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public List L() {
        return Collections.unmodifiableList(new ArrayList(p()));
    }

    public String M() {
        return this.j;
    }

    public boolean N() {
        List list = this.l;
        return list != null && list.size() > 0;
    }

    public boolean O() {
        List list = this.m;
        return list != null && list.size() > 0;
    }

    public boolean P() {
        return this.q;
    }

    public boolean Q() {
        return this.o;
    }

    public final boolean R() {
        return "xml:lang".equals(this.i);
    }

    public final boolean S() {
        return "rdf:type".equals(this.i);
    }

    public Iterator T() {
        return this.l != null ? p().iterator() : Collections.EMPTY_LIST.listIterator();
    }

    public Iterator U() {
        return this.m != null ? new a(J().iterator()) : Collections.EMPTY_LIST.iterator();
    }

    public void V(int i) {
        p().remove(i - 1);
        j();
    }

    public void W(n0q n0qVar) {
        p().remove(n0qVar);
        j();
    }

    public void X() {
        this.l = null;
    }

    public void Y(n0q n0qVar) {
        m1f m1fVarC = C();
        if (n0qVar.R()) {
            m1fVarC.w(false);
        } else if (n0qVar.S()) {
            m1fVarC.y(false);
        }
        J().remove(n0qVar);
        if (this.m.isEmpty()) {
            m1fVarC.x(false);
            this.m = null;
        }
    }

    public void Z() {
        m1f m1fVarC = C();
        m1fVarC.x(false);
        m1fVarC.w(false);
        m1fVarC.y(false);
        this.m = null;
    }

    public void a(int i, n0q n0qVar) throws XMPException {
        h(n0qVar.B());
        n0qVar.h0(this);
        p().add(i - 1, n0qVar);
    }

    public void a0(int i, n0q n0qVar) {
        n0qVar.h0(this);
        p().set(i - 1, n0qVar);
    }

    public void b0(boolean z) {
        this.q = z;
    }

    public void c(n0q n0qVar) throws XMPException {
        h(n0qVar.B());
        n0qVar.h0(this);
        p().add(n0qVar);
    }

    public void c0(boolean z) {
        this.p = z;
    }

    public Object clone() {
        m1f m1fVar;
        try {
            m1fVar = new m1f(C().d());
        } catch (XMPException unused) {
            m1fVar = new m1f();
        }
        n0q n0qVar = new n0q(this.i, this.j, m1fVar);
        k(n0qVar);
        return n0qVar;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        String str;
        String strB;
        if (C().o()) {
            str = this.j;
            strB = ((n0q) obj).M();
        } else {
            str = this.i;
            strB = ((n0q) obj).B();
        }
        return str.compareTo(strB);
    }

    public void d0(boolean z) {
        this.r = z;
    }

    public void e0(boolean z) {
        this.o = z;
    }

    public void f(n0q n0qVar) throws XMPException {
        i(n0qVar.B());
        n0qVar.h0(this);
        n0qVar.C().z(true);
        C().x(true);
        if (n0qVar.R()) {
            this.n.w(true);
            J().add(0, n0qVar);
        } else if (!n0qVar.S()) {
            J().add(n0qVar);
        } else {
            this.n.y(true);
            J().add(this.n.h() ? 1 : 0, n0qVar);
        }
    }

    public void f0(String str) {
        this.i = str;
    }

    public void g0(m1f m1fVar) {
        this.n = m1fVar;
    }

    public final void h(String str) throws XMPException {
        if (HttpUrl.PATH_SEGMENT_ENCODE_SET_URI.equals(str) || m(str) == null) {
            return;
        }
        throw new XMPException("Duplicate property or field node '" + str + "'", 203);
    }

    public void h0(n0q n0qVar) {
        this.k = n0qVar;
    }

    public final void i(String str) throws XMPException {
        if (HttpUrl.PATH_SEGMENT_ENCODE_SET_URI.equals(str) || n(str) == null) {
            return;
        }
        throw new XMPException("Duplicate '" + str + "' qualifier", 203);
    }

    public void i0(String str) {
        this.j = str;
    }

    public void j() {
        if (this.l.isEmpty()) {
            this.l = null;
        }
    }

    public void k(n0q n0qVar) {
        try {
            Iterator itT = T();
            while (itT.hasNext()) {
                n0qVar.c((n0q) ((n0q) itT.next()).clone());
            }
            Iterator itU = U();
            while (itU.hasNext()) {
                n0qVar.f((n0q) ((n0q) itU.next()).clone());
            }
        } catch (XMPException unused) {
        }
    }

    public final n0q l(List list, String str) {
        if (list == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            n0q n0qVar = (n0q) it.next();
            if (n0qVar.B().equals(str)) {
                return n0qVar;
            }
        }
        return null;
    }

    public n0q m(String str) {
        return l(p(), str);
    }

    public n0q n(String str) {
        return l(this.m, str);
    }

    public n0q o(int i) {
        return (n0q) p().get(i - 1);
    }

    public final List p() {
        if (this.l == null) {
            this.l = new ArrayList(0);
        }
        return this.l;
    }

    public int q() {
        List list = this.l;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public boolean r() {
        return this.p;
    }

    public boolean u() {
        return this.r;
    }

    public n0q(String str, String str2, m1f m1fVar) {
        this.l = null;
        this.m = null;
        this.i = str;
        this.j = str2;
        this.n = m1fVar;
    }
}
