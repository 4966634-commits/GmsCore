package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.MessageClient;
import com.google.android.gms.wearable.MessageEvent;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
final class zzeik extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzd = 0;
    int zza;
    final /* synthetic */ zzbkz zzb;
    final /* synthetic */ String zzc;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzeik(zzbkz zzbkzVar, String str, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzbkzVar;
        this.zzc = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzb(ProducerScope producerScope, MessageEvent messageEvent) {
        Object objTrySendBlocking = ChannelsKt.trySendBlocking(producerScope, messageEvent);
        if (objTrySendBlocking instanceof ChannelResult.Failed) {
            ChannelResult.m6382exceptionOrNullimpl(objTrySendBlocking);
            String str = zzeil.zzb;
            if (Log.isLoggable(str, 6)) {
                Iterator<String> it = StringsKt.chunked("Failed to process message event.", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str, it.next());
                }
            }
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzeik zzeikVar = new zzeik(this.zzb, this.zzc, continuation);
        zzeikVar.zze = obj;
        return zzeikVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzeik) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            final ProducerScope producerScope = (ProducerScope) this.zze;
            final MessageClient.OnMessageReceivedListener onMessageReceivedListener = new MessageClient.OnMessageReceivedListener() { // from class: com.google.android.gms.internal.wear_companion.zzeij
                @Override // com.google.android.gms.wearable.MessageClient.OnMessageReceivedListener, com.google.android.gms.wearable.MessageApi.MessageListener
                public final /* synthetic */ void onMessageReceived(MessageEvent messageEvent) {
                    zzeik.zzb(producerScope, messageEvent);
                }
            };
            final zzbkz zzbkzVar = this.zzb;
            final String str = this.zzc;
            zzbkzVar.zza(str, onMessageReceivedListener);
            Function0 function0 = new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzeii
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    zzbkzVar.zzb(str, onMessageReceivedListener);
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
