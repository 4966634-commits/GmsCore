package com.oplus.aiunit.vision;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.UnsupportedApiCallException;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.c;
import com.google.android.gms.common.api.internal.zacm;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.twa;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;

/* loaded from: classes3.dex */
public final class vcq implements c.a, c.b {
    public final Queue i;
    public final a.f j;
    public final bg0 k;
    public final ybq l;
    public final Set m;
    public final Map n;
    public final int o;

    @Nullable
    public final zacm p;
    public boolean q;
    public final List r;

    @Nullable
    public ConnectionResult s;
    public int t;
    public final /* synthetic */ uh8 u;

    @WorkerThread
    public vcq(uh8 uh8Var, com.google.android.gms.common.api.b bVar) {
        Objects.requireNonNull(uh8Var);
        this.u = uh8Var;
        this.i = new LinkedList();
        this.m = new HashSet();
        this.n = new HashMap();
        this.r = new ArrayList();
        this.s = null;
        this.t = 0;
        a.f fVarZaa = bVar.zaa(uh8Var.g().getLooper(), this);
        this.j = fVarZaa;
        this.k = bVar.getApiKey();
        this.l = new ybq();
        this.o = bVar.zab();
        if (fVarZaa.requiresSignIn()) {
            this.p = bVar.zac(uh8Var.K(), uh8Var.g());
        } else {
            this.p = null;
        }
    }

    @WorkerThread
    public final void A() {
        uh8 uh8Var = this.u;
        ise.d(uh8Var.g());
        a.f fVar = this.j;
        if (fVar.isConnected() || fVar.isConnecting()) {
            return;
        }
        try {
            int iA = uh8Var.c().a(uh8Var.K(), fVar);
            if (iA == 0) {
                ycq ycqVar = new ycq(uh8Var, fVar, this.k);
                if (fVar.requiresSignIn()) {
                    ((zacm) ise.l(this.p)).zac(ycqVar);
                }
                try {
                    fVar.connect(ycqVar);
                    return;
                } catch (SecurityException e) {
                    q(new ConnectionResult(10), e);
                    return;
                }
            }
            ConnectionResult connectionResult = new ConnectionResult(iA, null);
            String name = this.j.getClass().getName();
            String string = connectionResult.toString();
            StringBuilder sb = new StringBuilder(name.length() + 35 + string.length());
            sb.append("The service for ");
            sb.append(name);
            sb.append(" is not available: ");
            sb.append(string);
            Log.w("GoogleApiManager", sb.toString());
            q(connectionResult, null);
        } catch (IllegalStateException e2) {
            q(new ConnectionResult(10), e2);
        }
    }

    @WorkerThread
    public final void B(mfq mfqVar) {
        ise.d(this.u.g());
        this.m.add(mfqVar);
    }

    public final boolean C() {
        return this.j.isConnected();
    }

    public final boolean D() {
        return this.j.requiresSignIn();
    }

    public final int E() {
        return this.o;
    }

    @WorkerThread
    public final int F() {
        return this.t;
    }

    @WorkerThread
    public final void G() {
        this.t++;
    }

    public final /* synthetic */ boolean K(boolean z) {
        return m(false);
    }

    public final /* synthetic */ void L(wcq wcqVar) {
        if (this.r.contains(wcqVar) && !this.q) {
            if (this.j.isConnected()) {
                f();
            } else {
                A();
            }
        }
    }

