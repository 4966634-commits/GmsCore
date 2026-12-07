package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.qxe;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class zzjvs extends zzjtc {
    final zzjtu zzc;
    final TimeUnit zzd;
    zzjvq zze;

    public zzjvs(zzjtu zzjtuVar) {
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        this.zzc = zzjtuVar;
        this.zzd = timeUnit;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjtc
    public final void zzc(itl itlVar) {
        zzjvq zzjvqVar;
        boolean z;
        zzjwd zzjwdVar;
        zzjwa zzjwaVar;
        synchronized (this) {
            try {
                zzjvqVar = this.zze;
                if (zzjvqVar == null) {
                    zzjvqVar = new zzjvq(this);
                    this.zze = zzjvqVar;
                }
                long j = zzjvqVar.zzc;
                if (j == 0) {
                    j = 0;
                }
                long j2 = j + 1;
                zzjvqVar.zzc = j2;
                if (zzjvqVar.zzd || j2 != 1) {
                    z = false;
                } else {
                    zzjvqVar.zzd = true;
                    z = true;
                }
            } finally {
            }
        }
        zzjtu zzjtuVar = this.zzc;
        zzjtuVar.zzb(new zzjvr(itlVar, this, zzjvqVar));
        if (z) {
            while (true) {
                zzjwdVar = (zzjwd) zzjtuVar;
                AtomicReference atomicReference = zzjwdVar.zzd;
                zzjwaVar = (zzjwa) atomicReference.get();
                if (zzjwaVar != null && !zzjwaVar.zze()) {
                    break;
                }
                try {
                    zzjwa zzjwaVar2 = new zzjwa(new zzjwb(1));
                    if (qxe.a(atomicReference, zzjwaVar, zzjwaVar2)) {
                        zzjwaVar = zzjwaVar2;
                        break;
                    }
                } finally {
                    zzjtp.zza(th);
                    RuntimeException runtimeExceptionZza = zzjww.zza(th);
                }
            }
            AtomicBoolean atomicBoolean = zzjwaVar.zzf;
            boolean z2 = !atomicBoolean.get() && atomicBoolean.compareAndSet(false, true);
            try {
                zzjue zzjueVar = zzjue.DISPOSED;
                while (true) {
                    zzjtj zzjtjVar = (zzjtj) zzjvqVar.get();
                    if (zzjtjVar == zzjue.DISPOSED) {
                        zzjwaVar.zzd();
                        break;
                    } else if (qxe.a(zzjvqVar, zzjtjVar, zzjwaVar)) {
                        break;
                    }
                }
                zzjvs zzjvsVar = zzjvqVar.zza;
                synchronized (zzjvsVar) {
                    try {
                        if (zzjvqVar.zze) {
                            ((zzjuf) zzjvsVar.zzc).zza(zzjwaVar);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (z2) {
                    zzjwdVar.zzc.zzb(zzjwaVar);
                }
            } catch (Throwable th2) {
                if (z2) {
                    zzjwaVar.zzf.compareAndSet(true, false);
                }
                throw zzjww.zza(th2);
            }
        }
    }

    public final void zzd(zzjvq zzjvqVar) {
        synchronized (this) {
            try {
                zzjvq zzjvqVar2 = this.zze;
                if (zzjvqVar2 != null && zzjvqVar2 == zzjvqVar) {
                    zzjtj zzjtjVar = zzjvqVar.zzb;
                    long j = zzjvqVar.zzc - 1;
                    zzjvqVar.zzc = j;
                    if (j == 0) {
                        this.zze = null;
                        ((zzjuf) this.zzc).zza((zzjtj) zzjvqVar.get());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zze(zzjvq zzjvqVar) {
        synchronized (this) {
            try {
                if (zzjvqVar.zzc == 0 && zzjvqVar == this.zze) {
                    this.zze = null;
                    zzjtj zzjtjVar = (zzjtj) zzjvqVar.get();
                    zzjue.zza(zzjvqVar);
                    Object obj = this.zzc;
                    if (zzjtjVar == null) {
                        zzjvqVar.zze = true;
                    } else {
                        ((zzjuf) obj).zza(zzjtjVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
