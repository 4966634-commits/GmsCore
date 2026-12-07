package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.notification.handler.ExtraNotificationData;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzewl extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzfbl zzb;
    final /* synthetic */ zzewo zzc;
    final /* synthetic */ ExtraNotificationData zzd;
    final /* synthetic */ boolean zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzewl(zzfbl zzfblVar, zzewo zzewoVar, ExtraNotificationData extraNotificationData, boolean z, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzfblVar;
        this.zzc = zzewoVar;
        this.zzd = extraNotificationData;
        this.zze = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzewl(this.zzb, this.zzc, this.zzd, this.zze, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzewl) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzfbl zzfblVar = this.zzb;
            zzewo zzewoVar = this.zzc;
            zzfbd zzfbdVarZzg = zzfblVar.zzg(zzewoVar.zzg);
            ExtraNotificationData extraNotificationData = this.zzd;
            if (extraNotificationData != null) {
                zzfbdVarZzg = zzfbl.zza.zza(zzfbdVarZzg, extraNotificationData);
            }
            boolean z = this.zze;
            this.zza = 1;
            if (zzewoVar.zzg(zzfbdVarZzg, z, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
