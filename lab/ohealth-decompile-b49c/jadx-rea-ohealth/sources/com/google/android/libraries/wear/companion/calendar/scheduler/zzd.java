package com.google.android.libraries.wear.companion.calendar.scheduler;

import android.util.Log;
import androidx.concurrent.futures.ListenableFutureKt;
import androidx.work.Operation;
import com.google.android.gms.internal.wear_companion.zzcdk;
import com.oplus.aiunit.vision.dwa;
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
final class zzd extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zze zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzd(zze zzeVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzeVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzd(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzd) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x008f, code lost:
    
        if (r6.zzb(r5) == r0) goto L25;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            if (i == 1) {
            }
            return Unit.INSTANCE;
        }
        String str = zzf.zza;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("Cancelling calendar sync.", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        dwa<Operation.State.SUCCESS> result = this.zzb.zzd.cancelUniqueWork("CALENDAR_SYNC_PERIODIC_WORK").getResult();
        Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
        this.zza = 1;
        if (ListenableFutureKt.await(result, this) != coroutine_suspended) {
        }
        return coroutine_suspended;
        String str2 = zzf.zza;
        if (Log.isLoggable(str2, 4)) {
            Iterator<String> it2 = StringsKt.chunked("Deleting calendar events.", 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str2, it2.next());
            }
        }
        zzcdk zzcdkVar = this.zzb.zzb;
        this.zza = 2;
    }
}
