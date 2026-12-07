package com.google.android.gms.internal.wear_companion;

import android.content.IntentSender;
import com.google.android.libraries.wear.companion.setup.steps.cdmpermissionsync.CdmPermissionSyncConsentStep;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzgtn extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzd = 0;
    int zza;
    final /* synthetic */ zzgto zzb;
    final /* synthetic */ IntentSender zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgtn(zzgto zzgtoVar, IntentSender intentSender, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzgtoVar;
        this.zzc = intentSender;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzgtn(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgtn) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CdmPermissionSyncConsentStep.ConsentStatus consentStatus;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzgto zzgtoVar = this.zzb;
            IntentSender intentSender = this.zzc;
            this.zza = 1;
            obj = zzgtoVar.zzg(intentSender, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (((Boolean) obj).booleanValue()) {
            zzgtp.zza.zzg(zzgtl.zza);
            consentStatus = CdmPermissionSyncConsentStep.ConsentStatus.APPROVED;
        } else {
            zzgtp.zza.zze(zzgtm.zza);
            consentStatus = CdmPermissionSyncConsentStep.ConsentStatus.DECLINED;
        }
        zzgto zzgtoVar2 = this.zzb;
        synchronized (zzgtoVar2.zzg) {
            zzgtoVar2.zzg.zzb(consentStatus);
        }
        return Unit.INSTANCE;
    }
}
