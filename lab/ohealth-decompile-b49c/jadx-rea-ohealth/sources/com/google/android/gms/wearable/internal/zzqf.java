package com.google.android.gms.wearable.internal;

import android.util.Log;
import com.google.android.gms.wearable.MessageClient;
import com.oplus.aiunit.vision.lfd;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.twa;

/* loaded from: classes3.dex */
final class zzqf implements twa.b {
    public static final /* synthetic */ int zzc = 0;
    final /* synthetic */ zzll zza;
    final /* synthetic */ zzkb zzb;

    public zzqf(zzll zzllVar, zzkb zzkbVar) {
        this.zza = zzllVar;
        this.zzb = zzkbVar;
    }

    @Override // com.oplus.aiunit.vision.twa.b
    public final /* bridge */ /* synthetic */ void notifyListener(Object obj) {
        zzll zzllVar = this.zza;
        nkm<byte[]> nkmVarOnRequest = ((MessageClient.RpcService) obj).onRequest(zzllVar.getSourceNodeId(), zzllVar.getPath(), zzllVar.getData());
        if (nkmVarOnRequest == null) {
            zzqk.zzG(this.zzb, false, null);
        } else {
            final zzkb zzkbVar = this.zzb;
            nkmVarOnRequest.b(new lfd() { // from class: com.google.android.gms.wearable.internal.zzqe
                @Override // com.oplus.aiunit.vision.lfd
                public final /* synthetic */ void onComplete(nkm nkmVar) {
                    boolean zP = nkmVar.p();
                    zzkb zzkbVar2 = zzkbVar;
                    if (zP) {
                        zzqk.zzG(zzkbVar2, true, (byte[]) nkmVar.l());
                    } else {
                        Log.e("WearableListenerStub", "Failed to resolve future, sending null response", nkmVar.k());
                        zzqk.zzG(zzkbVar2, false, null);
                    }
                }
            });
        }
    }

    @Override // com.oplus.aiunit.vision.twa.b
    public final void onNotifyListenerFailed() {
        Log.e("WearableListenerStub", "Failed to notify listener, sending null response");
        zzqk.zzG(this.zzb, false, null);
    }
}
