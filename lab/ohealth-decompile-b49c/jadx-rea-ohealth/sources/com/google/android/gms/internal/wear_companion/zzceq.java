package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

/* loaded from: classes3.dex */
final class zzceq extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzcet zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzceq(zzcet zzcetVar, String str, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzcetVar;
        this.zzc = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzceq(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzceq) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzcet zzcetVar = this.zzb;
            this.zza = 1;
            obj = TimeoutKt.withTimeoutOrNull(10000L, new zzcep(zzcetVar, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        zzced zzcedVar = (zzced) obj;
        if (zzcedVar != null) {
            String str = zzcet.zzk;
            if (Log.isLoggable(str, 4)) {
                Iterator<String> it = StringsKt.chunked("Wait is over, now sending CHANGE_AUDIO_ROUTE_TO_WATCH", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
            this.zzb.zzp(zzcedVar.zza(), this.zzc);
        } else {
            String str2 = zzcet.zzk;
            if (Log.isLoggable(str2, 5)) {
                Iterator<String> it2 = StringsKt.chunked("No outgoing call dialed, failed to fetch the call on routing audio to the watch", 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.w(str2, it2.next());
                }
            }
        }
        return Unit.INSTANCE;
    }
}
