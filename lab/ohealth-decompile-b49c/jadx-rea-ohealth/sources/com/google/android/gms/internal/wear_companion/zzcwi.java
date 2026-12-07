package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.ConsentClient;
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
final class zzcwi extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzcwm zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcwi(zzcwm zzcwmVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzcwmVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzcwi(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcwi) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
            String str = zzcwn.zza;
            if (Log.isLoggable(str, 4)) {
                Iterator<String> it = StringsKt.chunked("Start listening to consent change", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
            zzcwm zzcwmVar = this.zzb;
            zzcwp zzcwpVar = zzcwmVar.zzd;
            ConsentClient.OnConsentChangedListener onConsentChangedListener = zzcwmVar.zzl;
            this.zza = 1;
            objZzc = zzcwpVar.zzc(onConsentChangedListener, this);
            if (objZzc == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzc);
        if (objM4798errorOrNullimpl != null) {
            Exception exc = (Exception) objM4798errorOrNullimpl;
            String str2 = zzcwn.zza;
            if (Log.isLoggable(str2, 6)) {
                Iterator<String> it2 = StringsKt.chunked("Exception while registering consent listener", 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.e(str2, it2.next(), exc);
                }
            }
        }
        return Unit.INSTANCE;
    }
}
