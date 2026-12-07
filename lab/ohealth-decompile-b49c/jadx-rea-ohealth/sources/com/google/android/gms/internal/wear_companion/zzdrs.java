package com.google.android.gms.internal.wear_companion;

import android.os.Build;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
final class zzdrs extends SuspendLambda implements Function2 {
    int zza;
    /* synthetic */ boolean zzb;
    final /* synthetic */ zzdru zzc;
    final /* synthetic */ String zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdrs(zzdru zzdruVar, String str, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzdruVar;
        this.zzd = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzdrs zzdrsVar = new zzdrs(this.zzc, this.zzd, continuation);
        zzdrsVar.zzb = ((Boolean) obj).booleanValue();
        return zzdrsVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((zzdrs) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0045, code lost:
    
        if (com.google.android.gms.internal.wear_companion.zzdrw.zzc(r5, r1, r4) == r0) goto L16;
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
                zzdru zzdruVar = this.zzc;
                String str = this.zzd;
                zzdry zzdryVar = zzdruVar.zzb;
                this.zzb = true;
                this.zza = 1;
                if (zzdry.zzc(zzdryVar, str, this) != coroutine_suspended) {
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
            zzdru zzdruVar2 = this.zzc;
            String str2 = this.zzd;
            zzdrw zzdrwVar = zzdruVar2.zza;
            this.zza = 2;
        }
        return Unit.INSTANCE;
    }
}
