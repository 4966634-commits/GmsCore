package com.oplus.aiunit.vision;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.InvalidRegistrarException;
import com.google.firebase.components.MissingDependencyException;
import com.oplus.aiunit.vision.rm3;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes4.dex */
public class rm3 implements cm3, im3 {
    public static final w2f<Set<Object>> i = new w2f() { // from class: com.oplus.aiunit.vision.nm3
        @Override // com.oplus.aiunit.vision.w2f
        public final Object get() {
            return Collections.EMPTY_SET;
        }
    };
    public final Map<tl3<?>, w2f<?>> a;
    public final Map<c5f<?>, w2f<?>> b;
    public final Map<c5f<?>, wsa<?>> c;
    public final List<w2f<ComponentRegistrar>> d;
    public Set<String> e;
    public final d07 f;
    public final AtomicReference<Boolean> g;
    public final mm3 h;

    public static final class b {
        public final Executor a;
        public final List<w2f<ComponentRegistrar>> b = new ArrayList();
        public final List<tl3<?>> c = new ArrayList();
        public mm3 d = mm3.a;

        public b(Executor executor) {
            this.a = executor;
        }

        public static /* synthetic */ ComponentRegistrar a(ComponentRegistrar componentRegistrar) {
            return componentRegistrar;
        }

        public b b(tl3<?> tl3Var) {
            this.c.add(tl3Var);
            return this;
        }

        public b c(final ComponentRegistrar componentRegistrar) {
            this.b.add(new w2f() { // from class: com.oplus.aiunit.vision.sm3
                @Override // com.oplus.aiunit.vision.w2f
                public final Object get() {
                    return rm3.b.a(componentRegistrar);
                }
            });
            return this;
        }

        public b d(Collection<w2f<ComponentRegistrar>> collection) {
            this.b.addAll(collection);
            return this;
        }

        public rm3 e() {
            return new rm3(this.a, this.b, this.c, this.d);
        }

        public b f(mm3 mm3Var) {
            this.d = mm3Var;
            return this;
        }
    }

    public static /* synthetic */ Object j(rm3 rm3Var, tl3 tl3Var) {
        rm3Var.getClass();
        return tl3Var.h().a(new l2h(tl3Var, rm3Var));
    }

    public static b m(Executor executor) {
        return new b(executor);
    }

    public static <T> List<T> q(Iterable<T> iterable) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.cm3
    public synchronized <T> w2f<T> c(c5f<T> c5fVar) {
        kse.c(c5fVar, "Null interface requested.");
        return (w2f) this.b.get(c5fVar);
    }

    @Override // com.oplus.aiunit.vision.cm3
    public synchronized <T> w2f<Set<T>> f(c5f<T> c5fVar) {
        wsa<?> wsaVar = this.c.get(c5fVar);
        if (wsaVar != null) {
            return wsaVar;
        }
        return (w2f<Set<T>>) i;
    }

    @Override // com.oplus.aiunit.vision.cm3
    public <T> gi5<T> h(c5f<T> c5fVar) {
        w2f<T> w2fVarC = c(c5fVar);
        return w2fVarC == null ? mpd.e() : w2fVarC instanceof mpd ? (mpd) w2fVarC : mpd.f(w2fVarC);
    }

