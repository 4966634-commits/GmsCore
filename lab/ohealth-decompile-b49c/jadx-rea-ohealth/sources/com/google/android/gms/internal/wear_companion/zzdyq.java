package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Duration;

/* loaded from: classes3.dex */
public final class zzdyq {
    public static final zzdyl zza = new zzdyl(null);
    private static final String zzd;
    private final zzeag zzb;
    private final zzbpj zzc;

    static {
        String strZzb = zzbne.zzb("MediaUpdateRateLimiter");
        zzbni.zzb(strZzb);
        zzd = strZzb;
    }

    public zzdyq(zzeag tokenBucket, zzbpj eventLogger) {
        Intrinsics.checkNotNullParameter(tokenBucket, "tokenBucket");
        Intrinsics.checkNotNullParameter(eventLogger, "eventLogger");
        this.zzb = tokenBucket;
        this.zzc = eventLogger;
    }

    public static /* synthetic */ Duration zzc(zzdyq zzdyqVar, zzdxk request) {
        long jM6304getZEROUwyO8pc;
        Intrinsics.checkNotNullParameter(request, "request");
        if (request instanceof zzdxj) {
            jM6304getZEROUwyO8pc = zzdyqVar.zzb.zza();
            if (!Duration.m6218equalsimpl0(jM6304getZEROUwyO8pc, Duration.INSTANCE.m6304getZEROUwyO8pc())) {
                zzdyqVar.zzd(((zzdxj) request).zza().zzf());
            }
        } else {
            if (!(request instanceof zzdxi)) {
                throw new NoWhenBranchMatchedException();
            }
            jM6304getZEROUwyO8pc = Duration.INSTANCE.m6304getZEROUwyO8pc();
        }
        return Duration.m6211boximpl(jM6304getZEROUwyO8pc);
    }

    private final void zzd(zzead zzeadVar) {
        if (zzeadVar != null) {
            String strZza = zzeadVar.zza();
            if (strZza.length() <= 0 || !zzeadVar.zzd()) {
                return;
            }
            String str = zzd;
            if (Log.isLoggable(str, 4)) {
                Iterator<String> it = StringsKt.chunked("Throttling media update from ".concat(strZza), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
            zzbpj zzbpjVar = this.zzc;
            zzcob zzcobVar = zzcob.zza;
            zzizp zzizpVarZza = zzizp.zza.zza(zziys.zzc());
            zzizr zzizrVarZza = zzizr.zza.zza(zziwg.zza());
            zzizrVarZza.zzb(strZza);
            zzizpVarZza.zzd(zzizrVarZza.zza());
            Unit unit = Unit.INSTANCE;
            zzbpj.zzb(zzbpjVar, zzcobVar, zzizpVarZza.zza(), 0L, 4, null);
        }
    }
}
