package com.google.android.libraries.wear.companion.contacts.impl;

import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzcjl;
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

/* loaded from: classes4.dex */
final class zzbg extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzbj zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbg(zzbj zzbjVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzbjVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzbg(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbg) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objZza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            objZza = ((Result) obj).getZza();
        } else {
            zzbj zzbjVar = this.zzb;
            String str = zzbk.zza;
            zzbf zzbfVar = new zzbf(zzbjVar, null);
            this.zza = 1;
            objZza = zzcjl.zza(str, 1000L, 4000L, 2.0d, zzbfVar, this);
            if (objZza == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZza);
        if (objM4798errorOrNullimpl != null) {
            Exception exc = (Exception) objM4798errorOrNullimpl;
            String str2 = zzbk.zza;
            if (Log.isLoggable(str2, 5)) {
                Iterator<String> it = StringsKt.chunked("Could not add the companion handle sync high-res photo capability.", 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str2, it.next(), exc);
                }
            }
        }
        return Unit.INSTANCE;
    }
}
