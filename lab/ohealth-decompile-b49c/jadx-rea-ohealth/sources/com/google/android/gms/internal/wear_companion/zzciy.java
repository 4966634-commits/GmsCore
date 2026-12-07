package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzciy extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzbla zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ String zzd;
    final /* synthetic */ byte[] zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzciy(zzbla zzblaVar, String str, String str2, byte[] bArr, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzblaVar;
        this.zzc = str;
        this.zzd = str2;
        this.zze = bArr;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzciy(this.zzb, this.zzc, this.zzd, this.zze, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzciy) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            return obj;
        }
        zzbla zzblaVar = this.zzb;
        String str = this.zzc;
        String str2 = this.zzd;
        byte[] bArr = this.zze;
        this.zza = 1;
        Object objZzd = zzbla.zzd(zzblaVar, str, str2, bArr, null, this, 8, null);
        return objZzd == coroutine_suspended ? coroutine_suspended : objZzd;
    }
}
