package com.google.android.libraries.wear.companion.contacts.impl;

import com.google.android.gms.internal.wear_companion.zzcxb;
import com.google.android.gms.internal.wear_companion.zzcxe;
import com.google.android.gms.internal.wear_companion.zzcya;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
final class zzcf extends SuspendLambda implements Function2 {
    int zza;
    int zzb;
    int zzc;
    /* synthetic */ Object zzd;
    final /* synthetic */ Set zze;
    final /* synthetic */ zzck zzf;
    final /* synthetic */ long zzg;
    final /* synthetic */ zzcxb zzh;
    final /* synthetic */ List zzi;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcf(Set set, zzck zzckVar, long j, zzcxb zzcxbVar, List list, Continuation continuation) {
        super(2, continuation);
        this.zze = set;
        this.zzf = zzckVar;
        this.zzg = j;
        this.zzh = zzcxbVar;
        this.zzi = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzcf zzcfVar = new zzcf(this.zze, this.zzf, this.zzg, this.zzh, this.zzi, continuation);
        zzcfVar.zzd = obj;
        return zzcfVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcf) create((zzcya) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x002c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0089 -> B:11:0x008f). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzcya zzcyaVar;
        int iZza;
        int i;
        zzcf zzcfVar = this;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (zzcfVar.zzc != 0) {
            iZza = zzcfVar.zzb;
            int i2 = zzcfVar.zza;
            zzcyaVar = (zzcya) zzcfVar.zzd;
            ResultKt.throwOnFailure(obj);
            i = i2 + 1;
            zzcfVar = this;
            if (i < iZza) {
                zzcxe zzcxeVar = (zzcxe) zzcyaVar.zzc(i);
                zzcfVar.zze.remove(Boxing.boxLong(zzcxeVar.zza()));
                zzck zzckVar = zzcfVar.zzf;
                String strZzj = zzckVar.zzj(zzcxeVar.zze(), zzcxeVar.zzf());
                long j = zzcfVar.zzg;
                long jZza = zzcxeVar.zza();
                boolean zZzb = zzcxeVar.zzb();
                int iZzc = zzcxeVar.zzc();
                int iZzd = zzcxeVar.zzd();
                String strZzg = zzcxeVar.zzg();
                zzcxb zzcxbVar = zzcfVar.zzh;
                List list = zzcfVar.zzi;
                zzcfVar.zzd = zzcyaVar;
                zzcfVar.zza = i;
                zzcfVar.zzb = iZza;
                zzcfVar.zzc = 1;
                int i3 = iZza;
                int i4 = i;
                zzcya zzcyaVar2 = zzcyaVar;
                if (zzckVar.zzQ(j, jZza, zZzb, iZzc, iZzd, strZzj, strZzg, zzcxbVar, list, false, zzcfVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i2 = i4;
                zzcyaVar = zzcyaVar2;
                iZza = i3;
                i = i2 + 1;
                zzcfVar = this;
                if (i < iZza) {
                    return Unit.INSTANCE;
                }
            }
        } else {
            ResultKt.throwOnFailure(obj);
            zzcya zzcyaVar3 = (zzcya) zzcfVar.zzd;
            zzcyaVar = zzcyaVar3;
            iZza = zzcyaVar3.zza();
            i = 0;
            if (i < iZza) {
            }
        }
    }
}
