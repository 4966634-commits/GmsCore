package com.google.android.gms.internal.wear_companion;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzdvu extends SuspendLambda implements Function2 {
    final /* synthetic */ zzdwk zza;
    final /* synthetic */ String zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdvu(zzdwk zzdwkVar, String str, Continuation continuation) {
        super(2, continuation);
        this.zza = zzdwkVar;
        this.zzb = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzdvu(this.zza, this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdvu) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        zzche zzcheVar;
        Bitmap bitmapZzb;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        Drawable drawableZzc = this.zza.zzb.zzc(this.zzb, null);
        if (drawableZzc == null || (bitmapZzb = (zzcheVar = zzche.zza).zzb(drawableZzc, 100)) == null) {
            return null;
        }
        return zzcheVar.zzc(bitmapZzb, 80);
    }
}
