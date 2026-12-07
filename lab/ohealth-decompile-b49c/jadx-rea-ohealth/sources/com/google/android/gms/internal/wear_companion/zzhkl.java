package com.google.android.gms.internal.wear_companion;

import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
final class zzhkl extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzc = 0;
    /* synthetic */ Object zza;
    final /* synthetic */ zzhks zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhkl(zzhks zzhksVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzhksVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzhkl zzhklVar = new zzhkl(this.zzb, continuation);
        zzhklVar.zza = obj;
        return zzhklVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhkl) create((zzbuv) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        final zzbuv zzbuvVar = (zzbuv) this.zza;
        zzhks.zzr.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhkk
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                zzbuv zzbuvVar2 = zzbuvVar;
                new StringBuilder(String.valueOf(zzbuvVar2).length() + 28);
                Objects.toString(zzbuvVar2);
                return "Received status from model: ".concat(String.valueOf(zzbuvVar2));
            }
        });
        if (!zzbuz.zza(zzbuvVar)) {
            zzhks.zzr.zzg(zzhkj.zza);
            this.zzb.zzd.zzaa(0L);
        }
        return Unit.INSTANCE;
    }
}
