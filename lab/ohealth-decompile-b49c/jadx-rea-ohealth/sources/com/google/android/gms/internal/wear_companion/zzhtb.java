package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.ClearcutLoggingClient;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzhtb implements zzbpj {
    private static final zzhta zza = new zzhta(null);
    private static final String zzd;
    private final ClearcutLoggingClient zzb;
    private final zzbpr zzc;
    private final zzbhg zze;

    static {
        String strZzb = zzbne.zzb("ClearcutClientProxy");
        zzbni.zzb(strZzb);
        zzd = strZzb;
    }

    public zzhtb(boolean z, ClearcutLoggingClient clearcutLoggingClient, zzbhg clock, zzbpr dimensionsHelper) {
        Intrinsics.checkNotNullParameter(clearcutLoggingClient, "clearcutLoggingClient");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(dimensionsHelper, "dimensionsHelper");
        this.zzb = clearcutLoggingClient;
        this.zze = clock;
        this.zzc = dimensionsHelper;
    }

    public static /* synthetic */ Unit zzh(zzbph zzbphVar, zzhtb zzhtbVar, long j, zziys zziysVar) {
        zzhtbVar.zzb.recordTimer(zzbphVar.zzaR(), zzhtbVar.zzi(zziysVar).zzah(), j);
        return Unit.INSTANCE;
    }

    private final zziys zzi(zziys zziysVar) {
        zziys zziysVarZza;
        zzbpr zzbprVar = this.zzc;
        if (zziysVar == null) {
            zziysVarZza = zzbprVar.zza();
        } else {
            zziun zziunVarZzd = zziys.zzd(zziysVar);
            zziunVarZzd.zzi(zzbprVar.zza().zzb());
            zzjjo zzjjoVarZzR = zziunVarZzd.zzR();
            Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
            zziysVarZza = (zziys) zzjjoVarZzR;
        }
        return zzhsy.zza(zziysVarZza);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbpj
    public final void zza(zzbph counter, zziys zziysVar, long j) {
        Intrinsics.checkNotNullParameter(counter, "counter");
        this.zzb.incrementCounter(counter.zzaR(), zzi(zziysVar).zzah(), j);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbpj
    public final void zzc(zzbpk histogram, long j, zziys zziysVar, long j2) {
        Intrinsics.checkNotNullParameter(histogram, "histogram");
        String strZza = histogram.zza();
        zziys zziysVarZzi = zzi(zziysVar);
        histogram.zzc();
        this.zzb.incrementHistogram(strZza, j, zziysVarZzi.zzah(), j2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbpj
    public final zzbpi zze(final zzbph timerCounter, zziys zziysVar) {
        Intrinsics.checkNotNullParameter(timerCounter, "timerCounter");
        return new zzbps(this.zze, zziysVar, new Function2() { // from class: com.google.android.gms.internal.wear_companion.zzhsz
            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Object invoke(Object obj, Object obj2) {
                long jLongValue = ((Long) obj).longValue();
                return zzhtb.zzh(timerCounter, this, jLongValue, (zziys) obj2);
            }
        });
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbpj
    public final void zzf(boolean z) {
        this.zzb.flushAll();
    }
}
