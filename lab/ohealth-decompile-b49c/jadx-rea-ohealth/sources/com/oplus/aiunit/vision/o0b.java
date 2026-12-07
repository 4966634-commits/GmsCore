package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import com.oplus.aiunit.vision.be7;

/* loaded from: classes9.dex */
public final class o0b<Z> implements d0h<Z>, be7.f {
    public static final Pools.Pool<o0b<?>> m = be7.d(20, new a());
    public final x5l i = x5l.a();
    public d0h<Z> j;
    public boolean k;
    public boolean l;

    public class a implements be7.d<o0b<?>> {
        @Override // com.oplus.aiunit.vision.be7.d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public o0b<?> create() {
            return new o0b<>();
        }
    }

    @NonNull
    public static <Z> o0b<Z> c(d0h<Z> d0hVar) {
        o0b<Z> o0bVar = (o0b) pse.d(m.acquire());
        o0bVar.b(d0hVar);
        return o0bVar;
    }

    private void d() {
        this.j = null;
        m.release(this);
    }

    @Override // com.oplus.aiunit.vision.d0h
    @NonNull
    public Class<Z> a() {
        return this.j.a();
    }

    public final void b(d0h<Z> d0hVar) {
        this.l = false;
        this.k = true;
        this.j = d0hVar;
    }

    public synchronized void e() {
        this.i.c();
        if (!this.k) {
            throw new IllegalStateException("Already unlocked");
        }
        this.k = false;
        if (this.l) {
            recycle();
        }
    }

    @Override // com.oplus.aiunit.vision.be7.f
    @NonNull
    public x5l f() {
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.d0h
    @NonNull
    public Z get() {
        return this.j.get();
    }

    @Override // com.oplus.aiunit.vision.d0h
    public int getSize() {
        return this.j.getSize();
    }

    @Override // com.oplus.aiunit.vision.d0h
    public synchronized void recycle() {
        this.i.c();
        this.l = true;
        if (!this.k) {
            this.j.recycle();
            d();
        }
    }
}
