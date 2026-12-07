package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.time.Instant;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzggl extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzggv zzb;
    final /* synthetic */ long zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzggl(zzggv zzggvVar, long j, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzggvVar;
        this.zzc = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzggl(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzggl) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzggv zzggvVar = this.zzb;
            long j = this.zzc;
            this.zza = 1;
            obj = zzggvVar.zzy(j, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (((zzahq) obj) == null) {
            zzggv zzggvVar2 = this.zzb;
            String[] strArr = zzggvVar2.zzl;
            if (Log.isLoggable(strArr[0], 4)) {
                for (String str : StringsKt.chunked("[HB] Heartbeat flow did not receive a response", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.i(strArr[0], sb.toString());
                }
            }
            return new zzgfv(zzggvVar2.zzt);
        }
        zzggv zzggvVar3 = this.zzb;
        zzggvVar3.zzt = Instant.now().toEpochMilli();
        String[] strArr2 = zzggvVar3.zzl;
        if (!Log.isLoggable(strArr2[0], 4)) {
            return null;
        }
        int length = (4063 - strArr2[1].length()) - strArr2[0].length();
        long j2 = zzggvVar3.zzt;
        StringBuilder sb2 = new StringBuilder(String.valueOf(j2).length() + 43);
        sb2.append("[HB] Heartbeat flow received a response at ");
        sb2.append(j2);
        for (String str3 : StringsKt.chunked(sb2.toString(), length)) {
            String str4 = strArr2[1];
            StringBuilder sb3 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
            sb3.append(str4);
            sb3.append(" ");
            sb3.append(str3);
            Log.i(strArr2[0], sb3.toString());
        }
        return null;
    }
}
