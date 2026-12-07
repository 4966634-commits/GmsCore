package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.watchlicenses.Version;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzilc extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzilr zzb;
    final /* synthetic */ zzbpe zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzilc(zzilr zzilrVar, zzbpe zzbpeVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzilrVar;
        this.zzc = zzbpeVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzilc(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzilc) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        zzilc zzilcVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            zzilcVar = this;
        } else {
            zzbib zzbibVar = this.zzb.zzg;
            if (zzbibVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("capabilityManager");
                zzbibVar = null;
            }
            String strZza = zzrb.zze.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getCapability(...)");
            this.zza = 1;
            zzilcVar = this;
            obj = zzbibVar.zzc(strZza, false, zzilcVar);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (((Set) obj).contains(zzilcVar.zzb.zzj)) {
            zzilcVar.zzc.zzb(Version.V2);
        } else {
            zzilcVar.zzc.zzb(Version.V1);
        }
        return Unit.INSTANCE;
    }
}
