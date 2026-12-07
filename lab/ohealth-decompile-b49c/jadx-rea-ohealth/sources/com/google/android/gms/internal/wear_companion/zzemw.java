package com.google.android.gms.internal.wear_companion;

import android.media.MediaRouter2;
import com.oplus.aiunit.vision.qcr;
import com.oplus.aiunit.vision.wf5;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
final class zzemw extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzc = 0;
    int zza;
    final /* synthetic */ zzenb zzb;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzemw(zzenb zzenbVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzenbVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzemw zzemwVar = new zzemw(this.zzb, continuation);
        zzemwVar.zzd = obj;
        return zzemwVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzemw) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            ProducerScope producerScope = (ProducerScope) this.zzd;
            final zzenb zzenbVar = this.zzb;
            final zzemv zzemvVar = new zzemv(producerScope, zzenbVar);
            zzenbVar.zzo(wf5.a(zzemvVar));
            MediaRouter2.ScanRequest scanRequestBuild = qcr.a().setScreenOffScan(true).build();
            Intrinsics.checkNotNullExpressionValue(scanRequestBuild, "build(...)");
            final MediaRouter2.ScanToken scanTokenZzm = zzenbVar.zzm(scanRequestBuild);
            Function0 function0 = new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzemu
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    zzenb zzenbVar2 = zzenbVar;
                    zzenbVar2.zzn(scanTokenZzm);
                    zzenbVar2.zzp(wf5.a(zzemvVar));
                    return Unit.INSTANCE;
                }
            };
            this.zza = 1;
            if (ProduceKt.awaitClose(producerScope, function0, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
