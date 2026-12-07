package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.MessageOptions;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzhrf extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzhri zzb;
    final /* synthetic */ zzals zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhrf(zzhri zzhriVar, zzals zzalsVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzhriVar;
        this.zzc = zzalsVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzhrf(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhrf) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzhri zzhriVar = this.zzb;
            zzbla zzblaVar = zzhriVar.zzc;
            String peerId = zzhriVar.zzd.zzaq().getPeerId();
            String strZza = zzalm.zzb.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
            byte[] bArrZzah = this.zzc.zzah();
            Intrinsics.checkNotNullExpressionValue(bArrZzah, "toByteArray(...)");
            MessageOptions messageOptions = new MessageOptions(1);
            this.zza = 1;
            obj = zzblaVar.zzc(peerId, strZza, bArrZzah, messageOptions, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
