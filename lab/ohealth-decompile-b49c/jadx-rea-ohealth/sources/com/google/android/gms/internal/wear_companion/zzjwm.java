package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.qxe;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class zzjwm extends AtomicInteger implements zzjtf, ktl {
    final itl zza;
    final zzjwt zzb = new zzjwt();
    final AtomicLong zzc = new AtomicLong();
    final AtomicReference zzd = new AtomicReference();
    final AtomicBoolean zze = new AtomicBoolean();
    volatile boolean zzf;

    public zzjwm(itl itlVar) {
        this.zza = itlVar;
    }

    @Override // com.oplus.aiunit.vision.ktl
    public final void cancel() {
        if (this.zzf) {
            return;
        }
        zzjwq.zze(this.zzd);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjtf, com.oplus.aiunit.vision.itl
    public final void onComplete() {
        this.zzf = true;
        if (getAndIncrement() == 0) {
            zzjwt zzjwtVar = this.zzb;
            itl itlVar = this.zza;
            Throwable thZzb = zzjww.zzb(zzjwtVar);
            if (thZzb != null) {
                itlVar.onError(thZzb);
            } else {
                itlVar.onComplete();
            }
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjtf, com.oplus.aiunit.vision.itl
    public final void onError(Throwable th) {
        zzjwt zzjwtVar;
        Throwable th2;
        this.zzf = true;
        Throwable th3 = zzjww.zza;
        do {
            zzjwtVar = this.zzb;
            th2 = (Throwable) zzjwtVar.get();
            if (th2 == zzjww.zza) {
                zzjwz.zza(th);
                return;
            }
        } while (!qxe.a(zzjwtVar, th2, th2 == null ? th : new zzjto(Arrays.asList(th2, th))));
        if (getAndIncrement() == 0) {
            this.zza.onError(zzjww.zzb(zzjwtVar));
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjtf, com.oplus.aiunit.vision.itl
    public final void onNext(Object obj) {
        if (get() == 0 && compareAndSet(0, 1)) {
            itl itlVar = this.zza;
            itlVar.onNext(obj);
            if (decrementAndGet() != 0) {
                Throwable thZzb = zzjww.zzb(this.zzb);
                if (thZzb != null) {
                    itlVar.onError(thZzb);
                } else {
                    itlVar.onComplete();
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjtf, com.oplus.aiunit.vision.itl
    public final void onSubscribe(ktl ktlVar) {
        if (!this.zze.compareAndSet(false, true)) {
            ktlVar.cancel();
            cancel();
            onError(new IllegalStateException("§2.12 violated: onSubscribe must be called at most once"));
            return;
        }
        this.zza.onSubscribe(this);
        AtomicReference atomicReference = this.zzd;
        AtomicLong atomicLong = this.zzc;
        if (zzjwq.zzd(atomicReference, ktlVar)) {
            long andSet = atomicLong.getAndSet(0L);
            if (andSet != 0) {
                ktlVar.request(andSet);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ktl
    public final void request(long j) {
        if (j <= 0) {
            cancel();
            StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 59);
            sb.append("§3.9 violated: positive request amount required but it was ");
            sb.append(j);
            onError(new IllegalArgumentException(sb.toString()));
            return;
        }
        AtomicReference atomicReference = this.zzd;
        AtomicLong atomicLong = this.zzc;
        zzjwq zzjwqVar = zzjwq.CANCELLED;
        ktl ktlVar = (ktl) atomicReference.get();
        if (ktlVar != null) {
            ktlVar.request(j);
            return;
        }
        if (zzjwq.zzc(j)) {
            zzjwu.zzb(atomicLong, j);
            ktl ktlVar2 = (ktl) atomicReference.get();
            if (ktlVar2 != null) {
                long andSet = atomicLong.getAndSet(0L);
                if (andSet != 0) {
                    ktlVar2.request(andSet);
                }
            }
        }
    }
}
