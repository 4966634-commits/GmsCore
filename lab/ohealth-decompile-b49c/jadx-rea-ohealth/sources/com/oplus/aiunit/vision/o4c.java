package com.oplus.aiunit.vision;

import com.garmin.fit.FitRuntimeException;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes9.dex */
public class o4c {
    public int a;
    public int b;
    public int c;
    public ArrayList<el7> d;
    public ArrayList<op5> e;

    public o4c() {
        this.a = p4c.a;
        this.b = 0;
        this.c = 1;
        this.d = new ArrayList<>();
        this.e = new ArrayList<>();
    }

    public final op5 a(short s, int i) {
        Iterator<op5> it = this.e.iterator();
        while (it.hasNext()) {
            op5 next = it.next();
            if (next.e() == i && next.c() == s) {
                return next;
            }
        }
        return null;
    }

    public el7 b(int i) {
        Iterator<el7> it = this.d.iterator();
        while (it.hasNext()) {
            el7 next = it.next();
            if (next.a == i) {
                return next;
            }
        }
        return null;
    }

    public ArrayList<el7> c() {
        return this.d;
    }

    public boolean d(m4c m4cVar) {
        return e(new o4c(m4cVar));
    }

    public boolean e(o4c o4cVar) {
        if (o4cVar == null || this.a != o4cVar.a || this.b != o4cVar.b) {
            return false;
        }
        Iterator<el7> it = o4cVar.d.iterator();
        while (it.hasNext()) {
            el7 next = it.next();
            el7 el7VarB = b(next.a);
            if (el7VarB == null || next.b > el7VarB.b) {
                return false;
            }
        }
        Iterator<op5> it2 = o4cVar.e.iterator();
        while (it2.hasNext()) {
            op5 next2 = it2.next();
            op5 op5VarA = a(next2.c(), next2.e());
            if (op5VarA == null || next2.a() > op5VarA.a()) {
                return false;
            }
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o4c)) {
            return false;
        }
        o4c o4cVar = (o4c) obj;
        if (this.a != o4cVar.a || this.b != o4cVar.b || this.d.size() != o4cVar.d.size()) {
            return false;
        }
        for (int i = 0; i < this.d.size(); i++) {
            if (!this.d.get(i).equals(o4cVar.d.get(i))) {
                return false;
            }
        }
        return true;
    }

    public void f(OutputStream outputStream) throws IOException {
        try {
            int i = this.b & 15;
            int i2 = i | 64;
            if (!this.e.isEmpty()) {
                i2 = i | 96;
            }
            outputStream.write(i2);
            outputStream.write(0);
            outputStream.write(1);
            outputStream.write(this.a >> 8);
            outputStream.write(this.a);
            outputStream.write(this.d.size());
            Iterator<el7> it = this.d.iterator();
            while (it.hasNext()) {
                it.next().c(outputStream);
            }
            if (this.e.isEmpty()) {
                return;
            }
            outputStream.write(this.e.size());
            Iterator<op5> it2 = this.e.iterator();
            while (it2.hasNext()) {
                it2.next().k(outputStream);
            }
        } catch (IOException e) {
            throw new FitRuntimeException(e);
        }
    }

    public int hashCode() {
        return ((((31 + new Integer(this.a).hashCode()) * 47) + new Integer(this.b).hashCode()) * 19) + this.d.hashCode();
    }

    public o4c(m4c m4cVar) {
        this.a = m4cVar.b;
        int i = m4cVar.c;
        this.b = i;
        this.c = 1;
        if (i < 16) {
            this.d = new ArrayList<>();
            this.e = new ArrayList<>();
            Iterator<yk7> it = m4cVar.d.iterator();
            while (it.hasNext()) {
                this.d.add(new el7(it.next()));
            }
            Iterator<np5> it2 = m4cVar.e.iterator();
            while (it2.hasNext()) {
                this.e.add(new op5(it2.next()));
            }
            return;
        }
        throw new FitRuntimeException("Invalid local message number " + this.b + ".  Local message number must be < 16.");
    }
}
