package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.time.Instant;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* loaded from: classes3.dex */
public final class zzezo {
    public static final zzezl zza = new zzezl(null);
    private static final Map zzd;
    private final zzbpj zzb;
    private final Map zzc;
    private final zzbhg zze;

    static {
        zzcod zzcodVar = zzcod.zza;
        Duration.Companion companion = Duration.INSTANCE;
        DurationUnit durationUnit = DurationUnit.MINUTES;
        zzd = MapsKt.mapOf(TuplesKt.to(zzcodVar, Long.valueOf(Duration.m6224getInWholeMillisecondsimpl(DurationKt.toDuration(1, durationUnit)))), TuplesKt.to(zzcod.zzb, Long.valueOf(Duration.m6224getInWholeMillisecondsimpl(DurationKt.toDuration(5, durationUnit)))), TuplesKt.to(zzcod.zzc, Long.valueOf(Duration.m6224getInWholeMillisecondsimpl(DurationKt.toDuration(15, durationUnit)))), TuplesKt.to(zzcod.zzd, Long.valueOf(Duration.m6224getInWholeMillisecondsimpl(DurationKt.toDuration(60, durationUnit)))));
    }

    public zzezo(zzbpj eventLogger, zzbhg clock) {
        Intrinsics.checkNotNullParameter(eventLogger, "eventLogger");
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.zzb = eventLogger;
        this.zze = clock;
        Map mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap, "synchronizedMap(...)");
        this.zzc = mapSynchronizedMap;
    }

    private final zziys zzc(zzfbl zzfblVar) {
        zziun zziunVarZzc = zziys.zzc();
        zziwj zziwjVarZza = zzixc.zza();
        zziwjVarZza.zza(zzfblVar.getPackageName());
        zziwjVarZza.zzc(zzezk.zza(zzfblVar));
        zziunVarZzc.zza((zzixc) zziwjVarZza.zzR());
        zzjjo zzjjoVarZzR = zziunVarZzc.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return (zziys) zzjjoVarZzR;
    }

    private final zzezn zzd(zzezn zzeznVar, long j, zziys zziysVar, zzcod zzcodVar) {
        Object obj = zzd.get(zzcodVar);
        Intrinsics.checkNotNull(obj);
        long jLongValue = ((Number) obj).longValue();
        long jZza = zzeznVar.zza();
        if (j - jZza < jLongValue) {
            return new zzezn(jZza, zzeznVar.zzb() + 1);
        }
        zzbpj zzbpjVar = this.zzb;
        zzbpj.zzd(zzbpjVar, zzcodVar, zzeznVar.zzb(), zziysVar, 0L, 8, null);
        long jMax = Math.max((r14 / jLongValue) - 1, 0L);
        if (jMax > 0) {
            zzbpjVar.zzc(zzcodVar, 0L, zziysVar, jMax);
        }
        return new zzezn(jZza + ((jMax + 1) * jLongValue), 1);
    }

    private final void zze(zzezn zzeznVar, long j, zziys zziysVar, zzcod zzcodVar) {
        Object obj = zzd.get(zzcodVar);
        Intrinsics.checkNotNull(obj);
        long jLongValue = ((Number) obj).longValue();
        long jZza = zzeznVar.zza();
        long jZzb = zzeznVar.zzb();
        zzbpj zzbpjVar = this.zzb;
        zzbpj.zzd(zzbpjVar, zzcodVar, jZzb, zziysVar, 0L, 8, null);
        long j2 = j - jZza;
        if (j2 >= jLongValue) {
            zzbpjVar.zzc(zzcodVar, 0L, zziysVar, j2 / jLongValue);
        }
    }

    public final void zza(zzfbl parsedNotification) {
        Intrinsics.checkNotNullParameter(parsedNotification, "parsedNotification");
        long postTimeMillis = parsedNotification.getPostTimeMillis();
        Map map = this.zzc;
        zzezm zzezmVar = (zzezm) map.get(parsedNotification.getKey());
        if (zzezmVar == null) {
            map.put(parsedNotification.getKey(), new zzezm(new zzezn(postTimeMillis, 1), new zzezn(postTimeMillis, 1), new zzezn(postTimeMillis, 1), new zzezn(postTimeMillis, 1)));
            return;
        }
        zziys zziysVarZzc = zzc(parsedNotification);
        map.put(parsedNotification.getKey(), new zzezm(zzd(zzezmVar.zza(), parsedNotification.getPostTimeMillis(), zziysVarZzc, zzcod.zza), zzd(zzezmVar.zzb(), parsedNotification.getPostTimeMillis(), zziysVarZzc, zzcod.zzb), zzd(zzezmVar.zzc(), parsedNotification.getPostTimeMillis(), zziysVarZzc, zzcod.zzc), zzd(zzezmVar.zzd(), parsedNotification.getPostTimeMillis(), zziysVarZzc, zzcod.zzd)));
    }

    public final void zzb(zzfbl parsedNotification) {
        Intrinsics.checkNotNullParameter(parsedNotification, "parsedNotification");
        Map map = this.zzc;
        zzezm zzezmVar = (zzezm) map.get(parsedNotification.getKey());
        if (zzezmVar == null) {
            String str = zzezp.zza;
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it = StringsKt.chunked("Missing frequency data when notification is being removed", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str, it.next());
                }
            }
        } else {
            zziys zziysVarZzc = zzc(parsedNotification);
            long epochMilli = Instant.now().toEpochMilli();
            zze(zzezmVar.zza(), epochMilli, zziysVarZzc, zzcod.zza);
            zze(zzezmVar.zzb(), epochMilli, zziysVarZzc, zzcod.zzb);
            zze(zzezmVar.zzc(), epochMilli, zziysVarZzc, zzcod.zzc);
            zze(zzezmVar.zzd(), epochMilli, zziysVarZzc, zzcod.zzd);
        }
        map.remove(parsedNotification.getKey());
    }
}
