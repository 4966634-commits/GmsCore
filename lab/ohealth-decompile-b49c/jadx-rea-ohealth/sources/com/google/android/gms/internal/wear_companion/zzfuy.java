package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.io.IOException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* loaded from: classes3.dex */
final class zzfuy extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzfva zzb;
    final /* synthetic */ CoroutineExceptionHandler zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfuy(zzfva zzfvaVar, CoroutineExceptionHandler coroutineExceptionHandler, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzfvaVar;
        this.zzc = coroutineExceptionHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzfuy zzfuyVar = new zzfuy(this.zzb, this.zzc, continuation);
        zzfuyVar.zzd = obj;
        return zzfuyVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfuy) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0065, code lost:
    
        if (r1.join(r11) == r0) goto L30;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws IOException {
        Job job;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.zzd;
            zzfva zzfvaVar = this.zzb;
            CoroutineDispatcher coroutineDispatcherZza = zzfvaVar.zzb.zza();
            CoroutineExceptionHandler coroutineExceptionHandler = this.zzc;
            Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope, coroutineDispatcherZza.plus(coroutineExceptionHandler), null, new zzfuw(zzfvaVar, null), 2, null);
            Job jobLaunch$default2 = BuildersKt__Builders_commonKt.launch$default(coroutineScope, zzfvaVar.zzb.zza().plus(coroutineExceptionHandler), null, new zzfux(zzfvaVar, null), 2, null);
            this.zzd = jobLaunch$default2;
            this.zza = 1;
            if (jobLaunch$default.join(this) != coroutine_suspended) {
                job = jobLaunch$default2;
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            ResultKt.throwOnFailure(obj);
            zzfva zzfvaVar2 = this.zzb;
            String[] strArr = zzfvaVar2.zzg;
            if (Log.isLoggable(strArr[0], 4)) {
                for (String str : StringsKt.chunked("Bluetooth connection finishing", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.i(strArr[0], sb.toString());
                }
            }
            try {
                zzfvaVar2.zza.close();
            } catch (IOException e) {
                String[] strArr2 = this.zzb.zzg;
                if (Log.isLoggable(strArr2[0], 5)) {
                    for (String str3 : StringsKt.chunked("Failed to close bluetooth socket", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                        String str4 = strArr2[1];
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                        sb2.append(str4);
                        sb2.append(" ");
                        sb2.append(str3);
                        Log.w(strArr2[0], sb2.toString(), e);
                    }
                }
            }
            return Unit.INSTANCE;
        }
        job = (Job) this.zzd;
        ResultKt.throwOnFailure(obj);
        this.zzd = null;
        this.zza = 2;
    }
}
