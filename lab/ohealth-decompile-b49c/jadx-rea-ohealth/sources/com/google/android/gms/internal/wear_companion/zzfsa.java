package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.stream.StreamDisposable;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.protogen.SharedSetting;
import com.google.android.libraries.wear.protogen.manager.SettingResult;
import com.google.android.libraries.wear.protogen.manager.a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
final class zzfsa extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzd = 0;
    int zza;
    final /* synthetic */ a zzb;
    final /* synthetic */ SharedSetting zzc;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfsa(a aVar, SharedSetting sharedSetting, Continuation continuation) {
        super(2, continuation);
        this.zzb = aVar;
        this.zzc = sharedSetting;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzfsa zzfsaVar = new zzfsa(this.zzb, this.zzc, continuation);
        zzfsaVar.zze = obj;
        return zzfsaVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfsa) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            final ProducerScope producerScope = (ProducerScope) this.zze;
            final a aVar = this.zzb;
            final ValueStream valueStreamZzc = aVar.zzc(this.zzc);
            final StreamDisposable streamDisposableSubscribe = valueStreamZzc.subscribe(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzfrz
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Object invoke(Object obj2) {
                    ChannelsKt.trySendBlocking(producerScope, (SettingResult) obj2);
                    return Unit.INSTANCE;
                }
            });
            Function0 function0 = new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzfry
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    aVar.zzg(valueStreamZzc);
                    streamDisposableSubscribe.dispose();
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
