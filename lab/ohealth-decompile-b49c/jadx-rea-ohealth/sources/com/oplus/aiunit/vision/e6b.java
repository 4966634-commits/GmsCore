package com.oplus.aiunit.vision;

import android.util.Log;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes9.dex */
public final class e6b implements en0 {
    public final fk8<a, Object> a = new fk8<>();
    public final b b = new b();
    public final Map<Class<?>, NavigableMap<Integer, Integer>> c = new HashMap();
    public final Map<Class<?>, cn0<?>> d = new HashMap();
    public final int e;
    public int f;

    public static final class a implements hre {
        public final b a;
        public int b;
        public Class<?> c;

        public a(b bVar) {
            this.a = bVar;
        }

        @Override // com.oplus.aiunit.vision.hre
        public void a() {
            this.a.c(this);
        }

        public void b(int i, Class<?> cls) {
            this.b = i;
            this.c = cls;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.b == aVar.b && this.c == aVar.c) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i = this.b * 31;
            Class<?> cls = this.c;
            return i + (cls != null ? cls.hashCode() : 0);
        }

        public String toString() {
            return "Key{size=" + this.b + "array=" + this.c + AbstractJsonLexerKt.END_OBJ;
        }
    }

    public static final class b extends hb1<a> {
        @Override // com.oplus.aiunit.vision.hb1
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public a a() {
            return new a(this);
        }

        public a e(int i, Class<?> cls) {
            a aVarB = b();
            aVarB.b(i, cls);
            return aVarB;
        }
    }

    public e6b(int i) {
        this.e = i;
    }

    @Override // com.oplus.aiunit.vision.en0
    public synchronized void a(int i) {
        try {
            if (i >= 40) {
                b();
            } else if (i >= 20 || i == 15) {
                h(this.e / 2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.en0
    public synchronized void b() {
        h(0);
    }

    @Override // com.oplus.aiunit.vision.en0
    public synchronized <T> T c(int i, Class<T> cls) {
        Integer numCeilingKey;
        try {
            numCeilingKey = m(cls).ceilingKey(Integer.valueOf(i));
        } catch (Throwable th) {
            throw th;
        }
        return (T) l(p(i, numCeilingKey) ? this.b.e(numCeilingKey.intValue(), cls) : this.b.e(i, cls), cls);
    }

    @Override // com.oplus.aiunit.vision.en0
    public synchronized <T> T d(int i, Class<T> cls) {
        return (T) l(this.b.e(i, cls), cls);
    }

    @Override // com.oplus.aiunit.vision.en0
    public synchronized <T> void e(T t) {
        Class<?> cls = t.getClass();
        cn0<T> cn0VarJ = j(cls);
        int iA = cn0VarJ.a(t);
        int iB = cn0VarJ.b() * iA;
        if (o(iB)) {
            a aVarE = this.b.e(iA, cls);
            this.a.d(aVarE, t);
            NavigableMap<Integer, Integer> navigableMapM = m(cls);
            Integer num = navigableMapM.get(Integer.valueOf(aVarE.b));
            Integer numValueOf = Integer.valueOf(aVarE.b);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapM.put(numValueOf, Integer.valueOf(iIntValue));
            this.f += iB;
            g();
        }
    }

    public final void f(int i, Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMapM = m(cls);
        Integer num = navigableMapM.get(Integer.valueOf(i));
        if (num != null) {
            if (num.intValue() == 1) {
                navigableMapM.remove(Integer.valueOf(i));
                return;
            } else {
                navigableMapM.put(Integer.valueOf(i), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i + ", this: " + this);
    }

    public final void g() {
        h(this.e);
    }

    public final void h(int i) {
        while (this.f > i) {
            Object objF = this.a.f();
            pse.d(objF);
            cn0 cn0VarI = i(objF);
            this.f -= cn0VarI.a(objF) * cn0VarI.b();
            f(cn0VarI.a(objF), objF.getClass());
            if (Log.isLoggable(cn0VarI.getTag(), 2)) {
                Log.v(cn0VarI.getTag(), "evicted: " + cn0VarI.a(objF));
            }
        }
    }

    public final <T> cn0<T> i(T t) {
        return j(t.getClass());
    }

    public final <T> cn0<T> j(Class<T> cls) {
        cn0<T> y42Var;
        cn0<T> cn0Var = (cn0) this.d.get(cls);
        if (cn0Var != null) {
            return cn0Var;
        }
        if (cls.equals(int[].class)) {
            y42Var = new kda();
        } else {
            if (!cls.equals(byte[].class)) {
                throw new IllegalArgumentException("No array pool found for: " + cls.getSimpleName());
            }
            y42Var = new y42();
        }
        this.d.put(cls, y42Var);
        return y42Var;
    }

    @Nullable
    public final <T> T k(a aVar) {
        return (T) this.a.a(aVar);
    }

    public final <T> T l(a aVar, Class<T> cls) {
        cn0<T> cn0VarJ = j(cls);
        T t = (T) k(aVar);
        if (t != null) {
            this.f -= cn0VarJ.a(t) * cn0VarJ.b();
            f(cn0VarJ.a(t), cls);
        }
        if (t != null) {
            return t;
        }
        if (Log.isLoggable(cn0VarJ.getTag(), 2)) {
            Log.v(cn0VarJ.getTag(), "Allocated " + aVar.b + " bytes");
        }
        return cn0VarJ.newArray(aVar.b);
    }

    public final NavigableMap<Integer, Integer> m(Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMap = this.c.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.c.put(cls, treeMap);
        return treeMap;
    }

    public final boolean n() {
        int i = this.f;
        return i == 0 || this.e / i >= 2;
    }

    public final boolean o(int i) {
        return i <= this.e / 2;
    }

    public final boolean p(int i, Integer num) {
        if (num != null) {
            return n() || num.intValue() <= i * 8;
        }
        return false;
    }
}