    public final /* synthetic */ void M(wcq wcqVar) {
        Feature[] featureArrF;
        if (this.r.remove(wcqVar)) {
            uh8 uh8Var = this.u;
            uh8Var.g().removeMessages(15, wcqVar);
            uh8Var.g().removeMessages(16, wcqVar);
            Feature featureB = wcqVar.b();
            Queue<gfq> queue = this.i;
            ArrayList arrayList = new ArrayList(queue.size());
            for (gfq gfqVar : queue) {
                if ((gfqVar instanceof gdq) && (featureArrF = ((gdq) gfqVar).f(this)) != null && jn0.b(featureArrF, featureB)) {
                    arrayList.add(gfqVar);
                }
            }
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                gfq gfqVar2 = (gfq) arrayList.get(i);
                queue.remove(gfqVar2);
                gfqVar2.b(new UnsupportedApiCallException(featureB));
            }
        }
    }

    public final /* synthetic */ a.f N() {
        return this.j;
    }

    public final /* synthetic */ bg0 a() {
        return this.k;
    }

    public final /* synthetic */ boolean b() {
        return this.q;
    }

    @WorkerThread
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final void H() {
        v();
        n(ConnectionResult.RESULT_SUCCESS);
        k();
        Iterator it = this.n.values().iterator();
        while (it.hasNext()) {
            lrg lrgVar = ((rdq) it.next()).a;
            if (o(lrgVar.getRequiredFeatures()) != null) {
                it.remove();
            } else {
                try {
                    lrgVar.registerListener(this.j, new nlm<>());
                } catch (DeadObjectException unused) {
                    onConnectionSuspended(3);
                    this.j.disconnect("DeadObjectException thrown while calling register listener method.");
                } catch (RemoteException | RuntimeException e) {
                    Log.e("GoogleApiManager", "Failed to register listener on re-connection.", e);
                    it.remove();
                }
            }
        }
        f();
        l();
    }

    @WorkerThread
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public final void I(int i) {
        v();
        this.q = true;
        this.l.e(i, this.j.getLastDisconnectMessage());
        bg0 bg0Var = this.k;
        uh8 uh8Var = this.u;
        uh8Var.g().sendMessageDelayed(Message.obtain(uh8Var.g(), 9, bg0Var), 5000L);
        uh8Var.g().sendMessageDelayed(Message.obtain(uh8Var.g(), 11, bg0Var), 120000L);
        uh8Var.c().c();
        Iterator it = this.n.values().iterator();
        while (it.hasNext()) {
            ((rdq) it.next()).c.run();
        }
    }

    @WorkerThread
    public final boolean e(@NonNull ConnectionResult connectionResult) {
        synchronized (uh8.z) {
            try {
                uh8 uh8Var = this.u;
                if (uh8Var.e() == null || !uh8Var.f().contains(this.k)) {
                    return false;
                }
                uh8Var.e().q(connectionResult, this.o);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @WorkerThread
    public final void f() {
        Queue queue = this.i;
        ArrayList arrayList = new ArrayList(queue);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            gfq gfqVar = (gfq) arrayList.get(i);
            if (!this.j.isConnected()) {
                return;
            }
            if (g(gfqVar)) {
                queue.remove(gfqVar);
            }
        }
    }

    @WorkerThread
    public final boolean g(gfq gfqVar) {
        if (!(gfqVar instanceof gdq)) {
            h(gfqVar);
            return true;
        }
        gdq gdqVar = (gdq) gfqVar;
        Feature featureO = o(gdqVar.f(this));
        if (featureO == null) {
            h(gfqVar);
            return true;
        }
        String name = this.j.getClass().getName();
        String name2 = featureO.getName();
        long version = featureO.getVersion();
        int length = name.length();
        StringBuilder sb = new StringBuilder(length + 53 + String.valueOf(name2).length() + 2 + String.valueOf(version).length() + 2);
        sb.append(name);
        sb.append(" could not execute call because it requires feature (");
        sb.append(name2);
        sb.append(Consistents.SPLIT_DOS);
        sb.append(version);
        sb.append(").");
        Log.w("GoogleApiManager", sb.toString());
        uh8 uh8Var = this.u;
        if (!uh8Var.h() || !gdqVar.g(this)) {
            gdqVar.b(new UnsupportedApiCallException(featureO));
            return true;
        }
        wcq wcqVar = new wcq(this.k, featureO, null);
        List list = this.r;
        int iIndexOf = list.indexOf(wcqVar);
        if (iIndexOf >= 0) {
            wcq wcqVar2 = (wcq) list.get(iIndexOf);
            uh8Var.g().removeMessages(15, wcqVar2);
            uh8Var.g().sendMessageDelayed(Message.obtain(uh8Var.g(), 15, wcqVar2), 5000L);
            return false;
        }
        list.add(wcqVar);
        uh8Var.g().sendMessageDelayed(Message.obtain(uh8Var.g(), 15, wcqVar), 5000L);
        uh8Var.g().sendMessageDelayed(Message.obtain(uh8Var.g(), 16, wcqVar), 120000L);
        ConnectionResult connectionResult = new ConnectionResult(2, null);
        if (e(connectionResult)) {
            String name3 = featureO.getName();
            long version2 = featureO.getVersion();
            StringBuilder sb2 = new StringBuilder(String.valueOf(name3).length() + 61 + String.valueOf(version2).length());
            sb2.append("A dialog should be displayed for missing feature: ");
            sb2.append(name3);
            sb2.append(", version: ");
            sb2.append(version2);
            Log.w("GoogleApiManager", sb2.toString());
            return false;
        }
        if (!uh8Var.A(connectionResult, this.o)) {
            return false;
        }
        String name4 = featureO.getName();
        long version3 = featureO.getVersion();
        StringBuilder sb3 = new StringBuilder(String.valueOf(name4).length() + 55 + String.valueOf(version3).length());
        sb3.append("Notification displayed for missing feature: ");
        sb3.append(name4);
        sb3.append(", version: ");
        sb3.append(version3);
        Log.w("GoogleApiManager", sb3.toString());
        return false;
    }

    @WorkerThread
    public final void h(gfq gfqVar) {
        gfqVar.c(this.l, D());
        try {
            gfqVar.d(this);
        } catch (DeadObjectException unused) {
            onConnectionSuspended(1);
            this.j.disconnect("DeadObjectException thrown while running ApiCallRunner.");
        }
    }

    @WorkerThread
    public final void i(@Nullable Status status, @Nullable Exception exc, boolean z) {
        ise.d(this.u.g());
        if ((status == null) == (exc == null)) {
            throw new IllegalArgumentException("Status XOR exception should be null");
        }
        Iterator it = this.i.iterator();
        while (it.hasNext()) {
            gfq gfqVar = (gfq) it.next();
            if (!z || gfqVar.a == 2) {
                if (status != null) {
                    gfqVar.a(status);
                } else {
                    gfqVar.b(exc);
                }
                it.remove();
            }
        }
    }

    @WorkerThread
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public final void J(Status status) {
        ise.d(this.u.g());
        i(status, null, false);
    }

    @WorkerThread
    public final void k() {
        if (this.q) {
            uh8 uh8Var = this.u;
            bg0 bg0Var = this.k;
            uh8Var.g().removeMessages(11, bg0Var);
            uh8Var.g().removeMessages(9, bg0Var);
            this.q = false;
        }
    }

    public final void l() {
        bg0 bg0Var = this.k;
        uh8 uh8Var = this.u;
        uh8Var.g().removeMessages(12, bg0Var);
        uh8Var.g().sendMessageDelayed(uh8Var.g().obtainMessage(12, bg0Var), uh8Var.H());
    }

    @WorkerThread
    public final boolean m(boolean z) {
        ise.d(this.u.g());
        a.f fVar = this.j;
        if (!fVar.isConnected() || !this.n.isEmpty()) {
            return false;
        }
        if (!this.l.c()) {
            fVar.disconnect("Timing out service connection.");
            return true;
        }
        if (!z) {
            return false;
        }
        l();
        return false;
    }

    @WorkerThread
    public final void n(ConnectionResult connectionResult) {
        Set set = this.m;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((mfq) it.next()).b(this.k, connectionResult, icd.a(connectionResult, ConnectionResult.RESULT_SUCCESS) ? this.j.getEndpointPackageName() : null);
        }
        set.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    @WorkerThread
    public final Feature o(@Nullable Feature[] featureArr) {
        if (featureArr != null && featureArr.length != 0) {
            Feature[] availableFeatures = this.j.getAvailableFeatures();
            if (availableFeatures == null) {
                availableFeatures = new Feature[0];
            }
            ArrayMap arrayMap = new ArrayMap(availableFeatures.length);
            for (Feature feature : availableFeatures) {
                arrayMap.put(feature.getName(), Long.valueOf(feature.getVersion()));
            }
            for (Feature feature2 : featureArr) {
                Long l = (Long) arrayMap.get(feature2.getName());
                if (l == null || l.longValue() < feature2.getVersion()) {
                    return feature2;
                }
            }
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.kx3
    public final void onConnected(@Nullable Bundle bundle) {
        uh8 uh8Var = this.u;
        if (Looper.myLooper() == uh8Var.g().getLooper()) {
            H();
        } else {
            uh8Var.g().post(new rcq(this));
        }
    }

    @Override // com.oplus.aiunit.vision.mfd
    @WorkerThread
    public final void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
        q(connectionResult, null);
    }

    @Override // com.oplus.aiunit.vision.kx3
    public final void onConnectionSuspended(int i) {
        uh8 uh8Var = this.u;
        if (Looper.myLooper() == uh8Var.g().getLooper()) {
            I(i);
        } else {
            uh8Var.g().post(new scq(this, i));
        }
    }

    @WorkerThread
    public final void p(@NonNull ConnectionResult connectionResult) {
        ise.d(this.u.g());
        a.f fVar = this.j;
        String name = fVar.getClass().getName();
        String strValueOf = String.valueOf(connectionResult);
        StringBuilder sb = new StringBuilder(name.length() + 25 + strValueOf.length());
        sb.append("onSignInFailed for ");
        sb.append(name);
        sb.append(" with ");
        sb.append(strValueOf);
        fVar.disconnect(sb.toString());
        q(connectionResult, null);
    }

    @WorkerThread
    public final void q(@NonNull ConnectionResult connectionResult, @Nullable Exception exc) {
        uh8 uh8Var = this.u;
        ise.d(uh8Var.g());
        zacm zacmVar = this.p;
        if (zacmVar != null) {
            zacmVar.zad();
        }
        v();
        uh8Var.c().c();
        n(connectionResult);
        if ((this.j instanceof agq) && connectionResult.getErrorCode() != 24) {
            uh8Var.I(true);
            uh8Var.g().sendMessageDelayed(uh8Var.g().obtainMessage(19), 300000L);
        }
        if (connectionResult.getErrorCode() == 4) {
            J(uh8.y);
            return;
        }
        if (connectionResult.getErrorCode() == 25) {
            J(uh8.k(this.k, connectionResult));
            return;
        }
        Queue queue = this.i;
        if (queue.isEmpty()) {
            this.s = connectionResult;
            return;
        }
        if (exc != null) {
            ise.d(uh8Var.g());
            i(null, exc, false);
            return;
        }
        if (!uh8Var.h()) {
            J(uh8.k(this.k, connectionResult));
            return;
        }
        bg0 bg0Var = this.k;
        i(uh8.k(bg0Var, connectionResult), null, true);
        if (queue.isEmpty() || e(connectionResult) || uh8Var.A(connectionResult, this.o)) {
            return;
        }
        if (connectionResult.getErrorCode() == 18) {
            this.q = true;
        }
        if (this.q) {
            uh8Var.g().sendMessageDelayed(Message.obtain(uh8Var.g(), 9, bg0Var), 5000L);
        } else {
            J(uh8.k(bg0Var, connectionResult));
        }
    }

    @WorkerThread
    public final void r(gfq gfqVar) {
        ise.d(this.u.g());
        if (this.j.isConnected()) {
            if (g(gfqVar)) {
                l();
                return;
            } else {
                this.i.add(gfqVar);
                return;
            }
        }
        this.i.add(gfqVar);
        ConnectionResult connectionResult = this.s;
        if (connectionResult == null || !connectionResult.hasResolution()) {
            A();
        } else {
            q(this.s, null);
        }
    }

    @WorkerThread
    public final void s() {
        ise.d(this.u.g());
        J(uh8.x);
        this.l.d();
        for (twa.a aVar : (twa.a[]) this.n.keySet().toArray(new twa.a[0])) {
            r(new efq(aVar, new nlm()));
        }
        n(new ConnectionResult(4));
        a.f fVar = this.j;
        if (fVar.isConnected()) {
            fVar.onUserSignOut(new ucq(this));
        }
    }

    public final a.f t() {
        return this.j;
    }

    public final Map u() {
        return this.n;
    }

    @WorkerThread
    public final void v() {
        ise.d(this.u.g());
        this.s = null;
    }

    @Nullable
    @WorkerThread
    public final ConnectionResult w() {
        ise.d(this.u.g());
        return this.s;
    }

    @WorkerThread
    public final void x() {
        ise.d(this.u.g());
        if (this.q) {
            A();
        }
    }

    @WorkerThread
    public final void y() {
        uh8 uh8Var = this.u;
        ise.d(uh8Var.g());
        if (this.q) {
            k();
            J(uh8Var.b().g(uh8Var.K()) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.") : new Status(22, "API failed to connect while resuming due to an unknown error."));
            this.j.disconnect("Timing out connection while resuming.");
        }
    }

    @WorkerThread
    public final boolean z() {
        return m(true);
    }
}
