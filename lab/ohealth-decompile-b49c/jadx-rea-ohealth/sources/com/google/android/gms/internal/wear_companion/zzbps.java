package com.google.android.gms.internal.wear_companion;

import android.os.SystemClock;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzbps implements zzbpi {
    private final Function2 zza;
    private final long zzb;
    private final AtomicBoolean zzc;
    private zziys zzd;
    private final zzbhg zze;

    public zzbps(zzbhg clock, zziys zziysVar, Function2 recordTimerAction) {
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(recordTimerAction, "recordTimerAction");
        this.zze = clock;
        this.zza = recordTimerAction;
        this.zzb = SystemClock.elapsedRealtime();
        this.zzc = new AtomicBoolean(false);
        this.zzd = zziysVar;
    }

    private final Long zzc() {
        if (this.zzc.getAndSet(true)) {
            return null;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.zzb;
        Function2 function2 = this.zza;
        Long lValueOf = Long.valueOf(jElapsedRealtime);
        function2.invoke(lValueOf, this.zzd);
        return lValueOf;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbpi
    public final Long zza() {
        return zzc();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbpi
    public final Long zzb(zziys zziysVar) {
        this.zzd = zziysVar;
        return zzc();
    }
}
