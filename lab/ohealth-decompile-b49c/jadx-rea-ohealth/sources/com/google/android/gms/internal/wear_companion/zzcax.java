package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;

/* loaded from: classes3.dex */
final class zzcax extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzcaz zzb;
    final /* synthetic */ Map zzc;
    final /* synthetic */ String zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcax(zzcaz zzcazVar, Map map, String str, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzcazVar;
        this.zzc = map;
        this.zzd = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzcax(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcax) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            try {
                if (this.zza != 0) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    ResultKt.throwOnFailure(obj);
                    long j = zzcaz.zzi;
                    zzcaw zzcawVar = new zzcaw(this.zzc, this.zzb, this.zzd, null);
                    this.zza = 1;
                    obj = TimeoutKt.m6363withTimeoutOrNullKLykuaI(j, zzcawVar, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } catch (TimeoutCancellationException e) {
                String[] strArr = zzcaz.zzh;
                if (Log.isLoggable(strArr[0], 6)) {
                    for (String str : StringsKt.chunked("Timeout while sending files", (4063 - strArr[1].length()) - strArr[0].length())) {
                        String str2 = strArr[1];
                        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                        sb.append(str2);
                        sb.append(" ");
                        sb.append(str);
                        Log.e(strArr[0], sb.toString(), e);
                    }
                }
            }
            this.zzb.zzg.set(Boxing.boxBoolean(false));
            return Unit.INSTANCE;
        } catch (Throwable th) {
            this.zzb.zzg.set(Boxing.boxBoolean(false));
            throw th;
        }
    }
}
