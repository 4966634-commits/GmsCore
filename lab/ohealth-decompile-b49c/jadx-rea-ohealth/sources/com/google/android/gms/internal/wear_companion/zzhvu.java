package com.google.android.gms.internal.wear_companion;

import android.graphics.Bitmap;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzhvu extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzhwf zzb;
    int zzc;
    Bitmap zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhvu(zzhwf zzhwfVar, Continuation continuation) {
        super(continuation);
        this.zzb = zzhwfVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        return this.zzb.zzO(null, this);
    }
}
