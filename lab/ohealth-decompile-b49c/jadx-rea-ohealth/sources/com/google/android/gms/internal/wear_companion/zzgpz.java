package com.google.android.gms.internal.wear_companion;

import android.accounts.Account;
import com.google.android.libraries.wear.companion.accounts.AccountsTransferResult;
import com.google.android.libraries.wear.companion.accounts.TransferredAccount;
import com.google.android.libraries.wear.companion.accounts.internal.ManagedAccount;
import com.google.android.libraries.wear.companion.setup.GoogleAccountsSetupStep;
import com.google.android.libraries.wear.companion.setup.model.UserType;
import java.util.Iterator;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzgpz extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzf = 0;
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zzgqa zzd;
    final /* synthetic */ zzhkz zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgpz(zzgqa zzgqaVar, zzhkz zzhkzVar, Continuation continuation) {
        super(2, continuation);
        this.zzd = zzgqaVar;
        this.zze = zzhkzVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzgpz(this.zzd, this.zze, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgpz) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x008d, code lost:
    
        if (r0 != r13) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d6 A[Catch: Exception -> 0x00fb, TryCatch #0 {Exception -> 0x00fb, blocks: (B:6:0x0013, B:27:0x00d0, B:29:0x00d6, B:31:0x00e0, B:37:0x0108, B:7:0x0018, B:24:0x008f, B:26:0x00a6, B:36:0x00fd, B:10:0x002b, B:12:0x0051, B:15:0x0059, B:17:0x0061, B:18:0x0065, B:22:0x007e), top: B:43:0x0007 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Exception {
        Object objZzb;
        final AccountsTransferResult accountsTransferResult;
        Iterator<TransferredAccount> it;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzc;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                zzgqb.zza.zzi(zzgpy.zza);
                zzgqa zzgqaVar = this.zzd;
                zzgqaVar.zzd.zzd(zzgvh.zzd);
                com.google.android.libraries.wear.companion.accounts.internal.zzc zzcVar = zzgqaVar.zze;
                String peerId = zzgqaVar.zza.zzaq().getPeerId();
                zzgzy zzgzyVarZzb = zzgqaVar.zza.zzb();
                String strZza = zzgzyVarZzb != null ? zzgzyVarZzb.zza() : null;
                zzhkz zzhkzVar = this.zze;
                Account accountZzb = zzhkzVar.zzb();
                if (accountZzb == null) {
                    accountZzb = zzhkzVar.zza();
                }
                Account account = accountZzb;
                String strZzc = zzhkzVar.zzc();
                boolean z = zzgqaVar.zza.getConnectionUserType().getZza() == UserType.SUPERVISED_CHILD;
                this.zzc = 1;
                objZzb = zzcVar.zzb(peerId, ((494 & 2) == 0) & true, ((494 & 4) == 0) & false, (494 & 8) != 0 ? null : strZza, (494 & 16) != 0 ? null : null, (494 & 32) != 0 ? null : account, (494 & 64) != 0 ? null : strZzc, ((494 & 128) == 0) & z, false, this);
            } else {
                if (i != 1) {
                    it = (Iterator) this.zzb;
                    accountsTransferResult = (AccountsTransferResult) this.zza;
                    ResultKt.throwOnFailure(obj);
                    while (it.hasNext()) {
                        TransferredAccount next = it.next();
                        if (next instanceof ManagedAccount) {
                            com.google.android.libraries.wear.companion.enterprise.zzb zzbVar = new com.google.android.libraries.wear.companion.enterprise.zzb(((ManagedAccount) next).getAccount());
                            zzgqa zzgqaVar2 = this.zzd;
                            this.zza = accountsTransferResult;
                            this.zzb = it;
                            this.zzc = 2;
                            if (zzgqaVar2.zzi(zzbVar, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    }
                    zzgqa.zzg(this.zzd, new GoogleAccountsSetupStep.Status.Result(accountsTransferResult));
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                objZzb = obj;
            }
            accountsTransferResult = (AccountsTransferResult) objZzb;
            zzgqb.zza.zzi(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgpx
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    AccountsTransferResult accountsTransferResult2 = accountsTransferResult;
                    new StringBuilder(String.valueOf(accountsTransferResult2).length() + 29);
                    Objects.toString(accountsTransferResult2);
                    return "accounts transfer completed: ".concat(String.valueOf(accountsTransferResult2));
                }
            });
            if (accountsTransferResult.getResult() != AccountsTransferResult.Result.SUCCESS) {
                this.zzd.zzd.zzd(zzgvh.zzb);
                zzgqa.zzg(this.zzd, new GoogleAccountsSetupStep.Status.Result(accountsTransferResult));
                return Unit.INSTANCE;
            }
            zzgqa zzgqaVar3 = this.zzd;
            zzgqaVar3.zza.zzM(true);
            zzgqaVar3.zza.zzO(accountsTransferResult.isSupervisedAccount());
            zzgqaVar3.zzd.zzd(zzgvh.zze);
            zzgqaVar3.zza.zzm(accountsTransferResult.getAccountsTransferred());
            it = accountsTransferResult.getAccountsTransferred().iterator();
            while (it.hasNext()) {
            }
            zzgqa.zzg(this.zzd, new GoogleAccountsSetupStep.Status.Result(accountsTransferResult));
            return Unit.INSTANCE;
        } catch (Exception e) {
            zzgqa zzgqaVar4 = this.zzd;
            zzgqaVar4.zzd.zze(zzgqaVar4, zzbpm.zzz, true);
            throw e;
        }
    }
}
