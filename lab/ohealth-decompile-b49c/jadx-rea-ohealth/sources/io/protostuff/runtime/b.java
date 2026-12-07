package io.protostuff.runtime;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes12.dex */
public final class b extends IdStrategy {
    public final ConcurrentHashMap<String, e<?>> e0;
    public final ConcurrentHashMap<String, c<?>> f0;
    public final ConcurrentHashMap<String, Object> g0;
    public final ConcurrentHashMap<String, Object> h0;
    public final ConcurrentHashMap<String, d<?>> i0;

    public static final class a<T> extends e<T> {
        public final Class<T> k;

        public a(Class<T> cls, IdStrategy idStrategy) {
            super(idStrategy);
            this.k = cls;
        }
    }

    public b() {
        super(IdStrategy.d0, null, 0);
        this.e0 = new ConcurrentHashMap<>();
        this.f0 = new ConcurrentHashMap<>();
        this.g0 = new ConcurrentHashMap<>();
        this.h0 = new ConcurrentHashMap<>();
        this.i0 = new ConcurrentHashMap<>();
    }

    @Override // io.protostuff.runtime.IdStrategy
    public <T> d<T> a(Class<? super T> cls) {
        return (d) this.i0.get(cls.getName());
    }

    @Override // io.protostuff.runtime.IdStrategy
    public c<? extends Enum<?>> b(Class<?> cls) {
        c<? extends Enum<?>> cVarA = (c) this.f0.get(cls.getName());
        if (cVarA == null) {
            cVarA = c.a(cls, this);
            c<? extends Enum<?>> cVar = (c) this.f0.putIfAbsent(cls.getName(), cVarA);
            if (cVar != null) {
                return cVar;
            }
        }
        return cVarA;
    }

    @Override // io.protostuff.runtime.IdStrategy
    public <T> e<T> c(Class<T> cls, boolean z) {
        e<T> eVar = (e) this.e0.get(cls.getName());
        if (eVar != null || !z) {
            return eVar;
        }
        a aVar = new a(cls, this);
        e<T> eVar2 = (e) this.e0.putIfAbsent(cls.getName(), aVar);
        return eVar2 != null ? eVar2 : aVar;
    }

    @Override // io.protostuff.runtime.IdStrategy
    public boolean d(Class<?> cls) {
        return this.i0.containsKey(cls.getName());
    }

    @Override // io.protostuff.runtime.IdStrategy
    public boolean e(Class<?> cls) {
        e<?> eVar = this.e0.get(cls.getName());
        return (eVar == null || (eVar instanceof a)) ? false : true;
    }
}
