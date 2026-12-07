package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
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
final class zziln extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzilr zzb;
    final /* synthetic */ zzbpe zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zziln(zzilr zzilrVar, zzbpe zzbpeVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzilrVar;
        this.zzc = zzbpeVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zziln(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zziln) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
            zzrf zzrfVarZza = zzrk.zza();
            zzrfVarZza.zza(zzrj.zza());
            zzjjo zzjjoVarZzR = zzrfVarZza.zzR();
            Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
            zzily zzilyVar = this.zzb.zzl;
            String strZza = zzrb.zza.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
            this.zza = 1;
            objZza = zzilyVar.zza((zzrk) zzjjoVarZzR, strZza, this);
            if (objZza == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        zzilr zzilrVar = this.zzb;
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZza);
        if (objM4798errorOrNullimpl != null) {
            String[] strArr = zzilrVar.zzm;
            if (Log.isLoggable(strArr[0], 6)) {
                for (String str : StringsKt.chunked("Failed to fetch licenses index", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.e(strArr[0], sb.toString());
                }
            }
        }
        if (Result.m4803isSuccessimpl(objZza)) {
            zzbjb zzbjbVar = (zzbjb) objZza;
            String[] strArr2 = zzilrVar.zzm;
            if (Log.isLoggable(strArr2[0], 4)) {
                for (String str3 : StringsKt.chunked("Licenses index fetched", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                    String str4 = strArr2[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb2.append(str4);
                    sb2.append(" ");
                    sb2.append(str3);
                    Log.i(strArr2[0], sb2.toString());
                }
            }
            objZza = zzilrVar.zzq(zzbjbVar);
            if (objZza == null) {
                objZza = Result.INSTANCE.createFailure(Unit.INSTANCE);
            }
        }
        this.zzc.zzb(Result.m4794boximpl(objZza));
        return Unit.INSTANCE;
    }
}
