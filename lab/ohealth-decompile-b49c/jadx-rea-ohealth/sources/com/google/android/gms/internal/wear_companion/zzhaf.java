package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.setup.steps.factoryresetprotection.FactoryResetProtectionSetupStep;
import java.util.Objects;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
final class zzhaf extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzc = 0;
    /* synthetic */ Object zza;
    final /* synthetic */ zzhak zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhaf(zzhak zzhakVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzhakVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzhaf zzhafVar = new zzhaf(this.zzb, continuation);
        zzhafVar.zza = obj;
        return zzhafVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhaf) create((zzham) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final FactoryResetProtectionSetupStep.Status status;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        int i = zzhae.zza[((zzham) this.zza).ordinal()];
        if (i == 1) {
            status = FactoryResetProtectionSetupStep.Status.Initializing.INSTANCE;
        } else if (i == 2) {
            status = FactoryResetProtectionSetupStep.Status.Success.INSTANCE;
        } else if (i == 3) {
            status = FactoryResetProtectionSetupStep.Status.PinOrPatternInProgress.INSTANCE;
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            status = FactoryResetProtectionSetupStep.Status.AccountTransferNeeded.INSTANCE;
        }
        zzhal.zza.zzi(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhad
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                FactoryResetProtectionSetupStep.Status status2 = status;
                new StringBuilder(String.valueOf(status2).length() + 17);
                Objects.toString(status2);
                return "emitting status: ".concat(String.valueOf(status2));
            }
        });
        this.zzb.zze.zzb(status);
        return Unit.INSTANCE;
    }
}
