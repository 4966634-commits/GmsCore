package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import androidx.collection.ArraySet;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.internal.TelemetryData;
import com.oplus.aiunit.vision.twa;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes3.dex */
public class uh8 implements Handler.Callback {

    @Nullable
    public static uh8 A;

    @Nullable
    public TelemetryData k;

    @Nullable
    public zmm l;
    public final Context m;
    public final com.google.android.gms.common.a n;
    public final jfq o;
    public final Handler v;
    public volatile boolean w;

    @NonNull
    public static final Status x = new Status(4, "Sign-out occurred while this API call was in progress.");
    public static final Status y = new Status(4, "The user must be signed in to make this API call.");
    public static final Object z = new Object();
    public static volatile boolean B = false;
    public long i = 10000;
    public boolean j = false;
    public final AtomicInteger p = new AtomicInteger(1);
    public final AtomicInteger q = new AtomicInteger(0);
    public final Map r = new ConcurrentHashMap(5, 0.75f, 1);

    @Nullable
    public acq s = null;
    public final Set t = new ArraySet();
    public final Set u = new ArraySet();

    public uh8(Context context, Looper looper, com.google.android.gms.common.a aVar) {
        this.w = true;
        this.m = context;
        xfq xfqVar = new xfq(looper, this);
        this.v = xfqVar;
        this.n = aVar;
        this.o = new jfq(aVar);
        if (j26.a(context)) {
            this.w = false;
        }
        xfqVar.sendMessage(xfqVar.obtainMessage(6));
    }

