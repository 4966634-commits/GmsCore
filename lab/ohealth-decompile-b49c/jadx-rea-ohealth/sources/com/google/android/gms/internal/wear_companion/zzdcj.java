package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.enterprise.EnterpriseApi;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;

/* loaded from: classes3.dex */
final class zzdcj extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzdck zzb;
    final /* synthetic */ com.google.android.libraries.wear.companion.enterprise.zzb zzc;
    final /* synthetic */ zzbpe zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdcj(zzdck zzdckVar, com.google.android.libraries.wear.companion.enterprise.zzb zzbVar, zzbpe zzbpeVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzdckVar;
        this.zzc = zzbVar;
        this.zzd = zzbpeVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzdcj(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdcj) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzdck zzdckVar = this.zzb;
            com.google.android.libraries.wear.companion.enterprise.zzb zzbVar = this.zzc;
            zzgfy zzgfyVar = zzdckVar.zzb;
            String string = zzbVar.toString();
            this.zza = 1;
            if (zzgfyVar.zzn(string, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.zzd.zzb(EnterpriseApi.SendEnrollmentIntentResult.SUCCESS);
        return Unit.INSTANCE;
    }
}
