package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.tasks.DuplicateTaskCompletionException;
import com.google.android.gms.tasks.RuntimeExecutionException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* loaded from: classes3.dex */
public final class p3t<TResult> extends nkm<TResult> {
    public final Object a = new Object();
    public final svs b = new svs();
    public boolean c;
    public volatile boolean d;

    @Nullable
    public Object e;
    public Exception f;

    public final void A() {
        synchronized (this.a) {
            try {
                if (this.c) {
                    this.b.b(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.nkm
    @NonNull
    public final nkm<TResult> a(@NonNull Executor executor, @NonNull kfd kfdVar) {
        this.b.a(new srr(executor, kfdVar));
        A();
        return this;
    }

    @Override // com.oplus.aiunit.vision.nkm
    @NonNull
    public final nkm<TResult> b(@NonNull lfd<TResult> lfdVar) {
        this.b.a(new u1s(ylm.a, lfdVar));
        A();
        return this;
    }

    @Override // com.oplus.aiunit.vision.nkm
    @NonNull
    public final nkm<TResult> c(@NonNull Executor executor, @NonNull lfd<TResult> lfdVar) {
        this.b.a(new u1s(executor, lfdVar));
        A();
        return this;
    }

    @Override // com.oplus.aiunit.vision.nkm
    @NonNull
    public final nkm<TResult> d(@NonNull tfd tfdVar) {
        e(ylm.a, tfdVar);
        return this;
    }

    @Override // com.oplus.aiunit.vision.nkm
    @NonNull
    public final nkm<TResult> e(@NonNull Executor executor, @NonNull tfd tfdVar) {
        this.b.a(new ybs(executor, tfdVar));
        A();
        return this;
    }

    @Override // com.oplus.aiunit.vision.nkm
    @NonNull
    public final nkm<TResult> f(@NonNull qgd<? super TResult> qgdVar) {
        g(ylm.a, qgdVar);
        return this;
    }

    @Override // com.oplus.aiunit.vision.nkm
    @NonNull
    public final nkm<TResult> g(@NonNull Executor executor, @NonNull qgd<? super TResult> qgdVar) {
        this.b.a(new rks(executor, qgdVar));
        A();
        return this;
    }

    @Override // com.oplus.aiunit.vision.nkm
    @NonNull
    public final <TContinuationResult> nkm<TContinuationResult> h(@NonNull b74<TResult, TContinuationResult> b74Var) {
        return i(ylm.a, b74Var);
    }

    @Override // com.oplus.aiunit.vision.nkm
    @NonNull
    public final <TContinuationResult> nkm<TContinuationResult> i(@NonNull Executor executor, @NonNull b74<TResult, TContinuationResult> b74Var) {
        p3t p3tVar = new p3t();
        this.b.a(new t4r(executor, b74Var, p3tVar));
        A();
        return p3tVar;
    }

    @Override // com.oplus.aiunit.vision.nkm
    @NonNull
    public final <TContinuationResult> nkm<TContinuationResult> j(@NonNull Executor executor, @NonNull b74<TResult, nkm<TContinuationResult>> b74Var) {
        p3t p3tVar = new p3t();
        this.b.a(new dgr(executor, b74Var, p3tVar));
        A();
        return p3tVar;
    }

    @Override // com.oplus.aiunit.vision.nkm
    @Nullable
    public final Exception k() {
        Exception exc;
        synchronized (this.a) {
            exc = this.f;
        }
        return exc;
    }

    @Override // com.oplus.aiunit.vision.nkm
    public final TResult l() {
        TResult tresult;
        synchronized (this.a) {
            try {
                x();
                z();
                Exception exc = this.f;
                if (exc != null) {
                    throw new RuntimeExecutionException(exc);
                }
                tresult = (TResult) this.e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return tresult;
    }

    @Override // com.oplus.aiunit.vision.nkm
    public final <X extends Throwable> TResult m(@NonNull Class<X> cls) throws Throwable {
        TResult tresult;
        synchronized (this.a) {
            try {
                x();
                z();
                if (cls.isInstance(this.f)) {
                    throw cls.cast(this.f);
                }
                Exception exc = this.f;
                if (exc != null) {
                    throw new RuntimeExecutionException(exc);
                }
                tresult = (TResult) this.e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return tresult;
    }

    @Override // com.oplus.aiunit.vision.nkm
    public final boolean n() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.nkm
    public final boolean o() {
        boolean z;
        synchronized (this.a) {
            z = this.c;
        }
        return z;
    }

    @Override // com.oplus.aiunit.vision.nkm
    public final boolean p() {
        boolean z;
        synchronized (this.a) {
            try {
                z = false;
                if (this.c && !this.d && this.f == null) {
                    z = true;
                }
            } finally {
            }
        }
        return z;
    }

    @Override // com.oplus.aiunit.vision.nkm
    @NonNull
    public final <TContinuationResult> nkm<TContinuationResult> q(@NonNull ntl<TResult, TContinuationResult> ntlVar) {
        Executor executor = ylm.a;
        p3t p3tVar = new p3t();
        this.b.a(new uqs(executor, ntlVar, p3tVar));
        A();
        return p3tVar;
    }

    @Override // com.oplus.aiunit.vision.nkm
    @NonNull
    public final <TContinuationResult> nkm<TContinuationResult> r(Executor executor, ntl<TResult, TContinuationResult> ntlVar) {
        p3t p3tVar = new p3t();
        this.b.a(new uqs(executor, ntlVar, p3tVar));
        A();
        return p3tVar;
    }

    public final void s(@Nullable Object obj) {
        synchronized (this.a) {
            y();
            this.c = true;
            this.e = obj;
        }
        this.b.b(this);
    }

    public final boolean t(@Nullable Object obj) {
        synchronized (this.a) {
            try {
                if (this.c) {
                    return false;
                }
                this.c = true;
                this.e = obj;
                this.b.b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void u(@NonNull Exception exc) {
        ise.m(exc, "Exception must not be null");
        synchronized (this.a) {
            y();
            this.c = true;
            this.f = exc;
        }
        this.b.b(this);
    }

    public final boolean v(@NonNull Exception exc) {
        ise.m(exc, "Exception must not be null");
        synchronized (this.a) {
            try {
                if (this.c) {
                    return false;
                }
                this.c = true;
                this.f = exc;
                this.b.b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean w() {
        synchronized (this.a) {
            try {
                if (this.c) {
                    return false;
                }
                this.c = true;
                this.d = true;
                this.b.b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void x() {
        ise.s(this.c, "Task is not yet complete");
    }

    public final void y() {
        if (this.c) {
            throw DuplicateTaskCompletionException.of(this);
        }
    }

    public final void z() {
        if (this.d) {
            throw new CancellationException("Task is already canceled.");
        }
    }
}
