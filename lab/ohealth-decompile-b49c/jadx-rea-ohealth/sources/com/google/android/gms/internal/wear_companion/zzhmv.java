package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzhmv extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzhmx zzb;
    private /* synthetic */ Object zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhmv(zzhmx zzhmxVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzhmxVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzhmv zzhmvVar = new zzhmv(this.zzb, continuation);
        zzhmvVar.zzc = obj;
        return zzhmvVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhmv) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005b  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        zzhmx zzhmxVar;
        CoroutineScope coroutineScope2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.zzc;
            zzhmx zzhmxVar2 = this.zzb;
            zzhmx.zza(zzhmxVar2);
            zzhmx.zzb(zzhmxVar2);
            this.zzc = coroutineScope;
            this.zza = 1;
            if (zzhmxVar2.zzs(this) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                CoroutineScope coroutineScope3 = (CoroutineScope) this.zzc;
                ResultKt.throwOnFailure(obj);
                coroutineScope2 = coroutineScope3;
                zzhmx zzhmxVar3 = this.zzb;
                zzhmx.zzf(zzhmxVar3);
                zzhmx.zzg(zzhmxVar3);
                BuildersKt__Builders_commonKt.launch$default(coroutineScope2, null, null, new zzhmr(zzhmxVar3, null), 3, null);
                BuildersKt__Builders_commonKt.launch$default(coroutineScope2, null, null, new zzhms(zzhmxVar3, null), 3, null);
                BuildersKt__Builders_commonKt.launch$default(coroutineScope2, null, null, new zzhmt(zzhmxVar3, null), 3, null);
                BuildersKt__Builders_commonKt.launch$default(coroutineScope2, null, null, new zzhmu(zzhmxVar3, null), 3, null);
                return Unit.INSTANCE;
            }
            coroutineScope = (CoroutineScope) this.zzc;
            ResultKt.throwOnFailure(obj);
            zzhmxVar = this.zzb;
            this.zzc = coroutineScope;
            this.zza = 3;
            if (zzhmxVar.zzu(this) != coroutine_suspended) {
                coroutineScope2 = coroutineScope;
                zzhmx zzhmxVar32 = this.zzb;
                zzhmx.zzf(zzhmxVar32);
                zzhmx.zzg(zzhmxVar32);
                BuildersKt__Builders_commonKt.launch$default(coroutineScope2, null, null, new zzhmr(zzhmxVar32, null), 3, null);
                BuildersKt__Builders_commonKt.launch$default(coroutineScope2, null, null, new zzhms(zzhmxVar32, null), 3, null);
                BuildersKt__Builders_commonKt.launch$default(coroutineScope2, null, null, new zzhmt(zzhmxVar32, null), 3, null);
                BuildersKt__Builders_commonKt.launch$default(coroutineScope2, null, null, new zzhmu(zzhmxVar32, null), 3, null);
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
        coroutineScope = (CoroutineScope) this.zzc;
        ResultKt.throwOnFailure(obj);
        zzhmx zzhmxVar4 = this.zzb;
        this.zzc = coroutineScope;
        this.zza = 2;
        if (zzhmxVar4.zzt(this) != coroutine_suspended) {
            zzhmxVar = this.zzb;
            this.zzc = coroutineScope;
            this.zza = 3;
            if (zzhmxVar.zzu(this) != coroutine_suspended) {
            }
        }
        return coroutine_suspended;
    }
}
