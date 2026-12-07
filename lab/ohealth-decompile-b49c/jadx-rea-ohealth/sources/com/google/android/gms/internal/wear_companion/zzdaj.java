package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzdaj extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzdbb zzb;
    final /* synthetic */ zzbpe zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdaj(zzdbb zzdbbVar, zzbpe zzbpeVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzdbbVar;
        this.zzc = zzbpeVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzdaj(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdaj) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzdbb zzdbbVar = this.zzb;
            String str = zzdbbVar.zzj;
            this.zza = 1;
            obj = zzdbbVar.zzG(str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String[] strArr = this.zzb.zzl;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            StringBuilder sb = new StringBuilder(String.valueOf(zBooleanValue).length() + 31);
            sb.append("deviceMetricsSyncAvailability: ");
            sb.append(zBooleanValue);
            for (String str2 : StringsKt.chunked(sb.toString(), length)) {
                String str3 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                sb2.append(str3);
                sb2.append(" ");
                sb2.append(str2);
                Log.i(strArr[0], sb2.toString());
            }
        }
        this.zzc.zzb(Boxing.boxBoolean(zBooleanValue));
        return Unit.INSTANCE;
    }
}
