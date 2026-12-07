package com.google.android.gms.internal.wear_companion;

import androidx.activity.result.contract.ActivityResultContract;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzigq extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zziic zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ ActivityResultContract zzd;
    final /* synthetic */ int zze;
    final /* synthetic */ int zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzigq(zziic zziicVar, String str, ActivityResultContract activityResultContract, int i, int i2, Continuation continuation) {
        super(2, continuation);
        this.zzb = zziicVar;
        this.zzc = str;
        this.zzd = activityResultContract;
        this.zze = i;
        this.zzf = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzigq(this.zzb, this.zzc, this.zzd, this.zze, this.zzf, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzigq) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0032, code lost:
    
        if (r1.zzaL(r2, r6, r5) == r0) goto L13;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            if (i == 1) {
            }
            return Unit.INSTANCE;
        }
        zziic zziicVar = this.zzb;
        String str = this.zzc;
        ActivityResultContract activityResultContract = this.zzd;
        int i2 = this.zze;
        this.zza = 1;
        obj = zziicVar.zzaJ(str, activityResultContract, i2, this);
        if (obj != coroutine_suspended) {
        }
        return coroutine_suspended;
        zziic zziicVar2 = this.zzb;
        int i3 = this.zzf;
        List list = CollectionsKt.toList((List) obj);
        this.zza = 2;
    }
}
