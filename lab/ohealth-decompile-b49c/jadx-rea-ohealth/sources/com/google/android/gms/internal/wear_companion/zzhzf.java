package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
final class zzhzf extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzc = 0;
    int zza;
    final /* synthetic */ zzhzg zzb;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhzf(zzhzg zzhzgVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzhzgVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzhzf zzhzfVar = new zzhzf(this.zzb, continuation);
        zzhzfVar.zzd = obj;
        return zzhzfVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhzf) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            ProducerScope producerScope = (ProducerScope) this.zzd;
            final zzhzg zzhzgVar = this.zzb;
            final zzhze zzhzeVar = new zzhze(zzhzgVar, producerScope);
            zzbjj zzbjjVar = zzhzgVar.zze;
            String str = zzhzgVar.zza;
            String strZza = zzhz.zza.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
            zzbjjVar.zza(str, strZza, zzhzeVar);
            BuildersKt__Builders_commonKt.launch$default(zzhzgVar.zzi, null, null, new zzhza(zzhzgVar, producerScope, null), 3, null);
            Function0 function0 = new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhzb
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    zzhzg zzhzgVar2 = zzhzgVar;
                    zzbjj zzbjjVar2 = zzhzgVar2.zze;
                    String str2 = zzhzgVar2.zza;
                    String strZza2 = zzhz.zza.zza();
                    Intrinsics.checkNotNullExpressionValue(strZza2, "getPath(...)");
                    zzbjjVar2.zzf(str2, strZza2, zzhzeVar);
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
