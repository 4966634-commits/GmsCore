package com.oplus.aiunit.vision;

import com.google.common.base.a;
import com.oplus.aiunit.vision.p93;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes12.dex */
public final class ro2 {
    public static final ro2 l;
    public final k75 a;
    public final Executor b;
    public final String c;
    public final oo2 d;
    public final String e;
    public final Object[][] f;
    public final List<p93.a> g;
    public final Boolean h;
    public final Integer i;
    public final Integer j;
    public final Integer k;

    public static class b {
        public k75 a;
        public Executor b;
        public String c;
        public oo2 d;
        public String e;
        public Object[][] f;
        public List<p93.a> g;
        public Boolean h;
        public Integer i;
        public Integer j;
        public Integer k;

        public final ro2 b() {
            return new ro2(this);
        }
    }

    public static final class c<T> {
        public final String a;
        public final T b;

        public c(String str, T t) {
            this.a = str;
            this.b = t;
        }

        public static <T> c<T> b(String str) {
            jse.t(str, "debugString");
            return new c<>(str, null);
        }

        public String toString() {
            return this.a;
        }
    }

    static {
        b bVar = new b();
        bVar.f = (Object[][]) Array.newInstance((Class<?>) Object.class, 0, 2);
        bVar.g = Collections.EMPTY_LIST;
        l = bVar.b();
    }

    public static b k(ro2 ro2Var) {
        b bVar = new b();
        bVar.a = ro2Var.a;
        bVar.b = ro2Var.b;
        bVar.c = ro2Var.c;
        bVar.d = ro2Var.d;
        bVar.e = ro2Var.e;
        bVar.f = ro2Var.f;
        bVar.g = ro2Var.g;
        bVar.h = ro2Var.h;
        bVar.i = ro2Var.i;
        bVar.j = ro2Var.j;
        bVar.k = ro2Var.k;
        return bVar;
    }

    public String a() {
        return this.c;
    }

    public String b() {
        return this.e;
    }

    public oo2 c() {
        return this.d;
    }

    public k75 d() {
        return this.a;
    }

    public Executor e() {
        return this.b;
    }

    public Integer f() {
        return this.i;
    }

    public Integer g() {
        return this.j;
    }

    public <T> T h(c<T> cVar) {
        jse.t(cVar, "key");
        int i = 0;
        while (true) {
            Object[][] objArr = this.f;
            if (i >= objArr.length) {
                return (T) cVar.b;
            }
            if (cVar.equals(objArr[i][0])) {
                return (T) this.f[i][1];
            }
            i++;
        }
    }

    public List<p93.a> i() {
        return this.g;
    }

    public boolean j() {
        return Boolean.TRUE.equals(this.h);
    }

    public ro2 l(String str) {
        b bVarK = k(this);
        bVarK.c = str;
        return bVarK.b();
    }

    public ro2 m(oo2 oo2Var) {
        b bVarK = k(this);
        bVarK.d = oo2Var;
        return bVarK.b();
    }

    public ro2 n(String str) {
        b bVarK = k(this);
        bVarK.e = str;
        return bVarK.b();
    }

    public ro2 o(k75 k75Var) {
        b bVarK = k(this);
        bVarK.a = k75Var;
        return bVarK.b();
    }

    public ro2 p(long j, TimeUnit timeUnit) {
        return o(k75.a(j, timeUnit));
    }

    public ro2 q(Executor executor) {
        b bVarK = k(this);
        bVarK.b = executor;
        return bVarK.b();
    }

    public ro2 r(int i) {
        jse.h(i >= 0, "invalid maxsize %s", i);
        b bVarK = k(this);
        bVarK.i = Integer.valueOf(i);
        return bVarK.b();
    }

    public ro2 s(int i) {
        jse.h(i >= 0, "invalid maxsize %s", i);
        b bVarK = k(this);
        bVarK.j = Integer.valueOf(i);
        return bVarK.b();
    }

    public ro2 t(int i) {
        jse.h(i > 0, "numBytes must be positive: %s", i);
        b bVarK = k(this);
        bVarK.k = Integer.valueOf(i);
        return bVarK.b();
    }

    public String toString() {
        a.b bVarD = com.google.common.base.a.c(this).d("deadline", this.a).d("authority", this.c).d("callCredentials", this.d);
        Executor executor = this.b;
        return bVarD.d("executor", executor != null ? executor.getClass() : null).d("compressorName", this.e).d("customOptions", Arrays.deepToString(this.f)).e("waitForReady", j()).d("maxInboundMessageSize", this.i).d("maxOutboundMessageSize", this.j).d("onReadyThreshold", this.k).d("streamTracerFactories", this.g).toString();
    }

    public <T> ro2 u(c<T> cVar, T t) {
        jse.t(cVar, "key");
        jse.t(t, "value");
        b bVarK = k(this);
        int i = 0;
        while (true) {
            Object[][] objArr = this.f;
            if (i >= objArr.length) {
                i = -1;
                break;
            }
            if (cVar.equals(objArr[i][0])) {
                break;
            }
            i++;
        }
        Object[][] objArr2 = (Object[][]) Array.newInstance((Class<?>) Object.class, this.f.length + (i == -1 ? 1 : 0), 2);
        bVarK.f = objArr2;
        Object[][] objArr3 = this.f;
        System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
        if (i == -1) {
            bVarK.f[this.f.length] = new Object[]{cVar, t};
        } else {
            bVarK.f[i] = new Object[]{cVar, t};
        }
        return bVarK.b();
    }

    public ro2 v(p93.a aVar) {
        ArrayList arrayList = new ArrayList(this.g.size() + 1);
        arrayList.addAll(this.g);
        arrayList.add(aVar);
        b bVarK = k(this);
        bVarK.g = Collections.unmodifiableList(arrayList);
        return bVarK.b();
    }

    public ro2 w() {
        b bVarK = k(this);
        bVarK.h = Boolean.TRUE;
        return bVarK.b();
    }

    public ro2 x() {
        b bVarK = k(this);
        bVarK.h = Boolean.FALSE;
        return bVarK.b();
    }

    public ro2(b bVar) {
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.c;
        this.d = bVar.d;
        this.e = bVar.e;
        this.f = bVar.f;
        this.g = bVar.g;
        this.h = bVar.h;
        this.i = bVar.i;
        this.j = bVar.j;
        this.k = bVar.k;
    }
}
