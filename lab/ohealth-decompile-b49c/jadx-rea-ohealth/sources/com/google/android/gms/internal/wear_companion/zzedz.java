package com.google.android.gms.internal.wear_companion;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzedz extends SuspendLambda implements Function2 {
    final /* synthetic */ Drawable zza;
    final /* synthetic */ int zzb;
    final /* synthetic */ Function1 zzc;
    final /* synthetic */ int zzd;
    final /* synthetic */ String zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzedz(Drawable drawable, int i, Function1 function1, int i2, String str, Continuation continuation) {
        super(2, continuation);
        this.zza = drawable;
        this.zzb = i;
        this.zzc = function1;
        this.zzd = i2;
        this.zze = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzedz(this.zza, this.zzb, this.zzc, this.zzd, this.zze, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzedz) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Bitmap bitmap;
        zzjhx zzjhxVarZze;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        zzche zzcheVar = zzche.zza;
        Bitmap bitmapZzb = zzcheVar.zzb(this.zza, this.zzb);
        if (bitmapZzb == null || (bitmap = (Bitmap) this.zzc.invoke(bitmapZzb)) == null || (zzjhxVarZze = zzcheVar.zze(bitmap, this.zzd)) == null) {
            return null;
        }
        return new zzedv(zzedx.zza(zzeec.zzb, zzjhxVarZze), zzjhxVarZze, this.zze);
    }
}
