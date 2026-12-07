package com.google.android.libraries.wear.companion.calling.service;

import android.bluetooth.BluetoothDevice;
import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzbne;
import com.google.android.gms.internal.wear_companion.zzced;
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

/* loaded from: classes4.dex */
final class zzh extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ BridgingInCallService zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ BluetoothDevice zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzh(BridgingInCallService bridgingInCallService, String str, BluetoothDevice bluetoothDevice, Continuation continuation) {
        super(2, continuation);
        this.zzb = bridgingInCallService;
        this.zzc = str;
        this.zzd = bluetoothDevice;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzh(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzh) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            BridgingInCallService bridgingInCallService = this.zzb;
            String str = this.zzc;
            Object objZzb = bridgingInCallService.zzf().zzb(str);
            if (true == (objZzb instanceof com.google.android.libraries.wear.common.result.zza)) {
                objZzb = null;
            }
            if (!(((zzced) objZzb) instanceof zzo)) {
                String str2 = zzj.zza;
                if (Log.isLoggable(str2, 5)) {
                    Iterator<String> it = StringsKt.chunked("This is not a telecom call, unable to route the audio to the watch.", 4064 - str2.length()).iterator();
                    while (it.hasNext()) {
                        Log.w(str2, it.next());
                    }
                }
                return Unit.INSTANCE;
            }
            Object objZzb2 = bridgingInCallService.zzf().zzb(str);
            Object obj2 = true != (objZzb2 instanceof com.google.android.libraries.wear.common.result.zza) ? objZzb2 : null;
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.calling.service.TelecomCall");
            zzo zzoVar = (zzo) obj2;
            if (zzoVar.zzm().zza() != 4) {
                String str3 = zzj.zza;
                if (zzbne.zza() ? Log.isLoggable(str3, 3) : Log.isLoggable(str3, 4)) {
                    Iterator<String> it2 = StringsKt.chunked("Waiting call to be active for routing audio to the watch", 4064 - str3.length()).iterator();
                    while (it2.hasNext()) {
                        Log.d(str3, it2.next());
                    }
                }
                this.zza = 1;
                if (bridgingInCallService.zzk(zzoVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        String str4 = zzj.zza;
        if (zzbne.zza() ? Log.isLoggable(str4, 3) : Log.isLoggable(str4, 4)) {
            Iterator<String> it3 = StringsKt.chunked("Call is active, routing audio to the watch", 4064 - str4.length()).iterator();
            while (it3.hasNext()) {
                Log.d(str4, it3.next());
            }
        }
        this.zzb.requestBluetoothAudio(this.zzd);
        return Unit.INSTANCE;
    }
}
