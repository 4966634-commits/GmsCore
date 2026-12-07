package com.google.android.libraries.wear.companion.contacts.impl;

import com.google.android.gms.internal.wear_companion.zzcxb;
import com.google.android.gms.internal.wear_companion.zzcxe;
import com.google.android.gms.internal.wear_companion.zzcya;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
final class zzcc extends SuspendLambda implements Function2 {
    int zza;
    int zzb;
    int zzc;
    /* synthetic */ Object zzd;
    final /* synthetic */ zzck zze;
    final /* synthetic */ zzcxb zzf;
    final /* synthetic */ ArrayList zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcc(zzck zzckVar, zzcxb zzcxbVar, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.zze = zzckVar;
        this.zzf = zzcxbVar;
        this.zzg = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzcc zzccVar = new zzcc(this.zze, this.zzf, this.zzg, continuation);
        zzccVar.zzd = obj;
        return zzccVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcc) create((zzcya) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x002c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x007e -> B:11:0x0084). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzcya zzcyaVar;
        int iZza;
        int i;
        zzcc zzccVar = this;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (zzccVar.zzc != 0) {
            iZza = zzccVar.zzb;
            int i2 = zzccVar.zza;
            zzcyaVar = (zzcya) zzccVar.zzd;
            ResultKt.throwOnFailure(obj);
            i = i2 + 1;
            zzccVar = this;
            if (i < iZza) {
                zzcxe zzcxeVar = (zzcxe) zzcyaVar.zzc(i);
                zzck zzckVar = zzccVar.zze;
                String strZzj = zzckVar.zzj(zzcxeVar.zze(), zzcxeVar.zzf());
                long jZzh = zzcxeVar.zzh();
                long jZza = zzcxeVar.zza();
                boolean zZzb = zzcxeVar.zzb();
                int iZzc = zzcxeVar.zzc();
                int iZzd = zzcxeVar.zzd();
                String strZzg = zzcxeVar.zzg();
                zzcxb zzcxbVar = zzccVar.zzf;
                ArrayList arrayList = zzccVar.zzg;
                zzccVar.zzd = zzcyaVar;
                zzccVar.zza = i;
                zzccVar.zzb = iZza;
                zzccVar.zzc = 1;
                int i3 = iZza;
                int i4 = i;
                zzcya zzcyaVar2 = zzcyaVar;
                if (zzckVar.zzQ(jZzh, jZza, zZzb, iZzc, iZzd, strZzj, strZzg, zzcxbVar, arrayList, true, zzccVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i2 = i4;
                zzcyaVar = zzcyaVar2;
                iZza = i3;
                i = i2 + 1;
                zzccVar = this;
                if (i < iZza) {
                    return Unit.INSTANCE;
                }
            }
        } else {
            ResultKt.throwOnFailure(obj);
            zzcya zzcyaVar3 = (zzcya) zzccVar.zzd;
            zzcyaVar = zzcyaVar3;
            iZza = zzcyaVar3.zza();
            i = 0;
            if (i < iZza) {
            }
        }
    }
}
