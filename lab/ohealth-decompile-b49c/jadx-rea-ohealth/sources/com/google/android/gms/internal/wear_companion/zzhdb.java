package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.lockscreen.LockScreenConfigurationState;
import com.google.android.libraries.wear.companion.setup.LockScreenSetupStep;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
final class zzhdb extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzc = 0;
    /* synthetic */ Object zza;
    final /* synthetic */ zzhdc zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhdb(zzhdc zzhdcVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzhdcVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzhdb zzhdbVar = new zzhdb(this.zzb, continuation);
        zzhdbVar.zza = obj;
        return zzhdbVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhdb) create((LockScreenConfigurationState) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        final LockScreenConfigurationState lockScreenConfigurationState = (LockScreenConfigurationState) this.zza;
        int i = zzhda.zza[lockScreenConfigurationState.ordinal()];
        if (i == 1) {
            this.zzb.zzg.zzb(LockScreenSetupStep.Status.InProgress.INSTANCE);
        } else if (i == 2) {
            zzhdc zzhdcVar = this.zzb;
            zzhdcVar.zzc.zzQ(true);
            zzhdcVar.zzg.zzb(LockScreenSetupStep.Status.Success.INSTANCE);
        } else if (i == 3 || i == 4) {
            zzhdd.zza.zze(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhcy
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    LockScreenConfigurationState lockScreenConfigurationState2 = lockScreenConfigurationState;
                    new StringBuilder(String.valueOf(lockScreenConfigurationState2).length() + 40);
                    Objects.toString(lockScreenConfigurationState2);
                    return "Failed lock screen configuration, state=".concat(String.valueOf(lockScreenConfigurationState2));
                }
            });
            LockScreenSetupStep.Error error = lockScreenConfigurationState == LockScreenConfigurationState.CANCELLED ? LockScreenSetupStep.Error.SKIPPED : LockScreenSetupStep.Error.UNKNOWN;
            zzhdc zzhdcVar2 = this.zzb;
            zzhdcVar2.zzg.zzb(new LockScreenSetupStep.Status.Failed(error));
            zzhdcVar2.zzd.zze(zzhdcVar2, zzbpm.zzB, false);
            synchronized (zzhdcVar2.zze) {
                zzhdcVar2.zzh.set(true);
                Unit unit = Unit.INSTANCE;
            }
        } else {
            zzhdd.zza.zzc(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhcz
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    LockScreenConfigurationState lockScreenConfigurationState2 = lockScreenConfigurationState;
                    new StringBuilder(String.valueOf(lockScreenConfigurationState2).length() + 36);
                    Objects.toString(lockScreenConfigurationState2);
                    return "Received illegal state during OOBE: ".concat(String.valueOf(lockScreenConfigurationState2));
                }
            });
            zzhdc zzhdcVar3 = this.zzb;
            zzhdcVar3.zzg.zzb(new LockScreenSetupStep.Status.Failed(LockScreenSetupStep.Error.UNKNOWN));
            zzhdcVar3.zzd.zze(zzhdcVar3, zzbpm.zzD, false);
            synchronized (zzhdcVar3.zze) {
                zzhdcVar3.zzh.set(true);
                Unit unit2 = Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }
}
