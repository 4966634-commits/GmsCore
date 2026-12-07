package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzczf extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzczj zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzczf(zzczj zzczjVar, String str, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzczjVar;
        this.zzc = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzczf(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzczf) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objZzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            objZzb = ((Result) obj).getZza();
        } else {
            zzczj zzczjVar = this.zzb;
            String str = this.zzc;
            this.zza = 1;
            objZzb = zzczjVar.zzb(str, this);
            if (objZzb == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        String str2 = this.zzc;
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzb);
        if (objM4798errorOrNullimpl == null) {
            String str3 = zzczj.zzi;
            if (Log.isLoggable(str3, 4)) {
                Iterator<String> it = StringsKt.chunked("Successfully handled the trigger_detach_prepare request and detached from the watch: ".concat(String.valueOf(str2)), 4064 - str3.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str3, it.next());
                }
            }
        } else {
            Exception exc = (Exception) objM4798errorOrNullimpl;
            String str4 = zzczj.zzi;
            if (Log.isLoggable(str4, 6)) {
                Iterator<String> it2 = StringsKt.chunked("Failed to handle trigger_detach_prepare request from ".concat(String.valueOf(str2)), 4064 - str4.length()).iterator();
                while (it2.hasNext()) {
                    Log.e(str4, it2.next(), exc);
                }
            }
        }
        return Unit.INSTANCE;
    }
}
