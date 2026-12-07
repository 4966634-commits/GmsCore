package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.qxe;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class zzjxe extends zzjtg implements zzjth {
    static final zzjxd[] zzb = new zzjxd[0];
    static final zzjxd[] zzc = new zzjxd[0];
    Object zze;
    Throwable zzf;
    final AtomicBoolean zzd = new AtomicBoolean();
    final AtomicReference zza = new AtomicReference(zzb);

    public static zzjxe zzf() {
        return new zzjxe();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjth
    public final void zza(zzjtj zzjtjVar) {
        if (this.zza.get() == zzc) {
            zzjtjVar.zzd();
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjth
    public final void zzb(Object obj) {
        zzjuv.zza(obj, "onSuccess called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.zzd.compareAndSet(false, true)) {
            this.zze = obj;
            for (zzjxd zzjxdVar : (zzjxd[]) this.zza.getAndSet(zzc)) {
                zzjxdVar.zza.zzb(obj);
            }
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjth
    public final void zzc(Throwable th) {
        if (!this.zzd.compareAndSet(false, true)) {
            zzjwz.zza(th);
            return;
        }
        this.zzf = th;
        for (zzjxd zzjxdVar : (zzjxd[]) this.zza.getAndSet(zzc)) {
            zzjxdVar.zza.zzc(th);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjtg
    public final void zze(zzjth zzjthVar) {
        AtomicReference atomicReference;
        zzjxd[] zzjxdVarArr;
        zzjxd[] zzjxdVarArr2;
        zzjxd zzjxdVar = new zzjxd(zzjthVar, this);
        zzjthVar.zza(zzjxdVar);
        do {
            atomicReference = this.zza;
            zzjxdVarArr = (zzjxd[]) atomicReference.get();
            if (zzjxdVarArr == zzc) {
                Throwable th = this.zzf;
                if (th != null) {
                    zzjthVar.zzc(th);
                    return;
                } else {
                    zzjthVar.zzb(this.zze);
                    return;
                }
            }
            int length = zzjxdVarArr.length;
            zzjxdVarArr2 = new zzjxd[length + 1];
            System.arraycopy(zzjxdVarArr, 0, zzjxdVarArr2, 0, length);
            zzjxdVarArr2[length] = zzjxdVar;
        } while (!qxe.a(atomicReference, zzjxdVarArr, zzjxdVarArr2));
        if (zzjxdVar.zze()) {
            zzg(zzjxdVar);
        }
    }

    public final void zzg(zzjxd zzjxdVar) {
        AtomicReference atomicReference;
        zzjxd[] zzjxdVarArr;
        zzjxd[] zzjxdVarArr2;
        do {
            atomicReference = this.zza;
            zzjxdVarArr = (zzjxd[]) atomicReference.get();
            int length = zzjxdVarArr.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (zzjxdVarArr[i] == zzjxdVar) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                zzjxdVarArr2 = zzb;
            } else {
                zzjxd[] zzjxdVarArr3 = new zzjxd[length - 1];
                System.arraycopy(zzjxdVarArr, 0, zzjxdVarArr3, 0, i);
                System.arraycopy(zzjxdVarArr, i + 1, zzjxdVarArr3, i, (length - i) - 1);
                zzjxdVarArr2 = zzjxdVarArr3;
            }
        } while (!qxe.a(atomicReference, zzjxdVarArr, zzjxdVarArr2));
    }
}
