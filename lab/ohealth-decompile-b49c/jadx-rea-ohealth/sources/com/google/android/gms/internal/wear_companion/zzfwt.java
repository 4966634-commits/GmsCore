package com.google.android.gms.internal.wear_companion;

import android.net.Uri;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzfwt extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzfwu zzb;
    final /* synthetic */ Uri zzc;
    final /* synthetic */ String zzd;
    final /* synthetic */ String zze;
    final /* synthetic */ String zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfwt(zzfwu zzfwuVar, Uri uri, String str, String str2, String str3, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzfwuVar;
        this.zzc = uri;
        this.zzd = str;
        this.zze = str2;
        this.zzf = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzfwt(this.zzb, this.zzc, this.zzd, this.zze, this.zzf, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfwt) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzfwu zzfwuVar = this.zzb;
            Uri uri = this.zzc;
            String str = this.zzd;
            zzfwx zzfwxVar = zzfwuVar.zzc;
            this.zza = 1;
            obj = zzfwxVar.zza(uri, str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        zzaej zzaejVar = (zzaej) obj;
        this.zzb.zze(this.zze, this.zzf, zzaejVar.zza(), zzaejVar == zzaej.RESULT_OK);
        return Unit.INSTANCE;
    }
}
