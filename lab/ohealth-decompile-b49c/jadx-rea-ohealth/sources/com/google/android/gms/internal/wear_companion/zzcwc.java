package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.consent.ConsentInfo;
import java.util.Iterator;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzcwc extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzcwm zzb;
    final /* synthetic */ zzbpe zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcwc(zzcwm zzcwmVar, zzbpe zzbpeVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzcwmVar;
        this.zzc = zzbpeVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzcwc(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcwc) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        if (r10 == r0) goto L23;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzcwc zzcwcVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzcwm zzcwmVar = this.zzb;
            this.zza = 1;
            zzcwcVar = this;
            if (zzcwmVar.zzt(null, true, zzcwcVar) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        zzcwcVar = this;
        if (i == 1) {
        }
        ConsentInfo consentInfo = (ConsentInfo) obj;
        String str = zzcwn.zza;
        if (Log.isLoggable(str, 4)) {
            new StringBuilder(String.valueOf(consentInfo).length() + 30);
            Objects.toString(consentInfo);
            Iterator<String> it = StringsKt.chunked("Result from privacy settings: ".concat(String.valueOf(consentInfo)), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        if (consentInfo != null) {
            zzcwcVar.zzc.zzb(Result.m4794boximpl(consentInfo));
            return Unit.INSTANCE;
        }
        zzbpe zzbpeVar = zzcwcVar.zzc;
        Result.Companion companion = Result.INSTANCE;
        Unit unit = Unit.INSTANCE;
        zzbpeVar.zzb(Result.m4794boximpl(companion.createFailure(unit)));
        return unit;
        zzcwm zzcwmVar2 = zzcwcVar.zzb;
        zzcwcVar.zza = 2;
        obj = zzcwmVar2.zzv(zzcwcVar);
    }
}
