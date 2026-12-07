package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.phoneswitching.PhoneSwitchingDataSyncError;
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

/* loaded from: classes3.dex */
final class zzfqj extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzfrd zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzbpe zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfqj(zzfrd zzfrdVar, String str, zzbpe zzbpeVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzfrdVar;
        this.zzc = str;
        this.zzd = zzbpeVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzfqj(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfqj) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objZza;
        PhoneSwitchingDataSyncError phoneSwitchingDataSyncError;
        Object objCreateFailure;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            objZza = ((Result) obj).getZza();
        } else {
            zzcyr zzcyrVar = this.zzb.zzk;
            if (zzcyrVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataSyncCompletionManager");
                zzcyrVar = null;
            }
            String str = this.zzc;
            this.zza = 1;
            objZza = zzcyrVar.zza(str, this);
            if (objZza == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZza);
        if (objM4798errorOrNullimpl == null) {
            objCreateFailure = Unit.INSTANCE;
        } else {
            Result.Companion companion = Result.INSTANCE;
            int i2 = zzfqe.zzc[((zzcyq) objM4798errorOrNullimpl).ordinal()];
            if (i2 == 1) {
                phoneSwitchingDataSyncError = PhoneSwitchingDataSyncError.TIMEOUT;
            } else if (i2 == 2) {
                phoneSwitchingDataSyncError = PhoneSwitchingDataSyncError.TARGET_NODE_NOT_CONNECTED;
            } else if (i2 == 3) {
                phoneSwitchingDataSyncError = PhoneSwitchingDataSyncError.INVALID_TARGET_NODE;
            } else {
                if (i2 != 4 && i2 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                phoneSwitchingDataSyncError = PhoneSwitchingDataSyncError.UNKNOWN;
            }
            objCreateFailure = companion.createFailure(phoneSwitchingDataSyncError);
        }
        String[] strArr = this.zzb.zzq;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str2 : StringsKt.chunked("Data item sync result: ".concat(Result.m4810toStringimpl(objCreateFailure)), (4063 - strArr[1].length()) - strArr[0].length())) {
                String str3 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                sb.append(str3);
                sb.append(" ");
                sb.append(str2);
                Log.i(strArr[0], sb.toString());
            }
        }
        this.zzd.zzb(Result.m4794boximpl(objCreateFailure));
        return Unit.INSTANCE;
    }
}
