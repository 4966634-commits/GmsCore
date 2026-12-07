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
final class zzikx extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zziky zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzrk zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzikx(zziky zzikyVar, String str, zzrk zzrkVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzikyVar;
        this.zzc = str;
        this.zzd = zzrkVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzikx zzikxVar = new zzikx(this.zzb, this.zzc, this.zzd, continuation);
        zzikxVar.zze = obj;
        return zzikxVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzikx) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.zze;
            zziky zzikyVar = this.zzb;
            String str = this.zzc;
            String[] strArr = zzikyVar.zzf;
            if (Log.isLoggable(strArr[0], 4)) {
                for (String str2 : StringsKt.chunked("Fetching data item ".concat(String.valueOf(str)), (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str3 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                    sb.append(str3);
                    sb.append(" ");
                    sb.append(str2);
                    Log.i(strArr[0], sb.toString());
                }
            }
            zzbjd zzbjdVar = zzikyVar.zzb;
            if (zzbjdVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataClientReader");
                zzbjdVar = null;
            }
            String str4 = zzikyVar.zze;
            this.zze = coroutineScope;
            this.zza = 1;
            obj = zzbjdVar.zzf(str4, str, this);
            if (obj != coroutine_suspended) {
            }
        }
        if (i != 1) {
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        coroutineScope = (CoroutineScope) this.zze;
        ResultKt.throwOnFailure(obj);
        zzikw zzikwVar = new zzikw(this.zzb, coroutineScope, this.zzd, this.zzc, null);
        this.zze = null;
        this.zza = 2;
        Object objZzf = ((zzbja) obj).zzf(zzikwVar, this);
        return objZzf == coroutine_suspended ? coroutine_suspended : objZzf;
    }
}
