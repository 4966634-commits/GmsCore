package com.google.android.gms.internal.wear_companion;

import android.content.Intent;
import android.util.Log;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

/* loaded from: classes3.dex */
final class zzfyc extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzagc zzb;
    final /* synthetic */ zzfyd zzc;
    final /* synthetic */ String zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfyc(zzagc zzagcVar, zzfyd zzfydVar, String str, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzagcVar;
        this.zzc = zzfydVar;
        this.zzd = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzfyc(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfyc) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzfyb zzfybVar = new zzfyb(this.zzc, null);
            this.zza = 1;
            obj = TimeoutKt.withTimeoutOrNull(300000L, zzfybVar, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (((Unit) obj) != null) {
            String str = zzfyd.zzf;
            if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
                Iterator<String> it = StringsKt.chunked("handleRemoteIntentUri: screen is on or device unlocked within timeout duration", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str, it.next());
                }
            }
            zzagc zzagcVar = this.zzb;
            Intent intentZza = zzfxw.zza.zza(zzagcVar);
            zzfyd zzfydVar = this.zzc;
            boolean zZzg = zzfydVar.zzg(intentZza, zzagcVar.zzo(), false);
            String str2 = this.zzd;
            String strZzl = zzagcVar.zzl();
            Intrinsics.checkNotNullExpressionValue(strZzl, "getInvocationId(...)");
            zzfydVar.zzj(str2, zZzg, strZzl);
        } else {
            String str3 = zzfyd.zzf;
            if (Log.isLoggable(str3, 5)) {
                Iterator<String> it2 = StringsKt.chunked("Remote intent handling for URI timed out, phone was not unlocked", 4064 - str3.length()).iterator();
                while (it2.hasNext()) {
                    Log.w(str3, it2.next());
                }
            }
            zzfyd zzfydVar2 = this.zzc;
            String str4 = this.zzd;
            String strZzl2 = this.zzb.zzl();
            Intrinsics.checkNotNullExpressionValue(strZzl2, "getInvocationId(...)");
            zzfydVar2.zzj(str4, false, strZzl2);
        }
        return Unit.INSTANCE;
    }
}
