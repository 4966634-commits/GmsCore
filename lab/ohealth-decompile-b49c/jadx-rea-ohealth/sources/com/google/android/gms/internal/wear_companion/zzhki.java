package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.setup.StepCompletionProvider;
import com.google.android.libraries.wear.companion.setup.steps.restore.RestoreSetupStep;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
final class zzhki extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzd = 0;
    int zza;
    final /* synthetic */ zzhks zzb;
    final /* synthetic */ StepCompletionProvider zzc;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhki(zzhks zzhksVar, StepCompletionProvider stepCompletionProvider, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzhksVar;
        this.zzc = stepCompletionProvider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzhki zzhkiVar = new zzhki(this.zzb, this.zzc, continuation);
        zzhkiVar.zze = obj;
        return zzhkiVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhki) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List list;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.zza != 0) {
            list = (List) this.zze;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineScopeKt.ensureActive((CoroutineScope) this.zze);
            zzhks zzhksVar = this.zzb;
            zzhksVar.zzc(RestoreSetupStep.Status.Initializing.INSTANCE);
            List listZzl = zzhksVar.zzd.zzl();
            zzbux zzbuxVar = zzhksVar.zzk;
            if (zzbuxVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("wearRestoreModel");
                zzbuxVar = null;
            }
            this.zze = listZzl;
            this.zza = 1;
            obj = zzbuxVar.zza(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            list = listZzl;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        zzhks zzhksVar2 = this.zzb;
        if (!this.zzc.isValid()) {
            zzhks.zzr.zze(zzhkh.zza);
            Unit unit = Unit.INSTANCE;
        } else if (!zBooleanValue) {
            zzhks.zzr.zzg(zzhkd.zza);
            zzhksVar2.skip();
        } else if (list.isEmpty()) {
            zzhks.zzr.zzg(zzhke.zza);
            zzhksVar2.skip();
        } else if (Intrinsics.areEqual((Object) null, Boxing.boxBoolean(false))) {
            zzhks.zzr.zzg(zzhkg.zza);
            zzhksVar2.skip();
        } else {
            zzhks.zzr.zzg(zzhkf.zza);
            zzhksVar2.zzc(RestoreSetupStep.Status.Initialized.INSTANCE);
            Unit unit2 = Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
}
