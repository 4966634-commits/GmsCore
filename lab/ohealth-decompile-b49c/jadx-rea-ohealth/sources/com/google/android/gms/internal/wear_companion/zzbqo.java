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
import kotlin.time.Duration;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* loaded from: classes3.dex */
final class zzbqo extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzbqq zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbqo(zzbqq zzbqqVar, String str, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzbqqVar;
        this.zzc = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzbqo(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbqo) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            String str = zzbqq.zzB;
            if (Log.isLoggable(str, 4)) {
                long jM6227getInWholeSecondsimpl = Duration.m6227getInWholeSecondsimpl(zzbqr.zza());
                StringBuilder sb = new StringBuilder(String.valueOf(jM6227getInWholeSecondsimpl).length() + 35);
                sb.append("Scheduling reconnect after ");
                sb.append(jM6227getInWholeSecondsimpl);
                sb.append(" seconds");
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
            long jZza = zzbqr.zza();
            this.zza = 1;
            if (DelayKt.m6353delayVtjQ1oo(jZza, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.zzb.zzy(this.zzc);
        return Unit.INSTANCE;
    }
}
