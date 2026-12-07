package com.google.android.gms.internal.wear_companion;

import java.time.Instant;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* loaded from: classes3.dex */
public final class zzejs {
    public static final zzejs zza = new zzejs();

    private zzejs() {
    }

    private final long zzb(zzjmq zzjmqVar) {
        Duration.Companion companion = Duration.INSTANCE;
        return Duration.m6242plusLRDsOJo(DurationKt.toDuration(zzjmqVar.zzc(), DurationUnit.SECONDS), DurationKt.toDuration(zzjmqVar.zzd(), DurationUnit.NANOSECONDS));
    }

    private final boolean zzc(zzzz zzzzVar, zzjmq zzjmqVar, zzbhg zzbhgVar) {
        if (zzjmqVar == null) {
            return false;
        }
        long jZzb = zzb(zzjmqVar);
        Duration.Companion companion = Duration.INSTANCE;
        long duration = DurationKt.toDuration(Instant.now().toEpochMilli(), DurationUnit.MILLISECONDS);
        if (zzzzVar.zza()) {
            zzjmq zzjmqVarZzb = zzzzVar.zzb();
            Intrinsics.checkNotNullExpressionValue(zzjmqVarZzb, "getMaximumTimestamp(...)");
            if (Duration.m6212compareToLRDsOJo(jZzb, zzb(zzjmqVarZzb)) > 0) {
                return false;
            }
        }
        if (zzzzVar.zzc()) {
            zzjmq zzjmqVarZzd = zzzzVar.zzd();
            Intrinsics.checkNotNullExpressionValue(zzjmqVarZzd, "getMinimumTimestamp(...)");
            if (Duration.m6212compareToLRDsOJo(jZzb, zzb(zzjmqVarZzd)) < 0) {
                return false;
            }
        }
        if (zzzzVar.zze()) {
            zzjiq zzjiqVarZzg = zzzzVar.zzg();
            Intrinsics.checkNotNullExpressionValue(zzjiqVarZzg, "getMaximumAge(...)");
            if (Duration.m6212compareToLRDsOJo(jZzb, Duration.m6241minusLRDsOJo(duration, Duration.m6242plusLRDsOJo(DurationKt.toDuration(zzjiqVarZzg.zzc(), DurationUnit.SECONDS), DurationKt.toDuration(zzjiqVarZzg.zzd(), DurationUnit.NANOSECONDS)))) < 0) {
                return false;
            }
        }
        return true;
    }