    public final void n(List<tl3<?>> list) {
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator<w2f<ComponentRegistrar>> it = this.d.iterator();
            while (it.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = it.next().get();
                    if (componentRegistrar != null) {
                        list.addAll(this.h.a(componentRegistrar));
                        it.remove();
                    }
                } catch (InvalidRegistrarException e) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e);
                }
            }
            Iterator<tl3<?>> it2 = list.iterator();
            while (it2.hasNext()) {
                Object[] array = it2.next().j().toArray();
                int length = array.length;
                int i2 = 0;
                while (true) {
                    if (i2 < length) {
                        Object obj = array[i2];
                        if (obj.toString().contains("kotlinx.coroutines.CoroutineDispatcher")) {
                            if (this.e.contains(obj.toString())) {
                                it2.remove();
                                break;
                            }
                            this.e.add(obj.toString());
                        }
                        i2++;
                    }
                }
            }
            if (this.a.isEmpty()) {
                oj4.a(list);
            } else {
                ArrayList arrayList2 = new ArrayList(this.a.keySet());
                arrayList2.addAll(list);
                oj4.a(arrayList2);
            }
            for (final tl3<?> tl3Var : list) {
                this.a.put(tl3Var, new qsa(new w2f() { // from class: com.oplus.aiunit.vision.om3
                    @Override // com.oplus.aiunit.vision.w2f
                    public final Object get() {
                        return rm3.j(this.a, tl3Var);
                    }
                }));
            }
            arrayList.addAll(t(list));
            arrayList.addAll(u());
            s();
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            ((Runnable) it3.next()).run();
        }
        r();
    }

    public final void o(Map<tl3<?>, w2f<?>> map, boolean z) {
        for (Map.Entry<tl3<?>, w2f<?>> entry : map.entrySet()) {
            tl3<?> key = entry.getKey();
            w2f<?> value = entry.getValue();
            if (key.n() || (key.o() && z)) {
                value.get();
            }
        }
        this.f.e();
    }

    public void p(boolean z) {
        HashMap map;
        if (qxe.a(this.g, null, Boolean.valueOf(z))) {
            synchronized (this) {
                map = new HashMap(this.a);
            }
            o(map, z);
        }
    }

    public final void r() {
        Boolean bool = this.g.get();
        if (bool != null) {
            o(this.a, bool.booleanValue());
        }
    }

    public final void s() {
        for (tl3<?> tl3Var : this.a.keySet()) {
            for (nj5 nj5Var : tl3Var.g()) {
                if (nj5Var.g() && !this.c.containsKey(nj5Var.c())) {
                    this.c.put(nj5Var.c(), wsa.b(Collections.EMPTY_SET));
                } else if (this.b.containsKey(nj5Var.c())) {
                    continue;
                } else {
                    if (nj5Var.f()) {
                        throw new MissingDependencyException(String.format("Unsatisfied dependency for component %s: %s", tl3Var, nj5Var.c()));
                    }
                    if (!nj5Var.g()) {
                        this.b.put(nj5Var.c(), mpd.e());
                    }
                }
            }
        }
    }

    public final List<Runnable> t(List<tl3<?>> list) {
        ArrayList arrayList = new ArrayList();
        for (tl3<?> tl3Var : list) {
            if (tl3Var.p()) {
                final w2f<?> w2fVar = this.a.get(tl3Var);
                for (c5f<? super Object> c5fVar : tl3Var.j()) {
                    if (this.b.containsKey(c5fVar)) {
                        final mpd mpdVar = (mpd) this.b.get(c5fVar);
                        arrayList.add(new Runnable() { // from class: com.oplus.aiunit.vision.pm3
                            @Override // java.lang.Runnable
                            public final void run() {
                                mpdVar.g(w2fVar);
                            }
                        });
                    } else {
                        this.b.put(c5fVar, w2fVar);
                    }
                }
            }
        }
        return arrayList;
    }

    public final List<Runnable> u() {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (Map.Entry<tl3<?>, w2f<?>> entry : this.a.entrySet()) {
            tl3<?> key = entry.getKey();
            if (!key.p()) {
                w2f<?> value = entry.getValue();
                for (c5f<? super Object> c5fVar : key.j()) {
                    if (!map.containsKey(c5fVar)) {
                        map.put(c5fVar, new HashSet());
                    }
                    ((Set) map.get(c5fVar)).add(value);
                }
            }
        }
        for (Map.Entry entry2 : map.entrySet()) {
            if (this.c.containsKey(entry2.getKey())) {
                final wsa<?> wsaVar = this.c.get(entry2.getKey());
                for (final w2f w2fVar : (Set) entry2.getValue()) {
                    arrayList.add(new Runnable() { // from class: com.oplus.aiunit.vision.qm3
                        @Override // java.lang.Runnable
                        public final void run() {
                            wsaVar.a(w2fVar);
                        }
                    });
                }
            } else {
                this.c.put((c5f) entry2.getKey(), wsa.b((Collection) entry2.getValue()));
            }
        }
        return arrayList;
    }

    public rm3(Executor executor, Iterable<w2f<ComponentRegistrar>> iterable, Collection<tl3<?>> collection, mm3 mm3Var) {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new HashMap();
        this.e = new HashSet();
        this.g = new AtomicReference<>();
        d07 d07Var = new d07(executor);
        this.f = d07Var;
        this.h = mm3Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(tl3.q(d07Var, d07.class, jtl.class, k4f.class));
        arrayList.add(tl3.q(this, im3.class, new Class[0]));
        for (tl3<?> tl3Var : collection) {
            if (tl3Var != null) {
                arrayList.add(tl3Var);
            }
        }
        this.d = q(iterable);
        n(arrayList);
    }
}
