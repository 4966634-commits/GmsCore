package com.google.android.gms.internal.wear_companion;

import android.graphics.Bitmap;
import androidx.camera.video.AudioStats;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzdvg extends SuspendLambda implements Function2 {
    final /* synthetic */ Bitmap zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdvg(Bitmap bitmap, Continuation continuation) {
        super(2, continuation);
        this.zza = bitmap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzdvg(this.zza, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdvg) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        zzdtz zzdtzVar = zzdtz.zza;
        Bitmap bitmap = this.zza;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Integer numZza = zzdtzVar.zza(bitmap);
        if (numZza == null) {
            return null;
        }
        return Integer.valueOf(zzjra.zza().zza(new zzjrs(zzjrg.zzb(numZza.intValue()), true, AudioStats.AUDIO_AMPLITUDE_NONE)));
    }
}
