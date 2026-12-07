package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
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
final class zzbwi extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzbwq zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzbpe zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbwi(zzbwq zzbwqVar, String str, zzbpe zzbpeVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzbwqVar;
        this.zzc = str;
        this.zzd = zzbpeVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzbwi(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbwi) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objZzb;
        SuccessOrFailure successOrFailure;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            objZzb = ((Result) obj).getZza();
        } else {
            zzbwq zzbwqVar = this.zzb;
            nkm<Void> nkmVarFlushBatchedData = zzbwqVar.zzb.flushBatchedData(this.zzc);
            Intrinsics.checkNotNullExpressionValue(nkmVarFlushBatchedData, "flushBatchedData(...)");
            this.zza = 1;
            objZzb = zzbiy.zzb(nkmVarFlushBatchedData, this);
            if (objZzb == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzb);
        if (objM4798errorOrNullimpl == null) {
            String str = zzbwq.zzh;
            if (Log.isLoggable(str, 3)) {
                Iterator<String> it = StringsKt.chunked("Successfully flushed batched messages.", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str, it.next());
                }
            }
            successOrFailure = SuccessOrFailure.SUCCESS;
        } else {
            Exception exc = (Exception) objM4798errorOrNullimpl;
            String str2 = zzbwq.zzh;
            if (Log.isLoggable(str2, 6)) {
                Iterator<String> it2 = StringsKt.chunked("Failed to flush batched messages.", 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.e(str2, it2.next(), exc);
                }
            }
            successOrFailure = SuccessOrFailure.FAILURE;
        }
        this.zzd.zzb(successOrFailure);
        return Unit.INSTANCE;
    }
}
