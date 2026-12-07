package com.google.android.libraries.wear.companion.calendar.scheduler;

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
final class zzk extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ CalendarSyncWorker zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzk(CalendarSyncWorker calendarSyncWorker, Continuation continuation) {
        super(2, continuation);
        this.zzb = calendarSyncWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzk(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzk) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzcdk zzcdkVar = this.zzb.zzb;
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