    public static boolean D() {
        synchronized (z) {
            try {
                if (A != null) {
                    return false;
                }
                B = true;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean E() {
        return B;
    }

    public static void a() {
        synchronized (z) {
            try {
                uh8 uh8Var = A;
                if (uh8Var != null) {
                    uh8Var.q.incrementAndGet();
                    Handler handler = uh8Var.v;
                    handler.sendMessageAtFrontOfQueue(handler.obtainMessage(10));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static Status k(bg0 bg0Var, ConnectionResult connectionResult) {
        String strB = bg0Var.b();
        String strValueOf = String.valueOf(connectionResult);
        StringBuilder sb = new StringBuilder(String.valueOf(strB).length() + 63 + strValueOf.length());
        sb.append("API: ");
        sb.append(strB);
        sb.append(" is not available on this device. Connection failed with: ");
        sb.append(strValueOf);
        return new Status(connectionResult, sb.toString());
    }

    @NonNull
    public static uh8 n(@NonNull Context context) {
        uh8 uh8Var;
        synchronized (z) {
            try {
                if (A == null) {
                    A = new uh8(context.getApplicationContext(), sg8.c().getLooper(), com.google.android.gms.common.a.m());
                    if (B) {
                        final Handler handler = A.v;
                        Objects.requireNonNull(handler);
                        com.google.android.gms.common.internal.b.zag(new Executor() { // from class: com.oplus.aiunit.vision.zcq
                            @Override // java.util.concurrent.Executor
                            public final /* synthetic */ void execute(Runnable runnable) {
                                handler.post(runnable);
                            }
                        });
                    }
                }
                uh8Var = A;
            } catch (Throwable th) {
                throw th;
            }
        }
        return uh8Var;
    }

    public final boolean A(ConnectionResult connectionResult, int i) {
        return this.n.s(this.m, connectionResult, i);
    }

    public final void B(@NonNull ConnectionResult connectionResult, int i) {
        if (A(connectionResult, i)) {
            return;
        }
        Handler handler = this.v;
        handler.sendMessage(handler.obtainMessage(5, i, 0, connectionResult));
    }

    public final void C(MethodInvocation methodInvocation, int i, long j, int i2) {
        fdq fdqVar = new fdq(methodInvocation, i, j, i2);
        Handler handler = this.v;
        handler.sendMessage(handler.obtainMessage(18, fdqVar));
    }

    public final /* synthetic */ long H() {
        return this.i;
    }

    public final /* synthetic */ void I(boolean z2) {
        this.j = true;
    }

    public final /* synthetic */ Context K() {
        return this.m;
    }

    public final /* synthetic */ com.google.android.gms.common.a b() {
        return this.n;
    }

    public final /* synthetic */ jfq c() {
        return this.o;
    }

    public final /* synthetic */ Map d() {
        return this.r;
    }

    public final /* synthetic */ acq e() {
        return this.s;
    }

    public final /* synthetic */ Set f() {
        return this.t;
    }

    public final /* synthetic */ Handler g() {
        return this.v;
    }

    public final /* synthetic */ boolean h() {
        return this.w;
    }

    @Override // android.os.Handler.Callback
    @WorkerThread
    public final boolean handleMessage(@NonNull Message message) {
        int i = message.what;
        vcq vcqVar = null;
        switch (i) {
            case 1:
                this.i = true == ((Boolean) message.obj).booleanValue() ? 10000L : 300000L;
                Handler handler = this.v;
                handler.removeMessages(12);
                Iterator it = this.r.keySet().iterator();
                while (it.hasNext()) {
                    handler.sendMessageDelayed(handler.obtainMessage(12, (bg0) it.next()), this.i);
                }
                return true;
            case 2:
                mfq mfqVar = (mfq) message.obj;
                Iterator it2 = mfqVar.a().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        bg0 bg0Var = (bg0) it2.next();
                        vcq vcqVar2 = (vcq) this.r.get(bg0Var);
                        if (vcqVar2 == null) {
                            mfqVar.b(bg0Var, new ConnectionResult(13), null);
                        } else if (vcqVar2.C()) {
                            mfqVar.b(bg0Var, ConnectionResult.RESULT_SUCCESS, vcqVar2.t().getEndpointPackageName());
                        } else {
                            ConnectionResult connectionResultW = vcqVar2.w();
                            if (connectionResultW != null) {
                                mfqVar.b(bg0Var, connectionResultW, null);
                            } else {
                                vcqVar2.B(mfqVar);
                                vcqVar2.A();
                            }
                        }
                    }
                }
                return true;
            case 3:
                for (vcq vcqVar3 : this.r.values()) {
                    vcqVar3.v();
                    vcqVar3.A();
                }
                return true;
            case 4:
            case 8:
            case 13:
                qdq qdqVar = (qdq) message.obj;
                Map map = this.r;
                com.google.android.gms.common.api.b bVar = qdqVar.c;
                vcq vcqVarI = (vcq) map.get(bVar.getApiKey());
                if (vcqVarI == null) {
                    vcqVarI = i(bVar);
                }
                if (!vcqVarI.D() || this.q.get() == qdqVar.b) {
                    vcqVarI.r(qdqVar.a);
                } else {
                    qdqVar.a.a(x);
                    vcqVarI.s();
                }
                return true;
            case 5:
                int i2 = message.arg1;
                ConnectionResult connectionResult = (ConnectionResult) message.obj;
                Iterator it3 = this.r.values().iterator();
                while (true) {
                    if (it3.hasNext()) {
                        vcq vcqVar4 = (vcq) it3.next();
                        if (vcqVar4.E() == i2) {
                            vcqVar = vcqVar4;
                        }
                    }
                }
                if (vcqVar == null) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 65);
                    sb.append("Could not find API instance ");
                    sb.append(i2);
                    sb.append(" while trying to fail enqueued calls.");
                    Log.wtf("GoogleApiManager", sb.toString(), new Exception());
                } else if (connectionResult.getErrorCode() == 13) {
                    String strE = this.n.e(connectionResult.getErrorCode());
                    String errorMessage = connectionResult.getErrorMessage();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(strE).length() + 69 + String.valueOf(errorMessage).length());
                    sb2.append("Error resolution was canceled by the user, original error message: ");
                    sb2.append(strE);
                    sb2.append(": ");
                    sb2.append(errorMessage);
                    vcqVar.J(new Status(17, sb2.toString()));
                } else {
                    vcqVar.J(k(vcqVar.a(), connectionResult));
                }
                return true;
            case 6:
                Context context = this.m;
                if (context.getApplicationContext() instanceof Application) {
                    sz0.c((Application) context.getApplicationContext());
                    sz0.b().a(new qcq(this));
                    if (!sz0.b().e(true)) {
                        this.i = 300000L;
                    }
                }
                return true;
            case 7:
                i((com.google.android.gms.common.api.b) message.obj);
                return true;
            case 9:
                Map map2 = this.r;
                if (map2.containsKey(message.obj)) {
                    ((vcq) map2.get(message.obj)).x();
                }
                return true;
            case 10:
                Set set = this.u;
                Iterator it4 = set.iterator();
                while (it4.hasNext()) {
                    vcq vcqVar5 = (vcq) this.r.remove((bg0) it4.next());
                    if (vcqVar5 != null) {
                        vcqVar5.s();
                    }
                }
                set.clear();
                return true;
            case 11:
                Map map3 = this.r;
                if (map3.containsKey(message.obj)) {
                    ((vcq) map3.get(message.obj)).y();
                }
                return true;
            case 12:
                Map map4 = this.r;
                if (map4.containsKey(message.obj)) {
                    ((vcq) map4.get(message.obj)).z();
                }
                return true;
            case 14:
                bcq bcqVar = (bcq) message.obj;
                bg0 bg0VarA = bcqVar.a();
                Map map5 = this.r;
                if (map5.containsKey(bg0VarA)) {
                    bcqVar.b().c(Boolean.valueOf(((vcq) map5.get(bg0VarA)).K(false)));
                } else {
                    bcqVar.b().c(Boolean.FALSE);
                }
                return true;
            case 15:
                wcq wcqVar = (wcq) message.obj;
                Map map6 = this.r;
                if (map6.containsKey(wcqVar.a())) {
                    ((vcq) map6.get(wcqVar.a())).L(wcqVar);
                }
                return true;
            case 16:
                wcq wcqVar2 = (wcq) message.obj;
                Map map7 = this.r;
                if (map7.containsKey(wcqVar2.a())) {
                    ((vcq) map7.get(wcqVar2.a())).M(wcqVar2);
                }
                return true;
            case 17:
                l();
                return true;
            case 18:
                fdq fdqVar = (fdq) message.obj;
                long j = fdqVar.c;
                if (j == 0) {
                    m().b(new TelemetryData(fdqVar.b, Arrays.asList(fdqVar.a)));
                } else {
                    TelemetryData telemetryData = this.k;
                    if (telemetryData != null) {
                        List listZab = telemetryData.zab();
                        if (telemetryData.zaa() != fdqVar.b || (listZab != null && listZab.size() >= fdqVar.d)) {
                            this.v.removeMessages(17);
                            l();
                        } else {
                            this.k.zac(fdqVar.a);
                        }
                    }
                    if (this.k == null) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(fdqVar.a);
                        this.k = new TelemetryData(fdqVar.b, arrayList);
                        Handler handler2 = this.v;
                        handler2.sendMessageDelayed(handler2.obtainMessage(17), j);
                    }
                }
                return true;
            case 19:
                this.j = false;
                return true;
            default:
                StringBuilder sb3 = new StringBuilder(String.valueOf(i).length() + 20);
                sb3.append("Unknown message id: ");
                sb3.append(i);
                Log.w("GoogleApiManager", sb3.toString());
                return false;
        }
    }

    @WorkerThread
    public final vcq i(com.google.android.gms.common.api.b bVar) {
        Map map = this.r;
        bg0 apiKey = bVar.getApiKey();
        vcq vcqVar = (vcq) map.get(apiKey);
        if (vcqVar == null) {
            vcqVar = new vcq(this, bVar);
            map.put(apiKey, vcqVar);
        }
        if (vcqVar.D()) {
            this.u.add(apiKey);
        }
        vcqVar.A();
        return vcqVar;
    }

    public final void j(nlm nlmVar, int i, com.google.android.gms.common.api.b bVar) {
        edq edqVarA;
        if (i == 0 || (edqVarA = edq.a(this, i, bVar.getApiKey())) == null) {
            return;
        }
        nkm nkmVarA = nlmVar.a();
        final Handler handler = this.v;
        Objects.requireNonNull(handler);
        nkmVarA.c(new Executor() { // from class: com.oplus.aiunit.vision.adq
            @Override // java.util.concurrent.Executor
            public final /* synthetic */ void execute(Runnable runnable) {
                handler.post(runnable);
            }
        }, edqVarA);
    }

    @WorkerThread
    public final void l() {
        TelemetryData telemetryData = this.k;
        if (telemetryData != null) {
            if (telemetryData.zaa() > 0 || x()) {
                m().b(telemetryData);
            }
            this.k = null;
        }
    }

    @WorkerThread
    public final zmm m() {
        if (this.l == null) {
            this.l = ymm.a(this.m);
        }
        return this.l;
    }

    public final int o() {
        return this.p.getAndIncrement();
    }

    public final void p(@NonNull com.google.android.gms.common.api.b bVar) {
        Handler handler = this.v;
        handler.sendMessage(handler.obtainMessage(7, bVar));
    }

    public final void q(@NonNull acq acqVar) {
        synchronized (z) {
            try {
                if (this.s != acqVar) {
                    this.s = acqVar;
                    this.t.clear();
                }
                this.t.addAll(acqVar.u());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void r(@NonNull acq acqVar) {
        synchronized (z) {
            try {
                if (this.s == acqVar) {
                    this.s = null;
                    this.t.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Nullable
    public final vcq s(bg0 bg0Var) {
        return (vcq) this.r.get(bg0Var);
    }

    public final void t() {
        Handler handler = this.v;
        handler.sendMessage(handler.obtainMessage(3));
    }

    @NonNull
    public final nkm u(@NonNull com.google.android.gms.common.api.b bVar) {
        bcq bcqVar = new bcq(bVar.getApiKey());
        Handler handler = this.v;
        handler.sendMessage(handler.obtainMessage(14, bcqVar));
        return bcqVar.b().a();
    }

    public final void v(@NonNull com.google.android.gms.common.api.b bVar, int i, @NonNull com.google.android.gms.common.api.internal.a aVar) {
        qdq qdqVar = new qdq(new teq(i, aVar), this.q.get(), bVar);
        Handler handler = this.v;
        handler.sendMessage(handler.obtainMessage(4, qdqVar));
    }

    public final void w(@NonNull com.google.android.gms.common.api.b bVar, int i, @NonNull okm okmVar, @NonNull nlm nlmVar, @NonNull e7l e7lVar) {
        j(nlmVar, okmVar.e(), bVar);
        qdq qdqVar = new qdq(new afq(i, okmVar, nlmVar, e7lVar), this.q.get(), bVar);
        Handler handler = this.v;
        handler.sendMessage(handler.obtainMessage(4, qdqVar));
    }

    @WorkerThread
    public final boolean x() {
        if (this.j) {
            return false;
        }
        RootTelemetryConfiguration rootTelemetryConfigurationA = r5h.b().a();
        if (rootTelemetryConfigurationA != null && !rootTelemetryConfigurationA.getMethodInvocationTelemetryEnabled()) {
            return false;
        }
        int iB = this.o.b(this.m, 203400000);
        return iB == -1 || iB == 0;
    }

    @NonNull
    public final nkm y(@NonNull com.google.android.gms.common.api.b bVar, @NonNull lrg lrgVar, @NonNull x1o x1oVar, @NonNull Runnable runnable) {
        nlm nlmVar = new nlm();
        j(nlmVar, lrgVar.zab(), bVar);
        qdq qdqVar = new qdq(new weq(new rdq(lrgVar, x1oVar, runnable), nlmVar), this.q.get(), bVar);
        Handler handler = this.v;
        handler.sendMessage(handler.obtainMessage(8, qdqVar));
        return nlmVar.a();
    }

    @NonNull
    public final nkm z(@NonNull com.google.android.gms.common.api.b bVar, @NonNull twa.a aVar, int i) {
        nlm nlmVar = new nlm();
        j(nlmVar, i, bVar);
        qdq qdqVar = new qdq(new efq(aVar, nlmVar), this.q.get(), bVar);
        Handler handler = this.v;
        handler.sendMessage(handler.obtainMessage(13, qdqVar));
        return nlmVar.a();
    }
}
