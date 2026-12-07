package com.google.android.libraries.wear.companion.watch.impl;

import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzbiy;
import com.google.android.gms.internal.wear_companion.zzbne;
import com.google.android.gms.internal.wear_companion.zzbpe;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.oplus.aiunit.vision.nkm;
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
final class zzce extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzcp zzb;
    final /* synthetic */ zzbpe zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzce(zzcp zzcpVar, zzbpe zzbpeVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzcpVar;
        this.zzc = zzbpeVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzce(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzce) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x01ee, code lost:
    
        if (r1.zzI(r14) == r0) goto L44;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objZzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            if (i == 1) {
                objZzb = ((Result) obj).getZza();
            }
            return Unit.INSTANCE;
        }
        zzcp zzcpVar = this.zzb;
        String[] strArr = zzcpVar.zzP;
        String str = strArr[0];
        if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            String strZza = zzcpVar.zza();
            StringBuilder sb = new StringBuilder(String.valueOf(strZza).length() + 30);
            sb.append("enable connection for ");
            sb.append(strZza);
            sb.append(" started");
            for (String str2 : StringsKt.chunked(sb.toString(), length)) {
                String str3 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                sb2.append(str3);
                sb2.append(" ");
                sb2.append(str2);
                Log.d(strArr[0], sb2.toString());
            }
        }
        nkm<Void> nkmVarEnableConnection = zzcpVar.zzg.enableConnection(zzcpVar.zza());
        Intrinsics.checkNotNullExpressionValue(nkmVarEnableConnection, "enableConnection(...)");
        this.zza = 1;
        objZzb = zzbiy.zzb(nkmVarEnableConnection, this);
        if (objZzb != coroutine_suspended) {
        }
        return coroutine_suspended;
        zzcp zzcpVar2 = this.zzb;
        zzbpe zzbpeVar = this.zzc;
        if (Result.m4803isSuccessimpl(objZzb)) {
            String[] strArr2 = zzcpVar2.zzP;
            String str4 = strArr2[0];
            if (zzbne.zza() ? Log.isLoggable(str4, 3) : Log.isLoggable(str4, 4)) {
                int length2 = (4063 - strArr2[1].length()) - strArr2[0].length();
                String strZza2 = zzcpVar2.zza();
                StringBuilder sb3 = new StringBuilder(String.valueOf(strZza2).length() + 32);
                sb3.append("enable connection for ");
                sb3.append(strZza2);
                sb3.append(" succeeded");
                for (String str5 : StringsKt.chunked(sb3.toString(), length2)) {
                    String str6 = strArr2[1];
                    StringBuilder sb4 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                    sb4.append(str6);
                    sb4.append(" ");
                    sb4.append(str5);
                    Log.d(strArr2[0], sb4.toString());
                }
            }
            zzbpeVar.zzb(SuccessOrFailure.SUCCESS);
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzb);
        if (objM4798errorOrNullimpl != null) {
            Exception exc = (Exception) objM4798errorOrNullimpl;
            String[] strArr3 = zzcpVar2.zzP;
            if (Log.isLoggable(strArr3[0], 5)) {
                int length3 = (4063 - strArr3[1].length()) - strArr3[0].length();
                String strZza3 = zzcpVar2.zza();
                StringBuilder sb5 = new StringBuilder(String.valueOf(strZza3).length() + 29);
                sb5.append("enable connection for ");
                sb5.append(strZza3);
                sb5.append(" failed");
                for (String str7 : StringsKt.chunked(sb5.toString(), length3)) {
                    String str8 = strArr3[1];
                    StringBuilder sb6 = new StringBuilder(String.valueOf(str8).length() + 1 + String.valueOf(str7).length());
                    sb6.append(str8);
                    sb6.append(" ");
                    sb6.append(str7);
                    Log.w(strArr3[0], sb6.toString(), exc);
                }
            }
            zzbpeVar.zzb(SuccessOrFailure.FAILURE);
        }
        this.zza = 2;
    }
}
