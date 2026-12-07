package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.d0h;
import com.oplus.aiunit.vision.nka;
import com.oplus.aiunit.vision.pse;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes9.dex */
public class h<Z> implements d0h<Z> {
    public final boolean i;
    public final boolean j;
    public final d0h<Z> k;
    public final a l;
    public final nka m;
    public int n;
    public boolean o;

    public interface a {
        void b(nka nkaVar, h<?> hVar);
    }

    public h(d0h<Z> d0hVar, boolean z, boolean z2, nka nkaVar, a aVar) {
        this.k = (d0h) pse.d(d0hVar);
        this.i = z;
        this.j = z2;
        this.m = nkaVar;
        this.l = (a) pse.d(aVar);
    }

    @Override // com.oplus.aiunit.vision.d0h
    @NonNull
    public Class<Z> a() {
        return this.k.a();
    }

    public synchronized void b() {
        if (this.o) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.n++;
    }

    public d0h<Z> c() {
        return this.k;
    }

    public boolean d() {
        return this.i;
    }

    public void e() {
        boolean z;
        synchronized (this) {
            int i = this.n;
            if (i <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z = true;
            int i2 = i - 1;
            this.n = i2;
            if (i2 != 0) {
                z = false;
            }
        }
        if (z) {
            this.l.b(this.m, this);
        }
    }

    @Override // com.oplus.aiunit.vision.d0h
    @NonNull
    public Z get() {
        return this.k.get();
    }

    @Override // com.oplus.aiunit.vision.d0h
    public int getSize() {
        return this.k.getSize();
    }

    @Override // com.oplus.aiunit.vision.d0h
    public synchronized void recycle() {
        if (this.n > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.o) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.o = true;
        if (this.j) {
            this.k.recycle();
        }
    }

    public synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.i + ", listener=" + this.l + ", key=" + this.m + ", acquired=" + this.n + ", isRecycled=" + this.o + ", resource=" + this.k + AbstractJsonLexerKt.END_OBJ;
    }
}
