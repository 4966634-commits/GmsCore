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
final class zzemh extends SuspendLambda implements Function2 {
    final /* synthetic */ zzemi zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzaao zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzemh(zzemi zzemiVar, String str, zzaao zzaaoVar, Continuation continuation) {
        super(2, continuation);
        this.zza = zzemiVar;
        this.zzb = str;
        this.zzc = zzaaoVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzemh(this.zza, this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzemh) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            MessageClient messageClient = this.zza.zzc;
            String str = this.zzb;
            String strZza = zzaav.zzb.zza();
            zzaao zzaaoVar = this.zzc;
            messageClient.sendMessage(str, strZza, zzaaoVar.zzah());
            String str2 = zzemi.zze;
            if (Log.isLoggable(str2, 4)) {
                int iZza = zzaaoVar.zza().zza();
                StringBuilder sb = new StringBuilder(String.valueOf(iZza).length() + 13);
                sb.append("Routes sent: ");
                sb.append(iZza);
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str2, it.next());
                }
            }
        } catch (Exception e) {
            String str3 = zzemi.zze;
            if (Log.isLoggable(str3, 6)) {
                Iterator<String> it2 = StringsKt.chunked("Exception while sending route update", 4064 - str3.length()).iterator();
                while (it2.hasNext()) {
                    Log.e(str3, it2.next(), e);
                }
            }
        }
        return Unit.INSTANCE;
    }
}
