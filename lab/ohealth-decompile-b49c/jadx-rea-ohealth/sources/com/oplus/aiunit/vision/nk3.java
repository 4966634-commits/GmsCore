package com.oplus.aiunit.vision;

import android.content.ContentProviderClient;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import com.heytap.msp.ipc.annotation.IPCType;
import com.heytap.msp.ipc.common.exception.IPCBridgeException;
import com.oplus.aiunit.vision.a8c;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes9.dex */
public class nk3 extends vd1 {
    public nk3(Context context, ju9 ju9Var, Parcelable parcelable, Bundle bundle) {
        this(context, ku9.a(ju9Var), ju9Var.targetComponentClass(), ju9Var.targetModuleClass(), parcelable, bundle);
    }

    @Override // com.oplus.aiunit.vision.iu9
    public IPCType b() {
        return IPCType.PROVIDER;
    }

    @Override // com.oplus.aiunit.vision.vd1
    public /* bridge */ /* synthetic */ Object i(int i, Object[] objArr) throws IPCBridgeException {
        return super.i(i, objArr);
    }

    @Override // com.oplus.aiunit.vision.vd1
    public Object j(Context context, String str, Parcelable parcelable, int i, Object... objArr) throws IPCBridgeException {
        tjc.a("BaseProviderClient", "callForResult method call");
        return super.j(context, str, parcelable, i, objArr);
    }

    @Override // com.oplus.aiunit.vision.vd1
    public Bundle k(Context context, String str, Parcelable parcelable, int i, Object... objArr) throws IPCBridgeException {
        tjc.a("BaseProviderClient", "callRemote");
        if (!a42.b(objArr)) {
            return a42.f(101006, "Invalid params");
        }
        a8c a8cVarA = new a8c.a().c(context).b(context.getPackageName()).d(this.d).f(str).g(parcelable).e(i).a();
        tjc.g("BaseProviderClient", "call clientMethodInterceptors");
        Iterator<k93> it = this.e.iterator();
        jkm jkmVarG = null;
        if (it.hasNext()) {
            k93 next = it.next();
            next.a(a8cVarA);
            StringBuilder sb = new StringBuilder();
            sb.append("clientMethodInterceptor --- interceptor:");
            sb.append(next.getClass().getName());
            sb.append(", result:");
            throw null;
        }
        try {
            if (this.j.tryLock() || this.j.tryLock(this.k, TimeUnit.MILLISECONDS)) {
                jkmVarG = g(context);
                this.j.unlock();
            } else {
                tjc.a("BaseProviderClient", "lock fail");
            }
        } catch (InterruptedException e) {
            tjc.c("BaseProviderClient", "lock", e);
            try {
                this.j.unlock();
            } catch (Exception e2) {
                tjc.c("BaseProviderClient", "unlock", e2);
            }
        }
        if (jkmVarG != null) {
            return n(a8cVarA, jkmVarG, objArr);
        }
        throw new IPCBridgeException("No target found for all authority", 101001);
    }

    @Override // com.oplus.aiunit.vision.vd1
    public /* bridge */ /* synthetic */ void m(p2i p2iVar) {
        super.m(p2iVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008b A[EXC_TOP_SPLITTER, PHI: r0 r5
  0x008b: PHI (r0v10 ??) = (r0v9 ??), (r0v12 ??) binds: [B:22:0x009a, B:14:0x0089] A[DONT_GENERATE, DONT_INLINE]
  0x008b: PHI (r5v9 android.os.Bundle) = (r5v8 android.os.Bundle), (r5v13 android.os.Bundle) binds: [B:22:0x009a, B:14:0x0089] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v10, types: [android.content.ContentProviderClient] */
    /* JADX WARN: Type inference failed for: r0v12, types: [android.content.ContentProviderClient] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bundle n(a8c a8cVar, jkm jkmVar, Object[] objArr) throws Throwable {
        ContentProviderClient contentProviderClient;
        Throwable th;
        tjc.a("BaseProviderClient", "multi process --- call remote");
        Bundle bundleC = a42.c(a8cVar.c(), a8cVar.d(), a8cVar.b(), objArr);
        Bundle bundle = this.d;
        if (bundle != null) {
            bundleC.putBundle("extras", bundle);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("auth:");
        sb.append(jkmVar.c);
        ?? AcquireUnstableContentProviderClient = ",bundle:";
        sb.append(",bundle:");
        sb.append(bundleC);
        tjc.a("BaseProviderClient", sb.toString());
        Bundle bundleCall = null;
        try {
            try {
                Context contextA = a8cVar.a();
                AcquireUnstableContentProviderClient = contextA.getContentResolver().acquireUnstableContentProviderClient(jkmVar.c);
                try {
                    if (AcquireUnstableContentProviderClient == 0) {
                        bundleCall = a42.f(101010, "acquireUnstableContentProviderClient error");
                    } else {
                        tjc.d("COMPONENT", "provider call, src = " + contextA.getPackageName() + " dst = auth:" + jkmVar.c);
                        bundleCall = AcquireUnstableContentProviderClient.call("dispatch", "", bundleC);
                    }
                } catch (Exception e) {
                    e = e;
                    AcquireUnstableContentProviderClient = AcquireUnstableContentProviderClient;
                    tjc.c("BaseProviderClient", "resolve error", e);
                    if (AcquireUnstableContentProviderClient != 0) {
                    }
                    return bundleCall;
                }
            } catch (Throwable th2) {
                th = th2;
                contentProviderClient = AcquireUnstableContentProviderClient;
                if (contentProviderClient != null) {
                    try {
                        contentProviderClient.release();
                    } catch (Throwable unused) {
                    }
                }
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            AcquireUnstableContentProviderClient = 0;
        } catch (Throwable th3) {
            contentProviderClient = null;
            th = th3;
            if (contentProviderClient != null) {
            }
            throw th;
        }
        if (AcquireUnstableContentProviderClient != 0) {
            try {
                AcquireUnstableContentProviderClient.release();
            } catch (Throwable unused2) {
            }
        }
        return bundleCall;
    }

    public nk3(Context context, List<jkm> list, String str, String str2, Parcelable parcelable, Bundle bundle) {
        super(list, str, str2, parcelable, bundle);
        this.a = context.getApplicationContext() != null ? context.getApplicationContext() : context;
    }
}
