package com.google.android.libraries.wear.companion.watch.impl;

import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzbiy;
import com.google.android.gms.internal.wear_companion.zzbpe;
import com.google.android.gms.internal.wear_companion.zzcpw;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.watch.ConnectionState;
import com.google.android.libraries.wear.companion.watch.NetworkConnectionType;
import com.oplus.aiunit.vision.nkm;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes4.dex */
final class zzcj extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzcp zzb;
    final /* synthetic */ zzbpe zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcj(zzcp zzcpVar, zzbpe zzbpeVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzcpVar;
        this.zzc = zzbpeVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzcj(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcj) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        NetworkConnectionType networkConnectionType;
        Object objZzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
        } catch (Exception e) {
            String[] strArr = this.zzb.zzP;
            if (Log.isLoggable(strArr[0], 6)) {
                for (String str : StringsKt.chunked("Failure while trying to load NetworkConnectionType", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.e(strArr[0], sb.toString(), e);
                }
            }
            networkConnectionType = NetworkConnectionType.UNKNOWN;
        }
        if (this.zza == 0) {
            ResultKt.throwOnFailure(obj);
            zzcp zzcpVar = this.zzb;
            ConnectionState connectionState = (ConnectionState) zzcpVar.zzV.zza();
            if (connectionState == null) {
                connectionState = ConnectionState.DISCONNECTED;
            }
            int i = zzci.zza[connectionState.ordinal()];
            if (i == 1) {
                networkConnectionType = NetworkConnectionType.NOT_CONNECTED;
            } else if (i == 2) {
                networkConnectionType = NetworkConnectionType.BLUETOOTH;
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                if (zzcpw.zza(zzcpVar.zzn, 231912000L)) {
                    nkm<Boolean> nkmVarIsNodeActiveNetworkMetered = zzcpVar.zzf.isNodeActiveNetworkMetered(zzcpVar.getPeerId());
                    Intrinsics.checkNotNullExpressionValue(nkmVarIsNodeActiveNetworkMetered, "isNodeActiveNetworkMetered(...)");
                    this.zza = 1;
                    objZzc = zzbiy.zzc(nkmVarIsNodeActiveNetworkMetered, this);
                    if (objZzc == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    String[] strArr2 = zzcpVar.zzP;
                    if (Log.isLoggable(strArr2[0], 5)) {
                        for (String str3 : StringsKt.chunked("GMS too old for isNodeActiveNetworkMetered", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                            String str4 = strArr2[1];
                            StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                            sb2.append(str4);
                            sb2.append(" ");
                            sb2.append(str3);
                            Log.w(strArr2[0], sb2.toString());
                        }
                    }
                    networkConnectionType = NetworkConnectionType.UNSUPPORTED_API;
                }
            }
            this.zzc.zzb(networkConnectionType);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        objZzc = ((Result) obj).getZza();
        if (objZzc == null) {
            objZzc = Result.INSTANCE.createFailure(new IllegalStateException("Received a null result when a value was required."));
        }
        zzcp zzcpVar2 = this.zzb;
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzc);
        if (objM4798errorOrNullimpl == null) {
            networkConnectionType = ((Boolean) objZzc).booleanValue() ? NetworkConnectionType.LTE : NetworkConnectionType.WIFI;
        } else {
            Exception exc = (Exception) objM4798errorOrNullimpl;
            String[] strArr3 = zzcpVar2.zzP;
            if (Log.isLoggable(strArr3[0], 6)) {
                for (String str5 : StringsKt.chunked("isNodeActiveNetworkMetered failure", (4063 - strArr3[1].length()) - strArr3[0].length())) {
                    String str6 = strArr3[1];
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                    sb3.append(str6);
                    sb3.append(" ");
                    sb3.append(str5);
                    Log.e(strArr3[0], sb3.toString(), exc);
                }
            }
            networkConnectionType = NetworkConnectionType.UNKNOWN;
        }
        this.zzc.zzb(networkConnectionType);
        return Unit.INSTANCE;
    }
}
