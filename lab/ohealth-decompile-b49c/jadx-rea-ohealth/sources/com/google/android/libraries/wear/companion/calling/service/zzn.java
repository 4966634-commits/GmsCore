package com.google.android.libraries.wear.companion.calling.service;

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
import kotlinx.coroutines.DelayKt;

/* loaded from: classes4.dex */
final class zzn extends SuspendLambda implements Function2 {
    int zza;
    /* synthetic */ char zzb;
    final /* synthetic */ zzo zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzn(zzo zzoVar, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzoVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzn zznVar = new zzn(this.zzc, continuation);
        zznVar.zzb = ((Character) obj).charValue();
        return zznVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        Character ch = (Character) obj;
        ch.charValue();
        return ((zzn) create(ch, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            this.zzc.zzm().zzh(this.zzb);
            String str = zzp.zza;
            if (Log.isLoggable(str, 4)) {
                long jM6224getInWholeMillisecondsimpl = Duration.m6224getInWholeMillisecondsimpl(zzo.zzn);
                StringBuilder sb = new StringBuilder(String.valueOf(jM6224getInWholeMillisecondsimpl).length() + 43);
                sb.append("Scheduling stopDtmfTone after ");
                sb.append(jM6224getInWholeMillisecondsimpl);
                sb.append(" milliseconds");
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
            long jM6224getInWholeMillisecondsimpl2 = Duration.m6224getInWholeMillisecondsimpl(zzo.zzn);
            this.zza = 1;
            if (DelayKt.delay(jM6224getInWholeMillisecondsimpl2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.zzc.zzm().zzi();
        return Unit.INSTANCE;
    }
}