    public final boolean zza(zzyi zzyiVar, zzejq mediaSessionStateSupplier, int i, zzbhg clock) {
        Intrinsics.checkNotNullParameter(zzyiVar, "<this>");
        Intrinsics.checkNotNullParameter(mediaSessionStateSupplier, "mediaSessionStateSupplier");
        Intrinsics.checkNotNullParameter(clock, "clock");
        if (zzyiVar.zza() && zzyiVar.zzb() <= i) {
            return false;
        }
        if (zzyiVar.zzc() && !Intrinsics.areEqual(zzyiVar.zzd(), mediaSessionStateSupplier.zzb())) {
            return false;
        }
        if ((zzyiVar.zzg() != 0 && !zzyiVar.zze().contains(mediaSessionStateSupplier.zza())) || zzyiVar.zzh().contains(mediaSessionStateSupplier.zza()) || (zzyiVar.zzi() && !Intrinsics.areEqual(Boolean.valueOf(zzyiVar.zzj()), mediaSessionStateSupplier.zzj()))) {
            return false;
        }
        if (zzyiVar.zzk() && !Intrinsics.areEqual(Boolean.valueOf(zzyiVar.zzl()), mediaSessionStateSupplier.zzv())) {
            return false;
        }
        if ((zzyiVar.zzq() == 0 || zzyiVar.zzp().contains(mediaSessionStateSupplier.zzb())) && !zzyiVar.zzr().contains(mediaSessionStateSupplier.zzb())) {
            if (zzyiVar.zzt() != 0 && !zzyiVar.zzs().contains(mediaSessionStateSupplier.zzk())) {
                return false;
            }
            if (zzyiVar.zzv() != 0 && !zzyiVar.zzu().contains(mediaSessionStateSupplier.zzn())) {
                return false;
            }
            List listZzm = zzyiVar.zzm();
            Intrinsics.checkNotNullExpressionValue(listZzm, "getAllOfList(...)");
            List<zzyi> list = listZzm;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (zzyi zzyiVar2 : list) {
                    zzejs zzejsVar = zza;
                    Intrinsics.checkNotNull(zzyiVar2);
                    if (!zzejsVar.zza(zzyiVar2, mediaSessionStateSupplier, i, clock)) {
                        return false;
                    }
                }
            }
            if (!zzyiVar.zzn().isEmpty()) {
                List listZzn = zzyiVar.zzn();
                Intrinsics.checkNotNullExpressionValue(listZzn, "getAnyOfList(...)");
                List<zzyi> list2 = listZzn;
                if ((list2 instanceof Collection) && list2.isEmpty()) {
                    return false;
                }
                for (zzyi zzyiVar3 : list2) {
                    zzejs zzejsVar2 = zza;
                    Intrinsics.checkNotNull(zzyiVar3);
                    if (zzejsVar2.zza(zzyiVar3, mediaSessionStateSupplier, i, clock)) {
                    }
                }
                return false;
            }
            List listZzo = zzyiVar.zzo();
            Intrinsics.checkNotNullExpressionValue(listZzo, "getNoneOfList(...)");
            List<zzyi> list3 = listZzo;
            if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                for (zzyi zzyiVar4 : list3) {
                    zzejs zzejsVar3 = zza;
                    Intrinsics.checkNotNull(zzyiVar4);
                    if (zzejsVar3.zza(zzyiVar4, mediaSessionStateSupplier, i, clock)) {
                        return false;
                    }
                }
            }
            if (zzyiVar.zzw() && !Intrinsics.areEqual(Boolean.valueOf(zzyiVar.zzx()), mediaSessionStateSupplier.zzy())) {
                return false;
            }
            if (zzyiVar.zzy()) {
                zzuv zzuvVarZzz = zzyiVar.zzz();
                Intrinsics.checkNotNullExpressionValue(zzuvVarZzz, "getLatestEventTimestamps(...)");
                zzehs zzehsVarZzL = mediaSessionStateSupplier.zzL();
                if (zzuvVarZzz.zza()) {
                    zzzz zzzzVarZzb = zzuvVarZzz.zzb();
                    Intrinsics.checkNotNullExpressionValue(zzzzVarZzb, "getPlayWhenReadyChangedTimestamp(...)");
                    if (!zzc(zzzzVarZzb, zzehsVarZzL != null ? zzehsVarZzL.zza() : null, clock)) {
                        return false;
                    }
                }
                if (zzuvVarZzz.zzc()) {
                    zzzz zzzzVarZzd = zzuvVarZzz.zzd();
                    Intrinsics.checkNotNullExpressionValue(zzzzVarZzd, "getIsPlayingChangedTimestamp(...)");
                    if (!zzc(zzzzVarZzd, zzehsVarZzL != null ? zzehsVarZzL.zzb() : null, clock)) {
                        return false;
                    }
                }
                if (zzuvVarZzz.zze()) {
                    zzzz zzzzVarZzg = zzuvVarZzz.zzg();
                    Intrinsics.checkNotNullExpressionValue(zzzzVarZzg, "getControllerConnectedTimestamp(...)");
                    if (!zzc(zzzzVarZzg, zzehsVarZzL != null ? zzehsVarZzL.zzc() : null, clock)) {
                        return false;
                    }
                }
            }
            return true;
        }
        return false;
    }
}
