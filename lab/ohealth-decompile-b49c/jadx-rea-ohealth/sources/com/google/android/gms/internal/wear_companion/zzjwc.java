package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.itl;
import java.util.ArrayList;

/* loaded from: classes3.dex */
final class zzjwc extends ArrayList implements zzjvx {
    volatile int zza;

    public zzjwc(int i) {
        super(16);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjvx
    public final void zzb(Object obj) {
        zzjwy zzjwyVar = zzjwy.COMPLETE;
        add(obj);
        this.zza++;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjvx
    public final void zzc(Throwable th) {
        add(zzjwy.zza(th));
        this.zza++;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjvx
    public final void zzd() {
        add(zzjwy.COMPLETE);
        this.zza++;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjvx
    public final void zzf(zzjvv zzjvvVar) {
        synchronized (zzjvvVar) {
            try {
                if (zzjvvVar.zze) {
                    zzjvvVar.zzf = true;
                    return;
                }
                zzjvvVar.zze = true;
                itl itlVar = zzjvvVar.zzb;
                while (!zzjvvVar.zze()) {
                    int i = this.zza;
                    Integer num = (Integer) zzjvvVar.zzc;
                    int iIntValue = num != null ? num.intValue() : 0;
                    long j = zzjvvVar.get();
                    long j2 = j;
                    long j3 = 0;
                    while (j2 != 0 && iIntValue < i) {
                        E e = get(iIntValue);
                        try {
                            if (zzjwy.zze(e, itlVar) || zzjvvVar.zze()) {
                                return;
                            }
                            iIntValue++;
                            j2--;
                            j3++;
                        } catch (Throwable th) {
                            zzjtp.zza(th);
                            zzjvvVar.zzd();
                            if (zzjwy.zzc(e) || zzjwy.zzb(e)) {
                                return;
                            }
                            itlVar.onError(th);
                            return;
                        }
                    }
                    if (j3 != 0) {
                        zzjvvVar.zzc = Integer.valueOf(iIntValue);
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
            } finally {
            }
        }
    }
}
