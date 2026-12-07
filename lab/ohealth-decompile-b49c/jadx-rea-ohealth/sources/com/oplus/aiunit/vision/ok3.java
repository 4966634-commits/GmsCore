package com.oplus.aiunit.vision;

import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.os.RemoteException;
import com.heytap.msp.ipc.annotation.IPCType;
import com.heytap.msp.ipc.common.exception.IPCBridgeException;
import com.oplus.aiunit.vision.a8c;
import com.opos.process.bridge.IBridgeInterface;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes9.dex */
public class ok3 extends vd1 {
    public IBinder l;
    public jkm m;
    public b n;
    public final b o;

    public class a implements b {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.ok3.b
        public void onServiceConnected(ComponentName componentName) {
            tjc.a("BaseServiceClient", "onServiceConnected:" + componentName);
            if (ok3.this.n != null) {
                ok3.this.n.onServiceConnected(componentName);
            }
        }

        @Override // com.oplus.aiunit.vision.ok3.b
        public void onServiceDisconnected(ComponentName componentName) {
            tjc.a("BaseServiceClient", "onServiceDisconnected:" + componentName);
            tjc.a("BaseServiceClient", "reset baseBinder to null");
            ok3 ok3Var = ok3.this;
            ok3Var.l = null;
            if (ok3Var.n != null) {
                ok3.this.n.onServiceDisconnected(componentName);
            }
            ok3.this.m = null;
        }
    }

    public interface b {
        void onServiceConnected(ComponentName componentName);

        void onServiceDisconnected(ComponentName componentName);
    }

    public ok3(Context context, ju9 ju9Var, Parcelable parcelable, Bundle bundle) {
        this(context, ku9.a(ju9Var), ju9Var.targetComponentClass(), ju9Var.targetModuleClass(), parcelable, bundle);
    }

    @Override // com.oplus.aiunit.vision.iu9
    public IPCType b() {
        return IPCType.SERVICE;
    }

    @Override // com.oplus.aiunit.vision.vd1
    public /* bridge */ /* synthetic */ Object i(int i, Object[] objArr) throws IPCBridgeException {
        return super.i(i, objArr);
    }

    @Override // com.oplus.aiunit.vision.vd1
    public Object j(Context context, String str, Parcelable parcelable, int i, Object... objArr) throws IPCBridgeException {
        tjc.a("BaseServiceClient", "callForResult method call");
        return super.j(context, str, parcelable, i, objArr);
    }

    @Override // com.oplus.aiunit.vision.vd1
    public Bundle k(Context context, String str, Parcelable parcelable, int i, Object... objArr) throws IPCBridgeException {
        tjc.a("BaseServiceClient", "callRemote");
        if (!a42.b(objArr)) {
            return a42.f(101006, "Invalid params");
        }
        a8c a8cVarA = new a8c.a().c(context).b(context.getPackageName()).d(this.d).f(str).g(parcelable).e(i).a();
        tjc.g("BaseServiceClient", "call clientMethodInterceptors");
        Iterator<k93> it = this.e.iterator();
        if (it.hasNext()) {
            k93 next = it.next();
            next.a(a8cVarA);
            StringBuilder sb = new StringBuilder();
            sb.append("clientMethodInterceptor --- interceptor:");
            sb.append(next.getClass().getName());
            sb.append(", result:");
            throw null;
        }
        if (this.l == null) {
            if (this.m == null) {
                try {
                    tjc.a("BaseServiceClient", "try to lock");
                    if (this.j.tryLock() || this.j.tryLock(this.k, TimeUnit.MILLISECONDS)) {
                        this.m = g(context);
                        this.j.unlock();
                    } else {
                        tjc.a("BaseServiceClient", "lock fail");
                    }
                } catch (InterruptedException e) {
                    tjc.c("BaseServiceClient", "lock", e);
                    try {
                        this.j.unlock();
                    } catch (Exception e2) {
                        tjc.c("BaseServiceClient", "unlock", e2);
                    }
                }
                if (this.m == null) {
                    throw new IPCBridgeException("No target found for all targets", 101001);
                }
                tjc.a("BaseServiceClient", "getBinder");
            } else {
                tjc.a("BaseServiceClient", "getBinder use exist package & action");
            }
            q(context, this.m);
        }
        return o(a8cVarA, objArr);
    }

    @Override // com.oplus.aiunit.vision.vd1
    public /* bridge */ /* synthetic */ void m(p2i p2iVar) {
        super.m(p2iVar);
    }

    public final Bundle o(a8c a8cVar, Object[] objArr) throws IPCBridgeException {
        IBinder iBinder = this.l;
        if (iBinder == null) {
            tjc.b("BaseServiceClient", "baseBinder is NULL");
            return a42.f(101005, "connect error");
        }
        IBridgeInterface iBridgeInterfaceAsInterface = IBridgeInterface.Stub.asInterface(iBinder);
        Bundle bundleC = a42.c(a8cVar.c(), a8cVar.d(), a8cVar.b(), objArr);
        Bundle bundle = this.d;
        if (bundle != null) {
            bundleC.putBundle("extras", bundle);
        }
        try {
            tjc.g("BaseServiceClient", "bundle:" + bundleC);
            return iBridgeInterfaceAsInterface.executeSync(bundleC);
        } catch (RemoteException e) {
            tjc.c("BaseServiceClient", "executeSync", e);
            throw new IPCBridgeException(e, 101007);
        }
    }

    public final void p() {
        nl1.d().b(this.a, c(this.m.b, d(), this.m.e(), this.d), this.o);
        this.n = null;
        this.l = null;
        this.m = null;
    }

    public final void q(Context context, jkm jkmVar) throws IPCBridgeException {
        if (this.l != null) {
            tjc.a("BaseServiceClient", "get Binder");
            return;
        }
        tjc.a("BaseServiceClient", "use package:" + jkmVar);
        this.l = nl1.d().c(context, c(jkmVar.b, d(), jkmVar.d, this.d), this.k, this.o);
    }

    public ok3(Context context, List<jkm> list, String str, String str2, Parcelable parcelable, Bundle bundle) {
        super(list, str, str2, parcelable, bundle);
        this.n = null;
        this.o = new a();
        this.a = context.getApplicationContext() != null ? context.getApplicationContext() : context;
    }
}
