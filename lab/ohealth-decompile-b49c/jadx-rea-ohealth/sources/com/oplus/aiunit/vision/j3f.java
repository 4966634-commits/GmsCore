package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.IInterface;
import android.os.RemoteException;
import com.heytap.health.annotation.ProcessName;
import com.oplus.aiunit.vision.z2f;
import com.oplus.health.apiprovider.IServiceCallback;
import com.oplus.health.apiprovider.IServiceManager;
import java.util.HashMap;

/* loaded from: classes7.dex */
public class j3f {
    public final Context a;
    public final String b;
    public final IServiceCallback c;
    public final HashMap<ProcessName, z2f<IServiceManager>> d = new HashMap<>();

    public j3f(Context context, String str, IServiceCallback iServiceCallback) {
        this.a = context;
        this.b = str;
        this.c = iServiceCallback;
    }

    @SuppressLint({"HealthLint_ExceptionPrintDetector"})
    public final z2f<IServiceManager> d(final ProcessName processName) {
        return new z2f<>("CM", new z2f.d() { // from class: com.oplus.aiunit.vision.i3f
        }, new z2f.c() { // from class: com.oplus.aiunit.vision.f3f
            @Override // com.oplus.aiunit.vision.z2f.c
            public final Object a() {
                return this.a.h(processName);
            }
        }, new z2f.e() { // from class: com.oplus.aiunit.vision.g3f
            @Override // com.oplus.aiunit.vision.z2f.e
            public final void a(IInterface iInterface) {
                this.a.i((IServiceManager) iInterface);
            }
        }, new z2f.b() { // from class: com.oplus.aiunit.vision.h3f
            @Override // com.oplus.aiunit.vision.z2f.b
            public final void a() {
                this.a.j(processName);
            }
        });
    }

    public IServiceManager e(ProcessName processName, boolean z) {
        return f(processName, z, true);
    }

    public IServiceManager f(ProcessName processName, boolean z, boolean z2) {
        return (IServiceManager) g(processName, z2).h(this.a, z, this.b + processName.mPName);
    }

    public synchronized z2f<IServiceManager> g(ProcessName processName, boolean z) {
        z2f<IServiceManager> z2fVarD;
        z2fVarD = this.d.get(processName);
        if (!z || z2fVarD == null) {
            z2fVarD = d(processName);
            this.d.put(processName, z2fVarD);
        }
        return z2fVarD;
    }

    public final /* synthetic */ IServiceManager h(ProcessName processName) {
        return new ew9(this.a, this.b, processName).e();
    }

    public final /* synthetic */ void i(IServiceManager iServiceManager) {
        try {
            f2b.o("ProviderHelper", "ClientManager: addCallback.");
            iServiceManager.addCallback(this.a.getPackageName(), c0f.a(), this.c);
        } catch (RemoteException unused) {
            f2b.g("ProviderHelper", "ClientManager: addCallback failed");
        }
    }

    public final /* synthetic */ void j(ProcessName processName) {
        IServiceCallback iServiceCallback = this.c;
        if (iServiceCallback != null) {
            try {
                iServiceCallback.onRemoteDied(processName.mPName);
            } catch (RemoteException unused) {
            }
        }
    }
}
