package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.proxy.service.WearProxyService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzfwg extends SuspendLambda implements Function2 {
    /* synthetic */ Object zza;
    final /* synthetic */ zzfwh zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfwg(zzfwh zzfwhVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzfwhVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzfwg zzfwgVar = new zzfwg(this.zzb, continuation);
        zzfwgVar.zza = obj;
        return zzfwgVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfwg) create((zzgpt) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        zzgpt zzgptVar = (zzgpt) this.zza;
        zzgpt zzgptVar2 = zzgpt.zza;
        String[] strArr = zzfwh.zzd;
        boolean zIsLoggable = Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4);
        boolean z = zzgptVar == zzgptVar2;
        if (zIsLoggable) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            StringBuilder sb = new StringBuilder(String.valueOf(z).length() + 30);
            sb.append("Setup status changed, active: ");
            sb.append(z);
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.d(strArr[0], sb2.toString());
            }
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(WearProxyService.zza.zzb(this.zzb.zzb, z));
        if (objM4798errorOrNullimpl != null) {
            String[] strArr2 = zzfwh.zzd;
            if (Log.isLoggable(strArr2[0], 5)) {
                for (String str3 : StringsKt.chunked("Failed to update proxy service state!", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                    String str4 = strArr2[1];
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb3.append(str4);
                    sb3.append(" ");
                    sb3.append(str3);
                    Log.w(strArr2[0], sb3.toString());
                }
            }
        }
        return Unit.INSTANCE;
    }
}
