package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzggq extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzggv zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzakd zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzggq(zzggv zzggvVar, String str, zzakd zzakdVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzggvVar;
        this.zzc = str;
        this.zzd = zzakdVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzggq(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzggq) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzggv zzggvVar = this.zzb;
            String str = this.zzc;
            zzakd zzakdVar = this.zzd;
            zzhrv zzhrvVar = zzggvVar.zzj;
            zzhrs zzhrsVar = new zzhrs(str, zzakdVar);
            this.zza = 1;
            obj = zzhrvVar.zzb(zzhrsVar, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue != 1) {
            zzggv zzggvVar2 = this.zzb;
            zzakd zzakdVar2 = this.zzd;
            String str2 = this.zzc;
            String[] strArr = zzggvVar2.zzl;
            if (Log.isLoggable(strArr[0], 5)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                StringBuilder sb = new StringBuilder(String.valueOf(zzakdVar2).length() + 30 + str2.length() + 9 + String.valueOf(iIntValue).length() + 24);
                sb.append("Recording status ");
                sb.append(zzakdVar2);
                sb.append(" for address ");
                sb.append(str2);
                sb.append(" changed ");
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
            zzakd zzakdVar3 = this.zzd;
            String str5 = this.zzc;
            String[] strArr2 = zzggvVar3.zzl;
            if (Log.isLoggable(strArr2[0], zzbne.zza() ? 3 : 4)) {
                int length2 = (4063 - strArr2[1].length()) - strArr2[0].length();
                StringBuilder sb3 = new StringBuilder(String.valueOf(zzakdVar3).length() + 30 + str5.length() + 15);
                sb3.append("Recording status ");
                sb3.append(zzakdVar3);
                sb3.append(" for address ");
                sb3.append(str5);
                sb3.append(" changed 1 rows");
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
