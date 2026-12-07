package com.google.android.gms.internal.wear_companion;

import android.content.ContentResolver;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzcfh extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzcfi zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ ContentResolver zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcfh(zzcfi zzcfiVar, String str, ContentResolver contentResolver, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzcfiVar;
        this.zzc = str;
        this.zzd = contentResolver;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzcfh(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcfh) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            return obj;
        }
        zzcfi zzcfiVar = this.zzb;
        String str = this.zzc;
        ContentResolver contentResolver = this.zzd;
        this.zza = 1;
        Object objWithContext = BuildersKt.withContext(zzcfiVar.zzc.zza(), new zzcff(str, contentResolver, null), this);
        return objWithContext == coroutine_suspended ? coroutine_suspended : objWithContext;
    }
}
