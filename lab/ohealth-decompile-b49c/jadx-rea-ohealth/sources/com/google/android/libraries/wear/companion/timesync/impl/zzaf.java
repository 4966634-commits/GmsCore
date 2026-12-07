package com.google.android.libraries.wear.companion.timesync.impl;

import android.util.Log;
import com.google.android.clockwork.api.common.settings.zzbx;
import com.google.android.clockwork.api.common.settings.zzby;
import com.google.android.gms.internal.wear_companion.zzbji;
import com.google.android.gms.internal.wear_companion.zzbla;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import java.util.Iterator;
import java.util.TimeZone;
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
final class zzaf extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzag zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzaf(zzag zzagVar, String str, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzagVar;
        this.zzc = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzaf(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzaf) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objZzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            objZzb = obj;
        } else {
            String str = zzah.zza;
            if (Log.isLoggable(str, 4)) {
                Iterator<String> it = StringsKt.chunked("sendTimeZoneRpc", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
            zzbx zzbxVarZzb = zzby.zzb();
            zzk zzkVar = zzk.zza;
            TimeZone timeZone = TimeZone.getDefault();
            Intrinsics.checkNotNullExpressionValue(timeZone, "getDefault(...)");
            Intrinsics.checkNotNull(zzbxVarZzb);
            zzkVar.zza(timeZone, zzbxVarZzb);
            zzag zzagVar = this.zzb;
            String str2 = this.zzc;
            zzbla zzblaVar = zzagVar.zzb;
            byte[] bArrZza = zzbxVarZzb.zza().zza();
            Intrinsics.checkNotNullExpressionValue(bArrZza, "toByteArray(...)");
            zzbla.zzb(zzblaVar, str2, "/timezone/rpc", bArrZza, null, 8, null);
            zzbji zzbjiVar = zzagVar.zzc;
            byte[] bArrZza2 = zzbxVarZzb.zza().zza();
            Intrinsics.checkNotNullExpressionValue(bArrZza2, "toByteArray(...)");
            this.zza = 1;
            objZzb = zzbji.zzb(zzbjiVar, "/settings/com.google.android.clockwork.settings.SETTINGS/".concat(String.valueOf(str2)), bArrZza2, null, false, this, 12, null);
            if (objZzb == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (!((SuccessOrFailure) objZzb).isSuccess()) {
            String str3 = zzah.zza;
            if (Log.isLoggable(str3, 5)) {
                Iterator<String> it2 = StringsKt.chunked("Error sending timezone data item", 4064 - str3.length()).iterator();
                while (it2.hasNext()) {
                    Log.w(str3, it2.next());
                }
            }
        }
        return Unit.INSTANCE;
    }
}
