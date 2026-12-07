package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.wificonnection.WifiAddingState;
import com.google.android.libraries.wear.companion.wificonnection.WifiNetworkInfo;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzimp extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzimv zzb;
    final /* synthetic */ WifiNetworkInfo zzc;
    final /* synthetic */ String zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzimp(zzimv zzimvVar, WifiNetworkInfo wifiNetworkInfo, String str, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzimvVar;
        this.zzc = wifiNetworkInfo;
        this.zzd = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzimp(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzimp) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
            this.zza = 1;
            obj = zzimvVar.zzv(wifiNetworkInfo, str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        zzimv zzimvVar2 = this.zzb;
        WifiAddingState wifiAddingState = (WifiAddingState) obj;
        synchronized (zzimvVar2.zzj) {
            try {
                if (wifiAddingState instanceof WifiAddingState.Added) {
                    zzimvVar2.zzk = true;
                }
                zzimvVar2.zzn.zzb(wifiAddingState);
            } catch (Throwable th) {
                throw th;
            }
        }
        return Unit.INSTANCE;
    }
}
