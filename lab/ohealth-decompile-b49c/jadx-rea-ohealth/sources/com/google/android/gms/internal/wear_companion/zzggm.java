package com.google.android.gms.internal.wear_companion;

import android.util.Log;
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
final class zzggm extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzggv zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzake zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzggm(zzggv zzggvVar, String str, zzake zzakeVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzggvVar;
        this.zzc = str;
        this.zzd = zzakeVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzggm(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzggm) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzggv zzggvVar = this.zzb;
            String str = this.zzc;
            zzake zzakeVar = this.zzd;
            zzhrv zzhrvVar = zzggvVar.zzj;
            zzakd zzakdVarZza = zzakeVar.zza();
            Intrinsics.checkNotNullExpressionValue(zzakdVarZza, "getState(...)");
            zzhrr zzhrrVar = new zzhrr(str, zzakdVarZza);
            this.zza = 1;
            obj = zzhrvVar.zzc(zzhrrVar, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue != 1) {
            zzggv zzggvVar2 = this.zzb;
            String str2 = this.zzc;
            zzake zzakeVar2 = this.zzd;
            String[] strArr = zzggvVar2.zzl;
            if (Log.isLoggable(strArr[0], 5)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                zzakd zzakdVarZza2 = zzakeVar2.zza();
                StringBuilder sb = new StringBuilder(str2.length() + 37 + String.valueOf(zzakdVarZza2).length() + 10 + String.valueOf(iIntValue).length() + 24);
                sb.append("Updated last received status for ");
                sb.append(str2);
                sb.append(" to ");
                sb.append(zzakdVarZza2);
                sb.append(", changed ");
                sb.append(iIntValue);
                sb.append(" rows - we expect 1 here");
                for (String str3 : StringsKt.chunked(sb.toString(), length)) {
                    String str4 = strArr[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb2.append(str4);
                    sb2.append(" ");
                    sb2.append(str3);
                    Log.w(strArr[0], sb2.toString());
                }
            }
        } else {
            zzggv zzggvVar3 = this.zzb;
            String str5 = this.zzc;
            zzake zzakeVar3 = this.zzd;
            String[] strArr2 = zzggvVar3.zzl;
            if (Log.isLoggable(strArr2[0], zzbne.zza() ? 3 : 4)) {
                int length2 = (4063 - strArr2[1].length()) - strArr2[0].length();
                zzakd zzakdVarZza3 = zzakeVar3.zza();
                StringBuilder sb3 = new StringBuilder(str5.length() + 37 + String.valueOf(zzakdVarZza3).length() + 16);
                sb3.append("Updated last received status for ");
                sb3.append(str5);
                sb3.append(" to ");
                sb3.append(zzakdVarZza3);
                sb3.append(", changed 1 rows");
                for (String str6 : StringsKt.chunked(sb3.toString(), length2)) {
                    String str7 = strArr2[1];
                    StringBuilder sb4 = new StringBuilder(String.valueOf(str7).length() + 1 + String.valueOf(str6).length());
                    sb4.append(str7);
                    sb4.append(" ");
                    sb4.append(str6);
                    Log.d(strArr2[0], sb4.toString());
                }
            }
        }
        return Unit.INSTANCE;
    }
}
