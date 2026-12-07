package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* loaded from: classes3.dex */
final class zzfnp extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzfns zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfnp(zzfns zzfnsVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzfnsVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzfnp(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfnp) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            String str = zzfns.zzi;
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                Iterator<String> it = StringsKt.chunked("Unregistering out of band OTA status service in ".concat(String.valueOf(Duration.m6253toStringimpl(zzfns.zzh))), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str, it.next());
                }
            }
            long j = zzfns.zzh;
            this.zza = 1;
            if (DelayKt.m6353delayVtjQ1oo(j, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        String str2 = zzfns.zzi;
        if (Log.isLoggable(str2, 4)) {
            Iterator<String> it2 = StringsKt.chunked("Unregistering out of band OTA status service", 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str2, it2.next());
            }
        }
        zzfns zzfnsVar = this.zzb;
        zzbkz zzbkzVar = zzfnsVar.zzb;
        String strZza = zzalt.zzb.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
        zzbkzVar.zzd(strZza, zzfnsVar.zzg, null);
        return Unit.INSTANCE;
    }
}
