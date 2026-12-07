package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.ConnectionClient;
import com.google.android.gms.wearable.ConnectionStateEvent;
import com.google.android.libraries.wear.common.result.Result;
import com.oplus.aiunit.vision.nkm;
import java.util.Iterator;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
final class zzcqb extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zze = 0;
    Object zza;
    int zzb;
    final /* synthetic */ zzcqj zzc;
    final /* synthetic */ String zzd;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcqb(zzcqj zzcqjVar, String str, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzcqjVar;
        this.zzd = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzcqb zzcqbVar = new zzcqb(this.zzc, this.zzd, continuation);
        zzcqbVar.zzf = obj;
        return zzcqbVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcqb) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00e2, code lost:
    
        if (kotlinx.coroutines.channels.ProduceKt.awaitClose(r2, r3, r9) == r0) goto L31;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        final ConnectionClient.OnConnectionStateChangeListener onConnectionStateChangeListener;
        final ProducerScope producerScope;
        Object zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzb;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final ProducerScope producerScope2 = (ProducerScope) this.zzf;
            onConnectionStateChangeListener = new ConnectionClient.OnConnectionStateChangeListener() { // from class: com.google.android.gms.internal.wear_companion.zzcqa
                @Override // com.google.android.gms.wearable.ConnectionClient.OnConnectionStateChangeListener
                public final /* synthetic */ void onConnectionStateChanged(ConnectionStateEvent connectionStateEvent) {
                    if (connectionStateEvent != null) {
                        ChannelsKt.trySendBlocking(producerScope2, Integer.valueOf(connectionStateEvent.getState()));
                    }
                }
            };
            zzcqj zzcqjVar = this.zzc;
            nkm<Void> nkmVarAddConnectionStateChangeListener = zzcqjVar.zza.addConnectionStateChangeListener(onConnectionStateChangeListener, this.zzd);
            Intrinsics.checkNotNullExpressionValue(nkmVarAddConnectionStateChangeListener, "addConnectionStateChangeListener(...)");
            this.zzf = producerScope2;
            this.zza = onConnectionStateChangeListener;
            this.zzb = 1;
            Object objZzb = zzbiy.zzb(nkmVarAddConnectionStateChangeListener, this);
            if (objZzb != coroutine_suspended) {
                producerScope = producerScope2;
                zza = objZzb;
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        onConnectionStateChangeListener = (ConnectionClient.OnConnectionStateChangeListener) this.zza;
        producerScope = (ProducerScope) this.zzf;
        ResultKt.throwOnFailure(obj);
        zza = ((Result) obj).getZza();
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(zza);
        if (objM4798errorOrNullimpl != null) {
            Exception exc = (Exception) objM4798errorOrNullimpl;
            String str = zzcqk.zza;
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it = StringsKt.chunked("Could not add OnConnectionStateChangeListener", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str, it.next(), exc);
                }
            }
        }
        if (Result.m4802isFailureimpl(zza)) {
            String str2 = zzcqk.zza;
            if (Log.isLoggable(str2, 5)) {
                Object objM4798errorOrNullimpl2 = Result.m4798errorOrNullimpl(zza);
                new StringBuilder(String.valueOf(objM4798errorOrNullimpl2).length() + 42);
                Objects.toString(objM4798errorOrNullimpl2);
                Iterator<String> it2 = StringsKt.chunked("Failure adding connection state listener: ".concat(String.valueOf(objM4798errorOrNullimpl2)), 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.w(str2, it2.next());
                }
            }
        }
        final zzcqj zzcqjVar2 = this.zzc;
        Function0 function0 = new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzcpz
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                BuildersKt__Builders_commonKt.launch$default(producerScope, null, null, new zzcpy(zzcqjVar2, onConnectionStateChangeListener, null), 3, null);
                return Unit.INSTANCE;
            }
        };
        this.zzf = null;
        this.zza = null;
        this.zzb = 2;
    }
}
