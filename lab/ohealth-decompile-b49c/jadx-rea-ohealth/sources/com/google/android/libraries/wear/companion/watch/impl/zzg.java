package com.google.android.libraries.wear.companion.watch.impl;

import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzbne;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes4.dex */
final class zzg extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ PairedWatchesBroadcastReceiver zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzg(PairedWatchesBroadcastReceiver pairedWatchesBroadcastReceiver, Continuation continuation) {
        super(2, continuation);
        this.zzb = pairedWatchesBroadcastReceiver;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzg(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzg) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            String str = zzh.zza;
            if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
                Iterator<String> it = StringsKt.chunked("Refreshing watches info on persistent process.", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str, it.next());
                }
            }
            zzbr zzbrVar = this.zzb.zzb;
            if (zzbrVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("watchApiImpl");
                zzbrVar = null;
            }
            this.zza = 1;
            if (zzbr.zzc(zzbrVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
