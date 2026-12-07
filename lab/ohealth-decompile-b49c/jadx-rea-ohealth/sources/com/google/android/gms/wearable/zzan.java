package com.google.android.gms.wearable;

import android.os.Binder;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.wearable.internal.zzbb;
import com.google.android.gms.wearable.internal.zzbz;
import com.google.android.gms.wearable.internal.zzfg;
import com.google.android.gms.wearable.internal.zzgc;
import com.google.android.gms.wearable.internal.zzkb;
import com.google.android.gms.wearable.internal.zzkf;
import com.google.android.gms.wearable.internal.zzll;
import com.google.android.gms.wearable.internal.zzmh;
import com.google.android.gms.wearable.internal.zzmi;
import com.google.android.gms.wearable.internal.zzne;
import com.google.android.gms.wearable.internal.zzql;
import com.oplus.aiunit.vision.lfd;
import com.oplus.aiunit.vision.myn;
import com.oplus.aiunit.vision.nkm;
import java.util.List;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzan extends zzkf {
    final /* synthetic */ WearableListenerService zza;
    private volatile int zzb;

    public /* synthetic */ zzan(WearableListenerService wearableListenerService, byte[] bArr) {
        Objects.requireNonNull(wearableListenerService);
        this.zza = wearableListenerService;
        this.zzb = -1;
    }

    public static final /* synthetic */ void zzq(zzkb zzkbVar, nkm nkmVar) {
        if (nkmVar.p()) {
            zzs(zzkbVar, true, (byte[]) nkmVar.l());
        } else {
            Log.e("WearableLS", "Failed to resolve future, sending null response", nkmVar.k());
            zzs(zzkbVar, false, null);
        }
    }

    private final boolean zzr(Runnable runnable, String str, Object obj) {
        if (Log.isLoggable("WearableLS", 3)) {
            Log.d("WearableLS", String.format("%s: %s %s", str, this.zza.zza().toString(), obj));
        }
        int callingUid = Binder.getCallingUid();
        if (callingUid != this.zzb) {
            WearableListenerService wearableListenerService = this.zza;
            if ((!zzql.zza(wearableListenerService).zzb() || !myn.b(wearableListenerService, callingUid, "com.google.android.wearable.app.cn")) && !myn.a(wearableListenerService, callingUid)) {
                StringBuilder sb = new StringBuilder(String.valueOf(callingUid).length() + 46);
                sb.append("Caller is not GooglePlayServices; caller UID: ");
                sb.append(callingUid);
                Log.e("WearableLS", sb.toString());
                return false;
            }
            this.zzb = callingUid;
        }
        WearableListenerService wearableListenerService2 = this.zza;
        synchronized (wearableListenerService2.zzd()) {
            try {
                if (wearableListenerService2.zze()) {
                    return false;
                }
                wearableListenerService2.zzb().post(runnable);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static final void zzs(zzkb zzkbVar, boolean z, byte[] bArr) {
        try {
            zzkbVar.zzd(z, bArr);
        } catch (RemoteException e) {
            Log.e("WearableLS", "Failed to send a response back", e);
        }
    }

    @Override // com.google.android.gms.wearable.internal.zzkg
    public final void zzb(DataHolder dataHolder) {
        zzab zzabVar = new zzab(this, dataHolder);
        try {
            String strValueOf = String.valueOf(dataHolder);
            int count = dataHolder.getCount();
            StringBuilder sb = new StringBuilder(strValueOf.length() + 7 + String.valueOf(count).length());
            sb.append(strValueOf);
            sb.append(", rows=");
            sb.append(count);
            if (zzr(zzabVar, "onDataItemChanged", sb.toString())) {
            }
        } finally {
            dataHolder.close();
        }
    }

    @Override // com.google.android.gms.wearable.internal.zzkg
    public final void zzc(zzll zzllVar) {
        zzr(new zzac(this, zzllVar), "onMessageReceived", zzllVar);
    }

    @Override // com.google.android.gms.wearable.internal.zzkg
    public final void zzd(zzmi zzmiVar) {
        zzr(new zzad(this, zzmiVar), "onPeerConnected", zzmiVar);
    }

    @Override // com.google.android.gms.wearable.internal.zzkg
    public final void zze(zzmi zzmiVar) {
        zzr(new zzae(this, zzmiVar), "onPeerDisconnected", zzmiVar);
    }

    @Override // com.google.android.gms.wearable.internal.zzkg
    public final void zzf(List list) {
        zzr(new zzaf(this, list), "onConnectedNodes", list);
    }

    @Override // com.google.android.gms.wearable.internal.zzkg
    public final void zzg(zzbb zzbbVar) {
        zzr(new zzag(this, zzbbVar), "onConnectedCapabilityChanged", zzbbVar);
    }

    @Override // com.google.android.gms.wearable.internal.zzkg
    public final void zzh(com.google.android.gms.wearable.internal.zzr zzrVar) {
        zzr(new zzah(this, zzrVar), "onNotificationReceived", zzrVar);
    }

    @Override // com.google.android.gms.wearable.internal.zzkg
    public final void zzi(com.google.android.gms.wearable.internal.zzo zzoVar) {
        zzr(new zzai(this, zzoVar), "onEntityUpdate", zzoVar);
    }

    @Override // com.google.android.gms.wearable.internal.zzkg
    public final void zzj(zzbz zzbzVar) {
        zzr(new zzaj(this, zzbzVar), "onChannelEvent", zzbzVar);
    }

    @Override // com.google.android.gms.wearable.internal.zzkg
    public final void zzk(zzgc zzgcVar) {
    }

    @Override // com.google.android.gms.wearable.internal.zzkg
    public final void zzl(zzfg zzfgVar) {
    }

    @Override // com.google.android.gms.wearable.internal.zzkg
    public final void zzm(final zzmh zzmhVar) {
        Runnable runnable = new Runnable() { // from class: com.google.android.gms.wearable.zzak
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzmh zzmhVar2 = zzmhVar;
                DataItemBuffer dataItemBuffer = new DataItemBuffer(zzmhVar2.zzb);
                try {
                    this.zza.zza.onNodeMigrated(zzmhVar2.zza, dataItemBuffer);
                    dataItemBuffer.close();
                } catch (Throwable th) {
                    try {
                        dataItemBuffer.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        };
        DataHolder dataHolder = zzmhVar.zzb;
        int count = dataHolder.getCount();
        StringBuilder sb = new StringBuilder(String.valueOf(count).length() + 17);
        sb.append("DataHolder[rows=");
        sb.append(count);
        sb.append("]");
        if (zzr(runnable, "onNodeMigrated", sb.toString())) {
            return;
        }
        dataHolder.close();
    }

    @Override // com.google.android.gms.wearable.internal.zzkg
    public final void zzn(zzne zzneVar) {
    }

    @Override // com.google.android.gms.wearable.internal.zzkg
    public final void zzo(final zzll zzllVar, final zzkb zzkbVar) {
        zzr(new Runnable() { // from class: com.google.android.gms.wearable.zzam
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzp(zzllVar, zzkbVar);
            }
        }, "onRequestReceived", zzllVar);
    }

    public final /* synthetic */ void zzp(zzll zzllVar, final zzkb zzkbVar) {
        nkm<byte[]> nkmVarOnRequest = this.zza.onRequest(zzllVar.getSourceNodeId(), zzllVar.getPath(), zzllVar.getData());
        if (nkmVarOnRequest == null) {
            zzs(zzkbVar, false, null);
        } else {
            nkmVarOnRequest.b(new lfd(this) { // from class: com.google.android.gms.wearable.zzal
                @Override // com.oplus.aiunit.vision.lfd
                public final /* synthetic */ void onComplete(nkm nkmVar) {
                    zzan.zzq(zzkbVar, nkmVar);
                }
            });
        }
    }
}
