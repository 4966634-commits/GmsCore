package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.wificonnection.ConnectionError;
import com.google.android.libraries.wear.companion.wificonnection.WifiAddingState;
import com.google.android.libraries.wear.companion.wificonnection.WifiNetworkInfo;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

/* loaded from: classes3.dex */
final class zzimq extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzimv zzb;
    final /* synthetic */ WifiNetworkInfo zzc;
    final /* synthetic */ String zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzimq(zzimv zzimvVar, WifiNetworkInfo wifiNetworkInfo, String str, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzimvVar;
        this.zzc = wifiNetworkInfo;
        this.zzd = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzimq(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzimq) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzimv zzimvVar = this.zzb;
            WifiNetworkInfo wifiNetworkInfo = this.zzc;
            String str = this.zzd;
            long j = zzimv.zzr;
            zzimp zzimpVar = new zzimp(zzimvVar, wifiNetworkInfo, str, null);
            this.zza = 1;
            obj = TimeoutKt.m6363withTimeoutOrNullKLykuaI(j, zzimpVar, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (((Unit) obj) == null) {
            zzimv zzimvVar2 = this.zzb;
            synchronized (zzimvVar2.zzj) {
                try {
                    String[] strArr = zzimvVar2.zzi;
                    if (Log.isLoggable(strArr[0], 5)) {
                        for (String str2 : StringsKt.chunked("Timed out", (4063 - strArr[1].length()) - strArr[0].length())) {
                            String str3 = strArr[1];
                            Log.w(strArr[0], zzime.zza(String.valueOf(str3).length(), true, str2, " ", str3));
                        }
                    }
                    zzimvVar2.zzn.zzb(new WifiAddingState.Failure(ConnectionError.CONNECTION_TIME_OUT));
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
