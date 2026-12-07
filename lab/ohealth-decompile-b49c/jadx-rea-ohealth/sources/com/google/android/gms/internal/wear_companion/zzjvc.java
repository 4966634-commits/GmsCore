package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.qxe;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes3.dex */
abstract class zzjvc extends AtomicLong implements zzjtd, ktl {
    final itl zza;
    final zzjug zzb = new zzjug();

    public zzjvc(itl itlVar) {
        this.zza = itlVar;
    }

    @Override // com.oplus.aiunit.vision.ktl
    public final void cancel() {
        zzjue.zza(this.zzb);
        zzg();
    }

    @Override // com.oplus.aiunit.vision.ktl
    public final void request(long j) {
        if (zzjwq.zzc(j)) {
            zzjwu.zzb(this, j);
            zzh();
        }
    }

    @Override // java.util.concurrent.atomic.AtomicLong
    public final String toString() {
        return String.format("%s{%s}", getClass().getSimpleName(), super.toString());
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjtd
    public final void zzb(zzjty zzjtyVar) {
        zzjug zzjugVar;
        zzjtj zzjtjVar;
        zzjud zzjudVar = new zzjud(zzjtyVar);
        zzjue zzjueVar = zzjue.DISPOSED;
        do {
            zzjugVar = this.zzb;
            zzjtjVar = (zzjtj) zzjugVar.get();
            if (zzjtjVar == zzjue.DISPOSED) {
                zzjudVar.zzd();
                return;
            }
        } while (!qxe.a(zzjugVar, zzjtjVar, zzjudVar));
        if (zzjtjVar != null) {
            zzjtjVar.zzd();
        }
    }

    public final void zzc() {
        if (this.zzb.zze()) {
            return;
        }
        try {
            this.zza.onComplete();
        } finally {
            zzjue.zza(this.zzb);
        }
    }

    public final void zzd(Throwable th) {
        if (zze(th)) {
            return;
        }
        zzjwz.zza(th);
    }

    public boolean zze(Throwable th) {
        return zzf(th);
    }

    public final boolean zzf(Throwable th) {
        if (this.zzb.zze()) {
            return false;
        }
        try {
            this.zza.onError(th);
            zzjue.zza(this.zzb);
            return true;
        } catch (Throwable th2) {
            zzjue.zza(this.zzb);
            throw th2;
        }
    }

    public void zzg() {
    }

    public void zzh() {
    }
}
