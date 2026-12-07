package com.google.android.gms.wearable.internal;

import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.b;
import com.google.android.gms.wearable.ConnectionInfo;
import com.google.android.gms.wearable.ConnectionManager;
import com.oplus.aiunit.vision.mmm;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.nlm;
import com.oplus.aiunit.vision.okm;
import com.oplus.aiunit.vision.tf0;
import com.oplus.aiunit.vision.yug;
import java.time.Duration;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public final class zzff extends ConnectionManager {
    private final ConcurrentHashMap zza;

    public zzff(Activity activity, b.a aVar) {
        super(activity, aVar);
        this.zza = new ConcurrentHashMap();
    }

    @Override // com.google.android.gms.wearable.ConnectionManager
    public final nkm<Void> releaseConnectionRequest(ConnectionManager.ConnectionCallback connectionCallback) {
        final zzfc zzfcVar = (zzfc) this.zza.remove(connectionCallback);
        if (zzfcVar != null) {
            return doRead(okm.a().b(new yug() { // from class: com.google.android.gms.wearable.internal.zzfd
                @Override // com.oplus.aiunit.vision.yug
                public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                    ((zzki) ((zzpx) obj).getService()).zzaE(new zzfb(this.zza, (nlm) obj2), zzfcVar);
                }
            }).d(com.google.android.gms.wearable.zzq.zzE).e(24053).a());
        }
        Log.e("ConnectionManager", "releaseConnectionRequest invoked with a listener that was never added");
        return mmm.e(tf0.a(new Status(4002)));
    }

    @Override // com.google.android.gms.wearable.ConnectionManager
    public final nkm<Void> requestConnection(final ConnectionInfo connectionInfo, ConnectionManager.ConnectionCallback connectionCallback, final Duration duration) {
        final zzfc zzfcVar = new zzfc(connectionCallback);
        if (this.zza.putIfAbsent(connectionCallback, zzfcVar) == null) {
            return doRead(okm.a().b(new yug() { // from class: com.google.android.gms.wearable.internal.zzfe
                @Override // com.oplus.aiunit.vision.yug
                public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                    zzfa zzfaVar = new zzfa(this.zza, (nlm) obj2);
                    zzki zzkiVar = (zzki) ((zzpx) obj).getService();
                    ConnectionInfo connectionInfo2 = connectionInfo;
                    zzkiVar.zzaD(zzfaVar, new zznc(connectionInfo2.zzb(), connectionInfo2.zza(), duration.toMillis()), zzfcVar);
                }
            }).d(com.google.android.gms.wearable.zzq.zzE).e(24052).a());
        }
        Log.e("ConnectionManager", "requestConnection: listener already registered for ".concat(String.valueOf(connectionInfo)));
        return mmm.e(tf0.a(new Status(4001)));
    }

    public zzff(Context context, b.a aVar) {
        super(context, aVar);
        this.zza = new ConcurrentHashMap();
    }
}
