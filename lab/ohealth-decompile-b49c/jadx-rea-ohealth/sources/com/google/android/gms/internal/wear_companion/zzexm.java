package com.google.android.gms.internal.wear_companion;

import android.service.notification.StatusBarNotification;
import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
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
final class zzexm extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzexn zzb;
    final /* synthetic */ StatusBarNotification zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzexm(zzexn zzexnVar, StatusBarNotification statusBarNotification, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzexnVar;
        this.zzc = statusBarNotification;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzexm(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzexm) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x00b1, code lost:
    
        if (r11.zzd(r9, r10) == r0) goto L30;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objZza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzblv zzblvVar = this.zzb.zzd;
            this.zza = 1;
            objZza = zzblvVar.zza(this);
            if (objZza != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            objZza = ((Result) obj).getZza();
        }
        zzexn zzexnVar = this.zzb;
        StatusBarNotification statusBarNotification = this.zzc;
        zzesr zzesrVar = zzexnVar.zze;
        String key = statusBarNotification.getKey();
        Intrinsics.checkNotNullExpressionValue(key, "getKey(...)");
        zzesrVar.zzg(key);
        zzesv zzesvVar = zzexnVar.zzh;
        String key2 = statusBarNotification.getKey();
        Intrinsics.checkNotNullExpressionValue(key2, "getKey(...)");
        zzesvVar.zzc(key2);
        return Unit.INSTANCE;
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZza);
        if (objM4798errorOrNullimpl != null) {
            Exception exc = (Exception) objM4798errorOrNullimpl;
            String str = zzexo.zza;
            if (Log.isLoggable(str, 6)) {
                Iterator<String> it = StringsKt.chunked("Node ID not available. Ignoring notification dismissed on phone.", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str, it.next(), exc);
                }
            }
            return Unit.INSTANCE;
        }
        StatusBarNotification statusBarNotification2 = this.zzc;
        String strZzb = zzfbd.zza.zzb((String) objZza, statusBarNotification2);
        zzbjh zzbjhVarZzd = zzbjh.zza.zza().zzd(strZzb);
        String str2 = zzexo.zza;
        if (Log.isLoggable(str2, 4)) {
            String key3 = statusBarNotification2.getKey();
            StringBuilder sb = new StringBuilder(String.valueOf(key3).length() + 53 + strZzb.length());
            sb.append("Notification ");
            sb.append(key3);
            sb.append(" dismissed on phone, deleting data item ");
            sb.append(strZzb);
            Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str2, it2.next());
            }
        }
        zzexn zzexnVar2 = this.zzb;
        zzciw.zzb(zzciw.zza, zzexnVar2.zza, zzezs.zzo, statusBarNotification2, null, null, 12, null);
        zzbji zzbjiVar = zzexnVar2.zzc;
        this.zza = 2;
    }
}
