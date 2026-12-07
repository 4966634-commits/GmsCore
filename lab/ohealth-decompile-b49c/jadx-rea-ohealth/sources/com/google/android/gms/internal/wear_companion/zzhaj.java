package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.accounts.AccountsTransferResult;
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
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzhaj extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzd = 0;
    int zza;
    final /* synthetic */ zzhak zzb;
    final /* synthetic */ boolean zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhaj(zzhak zzhakVar, boolean z, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzhakVar;
        this.zzc = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzhaj(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhaj) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0053, code lost:
    
        if (r0 == r13) goto L28;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objZzb;
        Object objZzd;
        Object failed;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzhak zzhakVar = this.zzb;
            zzhxk zzhxkVarZzaq = zzhakVar.zzb.zzaq();
            com.google.android.libraries.wear.companion.accounts.internal.zzc zzcVar = zzhakVar.zzc;
            String peerId = zzhxkVarZzaq.getPeerId();
            boolean z = this.zzc;
            this.zza = 1;
            objZzb = zzcVar.zzb(peerId, ((494 & 2) == 0) & false, ((494 & 4) == 0) & true, (494 & 8) != 0 ? null : null, (494 & 16) != 0 ? null : null, (494 & 32) != 0 ? null : null, (494 & 64) != 0 ? null : null, ((494 & 128) == 0) & z, false, this);
            if (objZzb != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            objZzd = obj;
            final zzhan zzhanVar = (zzhan) objZzd;
            zzhal.zza.zzi(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhag
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    zzhan zzhanVar2 = zzhanVar;
                    new StringBuilder(String.valueOf(zzhanVar2).length() + 19);
                    Objects.toString(zzhanVar2);
                    return "FRP unlock result: ".concat(String.valueOf(zzhanVar2));
                }
            });
            zzbpg zzbpgVar = this.zzb.zze;
            int i2 = zzhai.zza[zzhanVar.ordinal()];
            if (i2 == 1) {
                failed = FactoryResetProtectionSetupStep.Status.Success.INSTANCE;
            } else if (i2 == 2) {
                failed = new FactoryResetProtectionSetupStep.Status.Failed(FactoryResetProtectionSetupStep.Status.Error.ACCOUNT_DOES_NOT_MATCH.INSTANCE);
            } else {
                if (i2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                failed = new FactoryResetProtectionSetupStep.Status.Failed(FactoryResetProtectionSetupStep.Status.Error.UNKNOWN.INSTANCE);
            }
            zzbpgVar.zzb(failed);
            return Unit.INSTANCE;
        }
        objZzb = obj;
        AccountsTransferResult accountsTransferResult = (AccountsTransferResult) objZzb;
        if (accountsTransferResult.getResult() != AccountsTransferResult.Result.SUCCESS) {
            zzhal.zza.zzc(zzhah.zza);
            this.zzb.zze.zzb(new FactoryResetProtectionSetupStep.Status.Failed(new FactoryResetProtectionSetupStep.Status.Error.ACCOUNT_TRANSFER_FAILED(accountsTransferResult)));
            return Unit.INSTANCE;
        }
        zzhao zzhaoVar = this.zzb.zza;
        this.zza = 2;
        objZzd = zzhaoVar.zzd(this);
    }
}
