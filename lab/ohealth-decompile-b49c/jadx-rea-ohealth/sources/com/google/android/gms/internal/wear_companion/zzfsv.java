package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.channels.ReceiveChannel;

/* loaded from: classes3.dex */
final class zzfsv extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ ReceiveChannel zzb;
    final /* synthetic */ zzftd zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfsv(ReceiveChannel receiveChannel, zzftd zzftdVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = receiveChannel;
        this.zzc = zzftdVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzfsv zzfsvVar = new zzfsv(this.zzb, this.zzc, continuation);
        zzfsvVar.zzd = obj;
        return zzfsvVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfsv) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x0029 -> B:11:0x002c). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.zza != 0) {
            coroutineScope = (CoroutineScope) this.zzd;
            ResultKt.throwOnFailure(obj);
            zzftd zzftdVar = this.zzc;
            zzfvc zzfvcVar = (zzfvc) obj;
            zzbmz.zza(zzftdVar.zzj, "DISC ".concat(String.valueOf(zzfvcVar.zzb().zza())));
            zzftdVar.zzm.remove(zzfvcVar.zzb().zza());
            if (CoroutineScopeKt.isActive(coroutineScope)) {
                ReceiveChannel receiveChannel = this.zzb;
                this.zzd = coroutineScope;
                this.zza = 1;
                obj = receiveChannel.receive(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                zzftd zzftdVar2 = this.zzc;
                zzfvc zzfvcVar2 = (zzfvc) obj;
                zzbmz.zza(zzftdVar2.zzj, "DISC ".concat(String.valueOf(zzfvcVar2.zzb().zza())));
                zzftdVar2.zzm.remove(zzfvcVar2.zzb().zza());
                if (CoroutineScopeKt.isActive(coroutineScope)) {
                    return Unit.INSTANCE;
                }
            }
        } else {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.zzd;
            if (CoroutineScopeKt.isActive(coroutineScope)) {
            }
        }
    }
}
