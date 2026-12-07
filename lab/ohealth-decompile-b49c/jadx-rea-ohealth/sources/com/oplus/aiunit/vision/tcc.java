package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Pools;
import com.bumptech.glide.Registry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public class tcc {
    public final okc a;
    public final a b;

    public static class a {
        public final Map<Class<?>, C0563a<?>> a = new HashMap();

        /* renamed from: com.oplus.aiunit.vision.tcc$a$a, reason: collision with other inner class name */
        public static class C0563a<Model> {
            public final List<rcc<Model, ?>> a;

            public C0563a(List<rcc<Model, ?>> list) {
                this.a = list;
            }
        }

        public void a() {
            this.a.clear();
        }

        @Nullable
        public <Model> List<rcc<Model, ?>> b(Class<Model> cls) {
            C0563a<?> c0563a = this.a.get(cls);
            if (c0563a == null) {
                return null;
            }
            return (List<rcc<Model, ?>>) c0563a.a;
        }

        public <Model> void c(Class<Model> cls, List<rcc<Model, ?>> list) {
            if (this.a.put(cls, new C0563a<>(list)) == null) {
                return;
            }
            throw new IllegalStateException("Already cached loaders for model: " + cls);
        }
    }

    public tcc(@NonNull Pools.Pool<List<Throwable>> pool) {
        this(new okc(pool));
    }

    @NonNull
    public static <A> Class<A> b(@NonNull A a2) {
        return (Class<A>) a2.getClass();
    }

    public synchronized <Model, Data> void a(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull scc<? extends Model, ? extends Data> sccVar) {
        this.a.b(cls, cls2, sccVar);
        this.b.a();
    }

    @NonNull
    public synchronized List<Class<?>> c(@NonNull Class<?> cls) {
        return this.a.g(cls);
    }

    @NonNull
    public <A> List<rcc<A, ?>> d(@NonNull A a2) {
        List<rcc<A, ?>> listE = e(b(a2));
        if (listE.isEmpty()) {
            throw new Registry.NoModelLoaderAvailableException(a2);
        }
        int size = listE.size();
        List<rcc<A, ?>> arrayList = Collections.EMPTY_LIST;
        boolean z = true;
        for (int i = 0; i < size; i++) {
            rcc<A, ?> rccVar = listE.get(i);
            if (rccVar.b(a2)) {
                if (z) {
                    arrayList = new ArrayList<>(size - i);
                    z = false;
                }
                arrayList.add(rccVar);
            }
        }
        if (arrayList.isEmpty()) {
            throw new Registry.NoModelLoaderAvailableException(a2, listE);
        }
        return arrayList;
    }

    @NonNull
    public final synchronized <A> List<rcc<A, ?>> e(@NonNull Class<A> cls) {
        List<rcc<A, ?>> listB;
        listB = this.b.b(cls);
        if (listB == null) {
            listB = Collections.unmodifiableList(this.a.e(cls));
            this.b.c(cls, listB);
        }
        return listB;
    }

    public tcc(@NonNull okc okcVar) {
        this.b = new a();
        this.a = okcVar;
    }
}
