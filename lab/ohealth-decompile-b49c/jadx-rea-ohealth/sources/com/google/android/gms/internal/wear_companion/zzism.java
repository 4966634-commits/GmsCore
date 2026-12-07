package com.google.android.gms.internal.wear_companion;

import android.annotation.SuppressLint;
import android.os.Build;
import android.util.Log;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import kotlin.text.Typography;

/* loaded from: classes3.dex */
final class zzism extends zzisd {
    static final boolean zza;
    static final boolean zzb;
    static final boolean zzc;
    private static final AtomicReference zzd;
    private static final AtomicLong zzf;
    private static final ConcurrentLinkedQueue zzg;
    private volatile zzirb zze;

    static {
        String str = Build.FINGERPRINT;
        zza = str == null || "robolectric".equals(str);
        String str2 = Build.HARDWARE;
        zzb = "goldfish".equals(str2) || "ranchu".equals(str2);
        String str3 = Build.TYPE;
        zzc = "eng".equals(str3) || "userdebug".equals(str3);
        zzd = new AtomicReference();
        zzf = new AtomicLong();
        zzg = new ConcurrentLinkedQueue();
    }

    private zzism(String str) {
        super(str);
        if (zza || zzb) {
            this.zze = new zzise().zza(zza());
        } else if (zzc) {
            this.zze = zzisq.zze().zzb(false).zza(zza());
        } else {
            this.zze = null;
        }
    }

    public static zzirb zze(String str) {
        AtomicReference atomicReference = zzd;
        if (atomicReference.get() != null) {
            return ((zzisf) atomicReference.get()).zza(str);
        }
        int length = str.length();
        while (true) {
            length--;
            if (length >= 0) {
                char cCharAt = str.charAt(length);
                if (cCharAt != '$') {
                    if (cCharAt == '.') {
                        break;
                    }
                } else {
                    str = str.replace(Typography.dollar, '.');
                    break;
                }
            } else {
                break;
            }
        }
        zzism zzismVar = new zzism(str);
        ConcurrentLinkedQueue concurrentLinkedQueue = zzisk.zza;
        concurrentLinkedQueue.offer(zzismVar);
        if (atomicReference.get() != null) {
            while (true) {
                zzism zzismVar2 = (zzism) concurrentLinkedQueue.poll();
                if (zzismVar2 == null) {
                    break;
                }
                zzismVar2.zze = ((zzisf) atomicReference.get()).zza(zzismVar2.zza());
            }
            zzf();
        }
        return zzismVar;
    }

    private static void zzf() {
        while (true) {
            zzisl zzislVar = (zzisl) zzg.poll();
            if (zzislVar == null) {
                return;
            }
            zzf.getAndDecrement();
            zzirb zzirbVarZza = zzislVar.zza();
            zziqx zziqxVarZzb = zzislVar.zzb();
            if (zziqxVarZzb.zzk() || zzirbVarZza.zzb(zziqxVarZzb.zze())) {
                zzirbVarZza.zzc(zziqxVarZzb);
            }
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzirb
    public final boolean zzb(Level level) {
        return this.zze == null || this.zze.zzb(level);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzirb
    @SuppressLint({"LongLogTag"})
    public final void zzc(zziqx zziqxVar) {
        if (this.zze != null) {
            this.zze.zzc(zziqxVar);
            return;
        }
        if (zzf.incrementAndGet() > 20) {
            zzg.poll();
            Log.w("ProxyAndroidLoggerBackend", "Too many Flogger logs received before configuration. Dropping old logs.");
        }
        zzg.offer(new zzisl(this, zziqxVar));
        if (this.zze != null) {
            zzf();
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzisd, com.google.android.gms.internal.wear_companion.zzirb
    public final void zzd(RuntimeException runtimeException, zziqx zziqxVar) {
        if (this.zze != null) {
            this.zze.zzd(runtimeException, zziqxVar);
        } else {
            Log.e("ProxyAndroidLoggerBackend", "Internal logging error before configuration", runtimeException);
        }
    }
}
