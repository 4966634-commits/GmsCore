package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.c;
import com.oplus.aiunit.vision.fy4;
import com.oplus.aiunit.vision.mw6;
import com.oplus.aiunit.vision.nka;
import com.oplus.aiunit.vision.q1b;
import com.oplus.aiunit.vision.ra6;
import com.oplus.aiunit.vision.rcc;
import com.oplus.aiunit.vision.sv4;
import com.oplus.aiunit.vision.ta6;
import com.oplus.aiunit.vision.tv4;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

/* loaded from: classes9.dex */
public class k implements c, c.a {
    public final d<?> i;
    public final c.a j;
    public volatile int k;
    public volatile b l;
    public volatile Object m;
    public volatile rcc.a<?> n;
    public volatile sv4 o;

    public class a implements fy4.a<Object> {
        public final /* synthetic */ rcc.a i;

        public a(rcc.a aVar) {
            this.i = aVar;
        }

        @Override // com.oplus.aiunit.vision.fy4.a
        public void c(@Nullable Object obj) {
            if (k.this.f(this.i)) {
                k.this.g(this.i, obj);
            }
        }

        @Override // com.oplus.aiunit.vision.fy4.a
        public void d(@NonNull Exception exc) {
            if (k.this.f(this.i)) {
                k.this.i(this.i, exc);
            }
        }
    }

    public k(d<?> dVar, c.a aVar) {
        this.i = dVar;
        this.j = aVar;
    }

    @Override // com.bumptech.glide.load.engine.c.a
    public void a(nka nkaVar, Exception exc, fy4<?> fy4Var, DataSource dataSource) {
        this.j.a(nkaVar, exc, fy4Var, this.n.c.b());
    }

    @Override // com.bumptech.glide.load.engine.c
    public boolean b() {
        if (this.m != null) {
            Object obj = this.m;
            this.m = null;
            try {
                if (!d(obj)) {
                    return true;
                }
            } catch (IOException e) {
                if (Log.isLoggable("SourceGenerator", 3)) {
                    Log.d("SourceGenerator", "Failed to properly rewind or write data to cache", e);
                }
            }
        }
        if (this.l != null && this.l.b()) {
            return true;
        }
        this.l = null;
        this.n = null;
        boolean z = false;
        while (!z && e()) {
            List<rcc.a<?>> listG = this.i.g();
            int i = this.k;
            this.k = i + 1;
            this.n = listG.get(i);
            if (this.n != null && (this.i.e().c(this.n.c.b()) || this.i.u(this.n.c.a()))) {
                j(this.n);
                z = true;
            }
        }
        return z;
    }

    @Override // com.bumptech.glide.load.engine.c.a
    public void c(nka nkaVar, Object obj, fy4<?> fy4Var, DataSource dataSource, nka nkaVar2) {
        this.j.c(nkaVar, obj, fy4Var, this.n.c.b(), nkaVar);
    }

    @Override // com.bumptech.glide.load.engine.c
    public void cancel() {
        rcc.a<?> aVar = this.n;
        if (aVar != null) {
            aVar.c.cancel();
        }
    }

    public final boolean d(Object obj) throws Throwable {
        Throwable th;
        long jB = q1b.b();
        boolean z = false;
        try {
            com.bumptech.glide.load.data.a<T> aVarO = this.i.o(obj);
            Object objA = aVarO.a();
            mw6<X> mw6VarQ = this.i.q(objA);
            tv4 tv4Var = new tv4(mw6VarQ, objA, this.i.k());
            sv4 sv4Var = new sv4(this.n.a, this.i.p());
            ra6 ra6VarD = this.i.d();
            ra6VarD.b(sv4Var, tv4Var);
            if (Log.isLoggable("SourceGenerator", 2)) {
                Log.v("SourceGenerator", "Finished encoding source to cache, key: " + sv4Var + ", data: " + obj + ", encoder: " + mw6VarQ + ", duration: " + q1b.a(jB));
            }
            if (ra6VarD.a(sv4Var) != null) {
                this.o = sv4Var;
                this.l = new b(Collections.singletonList(this.n.a), this.i, this);
                this.n.c.cleanup();
                return true;
            }
            if (Log.isLoggable("SourceGenerator", 3)) {
                Log.d("SourceGenerator", "Attempt to write: " + this.o + ", data: " + obj + " to the disk cache failed, maybe the disk cache is disabled? Trying to decode the data directly...");
            }
            try {
                this.j.c(this.n.a, aVarO.a(), this.n.c, this.n.c.b(), this.n.a);
                return false;
            } catch (Throwable th2) {
                th = th2;
                z = true;
                if (z) {
                    throw th;
                }
                this.n.c.cleanup();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final boolean e() {
        return this.k < this.i.g().size();
    }

    public boolean f(rcc.a<?> aVar) {
        rcc.a<?> aVar2 = this.n;
        return aVar2 != null && aVar2 == aVar;
    }

    public void g(rcc.a<?> aVar, Object obj) {
        ta6 ta6VarE = this.i.e();
        if (obj != null && ta6VarE.c(aVar.c.b())) {
            this.m = obj;
            this.j.h();
        } else {
            c.a aVar2 = this.j;
            nka nkaVar = aVar.a;
            fy4<?> fy4Var = aVar.c;
            aVar2.c(nkaVar, obj, fy4Var, fy4Var.b(), this.o);
        }
    }

    @Override // com.bumptech.glide.load.engine.c.a
    public void h() {
        throw new UnsupportedOperationException();
    }

    public void i(rcc.a<?> aVar, @NonNull Exception exc) {
        c.a aVar2 = this.j;
        sv4 sv4Var = this.o;
        fy4<?> fy4Var = aVar.c;
        aVar2.a(sv4Var, exc, fy4Var, fy4Var.b());
    }

    public final void j(rcc.a<?> aVar) {
        this.n.c.e(this.i.l(), new a(aVar));
    }
}
