package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.time.Instant;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* loaded from: classes3.dex */
public final class zzczz implements zzdbh {
    private static final zzczu zza = new zzczu(null);
    private static final String zzc;
    private static final long zzd;
    private final com.google.android.libraries.wear.companion.deviceusagemetrics.database.zza zzb;

    static {
        String strZzb = zzbne.zzb("DevMetricsDbSyncManager");
        zzbni.zzb(strZzb);
        zzc = strZzb;
        Duration.Companion companion = Duration.INSTANCE;
        zzd = Duration.m6227getInWholeSecondsimpl(DurationKt.toDuration(30, DurationUnit.MINUTES));
    }

    public zzczz(com.google.android.libraries.wear.companion.deviceusagemetrics.database.zza deviceUsageMetricsDao) {
        Intrinsics.checkNotNullParameter(deviceUsageMetricsDao, "deviceUsageMetricsDao");
        this.zzb = deviceUsageMetricsDao;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ad, code lost:
    
        if (zzg(r7, r8, r10, r11) == r1) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzf(String str, long j, int i, Continuation continuation) {
        zzczx zzczxVar;
        if (continuation instanceof zzczx) {
            zzczxVar = (zzczx) continuation;
            int i2 = zzczxVar.zze;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzczxVar.zze = i2 - Integer.MIN_VALUE;
            } else {
                zzczxVar = new zzczx(this, continuation);
            }
        }
        zzczx zzczxVar2 = zzczxVar;
        Object objZzc = zzczxVar2.zzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = zzczxVar2.zze;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objZzc);
            com.google.android.libraries.wear.companion.deviceusagemetrics.database.zza zzaVar = this.zzb;
            zzczxVar2.zzf = str;
            zzczxVar2.zza = j;
            zzczxVar2.zzb = i;
            zzczxVar2.zze = 1;
            objZzc = zzaVar.zzc(str, "ON_OFF_BODY", zzczxVar2);
            if (objZzc != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZzc);
            return Unit.INSTANCE;
        }
        i = zzczxVar2.zzb;
        j = zzczxVar2.zza;
        str = zzczxVar2.zzf;
        ResultKt.throwOnFailure(objZzc);
        com.google.android.libraries.wear.companion.deviceusagemetrics.database.zzn zznVar = (com.google.android.libraries.wear.companion.deviceusagemetrics.database.zzn) objZzc;
        if (zznVar == null || j >= zznVar.zzd()) {
            zzczxVar2.zzf = null;
            zzczxVar2.zze = 2;
        } else {
            String str2 = zzc;
            if (Log.isLoggable(str2, 4)) {
                StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 19);
                sb.append(j);
                sb.append(" already processed ");
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str2, it.next());
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006c, code lost:
    
        if (zzh(r11, r8, r14, r15) == r1) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00aa -> B:36:0x00ab). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzg(String str, long j, int i, Continuation continuation) {
        zzczw zzczwVar;
        int i2;
        String str2;
        long j2;
        long j3;
        long j4;
        zzczw zzczwVar2;
        long j5;
        String str3;
        zzczz zzczzVar;
        if (continuation instanceof zzczw) {
            zzczwVar = (zzczw) continuation;
            int i3 = zzczwVar.zzf;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                zzczwVar.zzf = i3 - Integer.MIN_VALUE;
            } else {
                zzczwVar = new zzczw(this, continuation);
            }
        }
        zzczw zzczwVar3 = zzczwVar;
        Object obj = zzczwVar3.zzd;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = zzczwVar3.zzf;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            long j6 = zzd;
            long j7 = j - (j % j6);
            long j8 = (j6 + j7) - j;
            if (i < j8) {
                zzczwVar3.zzf = 1;
            } else {
                i2 = i;
                zzczwVar3.zzg = str;
                zzczwVar3.zza = i2;
                zzczwVar3.zzb = j7;
                zzczwVar3.zzc = j8;
                zzczwVar3.zzf = 2;
                if (zzh(str, j7, (int) j8, zzczwVar3) != coroutine_suspended) {
                    str2 = str;
                    j2 = j7;
                    j3 = j8;
                    long j9 = i2 - j3;
                    j4 = j2;
                    zzczwVar2 = zzczwVar3;
                    j5 = j9;
                    str3 = str2;
                }
            }
            return coroutine_suspended;
        }
        if (i4 == 1) {
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        if (i4 == 2) {
            j3 = zzczwVar3.zzc;
            j2 = zzczwVar3.zzb;
            int i5 = zzczwVar3.zza;
            str2 = zzczwVar3.zzg;
            ResultKt.throwOnFailure(obj);
            i2 = i5;
            long j92 = i2 - j3;
            j4 = j2;
            zzczwVar2 = zzczwVar3;
            j5 = j92;
            str3 = str2;
        } else {
            if (i4 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j4 = zzczwVar3.zzc;
            j5 = zzczwVar3.zzb;
            String str4 = zzczwVar3.zzg;
            ResultKt.throwOnFailure(obj);
            zzczzVar = this;
            zzczwVar2 = zzczwVar3;
            str3 = str4;
            j5 -= zzd;
            this = zzczzVar;
        }
        if (j5 > 0) {
            long j10 = zzd;
            long j11 = j4 + j10;
            if (j5 <= j10) {
                j10 = j5;
            }
            zzczwVar2.zzg = str3;
            zzczwVar2.zzb = j5;
            zzczwVar2.zzc = j11;
            zzczwVar2.zzf = 3;
            zzczzVar = this;
            if (zzczzVar.zzh(str3, j11, (int) j10, zzczwVar2) != coroutine_suspended) {
                j4 = j11;
                j5 -= zzd;
                this = zzczzVar;
                if (j5 > 0) {
                }
            }
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0069, code lost:
    
        if (r6.zzf(r7, r8, r10, r11) == r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007b, code lost:
    
        if (r6.zzb(r0, r11) == r1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzh(String str, long j, int i, Continuation continuation) {
        zzczv zzczvVar;
        if (continuation instanceof zzczv) {
            zzczvVar = (zzczv) continuation;
            int i2 = zzczvVar.zze;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzczvVar.zze = i2 - Integer.MIN_VALUE;
            } else {
                zzczvVar = new zzczv(this, continuation);
            }
        }
        zzczv zzczvVar2 = zzczvVar;
        Object objZze = zzczvVar2.zzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = zzczvVar2.zze;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objZze);
            com.google.android.libraries.wear.companion.deviceusagemetrics.database.zza zzaVar = this.zzb;
            zzczvVar2.zzf = str;
            zzczvVar2.zza = j;
            zzczvVar2.zzb = i;
            zzczvVar2.zze = 1;
            objZze = zzaVar.zze(str, j, zzczvVar2);
            if (objZze != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 != 1) {
            if (i3 != 2 && i3 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZze);
            return Unit.INSTANCE;
        }
        i = zzczvVar2.zzb;
        j = zzczvVar2.zza;
        str = zzczvVar2.zzf;
        ResultKt.throwOnFailure(objZze);
        if (((Boolean) objZze).booleanValue()) {
            com.google.android.libraries.wear.companion.deviceusagemetrics.database.zza zzaVar2 = this.zzb;
            zzczvVar2.zzf = null;
            zzczvVar2.zze = 2;
        } else {
            com.google.android.libraries.wear.companion.deviceusagemetrics.database.zza zzaVar3 = this.zzb;
            com.google.android.libraries.wear.companion.deviceusagemetrics.database.zzo zzoVar = new com.google.android.libraries.wear.companion.deviceusagemetrics.database.zzo(str, j, i);
            zzczvVar2.zzf = null;
            zzczvVar2.zze = 3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00b2, code lost:
    
        if (r0.zza(r9, r5) != r6) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0088 -> B:22:0x008b). Please report as a decompilation issue!!! */
    @Override // com.google.android.gms.internal.wear_companion.zzdbh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(String str, zzapd zzapdVar, zzaox zzaoxVar, Continuation continuation) {
        zzczy zzczyVar;
        zzapd zzapdVar2;
        Iterator it;
        long jCoerceAtLeast;
        String str2;
        if (continuation instanceof zzczy) {
            zzczyVar = (zzczy) continuation;
            int i = zzczyVar.zze;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzczyVar.zze = i - Integer.MIN_VALUE;
            } else {
                zzczyVar = new zzczy(this, continuation);
            }
        }
        Object obj = zzczyVar.zzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzczyVar.zze;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            zzapdVar2 = zzapdVar;
            it = zzaoxVar.zza().iterator();
            jCoerceAtLeast = Long.MIN_VALUE;
            str2 = str;
            zzczy zzczyVar2 = zzczyVar;
            if (it.hasNext()) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        long j = zzczyVar.zzb;
        zzapa zzapaVar = zzczyVar.zzh;
        Iterator it2 = (Iterator) zzczyVar.zza;
        zzapd zzapdVar3 = zzczyVar.zzg;
        String str3 = zzczyVar.zzf;
        ResultKt.throwOnFailure(obj);
        it = it2;
        zzapdVar2 = zzapdVar3;
        str2 = str3;
        jCoerceAtLeast = RangesKt.coerceAtLeast(j, zzapaVar.zza());
        zzczy zzczyVar22 = zzczyVar;
        if (it.hasNext()) {
            zzapa zzapaVar2 = (zzapa) it.next();
            long jZza = zzapaVar2.zza();
            int iZzb = zzapaVar2.zzb();
            zzczyVar22.zzf = str2;
            zzczyVar22.zzg = zzapdVar2;
            zzczyVar22.zza = it;
            zzczyVar22.zzh = zzapaVar2;
            zzczyVar22.zzb = jCoerceAtLeast;
            zzczyVar22.zze = 1;
            if (zzf(str2, jZza, iZzb, zzczyVar22) != coroutine_suspended) {
                zzczyVar = zzczyVar22;
                zzapaVar = zzapaVar2;
                j = jCoerceAtLeast;
                jCoerceAtLeast = RangesKt.coerceAtLeast(j, zzapaVar.zza());
                zzczy zzczyVar222 = zzczyVar;
                if (it.hasNext()) {
                    com.google.android.libraries.wear.companion.deviceusagemetrics.database.zza zzaVar = this.zzb;
                    com.google.android.libraries.wear.companion.deviceusagemetrics.database.zzn zznVar = new com.google.android.libraries.wear.companion.deviceusagemetrics.database.zzn(str2, "ON_OFF_BODY", zzapdVar2.zza(), jCoerceAtLeast);
                    zzczyVar222.zzf = null;
                    zzczyVar222.zzg = null;
                    zzczyVar222.zza = null;
                    zzczyVar222.zzh = null;
                    zzczyVar222.zze = 2;
                }
            }
        }
        return coroutine_suspended;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdbh
    public final Object zzb(Continuation continuation) {
        long epochSecond = Instant.now().getEpochSecond();
        long j = epochSecond - (epochSecond % zzd);
        Duration.Companion companion = Duration.INSTANCE;
        Object objZzg = this.zzb.zzg(j - Duration.m6227getInWholeSecondsimpl(DurationKt.toDuration(30L, DurationUnit.DAYS)), continuation);
        return objZzg == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzg : Unit.INSTANCE;
    }
}
