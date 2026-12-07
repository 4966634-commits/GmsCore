package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.content.IntentFilter;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
final class zzfbt extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzc = 0;
    int zza;
    final /* synthetic */ zzfca zzb;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfbt(zzfca zzfcaVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzfcaVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzfbt zzfbtVar = new zzfbt(this.zzb, continuation);
        zzfbtVar.zzd = obj;
        return zzfbtVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfbt) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            ProducerScope producerScope = (ProducerScope) this.zzd;
            final zzfca zzfcaVar = this.zzb;
            boolean z = false;
            if (zzfcaVar.zzd.isKeyguardLocked() && zzfcaVar.zze.isInteractive()) {
                z = true;
            }
            producerScope.mo6364trySendJP2dKIU(Boxing.boxBoolean(z));
            final zzfbs zzfbsVar = new zzfbs(producerScope, zzfcaVar);
            Context context = zzfcaVar.zzc;
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            Unit unit = Unit.INSTANCE;
            context.registerReceiver(zzfbsVar, intentFilter);
            Function0 function0 = new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzfbr
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    zzfcaVar.zzc.unregisterReceiver(zzfbsVar);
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
