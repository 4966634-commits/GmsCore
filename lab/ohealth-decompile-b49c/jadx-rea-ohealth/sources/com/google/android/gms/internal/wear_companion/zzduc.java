package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
final class zzduc extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzf = 0;
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zzbib zzd;
    final /* synthetic */ String zze;
    private /* synthetic */ Object zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzduc(zzbib zzbibVar, String str, Continuation continuation) {
        super(2, continuation);
        this.zzd = zzbibVar;
        this.zze = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzduc zzducVar = new zzduc(this.zzd, this.zze, continuation);
        zzducVar.zzg = obj;
        return zzducVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzduc) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x007d, code lost:
    
        if (kotlinx.coroutines.channels.ProduceKt.awaitClose(r2, r12, r8) != r0) goto L18;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope;
        zzduc zzducVar;
        zzdub zzdubVar;
        ProducerScope producerScope2;
        final zzdub zzdubVar2;
        ProducerScope producerScope3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzc;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            producerScope = (ProducerScope) this.zzg;
            zzdub zzdubVar3 = new zzdub(producerScope);
            zzbib zzbibVar = this.zzd;
            String str = this.zze;
            zzbibVar.zze(str, zzdubVar3);
            this.zzg = producerScope;
            this.zza = zzdubVar3;
            this.zzb = producerScope;
            this.zzc = 1;
            zzducVar = this;
            Object objZzc = zzbibVar.zzc(str, false, zzducVar);
            if (objZzc != coroutine_suspended) {
                zzdubVar = zzdubVar3;
                producerScope2 = producerScope;
                obj = objZzc;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            producerScope = (ProducerScope) this.zzb;
            zzdubVar = (zzdub) this.zza;
            producerScope2 = (ProducerScope) this.zzg;
            ResultKt.throwOnFailure(obj);
            zzducVar = this;
        } else {
            if (i != 2) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            zzdubVar2 = (zzdub) this.zza;
            producerScope3 = (ProducerScope) this.zzg;
            ResultKt.throwOnFailure(obj);
            zzducVar = this;
            final zzbib zzbibVar2 = zzducVar.zzd;
            Function0 function0 = new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzdua
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    zzbibVar2.zzf(zzdubVar2);
                    return Unit.INSTANCE;
                }
            };
            zzducVar.zzg = null;
            zzducVar.zza = null;
            zzducVar.zzc = 3;
        }
        zzducVar.zzg = producerScope2;
        zzducVar.zza = zzdubVar;
        zzducVar.zzb = null;
        zzducVar.zzc = 2;
        if (producerScope.send(obj, zzducVar) != coroutine_suspended) {
            zzdubVar2 = zzdubVar;
            producerScope3 = producerScope2;
            final zzbib zzbibVar22 = zzducVar.zzd;
            Function0 function02 = new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzdua
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    zzbibVar22.zzf(zzdubVar2);
                    return Unit.INSTANCE;
                }
            };
            zzducVar.zzg = null;
            zzducVar.zza = null;
            zzducVar.zzc = 3;
        }
        return coroutine_suspended;
    }
}
