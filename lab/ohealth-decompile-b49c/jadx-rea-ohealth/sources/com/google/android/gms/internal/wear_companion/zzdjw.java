package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.watch.Watch;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;

/* loaded from: classes3.dex */
final class zzdjw extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ Watch zzb;
    final /* synthetic */ zzdjy zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdjw(Watch watch, zzdjy zzdjyVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = watch;
        this.zzc = zzdjyVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzdjw(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdjw) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            Watch watch = this.zzb;
            zzdjy zzdjyVar = this.zzc;
            String peerId = watch.getPeerId();
            String[] strArr = zzdjz.zza;
            if (Log.isLoggable(strArr[0], 4)) {
                for (String str : StringsKt.chunked("Check profile status for watch ".concat(String.valueOf(peerId)), (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.i(strArr[0], sb.toString());
                }
            }
            zzdks zzdksVar = zzdjyVar.zzb;
            Channel channelZza = zzdjyVar.zzf.zza();
            this.zza = 1;
            if (zzdks.zzi(zzdksVar, peerId, channelZza, null, null, null, null, this, 60, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
