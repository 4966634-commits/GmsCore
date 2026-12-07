package com.oplus.aiunit.vision;

import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Status;
import com.oplus.aiunit.vision.p2h;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public final class ceq<R extends p2h> extends ktn<R> implements r2h<R> {
    public final WeakReference g;
    public final beq h;

    @Nullable
    public x2h a = null;

    @Nullable
    public ceq b = null;

    @Nullable
    public volatile s2h c = null;

    @Nullable
    public hbe d = null;
    public final Object e = new Object();

    @Nullable
    public Status f = null;
    public boolean i = false;

    public ceq(WeakReference weakReference) {
        ise.m(weakReference, "GoogleApiClient reference must not be null");
        this.g = weakReference;
        com.google.android.gms.common.api.c cVar = (com.google.android.gms.common.api.c) weakReference.get();
        this.h = new beq(this, cVar != null ? cVar.d() : Looper.getMainLooper());
    }

    public static final void o(p2h p2hVar) {
        if (p2hVar instanceof sug) {
            try {
                ((sug) p2hVar).release();
            } catch (RuntimeException e) {
                Log.w("TransformedResultImpl", "Unable to release ".concat(String.valueOf(p2hVar)), e);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.r2h
    public final void a(p2h p2hVar) {
        synchronized (this.e) {
            try {
                if (!p2hVar.getStatus().isSuccess()) {
                    d(p2hVar.getStatus());
                    o(p2hVar);
                } else if (this.a != null) {
                    vdq.a().submit(new com.google.android.gms.common.api.internal.c(this, p2hVar));
                } else if (n()) {
                    ((s2h) ise.l(this.c)).c(p2hVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NonNull
    public final <S extends p2h> ktn<S> b(@NonNull x2h<? super R, ? extends S> x2hVar) {
        ceq ceqVar;
        synchronized (this.e) {
            ise.s(this.a == null, "Cannot call then() twice.");
            ise.s(this.c == null, "Cannot call then() and andFinally() on the same TransformedResult.");
            this.a = x2hVar;
            ceqVar = new ceq(this.g);
            this.b = ceqVar;
            k();
        }
        return ceqVar;
    }

    public final void c(hbe hbeVar) {
        synchronized (this.e) {
            this.d = hbeVar;
            k();
        }
    }

    public final /* synthetic */ x2h e() {
        return this.a;
    }

    public final /* synthetic */ ceq f() {
        return this.b;
    }

    public final /* synthetic */ Object g() {
        return this.e;
    }

    public final /* synthetic */ WeakReference h() {
        return this.g;
    }

    public final /* synthetic */ beq i() {
        return this.h;
    }

    public final void k() {
        if (this.a == null && this.c == null) {
            return;
        }
        com.google.android.gms.common.api.c cVar = (com.google.android.gms.common.api.c) this.g.get();
        if (!this.i && this.a != null && cVar != null) {
            cVar.h(this);
            this.i = true;
        }
        Status status = this.f;
        if (status != null) {
            m(status);
            return;
        }
        hbe hbeVar = this.d;
        if (hbeVar != null) {
            hbeVar.setResultCallback(this);
        }
    }

    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public final void d(Status status) {
        synchronized (this.e) {
            this.f = status;
            m(status);
        }
    }

    public final void m(Status status) {
        synchronized (this.e) {
            try {
                x2h x2hVar = this.a;
                if (x2hVar != null) {
                    ((ceq) ise.l(this.b)).d((Status) ise.m(x2hVar.a(status), "onFailure must not return null"));
                } else if (n()) {
                    ((s2h) ise.l(this.c)).b(status);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean n() {
        return (this.c == null || ((com.google.android.gms.common.api.c) this.g.get()) == null) ? false : true;
    }
}
