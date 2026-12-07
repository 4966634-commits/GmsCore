package com.google.android.gms.internal.wear_companion;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
class zzjvt extends AtomicReference implements zzjvx {
    zzjvw zza;
    int zzb;
    long zzc;

    public zzjvt() {
        zzjvw zzjvwVar = new zzjvw(null, 0L);
        this.zza = zzjvwVar;
        set(zzjvwVar);
    }

    public final void zza(zzjvw zzjvwVar) {
        this.zza.set(zzjvwVar);
        this.zza = zzjvwVar;
        this.zzb++;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjvx
    public final void zzb(Object obj) {
        zzjwy zzjwyVar = zzjwy.COMPLETE;
        long j = this.zzc + 1;
        this.zzc = j;
        zza(new zzjvw(obj, j));
        zzg();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjvx
    public final void zzc(Throwable th) {
        Object objZza = zzjwy.zza(th);
        long j = this.zzc + 1;
        this.zzc = j;
        zza(new zzjvw(objZza, j));
        zze();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjvx
    public final void zzd() {
        zzjwy zzjwyVar = zzjwy.COMPLETE;
        long j = this.zzc + 1;
        this.zzc = j;
        zza(new zzjvw(zzjwyVar, j));
        zze();
    }

    public final void zze() {
        zzjvw zzjvwVar = (zzjvw) get();
        if (zzjvwVar.zza != null) {
            zzjvw zzjvwVar2 = new zzjvw(null, 0L);
            zzjvwVar2.lazySet((zzjvw) zzjvwVar.get());
            set(zzjvwVar2);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjvx
    public final void zzf(zzjvv zzjvvVar) {
        zzjvw zzjvwVar;
        synchronized (zzjvvVar) {
            try {
                if (zzjvvVar.zze) {
                    zzjvvVar.zzf = true;
                    return;
                }
                zzjvvVar.zze = true;
                while (!zzjvvVar.zze()) {
                    long j = zzjvvVar.get();
                    zzjvw zzjvwVar2 = (zzjvw) zzjvvVar.zzc;
                    if (zzjvwVar2 == null) {
                        zzjvwVar2 = (zzjvw) get();
                        zzjvvVar.zzc = zzjvwVar2;
                        zzjwu.zzb(zzjvvVar.zzd, zzjvwVar2.zzb);
                    }
                    long j2 = j;
                    long j3 = 0;
                    while (j2 != 0 && (zzjvwVar = (zzjvw) zzjvwVar2.get()) != null) {
                        Object obj = zzjvwVar.zza;
                        try {
                            if (zzjwy.zze(obj, zzjvvVar.zzb)) {
                                zzjvvVar.zzc = null;
                                return;
                            }
                            j3++;
                            j2--;
                            if (zzjvvVar.zze()) {
                                zzjvvVar.zzc = null;
                                return;
                            }
                            zzjvwVar2 = zzjvwVar;
                        } catch (Throwable th) {
                            zzjtp.zza(th);
                            zzjvvVar.zzc = null;
                            zzjvvVar.zzd();
                            if (zzjwy.zzc(obj) || zzjwy.zzb(obj)) {
                                return;
                            }
                            zzjvvVar.zzb.onError(th);
                            return;
                        }
                    }
                    if (j3 != 0) {
                        zzjvvVar.zzc = zzjvwVar2;
                        if (j != Long.MAX_VALUE) {
                            zzjwu.zzd(zzjvvVar, j3);
                        }
                    }
                    synchronized (zzjvvVar) {
                        try {
                            if (!zzjvvVar.zzf) {
                                zzjvvVar.zze = false;
                                return;
                            }
                            zzjvvVar.zzf = false;
                        } finally {
                        }
                    }
                }
                zzjvvVar.zzc = null;
            } finally {
            }
        }
    }

    public void zzg() {
    }
}
