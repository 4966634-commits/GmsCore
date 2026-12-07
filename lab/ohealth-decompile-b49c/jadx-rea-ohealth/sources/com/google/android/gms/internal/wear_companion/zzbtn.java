package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.init.configuration.StyleConfiguration;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzbtn extends SuspendLambda implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ zzbto zzc;
    final /* synthetic */ zzbpe zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbtn(zzbto zzbtoVar, zzbpe zzbpeVar, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzbtoVar;
        this.zzd = zzbpeVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzbtn(this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbtn) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        zzbto zzbtoVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.zzb != 0) {
            zzbtoVar = (zzbto) this.zza;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            zzbto zzbtoVar2 = this.zzc;
            this.zza = zzbtoVar2;
            this.zzb = 1;
            Object objZzg = zzbtoVar2.zzg(this);
            if (objZzg == coroutine_suspended) {
                return coroutine_suspended;
            }
            zzbtoVar = zzbtoVar2;
            obj = objZzg;
        }
        zzbto.zzb(zzbtoVar, (StyleConfiguration) obj, this.zzd);
        return Unit.INSTANCE;
    }
}
