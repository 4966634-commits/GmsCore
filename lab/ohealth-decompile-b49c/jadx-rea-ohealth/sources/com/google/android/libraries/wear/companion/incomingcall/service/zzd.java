package com.google.android.libraries.wear.companion.incomingcall.service;

import android.content.Intent;
import android.util.Log;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes4.dex */
final class zzd extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ IncomingCallService zzb;
    final /* synthetic */ Intent zzc;
    final /* synthetic */ int zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzd(IncomingCallService incomingCallService, Intent intent, int i, Continuation continuation) {
        super(2, continuation);
        this.zzb = incomingCallService;
        this.zzc = intent;
        this.zzd = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzd(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzd) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0030, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(5000, r4) == r0) goto L21;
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
            IncomingCallService incomingCallService = this.zzb;
            Intent intent = this.zzc;
            zzf zzfVarZza = incomingCallService.zza();
            this.zza = 1;
            obj = zzfVarZza.zzb(intent, incomingCallService, this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            boolean zStopSelfResult = this.zzb.stopSelfResult(this.zzd);
            String str = zzh.zza;
            if (Log.isLoggable(str, 4)) {
                StringBuilder sb = new StringBuilder(String.valueOf(zStopSelfResult).length() + 17);
                sb.append("Stop Self Result ");
                sb.append(zStopSelfResult);
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
        }
        return Unit.INSTANCE;
        if (!((Boolean) obj).booleanValue()) {
            this.zza = 2;
        }
        return Unit.INSTANCE;
    }
}
