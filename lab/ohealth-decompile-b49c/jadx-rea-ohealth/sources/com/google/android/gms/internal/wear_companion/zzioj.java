package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.protogen.manager.SettingResult;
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

/* loaded from: classes3.dex */
final class zzioj extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ Object zzb;
    final /* synthetic */ zziok zzc;
    final /* synthetic */ String zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzioj(Object obj, zziok zziokVar, String str, Continuation continuation) {
        super(2, continuation);
        this.zzb = obj;
        this.zzc = zziokVar;
        this.zzd = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzioj(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzioj) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objZza;
        SettingResult settingResultAbsent;
        com.google.android.libraries.wear.protogen.manager.zze zzeVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            objZza = ((Result) obj).getZza();
        } else {
            if (this.zzb == null) {
                settingResultAbsent = SettingResult.INSTANCE.absent();
                this.zzc.zzh.zzb(settingResultAbsent);
                return Unit.INSTANCE;
            }
            zzblv zzblvVar = this.zzc.zzd;
            this.zza = 1;
            objZza = zzblvVar.zza(this);
            if (objZza == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        String str = this.zzd;
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZza);
        if (objM4798errorOrNullimpl == null) {
            zzeVar = Intrinsics.areEqual(str, (String) objZza) ? com.google.android.libraries.wear.protogen.manager.zze.zzb : com.google.android.libraries.wear.protogen.manager.zze.zzc;
        } else {
            Exception exc = (Exception) objM4798errorOrNullimpl;
            String str2 = zziok.zzj;
            if (Log.isLoggable(str2, 5)) {
                Iterator<String> it = StringsKt.chunked("Failed to get local node", 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str2, it.next(), exc);
                }
            }
            zzeVar = com.google.android.libraries.wear.protogen.manager.zze.zza;
        }
        settingResultAbsent = zzeVar.zza(this.zzb);
        this.zzc.zzh.zzb(settingResultAbsent);
        return Unit.INSTANCE;
    }
}
