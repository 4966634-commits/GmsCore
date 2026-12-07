package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.ConnectionClient;
import com.google.android.libraries.wear.common.result.Result;
import com.oplus.aiunit.vision.nkm;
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

/* loaded from: classes3.dex */
final class zzcpy extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzcqj zzb;
    final /* synthetic */ ConnectionClient.OnConnectionStateChangeListener zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcpy(zzcqj zzcqjVar, ConnectionClient.OnConnectionStateChangeListener onConnectionStateChangeListener, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzcqjVar;
        this.zzc = onConnectionStateChangeListener;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzcpy(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcpy) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objZzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            objZzc = ((Result) obj).getZza();
        } else {
            zzcqj zzcqjVar = this.zzb;
            nkm<Boolean> nkmVarRemoveConnectionStateChangeListener = zzcqjVar.zza.removeConnectionStateChangeListener(this.zzc);
            Intrinsics.checkNotNullExpressionValue(nkmVarRemoveConnectionStateChangeListener, "removeConnectionStateChangeListener(...)");
            this.zza = 1;
            objZzc = zzbiy.zzc(nkmVarRemoveConnectionStateChangeListener, this);
            if (objZzc == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzc);
        if (objM4798errorOrNullimpl != null) {
            Exception exc = (Exception) objM4798errorOrNullimpl;
            String str = zzcqk.zza;
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it = StringsKt.chunked("Could not remove OnConnectionStateChangeListener", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str, it.next(), exc);
                }
            }
        }
        return Unit.INSTANCE;
    }
}
