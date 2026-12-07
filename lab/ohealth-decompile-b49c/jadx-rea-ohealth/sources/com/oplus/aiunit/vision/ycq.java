package com.oplus.aiunit.vision;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.internal.IAccountAccessor;
import com.google.android.gms.common.internal.a;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes3.dex */
public final class ycq implements a.c, zdq {
    public final a.f a;
    public final bg0 b;

    @Nullable
    public IAccountAccessor c;

    @Nullable
    public Set d;
    public boolean e;
    public final /* synthetic */ uh8 f;

    public ycq(uh8 uh8Var, a.f fVar, bg0 bg0Var) {
        Objects.requireNonNull(uh8Var);
        this.f = uh8Var;
        this.c = null;
        this.d = null;
        this.e = false;
        this.a = fVar;
        this.b = bg0Var;
    }

    @Override // com.google.android.gms.common.internal.a.c
    public final void a(@NonNull ConnectionResult connectionResult) {
        this.f.g().post(new xcq(this, connectionResult));
    }

    @Override // com.oplus.aiunit.vision.zdq
    @WorkerThread
    public final void b(@Nullable IAccountAccessor iAccountAccessor, @Nullable Set set) {
        if (iAccountAccessor == null || set == null) {
            Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
            c(new ConnectionResult(4));
        } else {
            this.c = iAccountAccessor;
            this.d = set;
            d();
        }
    }

    @Override // com.oplus.aiunit.vision.zdq
    @WorkerThread
    public final void c(ConnectionResult connectionResult) {
        vcq vcqVar = (vcq) this.f.d().get(this.b);
        if (vcqVar != null) {
            vcqVar.p(connectionResult);
        }
    }

    public final /* synthetic */ a.f e() {
        return this.a;
    }

    public final /* synthetic */ bg0 f() {
        return this.b;
    }

    public final /* synthetic */ void g(boolean z) {
        this.e = true;
    }

    @WorkerThread
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final void d() {
        IAccountAccessor iAccountAccessor;
        if (!this.e || (iAccountAccessor = this.c) == null) {
            return;
        }
        this.a.getRemoteService(iAccountAccessor, this.d);
    }

    @Override // com.oplus.aiunit.vision.zdq
    @WorkerThread
    public final void zab(int i) {
        vcq vcqVar = (vcq) this.f.d().get(this.b);
        if (vcqVar != null) {
            if (vcqVar.b()) {
                vcqVar.p(new ConnectionResult(17));
            } else {
                vcqVar.onConnectionSuspended(i);
            }
        }
    }
}
