package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes9.dex */
public class dtl {
    public String a;
    public int b;
    public double c;
    public double d;
    public String e;
    public ArrayList<a> f = new ArrayList<>();
    public ArrayList<dl7> g = new ArrayList<>();

    public class a {
        public int a;
        public long b;

        public a(int i, long j) {
            this.a = i;
            this.b = j;
        }

        public boolean a(m4c m4cVar) {
            Long lD;
            yk7 yk7VarD = m4cVar.d(this.a);
            return (yk7VarD == null || (lD = yk7VarD.d(0, 65535)) == null || lD.longValue() != this.b) ? false : true;
        }
    }

    public dtl(String str, int i, double d, double d2, String str2) {
        this.a = str;
        this.b = i;
        this.c = d;
        this.d = d2;
        this.e = str2;
    }

    public void a(dl7 dl7Var) {
        this.g.add(dl7Var);
    }

    public void b(int i, long j) {
        this.f.add(new a(i, j));
    }

    public boolean c(m4c m4cVar) {
        Iterator<a> it = this.f.iterator();
        while (it.hasNext()) {
            if (it.next().a(m4cVar)) {
                return true;
            }
        }
        return false;
    }
}
