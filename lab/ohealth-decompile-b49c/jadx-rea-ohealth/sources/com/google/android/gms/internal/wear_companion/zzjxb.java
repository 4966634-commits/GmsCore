package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.qxe;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes3.dex */
public final class zzjxb extends zzjxc {
    static final zzjxa[] zzd = new zzjxa[0];
    static final zzjxa[] zze = new zzjxa[0];
    final AtomicReference zzc;
    final ReadWriteLock zzf;
    final Lock zzg;
    final Lock zzh;
    final AtomicReference zzi;
    final AtomicReference zzj;
    long zzk;

    public zzjxb() {
        this.zzi = new AtomicReference();
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.zzf = reentrantReadWriteLock;
        this.zzg = reentrantReadWriteLock.readLock();
        this.zzh = reentrantReadWriteLock.writeLock();
        this.zzc = new AtomicReference(zzd);
        this.zzj = new AtomicReference();
    }

    public static zzjxb zzd() {
        return new zzjxb();
    }

    public static zzjxb zze(Object obj) {
        return new zzjxb(obj);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxc, com.google.android.gms.internal.wear_companion.zzjtf, com.oplus.aiunit.vision.itl
    public final void onComplete() {
        if (qxe.a(this.zzj, null, zzjww.zza)) {
            zzjwy zzjwyVar = zzjwy.COMPLETE;
            for (zzjxa zzjxaVar : zzg(zzjwyVar)) {
                zzjxaVar.zzb(zzjwyVar, this.zzk);
            }
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxc, com.google.android.gms.internal.wear_companion.zzjtf, com.oplus.aiunit.vision.itl
    public final void onError(Throwable th) {
        zzjuv.zza(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!qxe.a(this.zzj, null, th)) {
            zzjwz.zza(th);
            return;
        }
        Object objZza = zzjwy.zza(th);
        for (zzjxa zzjxaVar : zzg(objZza)) {
            zzjxaVar.zzb(objZza, this.zzk);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxc, com.google.android.gms.internal.wear_companion.zzjtf, com.oplus.aiunit.vision.itl
    public final void onNext(Object obj) {
        zzjuv.zza(obj, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.zzj.get() != null) {
            return;
        }
        zzjwy zzjwyVar = zzjwy.COMPLETE;
        zzh(obj);
        for (zzjxa zzjxaVar : (zzjxa[]) this.zzc.get()) {
            zzjxaVar.zzb(obj, this.zzk);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjtf, com.oplus.aiunit.vision.itl
    public final void onSubscribe(ktl ktlVar) {
        if (this.zzj.get() != null) {
            ktlVar.cancel();
        } else {
            ktlVar.request(Long.MAX_VALUE);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjtc
    public final void zzc(itl itlVar) {
        AtomicReference atomicReference;
        zzjxa[] zzjxaVarArr;
        zzjxa[] zzjxaVarArr2;
        zzjws zzjwsVar;
        zzjxa zzjxaVar = new zzjxa(itlVar, this);
        itlVar.onSubscribe(zzjxaVar);
        do {
            atomicReference = this.zzc;
            zzjxaVarArr = (zzjxa[]) atomicReference.get();
            if (zzjxaVarArr == zze) {
                Throwable th = (Throwable) this.zzj.get();
                if (th == zzjww.zza) {
                    itlVar.onComplete();
                    return;
                } else {
                    itlVar.onError(th);
                    return;
                }
            }
            int length = zzjxaVarArr.length;
            zzjxaVarArr2 = new zzjxa[length + 1];
            System.arraycopy(zzjxaVarArr, 0, zzjxaVarArr2, 0, length);
            zzjxaVarArr2[length] = zzjxaVar;
        } while (!qxe.a(atomicReference, zzjxaVarArr, zzjxaVarArr2));
        if (zzjxaVar.zzg) {
            zzf(zzjxaVar);
            return;
        }
        if (zzjxaVar.zzg) {
            return;
        }
        synchronized (zzjxaVar) {
            try {
                if (zzjxaVar.zzg) {
                    return;
                }
                if (zzjxaVar.zzc) {
                    return;
                }
                zzjxb zzjxbVar = zzjxaVar.zzb;
                Lock lock = zzjxbVar.zzg;
                lock.lock();
                zzjxaVar.zzh = zzjxbVar.zzk;
                Object obj = zzjxbVar.zzi.get();
                lock.unlock();
                zzjxaVar.zzd = obj != null;
                zzjxaVar.zzc = true;
                if (obj == null || zzjxaVar.zza(obj)) {
                    return;
                }
                while (!zzjxaVar.zzg) {
                    synchronized (zzjxaVar) {
                        try {
                            zzjwsVar = zzjxaVar.zze;
                            if (zzjwsVar == null) {
                                zzjxaVar.zzd = false;
                                return;
                            }
                            zzjxaVar.zze = null;
                        } finally {
                        }
                    }
                    zzjwsVar.zzb(zzjxaVar);
                }
            } finally {
            }
        }
    }

    public final void zzf(zzjxa zzjxaVar) {
        AtomicReference atomicReference;
        zzjxa[] zzjxaVarArr;
        zzjxa[] zzjxaVarArr2;
        do {
            atomicReference = this.zzc;
            zzjxaVarArr = (zzjxa[]) atomicReference.get();
            int length = zzjxaVarArr.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (zzjxaVarArr[i] == zzjxaVar) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                zzjxaVarArr2 = zzd;
            } else {
                zzjxa[] zzjxaVarArr3 = new zzjxa[length - 1];
                System.arraycopy(zzjxaVarArr, 0, zzjxaVarArr3, 0, i);
                System.arraycopy(zzjxaVarArr, i + 1, zzjxaVarArr3, i, (length - i) - 1);
                zzjxaVarArr2 = zzjxaVarArr3;
            }
        } while (!qxe.a(atomicReference, zzjxaVarArr, zzjxaVarArr2));
    }

    public final zzjxa[] zzg(Object obj) {
        AtomicReference atomicReference = this.zzc;
        zzjxa[] zzjxaVarArr = (zzjxa[]) atomicReference.get();
        zzjxa[] zzjxaVarArr2 = zze;
        if (zzjxaVarArr == zzjxaVarArr2) {
            return zzjxaVarArr;
        }
        zzjxa[] zzjxaVarArr3 = (zzjxa[]) atomicReference.getAndSet(zzjxaVarArr2);
        if (zzjxaVarArr3 == zzjxaVarArr2) {
            return zzjxaVarArr3;
        }
        zzh(obj);
        return zzjxaVarArr3;
    }

    public final void zzh(Object obj) {
        Lock lock = this.zzh;
        lock.lock();
        this.zzk++;
        this.zzi.lazySet(obj);
        lock.unlock();
    }

    public zzjxb(Object obj) {
        this();
        this.zzi.lazySet(obj);
    }
}
