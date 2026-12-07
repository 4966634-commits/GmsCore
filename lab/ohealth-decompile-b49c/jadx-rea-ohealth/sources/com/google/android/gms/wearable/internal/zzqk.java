package com.google.android.gms.wearable.internal;

import android.content.IntentFilter;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.data.DataHolder;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.twa;
import java.util.List;

@VisibleForTesting(otherwise = 3)
/* loaded from: classes3.dex */
public final class zzqk extends zzkf {
    private twa zza;
    private twa zzb;
    private twa zzc;
    private twa zzd;
    private twa zze;
    private twa zzf;
    private twa zzg;
    private twa zzh;
    private twa zzi;
    private twa zzj;
    private final IntentFilter[] zzk;
    private final String zzl;

    private zzqk(IntentFilter[] intentFilterArr, String str) {
        this.zzk = (IntentFilter[]) ise.l(intentFilterArr);
        this.zzl = str;
    }

    private static void zzF(twa twaVar) {
        if (twaVar != null) {
            twaVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzG(zzkb zzkbVar, boolean z, byte[] bArr) {
        try {
            zzkbVar.zzd(z, bArr);
        } catch (RemoteException e) {
            Log.e("WearableListenerStub", "Failed to send a response back", e);
        }
    }

    public static zzqk zzp(twa twaVar, IntentFilter[] intentFilterArr) {
        zzqk zzqkVar = new zzqk(intentFilterArr, null);
        zzqkVar.zza = (twa) ise.l(twaVar);
        return zzqkVar;
    }

    public static zzqk zzq(twa twaVar, IntentFilter[] intentFilterArr) {
        zzqk zzqkVar = new zzqk(intentFilterArr, null);
        zzqkVar.zzb = (twa) ise.l(twaVar);
        return zzqkVar;
    }

    public static zzqk zzr(twa twaVar, IntentFilter[] intentFilterArr) {
        zzqk zzqkVar = new zzqk(intentFilterArr, null);
        zzqkVar.zzc = (twa) ise.l(twaVar);
        return zzqkVar;
    }

    public static zzqk zzs(twa twaVar, IntentFilter[] intentFilterArr) {
        zzqk zzqkVar = new zzqk(intentFilterArr, null);
        zzqkVar.zzd = (twa) ise.l(twaVar);
        return zzqkVar;
    }

    public static zzqk zzt(twa twaVar, IntentFilter[] intentFilterArr) {
        zzqk zzqkVar = new zzqk(intentFilterArr, null);
        zzqkVar.zze = (twa) ise.l(twaVar);
        return zzqkVar;
    }

    public static zzqk zzu(twa twaVar, IntentFilter[] intentFilterArr) {
        zzqk zzqkVar = new zzqk(intentFilterArr, null);
        zzqkVar.zzf = (twa) ise.l(twaVar);
        return zzqkVar;
    }

    public static zzqk zzv(twa twaVar, String str, IntentFilter[] intentFilterArr) {
        zzqk zzqkVar = new zzqk(intentFilterArr, (String) ise.l(str));
        zzqkVar.zzf = (twa) ise.l(twaVar);
        return zzqkVar;
    }

    public static zzqk zzw(twa twaVar, IntentFilter[] intentFilterArr) {
        zzqk zzqkVar = new zzqk(intentFilterArr, null);
        zzqkVar.zzg = (twa) ise.l(twaVar);
        return zzqkVar;
    }

    public static zzqk zzx(twa twaVar, IntentFilter[] intentFilterArr) {
        zzqk zzqkVar = new zzqk(intentFilterArr, null);
        zzqkVar.zzh = (twa) ise.l(twaVar);
        return zzqkVar;
    }

    public static zzqk zzy(twa twaVar, IntentFilter[] intentFilterArr) {
        zzqk zzqkVar = new zzqk(intentFilterArr, null);
        zzqkVar.zzi = (twa) ise.l(twaVar);
        return zzqkVar;
    }

    public static zzqk zzz(twa twaVar, IntentFilter[] intentFilterArr) {
        zzqk zzqkVar = new zzqk(intentFilterArr, null);
        zzqkVar.zzj = (twa) ise.l(twaVar);
        return zzqkVar;
    }

    public final void zzA() {
        zzF(this.zza);
        this.zza = null;
        zzF(this.zzb);
        this.zzb = null;
        zzF(this.zzc);
        this.zzc = null;
        zzF(this.zzd);
        this.zzd = null;
        zzF(this.zze);
        this.zze = null;
        zzF(this.zzf);
        this.zzf = null;
        zzF(this.zzg);
        this.zzg = null;
        zzF(this.zzh);
        this.zzh = null;
        zzF(this.zzi);
        this.zzi = null;
        zzF(this.zzj);
        this.zzj = null;
    }

    public final IntentFilter[] zzB() {
        return this.zzk;
    }

    public final String zzC() {
        return this.zzl;
    }

    @Override // com.google.android.gms.wearable.internal.zzkg
    public final void zzb(DataHolder dataHolder) {
        twa twaVar = this.zza;
        if (twaVar != null) {
            twaVar.c(new zzqc(dataHolder));
        } else {
            dataHolder.close();
        }
    }

    @Override // com.google.android.gms.wearable.internal.zzkg
    public final void zzc(zzll zzllVar) {
        twa twaVar = this.zzb;
        if (twaVar != null) {
            twaVar.c(new zzqd(zzllVar));
        }
    }

    @Override // com.google.android.gms.wearable.internal.zzkg
    public final void zzd(zzmi zzmiVar) {
        twa twaVar = this.zzd;
        if (twaVar != null) {
            twaVar.c(new zzqg(zzmiVar));
        }
    }

    @Override // com.google.android.gms.wearable.internal.zzkg
    public final void zze(zzmi zzmiVar) {
        twa twaVar = this.zzd;
        if (twaVar != null) {
            twaVar.c(new zzqh(zzmiVar));
        }
    }

    @Override // com.google.android.gms.wearable.internal.zzkg
    public final void zzf(List list) {
        twa twaVar = this.zze;
        if (twaVar != null) {
            twaVar.c(new zzqi(list));
        }
    }

    @Override // com.google.android.gms.wearable.internal.zzkg
    public final void zzg(zzbb zzbbVar) {
        twa twaVar = this.zzg;
        if (twaVar != null) {
            twaVar.c(new zzpy(zzbbVar));
        }
    }

    @Override // com.google.android.gms.wearable.internal.zzkg
    public final void zzh(zzr zzrVar) {
    }

    @Override // com.google.android.gms.wearable.internal.zzkg
    public final void zzi(zzo zzoVar) {
    }

    @Override // com.google.android.gms.wearable.internal.zzkg
    public final void zzj(zzbz zzbzVar) {
        twa twaVar = this.zzf;
        if (twaVar != null) {
            twaVar.c(new zzqj(zzbzVar));
        }
    }

    @Override // com.google.android.gms.wearable.internal.zzkg
    public final void zzk(zzgc zzgcVar) {
        twa twaVar = this.zzh;
        if (twaVar != null) {
            twaVar.c(new zzpz(zzgcVar));
        }
    }

    @Override // com.google.android.gms.wearable.internal.zzkg
    public final void zzl(zzfg zzfgVar) {
        twa twaVar = this.zzi;
        if (twaVar != null) {
            twaVar.c(new zzqa(zzfgVar));
        }
    }

    @Override // com.google.android.gms.wearable.internal.zzkg
    public final void zzm(zzmh zzmhVar) {
        zzmhVar.zzb.close();
    }

    @Override // com.google.android.gms.wearable.internal.zzkg
    public final void zzn(zzne zzneVar) {
        twa twaVar = this.zzj;
        if (twaVar != null) {
            twaVar.c(new zzqb(zzneVar));
        }
    }

    @Override // com.google.android.gms.wearable.internal.zzkg
    public final void zzo(zzll zzllVar, zzkb zzkbVar) {
        twa twaVar = this.zzc;
        if (twaVar != null) {
            twaVar.c(new zzqf(zzllVar, zzkbVar));
        }
    }
}
