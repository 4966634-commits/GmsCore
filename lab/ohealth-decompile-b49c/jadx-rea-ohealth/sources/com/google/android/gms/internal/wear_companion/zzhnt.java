package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.setup.StepCompletionProvider;
import com.google.android.libraries.wear.companion.setup.TermsOfServiceSetupStep;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzhnt extends SuspendLambda implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ zzhnz zzc;
    final /* synthetic */ StepCompletionProvider zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhnt(zzhnz zzhnzVar, StepCompletionProvider stepCompletionProvider, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzhnzVar;
        this.zzd = stepCompletionProvider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzhnt(this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhnt) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002c, code lost:
    
        if (r4 != r0) goto L11;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objZza;
        zzhnz zzhnzVar;
        zzhnz zzhnzVar2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzb;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            zzhnz zzhnzVar3 = this.zzc;
            if (zzhnzVar3.zzc.zzh() != null) {
                this.zzb = 1;
                obj = zzhnzVar3.zzt(this);
            } else {
                zzhnz zzhnzVar4 = this.zzc;
                zzfld zzfldVar = zzhnzVar4.zzg;
                this.zza = zzhnzVar4;
                this.zzb = 2;
                objZza = zzfldVar.zza(this);
                if (objZza != coroutine_suspended) {
                    zzhnzVar = zzhnzVar4;
                    obj = objZza;
                    zzhnzVar.zzb((Boolean) obj);
                    zzhnzVar2 = this.zzc;
                    synchronized (zzhnzVar2.zzp) {
                    }
                }
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            zzhnzVar = (zzhnz) this.zza;
            ResultKt.throwOnFailure(obj);
            zzhnzVar.zzb((Boolean) obj);
            zzhnzVar2 = this.zzc;
            synchronized (zzhnzVar2.zzp) {
                try {
                    if (Intrinsics.areEqual(zzhnzVar2.zzd().zza(), TermsOfServiceSetupStep.Status.Initializing.INSTANCE)) {
                        zzhnzVar2.zzf(TermsOfServiceSetupStep.Status.Initialized.INSTANCE);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        if (((Boolean) obj).booleanValue()) {
            this.zzd.finish();
            return Unit.INSTANCE;
        }
        zzhnz zzhnzVar42 = this.zzc;
        zzfld zzfldVar2 = zzhnzVar42.zzg;
        this.zza = zzhnzVar42;
        this.zzb = 2;
        objZza = zzfldVar2.zza(this);
        if (objZza != coroutine_suspended) {
        }
        return coroutine_suspended;
    }
}
