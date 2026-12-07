package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.MessageClient;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzelu extends SuspendLambda implements Function2 {
    final /* synthetic */ zzelx zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzabb zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzelu(zzelx zzelxVar, String str, zzabb zzabbVar, Continuation continuation) {
        super(2, continuation);
        this.zza = zzelxVar;
        this.zzb = str;
        this.zzc = zzabbVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzelu(this.zza, this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzelu) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            MessageClient messageClient = this.zza.zzd;
            String str = this.zzb;
            String strZza = zzaav.zzf.zza();
            zzabb zzabbVar = this.zzc;
            messageClient.sendMessage(str, strZza, zzabbVar.zzah());
            String str2 = zzelx.zzh;
            if (Log.isLoggable(str2, 4)) {
                boolean zZza = zzabbVar.zza();
                StringBuilder sb = new StringBuilder(String.valueOf(zZza).length() + 33);
                sb.append("Permission update response sent: ");
                sb.append(zZza);
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str2, it.next());
                }
            }
        } catch (Exception e) {
            String str3 = zzelx.zzh;
            if (Log.isLoggable(str3, 6)) {
                Iterator<String> it2 = StringsKt.chunked("Exception while sending permission update", 4064 - str3.length()).iterator();
                while (it2.hasNext()) {
                    Log.e(str3, it2.next(), e);
                }
            }
        }
        return Unit.INSTANCE;
    }
}
