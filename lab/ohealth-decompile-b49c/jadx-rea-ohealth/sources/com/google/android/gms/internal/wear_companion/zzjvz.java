package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.j4f;
import com.oplus.aiunit.vision.qxe;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
final class zzjvz implements j4f {
    private final AtomicReference zza;
    private final Callable zzb;

    public zzjvz(AtomicReference atomicReference, Callable callable) {
        this.zza = atomicReference;
        this.zzb = callable;
    }

    @Override // com.oplus.aiunit.vision.j4f
    public final void subscribe(itl itlVar) {
        zzjwa zzjwaVar;
        AtomicReference atomicReference;
        zzjvv[] zzjvvVarArr;
        zzjvv[] zzjvvVarArr2;
        while (true) {
            AtomicReference atomicReference2 = this.zza;
            zzjwaVar = (zzjwa) atomicReference2.get();
            if (zzjwaVar != null) {
                break;
            }
            try {
                zzjwa zzjwaVar2 = new zzjwa(new zzjwb(1));
                if (qxe.a(atomicReference2, null, zzjwaVar2)) {
                    zzjwaVar = zzjwaVar2;
                    break;
                }
            } catch (Throwable th) {
                zzjtp.zza(th);
                itlVar.onSubscribe(zzjwp.INSTANCE);
                itlVar.onError(th);
                return;
            }
        }
        zzjvv zzjvvVar = new zzjvv(zzjwaVar, itlVar);
        itlVar.onSubscribe(zzjvvVar);
        do {
            atomicReference = zzjwaVar.zze;
            zzjvvVarArr = (zzjvv[]) atomicReference.get();
            if (zzjvvVarArr == zzjwa.zzd) {
                break;
            }
            int length = zzjvvVarArr.length;
            zzjvvVarArr2 = new zzjvv[length + 1];
            System.arraycopy(zzjvvVarArr, 0, zzjvvVarArr2, 0, length);
            zzjvvVarArr2[length] = zzjvvVar;
        } while (!qxe.a(atomicReference, zzjvvVarArr, zzjvvVarArr2));
        if (zzjvvVar.zze()) {
            zzjwaVar.zza(zzjvvVar);
        } else {
            zzjwaVar.zzb();
            zzjwaVar.zza.zzf(zzjvvVar);
        }
    }
}
