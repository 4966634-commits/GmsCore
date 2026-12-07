package com.google.android.libraries.wear.companion.contacts.impl;

import com.google.android.gms.internal.wear_companion.zzcxu;
import com.google.android.gms.internal.wear_companion.zzcya;
import com.google.android.gms.internal.wear_companion.zziu;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
final class zzbp extends SuspendLambda implements Function2 {
    /* synthetic */ Object zza;
    final /* synthetic */ zzck zzb;
    final /* synthetic */ zziu zzc;
    final /* synthetic */ List zzd;
    final /* synthetic */ List zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbp(zzck zzckVar, zziu zziuVar, List list, List list2, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzckVar;
        this.zzc = zziuVar;
        this.zzd = list;
        this.zze = list2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzbp zzbpVar = new zzbp(this.zzb, this.zzc, this.zzd, this.zze, continuation);
        zzbpVar.zza = obj;
        return zzbpVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbp) create((zzcya) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        zzcya zzcyaVar = (zzcya) this.zza;
        int iZza = zzcyaVar.zza();
        for (int i = 0; i < iZza; i++) {
            ((zzcxu) zzcyaVar.zzc(i)).zzg(new zzbo(this.zzb, this.zzc, this.zzd, this.zze));
        }
        return Unit.INSTANCE;
    }
}
