package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataItem;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
final class zzerx extends SuspendLambda implements Function2 {
    /* synthetic */ Object zza;
    final /* synthetic */ zzesa zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzerv zzd;
    final /* synthetic */ long zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzerx(zzesa zzesaVar, String str, zzerv zzervVar, long j, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzesaVar;
        this.zzc = str;
        this.zzd = zzervVar;
        this.zze = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzerx zzerxVar = new zzerx(this.zzb, this.zzc, this.zzd, this.zze, continuation);
        zzerxVar.zza = obj;
        return zzerxVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzerx) create((DataItem) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws InterruptedException {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        DataItem dataItem = (DataItem) this.zza;
        if (dataItem == null) {
            zzesa zzesaVar = this.zzb;
            zzesaVar.zzi(this.zzc, CollectionsKt.listOf(zzesaVar.zzk(this.zzd, this.zze)));
        } else {
            zzesa.zzf(this.zzb, this.zzc, this.zzd, dataItem, this.zze);
        }
        return Unit.INSTANCE;
    }
}
