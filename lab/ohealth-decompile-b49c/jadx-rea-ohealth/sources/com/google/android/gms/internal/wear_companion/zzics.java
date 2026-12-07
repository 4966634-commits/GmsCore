package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzics extends SuspendLambda implements Function2 {
    int zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ zzidf zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzics(zzidf zzidfVar, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzidfVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzics zzicsVar = new zzics(this.zzc, continuation);
        zzicsVar.zzb = obj;
        return zzicsVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzics) create((zzaqw) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x00ac, code lost:
    
        if (r12.zzb(r1, r11) == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00bb, code lost:
    
        if (r12.zzb(r1, r11) == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00bd, code lost:
    
        return r0;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzaqw zzaqwVar = (zzaqw) this.zzb;
            zzidf zzidfVar = this.zzc;
            String[] strArr = zzidfVar.zzj;
            if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
                for (String str : StringsKt.chunked("Received session end: ".concat(zzfrt.zza(zzaqwVar)), (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.d(strArr[0], sb.toString());
                }
            }
            zzidfVar.zzm.zzb(new zzibd(zzidh.zzb(zzaqwVar)));
            if (zzaqwVar == zzaqw.END_STATUS_ABORTED_MANUALLY || zzaqwVar == zzaqw.END_STATUS_COMMITTED) {
                zzidi zzidiVar = zzidfVar.zzf;
                zzibv zzibvVar = zzibv.zza;
                this.zza = 1;
            } else {
                zzidi zzidiVar2 = zzidfVar.zzf;
                zzibw zzibwVar = zzibw.zza;
                this.zza = 2;
            }
        }
        return Unit.INSTANCE;
    }
}
