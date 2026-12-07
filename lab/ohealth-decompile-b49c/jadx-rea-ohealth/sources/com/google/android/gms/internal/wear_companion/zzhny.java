package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.consent.ConsentInfo;
import com.google.android.libraries.wear.companion.setup.TermsOfServiceSetupStep;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzhny extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzc = 0;
    int zza;
    final /* synthetic */ zzhnz zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhny(zzhnz zzhnzVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzhnzVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzhny(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhny) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0030, code lost:
    
        if (r7 == r0) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objZza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzflr zzflrVar = this.zzb.zze;
            this.zza = 1;
            if (zzflrVar.zzb(this) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            objZza = ((Result) obj).getZza();
        }
        zzhnz zzhnzVar = this.zzb;
        if (Result.m4803isSuccessimpl(objZza)) {
            final ConsentInfo consentInfoZza = zzcvc.zza((com.google.android.gms.wearable.ConsentInfo) objZza);
            zzhoa.zza.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhnx
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    ConsentInfo consentInfo = consentInfoZza;
                    new StringBuilder(consentInfo.toString().length() + 21);
                    consentInfo.toString();
                    return "ConsentInfo fetched: ".concat(consentInfo.toString());
                }
            });
            zzhnzVar.zze(consentInfoZza);
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZza);
        if (objM4798errorOrNullimpl != null) {
            zzhoa.zza.zzd((Exception) objM4798errorOrNullimpl, zzhnw.zza);
            zzhnzVar.zzo.zze(zzhnzVar, zzbpm.zzw, false);
            zzhnzVar.zzf(TermsOfServiceSetupStep.Status.Failed.INSTANCE);
        }
        return Unit.INSTANCE;
        zzcwp zzcwpVar = this.zzb.zzf;
        this.zza = 2;
        objZza = zzcwpVar.zza(this);
    }
}
