package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.rbr;
import com.oplus.aiunit.vision.uf5;
import com.oplus.aiunit.vision.wf5;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
final class zzehl extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzc = 0;
    int zza;
    final /* synthetic */ zzehm zzb;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzehl(zzehm zzehmVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzehmVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzehl zzehlVar = new zzehl(this.zzb, continuation);
        zzehlVar.zzd = obj;
        return zzehlVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzehl) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            ProducerScope producerScope = (ProducerScope) this.zzd;
            final zzehj zzehjVar = new zzehj();
            final zzehm zzehmVar = this.zzb;
            final zzehk zzehkVar = new zzehk(producerScope, zzehmVar);
            final zzehi zzehiVar = new zzehi(producerScope, zzehmVar);
            zzehmVar.zza.zzo(wf5.a(zzehjVar));
            zzehmVar.zza.zzf(rbr.a(zzehkVar));
            zzehmVar.zza.zzh(uf5.a(zzehiVar));
            Object objTrySendBlocking = ChannelsKt.trySendBlocking(producerScope, zzehmVar.zzb());
            if (!ChannelResult.m6388isSuccessimpl(objTrySendBlocking) && !ChannelResult.m6386isClosedimpl(objTrySendBlocking)) {
                throw new IllegalStateException("Check failed.");
            }
            Function0 function0 = new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzehh
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    zzehm zzehmVar2 = zzehmVar;
                    zzehmVar2.zza.zzi(uf5.a(zzehiVar));
                    zzehmVar2.zza.zzg(rbr.a(zzehkVar));
                    zzehmVar2.zza.zzp(wf5.a(zzehjVar));
                    return Unit.INSTANCE;
                }
            };
            this.zza = 1;
            if (ProduceKt.awaitClose(producerScope, function0, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
