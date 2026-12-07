package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.WearBackupClient;
import com.google.android.libraries.wear.common.result.Result;
import com.oplus.aiunit.vision.nkm;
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
final class zzcrj extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzcrn zzb;
    final /* synthetic */ WearBackupClient.RestoreCompletedListener zzc;
    final /* synthetic */ String zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcrj(zzcrn zzcrnVar, WearBackupClient.RestoreCompletedListener restoreCompletedListener, String str, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzcrnVar;
        this.zzc = restoreCompletedListener;
        this.zzd = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzcrj(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcrj) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objZzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            objZzc = ((Result) obj).getZza();
        } else {
            String str = this.zzd;
            String str2 = zzcro.zza;
            if (Log.isLoggable(str2, 4)) {
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 32);
                sb.append("[");
                sb.append(str);
                sb.append("] Unregister completed listener");
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str2, it.next());
                }
            }
            zzcrn zzcrnVar = this.zzb;
            nkm<Boolean> nkmVarUnregisterRestoreCompletedListener = zzcrnVar.zza.unregisterRestoreCompletedListener(this.zzc);
            Intrinsics.checkNotNullExpressionValue(nkmVarUnregisterRestoreCompletedListener, "unregisterRestoreCompletedListener(...)");
            this.zza = 1;
            objZzc = zzbiy.zzc(nkmVarUnregisterRestoreCompletedListener, this);
            if (objZzc == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        String str3 = this.zzd;
        if (Result.m4803isSuccessimpl(objZzc)) {
            String str4 = zzcro.zza;
            if (Log.isLoggable(str4, 4)) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 47);
                sb2.append("[");
                sb2.append(str3);
                sb2.append("] Successfully unregistered completed listener");
                Iterator<String> it2 = StringsKt.chunked(sb2.toString(), 4064 - str4.length()).iterator();
                while (it2.hasNext()) {
                    Log.i(str4, it2.next());
                }
            }
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzc);
        if (objM4798errorOrNullimpl != null) {
            Exception exc = (Exception) objM4798errorOrNullimpl;
            String str5 = zzcro.zza;
            if (Log.isLoggable(str5, 5)) {
                StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + 42);
                sb3.append("[");
                sb3.append(str3);
                sb3.append("] Could not unregister completed listener");
                Iterator<String> it3 = StringsKt.chunked(sb3.toString(), 4064 - str5.length()).iterator();
                while (it3.hasNext()) {
                    Log.w(str5, it3.next(), exc);
                }
            }
        }
        return Unit.INSTANCE;
    }
}
