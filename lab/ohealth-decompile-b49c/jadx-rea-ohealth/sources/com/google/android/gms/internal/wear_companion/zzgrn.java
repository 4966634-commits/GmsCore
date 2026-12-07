package com.google.android.gms.internal.wear_companion;

import android.accounts.Account;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.companion.accounts.TransferredAccount;
import com.google.android.libraries.wear.companion.init.configuration.StyleConfiguration;
import com.google.android.libraries.wear.companion.setup.AppInstallSetupStep;
import com.google.android.libraries.wear.companion.setup.StepCompletionProvider;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.TimeoutKt;

/* loaded from: classes3.dex */
final class zzgrn extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zze = 0;
    int zza;
    int zzb;
    final /* synthetic */ zzgro zzc;
    final /* synthetic */ StepCompletionProvider zzd;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgrn(zzgro zzgroVar, StepCompletionProvider stepCompletionProvider, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzgroVar;
        this.zzd = stepCompletionProvider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzgrn zzgrnVar = new zzgrn(this.zzc, this.zzd, continuation);
        zzgrnVar.zzf = obj;
        return zzgrnVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgrn) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d7  */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzgro zzgroVar;
        zzgro zzgroVar2;
        int i;
        Account account;
        StyleConfiguration defaultAppTheme;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.zzb;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScopeKt.ensureActive((CoroutineScope) this.zzf);
            zzgroVar = this.zzc;
            zzhxk zzhxkVarZzaq = zzgroVar.zzc.zzaq();
            String peerId = zzhxkVarZzaq.getPeerId();
            if (peerId == null || peerId.length() == 0) {
                zzgro.zzt.zze(zzgrm.zza);
            }
            zzgroVar.zzl = peerId;
            zzgroVar.zzd(AppInstallSetupStep.Status.Initializing.INSTANCE);
            SingleValueStream<Long> androidId = zzhxkVarZzaq.getAndroidId();
            this.zzf = zzgroVar;
            this.zzb = 1;
            obj = androidId.await(this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            i = this.zza;
            zzgroVar2 = (zzgro) this.zzf;
            ResultKt.throwOnFailure(obj);
            defaultAppTheme = (StyleConfiguration) obj;
            if (defaultAppTheme == null) {
                defaultAppTheme = this.zzc.zzi.getDefaultAppTheme();
            }
            zzgroVar2.zzr = defaultAppTheme;
            if (this.zzd.isValid()) {
                if (i == 0) {
                    zzgro.zzt.zze(zzgrj.zza);
                    this.zzc.skip();
                } else {
                    zzgro zzgroVar3 = this.zzc;
                    if (zzgro.zzm(zzgroVar3)) {
                        zzgro.zzt.zzg(zzgrk.zza);
                        zzgroVar3.zzd(AppInstallSetupStep.Status.Initialized.INSTANCE);
                    } else {
                        zzgro.zzt.zzc(zzgrl.zza);
                        zzgroVar3.zzc.zzk(false);
                        zzgroVar3.skip();
                    }
                }
            }
            return Unit.INSTANCE;
        }
        zzgroVar = (zzgro) this.zzf;
        ResultKt.throwOnFailure(obj);
        zzgroVar.zzp = ((Number) obj).longValue();
        zzgroVar2 = this.zzc;
        ?? r3 = zzgroVar2.zzp == 0 ? 0 : 1;
        zzbpj.zzb(zzgroVar2.zzf, r3 != false ? zzcnw.zza : zzcnw.zzb, null, 0L, 6, null);
        TransferredAccount transferredAccount = (TransferredAccount) CollectionsKt.firstOrNull(zzgroVar2.zzc.zzl());
        String str = (transferredAccount == null || (account = transferredAccount.getAccount()) == null) ? null : account.name;
        if (str == null || str.length() == 0) {
            zzgro.zzt.zze(zzgri.zza);
        }
        zzgroVar2.zzq = str;
        long j = zzgro.zzs;
        zzgrh zzgrhVar = new zzgrh(zzgroVar2, null);
        this.zzf = zzgroVar2;
        this.zza = r3;
        this.zzb = 2;
        obj = TimeoutKt.m6363withTimeoutOrNullKLykuaI(j, zzgrhVar, this);
        if (obj != coroutine_suspended) {
            i = r3;
            defaultAppTheme = (StyleConfiguration) obj;
            if (defaultAppTheme == null) {
            }
            zzgroVar2.zzr = defaultAppTheme;
            if (this.zzd.isValid()) {
            }
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }
}
