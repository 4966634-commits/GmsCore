package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.qxe;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
final class zzjwa extends AtomicReference implements zzjtf, zzjtj {
    static final zzjvv[] zzc = new zzjvv[0];
    static final zzjvv[] zzd = new zzjvv[0];
    final zzjvx zza;
    boolean zzb;
    long zzh;
    long zzi;
    final AtomicInteger zzg = new AtomicInteger();
    final AtomicReference zze = new AtomicReference(zzc);
    final AtomicBoolean zzf = new AtomicBoolean();

    public zzjwa(zzjvx zzjvxVar) {
        this.zza = zzjvxVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjtf, com.oplus.aiunit.vision.itl
    public final void onComplete() {
        if (this.zzb) {
            return;
        }
        this.zzb = true;
        zzjvx zzjvxVar = this.zza;
        zzjvxVar.zzd();
        for (zzjvv zzjvvVar : (zzjvv[]) this.zze.getAndSet(zzd)) {
            zzjvxVar.zzf(zzjvvVar);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjtf, com.oplus.aiunit.vision.itl
    public final void onError(Throwable th) {
        if (this.zzb) {
            zzjwz.zza(th);
            return;
        }
        this.zzb = true;
        zzjvx zzjvxVar = this.zza;
        zzjvxVar.zzc(th);
        for (zzjvv zzjvvVar : (zzjvv[]) this.zze.getAndSet(zzd)) {
            zzjvxVar.zzf(zzjvvVar);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjtf, com.oplus.aiunit.vision.itl
    public final void onNext(Object obj) {
        if (this.zzb) {
            return;
        }
        zzjvx zzjvxVar = this.zza;
        zzjvxVar.zzb(obj);
        for (zzjvv zzjvvVar : (zzjvv[]) this.zze.get()) {
            zzjvxVar.zzf(zzjvvVar);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjtf, com.oplus.aiunit.vision.itl
    public final void onSubscribe(ktl ktlVar) {
        if (zzjwq.zzd(this, ktlVar)) {
            zzb();
            for (zzjvv zzjvvVar : (zzjvv[]) this.zze.get()) {
                this.zza.zzf(zzjvvVar);
            }
        }
    }

    public final void zza(zzjvv zzjvvVar) {
        AtomicReference atomicReference;
        zzjvv[] zzjvvVarArr;
        zzjvv[] zzjvvVarArr2;
        do {
            atomicReference = this.zze;
            zzjvvVarArr = (zzjvv[]) atomicReference.get();
            int length = zzjvvVarArr.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (zzjvvVarArr[i].equals(zzjvvVar)) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                zzjvvVarArr2 = zzc;
            } else {
                zzjvv[] zzjvvVarArr3 = new zzjvv[length - 1];
                System.arraycopy(zzjvvVarArr, 0, zzjvvVarArr3, 0, i);
                System.arraycopy(zzjvvVarArr, i + 1, zzjvvVarArr3, i, (length - i) - 1);
                zzjvvVarArr2 = zzjvvVarArr3;
            }
        } while (!qxe.a(atomicReference, zzjvvVarArr, zzjvvVarArr2));
    }

    public final void zzb() {
        AtomicInteger atomicInteger = this.zzg;
        if (atomicInteger.getAndIncrement() == 0) {
            int iAddAndGet = 1;
            while (!zze()) {
                zzjvv[] zzjvvVarArr = (zzjvv[]) this.zze.get();
                long j = this.zzh;
                long jMax = j;
                for (zzjvv zzjvvVar : zzjvvVarArr) {
                    jMax = Math.max(jMax, zzjvvVar.zzd.get());
                }
                long j2 = this.zzi;
                ktl ktlVar = (ktl) get();
                long j3 = jMax - j;
                if (j3 != 0) {
                    this.zzh = jMax;
                    if (ktlVar == null) {
                        long j4 = j2 + j3;
                        if (j4 < 0) {
                            j4 = Long.MAX_VALUE;
                        }
                        this.zzi = j4;
                    } else if (j2 != 0) {
                        this.zzi = 0L;
                        ktlVar.request(j2 + j3);
                    } else {
                        ktlVar.request(j3);
                    }
                } else if (j2 != 0 && ktlVar != null) {
                    this.zzi = 0L;
                    ktlVar.request(j2);
                }
                iAddAndGet = atomicInteger.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjtj
    public final void zzd() {
        this.zze.set(zzd);
        zzjwq.zze(this);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjtj
    public final boolean zze() {
        return this.zze.get() == zzd;
    }
}
