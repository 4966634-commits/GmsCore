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

/* loaded from: classes3.dex */
final class zzdjx extends SuspendLambda implements Function2 {
    final /* synthetic */ Watch zza;
    final /* synthetic */ zzdjy zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdjx(Watch watch, zzdjy zzdjyVar, Continuation continuation) {
        super(2, continuation);
        this.zza = watch;
        this.zzb = zzdjyVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzdjx(this.zza, this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdjx) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        String peerId = this.zza.getPeerId();
        String[] strArr = zzdjz.zza;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("Refresh push token for watch ".concat(String.valueOf(peerId)), (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        this.zzb.zzb.zzl(peerId, null);
        return Unit.INSTANCE;
    }
}
