package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.watch.ConnectionState;
import com.google.android.libraries.wear.companion.watch.Watch;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
final class zzhww extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzhxe zzb;
    final /* synthetic */ List zzc;
    final /* synthetic */ Set zzd;
    final /* synthetic */ ProducerScope zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhww(zzhxe zzhxeVar, List list, Set set, ProducerScope producerScope, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzhxeVar;
        this.zzc = list;
        this.zzd = set;
        this.zze = producerScope;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzb(Set set, ProducerScope producerScope, Watch watch, ConnectionState connectionState) {
        Throwable thM6382exceptionOrNullimpl;
        if (connectionState.getZza()) {
            set.add(watch);
        } else {
            set.remove(watch);
        }
        Object objTrySendBlocking = ChannelsKt.trySendBlocking(producerScope, CollectionsKt.toList(set));
        if ((objTrySendBlocking instanceof ChannelResult.Failed) && (thM6382exceptionOrNullimpl = ChannelResult.m6382exceptionOrNullimpl(objTrySendBlocking)) != null) {
            String str = zzhxe.zzd;
            if (Log.isLoggable(str, 6)) {
                Iterator<String> it = StringsKt.chunked("Failed to send connected watches update", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str, it.next(), thM6382exceptionOrNullimpl);
                }
            }
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzhww(this.zzb, this.zzc, this.zzd, this.zze, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhww) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzhxe zzhxeVar = this.zzb;
            List list = this.zzc;
            final Set set = this.zzd;
            final ProducerScope producerScope = this.zze;
            Function2 function2 = new Function2() { // from class: com.google.android.gms.internal.wear_companion.zzhwv
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    return zzhww.zzb(set, producerScope, (Watch) obj2, (ConnectionState) obj3);
                }
            };
            this.zza = 1;
            if (zzhxeVar.zze(list, function2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        throw new KotlinNothingValueException();
    }
}
