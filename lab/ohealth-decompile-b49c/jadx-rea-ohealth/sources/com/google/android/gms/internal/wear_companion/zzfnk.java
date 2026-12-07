package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import com.oplus.aiunit.vision.nkm;
import java.util.Iterator;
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

/* loaded from: classes3.dex */
final class zzfnk extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzfnl zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfnk(zzfnl zzfnlVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzfnlVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzfnk(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfnk) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objZzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            objZzb = ((Result) obj).getZza();
        } else {
            nkm<Void> nkmVarSyncWifiCredentials = this.zzb.zzd.syncWifiCredentials();
            Intrinsics.checkNotNullExpressionValue(nkmVarSyncWifiCredentials, "syncWifiCredentials(...)");
            this.zza = 1;
            objZzb = zzbiy.zzb(nkmVarSyncWifiCredentials, this);
            if (objZzb == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        zzfnl zzfnlVar = this.zzb;
        if (Result.m4803isSuccessimpl(objZzb)) {
            zzfnlVar.zze.zzg("WIFI_SYNC_OPTED_IN", true);
            zzfnlVar.zzc().zzb(Boxing.boxBoolean(true));
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzb);
        if (objM4798errorOrNullimpl != null) {
            Exception exc = (Exception) objM4798errorOrNullimpl;
            String str = zzfnm.zza;
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it = StringsKt.chunked("Failed to sync Wifi credentials.", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str, it.next(), exc);
                }
            }
            zzfnlVar.zzc().zzb(Boxing.boxBoolean(false));
        }
        return Unit.INSTANCE;
    }
}
