package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.settings.notifications.AppType;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final class zzgcc extends SuspendLambda implements Function2 {
    int zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ zzgch zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgcc(zzgch zzgchVar, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzgchVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzgcc zzgccVar = new zzgcc(this.zzc, continuation);
        zzgccVar.zzb = obj;
        return zzgccVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgcc) create((com.google.android.libraries.wear.companion.phoneapps.zza) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        zzgcr zzgcrVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            com.google.android.libraries.wear.companion.phoneapps.zza zzaVar = (com.google.android.libraries.wear.companion.phoneapps.zza) this.zzb;
            zzgch zzgchVar = this.zzc;
            Intrinsics.checkNotNullParameter(zzaVar, "<this>");
            String strZza = zzaVar.zza();
            com.google.android.libraries.wear.companion.phoneapps.zzb zzbVarZzb = zzaVar.zzb();
            Intrinsics.checkNotNullParameter(zzbVarZzb, "<this>");
            int i2 = zzgap.zzb[zzbVarZzb.ordinal()];
            if (i2 == 1) {
                zzgcrVar = zzgcr.zza;
            } else {
                if (i2 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                zzgcrVar = zzgcr.zzb;
            }
            zzgar zzgarVar = new zzgar(strZza, zzgcrVar);
            AppType appType = AppType.PHONE_PERSONAL;
            this.zza = 1;
            if (zzgchVar.zzw(zzgarVar, appType, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
