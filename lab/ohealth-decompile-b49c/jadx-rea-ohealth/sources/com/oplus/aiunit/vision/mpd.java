package com.oplus.aiunit.vision;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.gi5;

/* loaded from: classes4.dex */
public class mpd<T> implements w2f<T>, gi5<T> {
    public static final gi5.a<Object> c = new gi5.a() { // from class: com.oplus.aiunit.vision.jpd
        @Override // com.oplus.aiunit.vision.gi5.a
        public final void a(w2f w2fVar) {
            mpd.d(w2fVar);
        }
    };
    public static final w2f<Object> d = new w2f() { // from class: com.oplus.aiunit.vision.kpd
        @Override // com.oplus.aiunit.vision.w2f
        public final Object get() {
            return mpd.b();
        }
    };

    @GuardedBy("this")
    public gi5.a<T> a;
    public volatile w2f<T> b;

    public mpd(gi5.a<T> aVar, w2f<T> w2fVar) {
        this.a = aVar;
        this.b = w2fVar;
    }

    public static /* synthetic */ Object b() {
        return null;
    }

    public static /* synthetic */ void c(gi5.a aVar, gi5.a aVar2, w2f w2fVar) {
        aVar.a(w2fVar);
        aVar2.a(w2fVar);
    }

    public static /* synthetic */ void d(w2f w2fVar) {
    }

    public static <T> mpd<T> e() {
        return new mpd<>(c, d);
    }

    public static <T> mpd<T> f(w2f<T> w2fVar) {
        return new mpd<>(null, w2fVar);
    }

    @Override // com.oplus.aiunit.vision.gi5
    public void a(@NonNull final gi5.a<T> aVar) {
        w2f<T> w2fVar;
        w2f<T> w2fVar2;
        w2f<T> w2fVar3 = this.b;
        w2f<Object> w2fVar4 = d;
        if (w2fVar3 != w2fVar4) {
            aVar.a(w2fVar3);
            return;
        }
        synchronized (this) {
            w2fVar = this.b;
            if (w2fVar != w2fVar4) {
                w2fVar2 = w2fVar;
            } else {
                final gi5.a<T> aVar2 = this.a;
                this.a = new gi5.a() { // from class: com.oplus.aiunit.vision.lpd
                    @Override // com.oplus.aiunit.vision.gi5.a
                    public final void a(w2f w2fVar5) {
                        mpd.c(aVar2, aVar, w2fVar5);
                    }
                };
                w2fVar2 = null;
            }
        }
        if (w2fVar2 != null) {
            aVar.a(w2fVar);
        }
    }

    public void g(w2f<T> w2fVar) {
        gi5.a<T> aVar;
        if (this.b != d) {
            throw new IllegalStateException("provide() can be called only once.");
        }
        synchronized (this) {
            aVar = this.a;
            this.a = null;
            this.b = w2fVar;
        }
        aVar.a(w2fVar);
    }

    @Override // com.oplus.aiunit.vision.w2f
    public T get() {
        return this.b.get();
    }
}
