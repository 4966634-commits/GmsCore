package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.accounts.GetAccountsError;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzbrf extends SuspendLambda implements Function2 {
    /* synthetic */ Object zza;
    final /* synthetic */ zzbrh zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbrf(zzbrh zzbrhVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzbrhVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzbrf zzbrfVar = new zzbrf(this.zzb, continuation);
        zzbrfVar.zza = obj;
        return zzbrfVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbrf) create((zzbjb) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        zzbjb zzbjbVar = (zzbjb) this.zza;
        if (zzbjbVar == null) {
            String[] strArr = zzbri.zzb;
            if (Log.isLoggable(strArr[0], 6)) {
                for (String str : StringsKt.chunked("Accounts data item not found", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.e(strArr[0], sb.toString());
                }
            }
            return Result.m4794boximpl(Result.INSTANCE.createFailure(GetAccountsError.UNKNOWN));
        }
        String[] strArr2 = zzbri.zzb;
        if (Log.isLoggable(strArr2[0], 4)) {
            int length = (4063 - strArr2[1].length()) - strArr2[0].length();
            new StringBuilder(zzbjbVar.toString().length() + 10);
            zzbjbVar.toString();
            for (String str3 : StringsKt.chunked("dataItem: ".concat(zzbjbVar.toString()), length)) {
                String str4 = strArr2[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb2.append(str4);
                sb2.append(" ");
                sb2.append(str3);
                Log.i(strArr2[0], sb2.toString());
            }
        }
        return Result.m4794boximpl(this.zzb.zzl(zzbjbVar, zzbri.zzb));
    }
}
