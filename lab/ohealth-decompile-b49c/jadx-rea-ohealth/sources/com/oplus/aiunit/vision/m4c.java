package com.oplus.aiunit.vision;

import com.garmin.fit.FitRuntimeException;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes9.dex */
public class m4c {
    public String a;
    public int b;
    public int c;
    public ArrayList<yk7> d;
    public ArrayList<np5> e;
    public long f;
    public int g;

    public m4c(m4c m4cVar) {
        this.d = new ArrayList<>();
        this.e = new ArrayList<>();
        if (m4cVar == null) {
            this.a = "unknown";
            this.b = p4c.a;
            this.f = 0L;
            return;
        }
        this.a = m4cVar.a;
        this.b = m4cVar.b;
        this.c = m4cVar.c;
        this.f = m4cVar.f;
        this.g = m4cVar.g;
        Iterator<yk7> it = m4cVar.d.iterator();
        while (it.hasNext()) {
            yk7 next = it.next();
            if (next.h() > 0) {
                this.d.add(new yk7(next));
            }
        }
        Iterator<np5> it2 = m4cVar.e.iterator();
        while (it2.hasNext()) {
            np5 next2 = it2.next();
            if (next2.h() > 0) {
                this.e.add(new np5(next2));
            }
        }
    }

    public void a(yk7 yk7Var) {
        this.d.add(yk7Var);
    }

    public int b(int i) {
        yk7 yk7VarA = zd7.a(this.b, i);
        if (yk7VarA == null) {
            return 65535;
        }
        for (int i2 = 0; i2 < yk7VarA.k.size(); i2++) {
            if (yk7VarA.k.get(i2).c(this)) {
                return i2;
            }
        }
        return 65535;
    }

    public final np5 c(short s, int i) {
        Iterator<np5> it = this.e.iterator();
        while (it.hasNext()) {
            np5 next = it.next();
            if (next.w() == s && next.y() == i) {
                return next;
            }
        }
        return null;
    }

    public yk7 d(int i) {
        for (int i2 = 0; i2 < this.d.size(); i2++) {
            if (this.d.get(i2).d == i) {
                return this.d.get(i2);
            }
        }
        return null;
    }

    public Collection<yk7> e() {
        return Collections.unmodifiableCollection(this.d);
    }

    public void f(int i, int i2, Object obj, int i3) {
        if (i3 == 65534) {
            i3 = b(i);
        }
        yk7 yk7VarD = d(i);
        if (yk7VarD == null) {
            yk7VarD = zd7.a(this.b, i);
            a(yk7VarD);
        }
        yk7VarD.r(i2, obj, i3);
    }

    public void g(OutputStream outputStream, o4c o4cVar) throws IOException {
        try {
            new DataOutputStream(outputStream).writeByte(this.c & 15);
            if (o4cVar == null) {
                o4cVar = new o4c(this);
            }
            Iterator<el7> it = o4cVar.d.iterator();
            while (it.hasNext()) {
                el7 next = it.next();
                yk7 yk7VarD = d(next.a);
                if (yk7VarD == null) {
                    yk7VarD = zd7.a(this.b, next.a);
                }
                yk7VarD.u(outputStream, next);
            }
            Iterator<op5> it2 = o4cVar.e.iterator();
            while (it2.hasNext()) {
                op5 next2 = it2.next();
                np5 np5VarC = c(next2.c(), next2.e());
                if (np5VarC == null) {
                    np5VarC = next2.b();
                }
                np5VarC.u(outputStream, next2);
            }
        } catch (IOException e) {
            throw new FitRuntimeException(e);
        }
    }

    public m4c(String str, int i) {
        this.a = str;
        this.b = i;
        this.c = 0;
        this.d = new ArrayList<>();
        this.e = new ArrayList<>();
        this.f = 0L;
    }
}
