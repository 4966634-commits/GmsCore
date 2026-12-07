package com.google.android.libraries.wear.companion.watch.impl;

import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzbiy;
import com.google.android.gms.internal.wear_companion.zzbpe;
import com.google.android.gms.wearable.ConnectionConfiguration;
import com.google.android.libraries.wear.common.result.Result;
import com.oplus.aiunit.vision.nkm;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes4.dex */
final class zzcn extends SuspendLambda implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ zzbpe zzc;
    final /* synthetic */ zzcp zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcn(zzbpe zzbpeVar, zzcp zzcpVar, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzbpeVar;
        this.zzd = zzcpVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzcn(this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcn) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        zzbpe zzbpeVar;
        Object objCreateFailure;
        ConnectionConfiguration connectionConfiguration;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.zzb != 0) {
            zzbpeVar = (zzbpe) this.zza;
            ResultKt.throwOnFailure(obj);
            objCreateFailure = ((Result) obj).getZza();
        } else {
            ResultKt.throwOnFailure(obj);
            zzbpe zzbpeVar2 = this.zzc;
            nkm<ConnectionConfiguration[]> configs = this.zzd.zzg.getConfigs();
            Intrinsics.checkNotNullExpressionValue(configs, "getConfigs(...)");
            this.zza = zzbpeVar2;
            this.zzb = 1;
            Object objZzc = zzbiy.zzc(configs, this);
            if (objZzc == coroutine_suspended) {
                return coroutine_suspended;
            }
            zzbpeVar = zzbpeVar2;
            objCreateFailure = objZzc;
        }
        if (objCreateFailure == null) {
            objCreateFailure = Result.INSTANCE.createFailure(new IllegalStateException("Received a null result when a value was required."));
        }
        zzcp zzcpVar = this.zzd;
        if (Result.m4803isSuccessimpl(objCreateFailure)) {
            ConnectionConfiguration[] connectionConfigurationArr = (ConnectionConfiguration[]) objCreateFailure;
            int length = connectionConfigurationArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    connectionConfiguration = null;
                    break;
                }
                connectionConfiguration = connectionConfigurationArr[i];
                if (Intrinsics.areEqual(connectionConfiguration.getPeerNodeId(), zzcpVar.zzb)) {
                    break;
                }
                i++;
            }
            objCreateFailure = Boxing.boxBoolean(connectionConfiguration != null ? connectionConfiguration.isEnabled() : false);
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objCreateFailure);
        if (objM4798errorOrNullimpl != null) {
            Result.Companion companion = Result.INSTANCE;
            Exception exc = (Exception) objM4798errorOrNullimpl;
            String[] strArr = zzcpVar.zzP;
            if (Log.isLoggable(strArr[0], 5)) {
                for (String str : StringsKt.chunked("isConnectionEnabled: couldn't get connection configs", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.w(strArr[0], sb.toString(), exc);
                }
            }
            objCreateFailure = companion.createFailure(Unit.INSTANCE);
        }
        zzbpeVar.zzb(Result.m4794boximpl(objCreateFailure));
        return Unit.INSTANCE;
    }
}
