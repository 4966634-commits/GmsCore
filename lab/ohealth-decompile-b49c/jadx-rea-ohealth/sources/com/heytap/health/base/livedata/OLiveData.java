package com.heytap.health.base.livedata;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gua;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public class OLiveData<T> extends LiveData<T> {
    public static final Object j = new Object();
    public final Object a = new Object();
    public volatile Object b;
    public Map<Observer<? super T>, OLiveData<T>.d> c;
    public volatile Object d;
    public int e;
    public boolean f;
    public boolean g;
    public final Runnable h;
    public Handler i;

    public class a implements Runnable {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            synchronized (OLiveData.this.a) {
                obj = OLiveData.this.b;
                OLiveData.this.b = OLiveData.j;
            }
            OLiveData.this.setValue(obj);
        }
    }

    public class b extends OLiveData<T>.d {
        public b(Observer<? super T> observer, boolean z) {
            super(observer, z);
        }

        @Override // com.heytap.health.base.livedata.OLiveData.d
        public boolean d() {
            return true;
        }
    }

    public class c extends OLiveData<T>.d implements LifecycleEventObserver {

        @NonNull
        public final LifecycleOwner n;

        public c(@NonNull LifecycleOwner lifecycleOwner, Observer<? super T> observer, boolean z) {
            super(observer, z);
            this.n = lifecycleOwner;
        }

        @Override // com.heytap.health.base.livedata.OLiveData.d
        public void b() {
            this.n.getLifecycle().removeObserver(this);
        }

        @Override // com.heytap.health.base.livedata.OLiveData.d
        public boolean c(LifecycleOwner lifecycleOwner) {
            return this.n == lifecycleOwner;
        }

        @Override // com.heytap.health.base.livedata.OLiveData.d
        public boolean d() {
            return this.n.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED);
        }

        @Override // androidx.lifecycle.LifecycleEventObserver
        public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            if (this.n.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
                OLiveData.this.removeObserver(this.i);
            } else {
                a(d());
            }
        }
    }

    public abstract class d {
        public final Observer<? super T> i;
        public boolean j;
        public int k;
        public boolean l;

        public d(Observer<? super T> observer, boolean z) {
            this.i = observer;
            this.l = z;
            this.k = z ? -1 : OLiveData.this.e;
        }

        public void a(boolean z) {
            if (z == this.j) {
                return;
            }
            this.j = z;
            if (z) {
                OLiveData.this.e(this);
            }
        }

        public void b() {
        }

        public boolean c(LifecycleOwner lifecycleOwner) {
            return false;
        }

        public abstract boolean d();
    }

    public OLiveData() {
        Object obj = j;
        this.b = obj;
        this.c = new ConcurrentHashMap();
        this.d = obj;
        this.e = -1;
        this.h = new a();
        this.i = new Handler(Looper.getMainLooper());
    }

    private static void assertMainThread(String str) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    public final void d(OLiveData<T>.d dVar) {
        if (dVar.j) {
            if (!dVar.d()) {
                dVar.a(false);
                return;
            }
            int i = dVar.k;
            int i2 = this.e;
            if (i < i2) {
                dVar.k = i2;
                dVar.i.onChanged((Object) this.d);
                return;
            }
            f2b.g("OLiveData", "considerNotify--> lastV: " + dVar.k + " version: " + this.e);
        }
    }

    public final void e(@Nullable OLiveData<T>.d dVar) {
        if (this.f) {
            this.g = true;
            return;
        }
        this.f = true;
        do {
            this.g = false;
            if (dVar != null) {
                d(dVar);
                dVar = null;
            } else {
                Iterator<Map.Entry<Observer<? super T>, OLiveData<T>.d>> it = this.c.entrySet().iterator();
                while (it.hasNext()) {
                    d(it.next().getValue());
                    if (this.g) {
                        break;
                    }
                }
            }
        } while (this.g);
        this.f = false;
    }

    @MainThread
    public void f(@NonNull LifecycleOwner lifecycleOwner, @NonNull Observer<? super T> observer, boolean z) {
        if (lifecycleOwner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        c cVar = new c(lifecycleOwner, observer, z);
        OLiveData<T>.d dVarPut = this.c.get(observer);
        if (dVarPut == null) {
            dVarPut = this.c.put(observer, cVar);
        }
        if (dVarPut != null && !dVarPut.c(lifecycleOwner)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (dVarPut != null) {
            return;
        }
        gua.b(lifecycleOwner.getLifecycle(), cVar);
    }

    @MainThread
    public void g(@NonNull Observer<? super T> observer, boolean z) {
        b bVar = new b(observer, z);
        OLiveData<T>.d dVarPut = this.c.get(observer);
        if (dVarPut == null) {
            dVarPut = this.c.put(observer, bVar);
        }
        if (dVarPut != null && (dVarPut instanceof c)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (dVarPut != null) {
            return;
        }
        bVar.a(true);
    }

    @Override // androidx.lifecycle.LiveData
    @Nullable
    public T getValue() {
        T t = (T) this.d;
        if (t != j) {
            return t;
        }
        return null;
    }

    public void h() {
        this.c.clear();
    }

    @Override // androidx.lifecycle.LiveData
    public void observe(@NonNull LifecycleOwner lifecycleOwner, @NonNull Observer<? super T> observer) {
        f(lifecycleOwner, observer, false);
    }

    @Override // androidx.lifecycle.LiveData
    public void observeForever(@NonNull Observer<? super T> observer) {
        g(observer, false);
    }

    @Override // androidx.lifecycle.LiveData
    public void postValue(T t) {
        boolean z;
        synchronized (this.a) {
            z = this.b == j;
            this.b = t;
        }
        if (z) {
            this.i.post(this.h);
        }
    }

    @Override // androidx.lifecycle.LiveData
    public void removeObserver(@NonNull Observer<? super T> observer) {
        assertMainThread("removeObserver");
        OLiveData<T>.d dVarRemove = this.c.remove(observer);
        if (dVarRemove == null) {
            return;
        }
        dVarRemove.b();
        dVarRemove.a(false);
    }

    @Override // androidx.lifecycle.LiveData
    @MainThread
    public void removeObservers(@NonNull LifecycleOwner lifecycleOwner) {
        assertMainThread("removeObservers");
        Iterator<Map.Entry<Observer<? super T>, OLiveData<T>.d>> it = this.c.entrySet().iterator();
        if (it.hasNext() && it.next().getValue().c(lifecycleOwner)) {
            it.remove();
        }
    }

    @Override // androidx.lifecycle.LiveData
    @MainThread
    public void setValue(T t) {
        assertMainThread("setValue");
        this.e++;
        this.d = t;
        e(null);
    }
}
