package com.google.android.libraries.wear.companion.calendar.receiver;

import com.google.android.gms.internal.wear_companion.zzcdk;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes4.dex */
final class zzc extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ CalendarSyncBroadcastReceiver zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzc(CalendarSyncBroadcastReceiver calendarSyncBroadcastReceiver, Continuation continuation) {
        super(2, continuation);
        this.zzb = calendarSyncBroadcastReceiver;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzc(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzc) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzcdk zzcdkVar = this.zzb.zza;
            if (zzcdkVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("calendarSyncer");
                zzcdkVar = null;
            }
            this.zza = 1;
            if (zzcdkVar.zza(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
