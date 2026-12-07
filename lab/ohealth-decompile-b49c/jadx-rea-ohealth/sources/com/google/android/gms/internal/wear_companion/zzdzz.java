package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.MessageClient;
import com.google.android.gms.wearable.MessageEvent;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
final class zzdzz extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzd = 0;
    int zza;
    final /* synthetic */ zzbkz zzb;
    final /* synthetic */ String zzc = "/mediacontrols/mediacontrols";
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdzz(zzbkz zzbkzVar, String str, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzbkzVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzdzz zzdzzVar = new zzdzz(this.zzb, this.zzc, continuation);
        zzdzzVar.zze = obj;
        return zzdzzVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdzz) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            final ProducerScope producerScope = (ProducerScope) this.zze;
            final MessageClient.OnMessageReceivedListener onMessageReceivedListener = new MessageClient.OnMessageReceivedListener() { // from class: com.google.android.gms.internal.wear_companion.zzdzy
                @Override // com.google.android.gms.wearable.MessageClient.OnMessageReceivedListener, com.google.android.gms.wearable.MessageApi.MessageListener
                public final /* synthetic */ void onMessageReceived(MessageEvent messageEvent) {
                    if (!zzdue.zza.zza(ChannelsKt.trySendBlocking(producerScope, messageEvent))) {
                        throw new IllegalStateException("Check failed.");
                    }
                }
            };
            final zzbkz zzbkzVar = this.zzb;
            final String str = this.zzc;
            zzbkzVar.zza(str, onMessageReceivedListener);
            Function0 function0 = new Function0(str, onMessageReceivedListener) { // from class: com.google.android.gms.internal.wear_companion.zzdzx
                private final /* synthetic */ MessageClient.OnMessageReceivedListener zzb;

                {
                    this.zzb = onMessageReceivedListener;
                }

                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    this.zza.zzb("/mediacontrols/mediacontrols", this.zzb);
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
