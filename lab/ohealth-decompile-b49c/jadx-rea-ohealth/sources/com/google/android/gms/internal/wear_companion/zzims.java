package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.companion.wificonnection.WifiNetworkInfo;
import com.google.android.libraries.wear.companion.wificonnection.WifiSyncingState;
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
final class zzims extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzimv zzb;
    final /* synthetic */ WifiNetworkInfo zzc;
    final /* synthetic */ zzbpg zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzims(zzimv zzimvVar, WifiNetworkInfo wifiNetworkInfo, zzbpg zzbpgVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzimvVar;
        this.zzc = wifiNetworkInfo;
        this.zzd = zzbpgVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzims(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzims) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzimv zzimvVar = this.zzb;
            zzimx zzimxVar = zzimvVar.zzc;
            if (zzimxVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("wifiSyncGmsController");
                zzimxVar = null;
            }
            String str = zzimvVar.zzh;
            String ssid = this.zzc.getSsid();
            this.zza = 1;
            obj = zzimxVar.zzb(str, ssid, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (((SuccessOrFailure) obj).isSuccess()) {
            zzimv zzimvVar2 = this.zzb;
            WifiNetworkInfo wifiNetworkInfo = this.zzc;
            String[] strArr = zzimvVar2.zzi;
            if (Log.isLoggable(strArr[0], 4)) {
                for (String str2 : StringsKt.chunked("Wifi network synced: ".concat(String.valueOf(wifiNetworkInfo.getSsid())), (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str3 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                    sb.append(str3);
                    sb.append(" ");
                    sb.append(str2);
                    Log.i(strArr[0], sb.toString());
                }
            }
            synchronized (zzimvVar2.zzj) {
                zzimvVar2.zzk = true;
                Unit unit = Unit.INSTANCE;
            }
            zzbpj.zzb(this.zzb.zzd(), zzcon.zzc, null, 0L, 6, null);
            this.zzd.zzb(WifiSyncingState.Synced.INSTANCE);
        } else {
            zzimv zzimvVar3 = this.zzb;
            String[] strArr2 = zzimvVar3.zzi;
            if (Log.isLoggable(strArr2[0], 5)) {
                for (String str4 : StringsKt.chunked("Wifi syncing failed", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                    String str5 = strArr2[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                    sb2.append(str5);
                    sb2.append(" ");
                    sb2.append(str4);
                    Log.w(strArr2[0], sb2.toString());
                }
            }
            zzbpj.zzb(zzimvVar3.zzd(), zzcon.zzd, null, 0L, 6, null);
            this.zzd.zzb(WifiSyncingState.Failure.INSTANCE);
        }
        return Unit.INSTANCE;
    }
}
