package com.google.android.gms.internal.wear_companion;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.IOException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzhwc extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzhwf zzb;
    final /* synthetic */ zzhtw zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhwc(zzhwf zzhwfVar, zzhtw zzhtwVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzhwfVar;
        this.zzc = zzhtwVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzhwc(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhwc) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002c, code lost:
    
        if (r4 == r0) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws IOException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            if (i == 1) {
            }
            Bitmap bitmap = (Bitmap) obj;
            if (bitmap != null) {
                return new BitmapDrawable(this.zzb.zze, bitmap);
            }
            return null;
        }
        zzhwf zzhwfVar = this.zzb;
        zzbjc zzbjcVarZzf = this.zzc.zzf();
        this.zza = 1;
        obj = zzhwfVar.zzM(zzbjcVarZzf, this);
        if (obj != coroutine_suspended) {
        }
        return coroutine_suspended;
        Bitmap bitmap2 = (Bitmap) obj;
        if (bitmap2 == null) {
            return null;
        }
        zzhwf zzhwfVar2 = this.zzb;
        this.zza = 2;
        obj = zzhwfVar2.zzO(bitmap2, this);
    }
}
