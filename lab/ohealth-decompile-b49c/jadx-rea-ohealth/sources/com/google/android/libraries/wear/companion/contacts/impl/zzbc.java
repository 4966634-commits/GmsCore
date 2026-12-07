package com.google.android.libraries.wear.companion.contacts.impl;

import android.util.Log;
import androidx.work.Operation;
import com.google.android.gms.internal.wear_companion.zzbib;
import com.google.android.gms.internal.wear_companion.zzcxx;
import com.google.android.gms.internal.wear_companion.zzkg;
import com.google.android.libraries.wear.common.result.Result;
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
import kotlinx.coroutines.guava.ListenableFutureKt;

/* loaded from: classes4.dex */
final class zzbc extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzbj zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbc(zzbj zzbjVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzbjVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzbc(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbc) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0089, code lost:
    
        if (r5.zzb(r1, r4) != r0) goto L21;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            zzcxx zzcxxVar = this.zzb.zzi;
            this.zza = 1;
            if (zzcxxVar.zzl(this) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        ResultKt.throwOnFailure(obj);
        if (i != 1) {
            if (i != 2) {
                ((Result) obj).getZza();
            }
            return Unit.INSTANCE;
        }
        zzbib zzbibVar = this.zzb.zzh;
        String strZza = zzkg.zzc.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getCapability(...)");
        this.zza = 3;
        String str = zzbk.zza;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("Cancelling peridoic contacts sync work.", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        dwa<Operation.State.SUCCESS> result = this.zzb.zzg.cancelUniqueWork("ContactSyncPeriodicWorker").getResult();
        Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
        this.zza = 2;
        if (ListenableFutureKt.await(result, this) != coroutine_suspended) {
            zzbib zzbibVar2 = this.zzb.zzh;
            String strZza2 = zzkg.zzc.zza();
            Intrinsics.checkNotNullExpressionValue(strZza2, "getCapability(...)");
            this.zza = 3;
        }
        return coroutine_suspended;
    }
}
