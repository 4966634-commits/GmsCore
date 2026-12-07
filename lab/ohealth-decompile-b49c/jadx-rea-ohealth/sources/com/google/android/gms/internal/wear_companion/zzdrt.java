package com.google.android.gms.internal.wear_companion;

import android.os.Build;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
final class zzdrt extends SuspendLambda implements Function2 {
    int zza;
    /* synthetic */ boolean zzb;
    final /* synthetic */ zzdru zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdrt(zzdru zzdruVar, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzdruVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzdrt zzdrtVar = new zzdrt(this.zzc, continuation);
        zzdrtVar.zzb = ((Boolean) obj).booleanValue();
        return zzdrtVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((zzdrt) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0041, code lost:
    
        if (com.google.android.gms.internal.wear_companion.zzdrw.zzd(r5, r4) == r0) goto L16;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        boolean z;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            z = this.zzb;
            if (z && Build.VERSION.SDK_INT < 31) {
                zzdry zzdryVar = this.zzc.zzb;
                this.zzb = true;
                this.zza = 1;
                if (zzdry.zzd(zzdryVar, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            z = this.zzb;
            ResultKt.throwOnFailure(obj);
        }
        if (!z) {
            zzdrw zzdrwVar = this.zzc.zza;
            this.zza = 2;
        }
        return Unit.INSTANCE;
    }
}
