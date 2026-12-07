package com.google.android.gms.internal.wear_companion;

import android.content.IntentFilter;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* loaded from: classes3.dex */
final class zzeqd extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzeqi zzb;
    private /* synthetic */ Object zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzeqd(zzeqi zzeqiVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzeqiVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzeqd zzeqdVar = new zzeqd(this.zzb, continuation);
        zzeqdVar.zzc = obj;
        return zzeqdVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzeqd) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        zzeqc zzeqcVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            if (this.zza == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.zzc;
                zzeqi zzeqiVar = this.zzb;
                zzeqcVar = new zzeqc(coroutineScope, zzeqiVar);
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
                intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
                intentFilter.addDataScheme("package");
                zzeqiVar.zzb.registerReceiver(zzeqcVar, intentFilter);
                this.zzc = zzeqcVar;
                this.zza = 1;
                if (DelayKt.awaitCancellation(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                zzeqcVar = (zzeqc) this.zzc;
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        } catch (Throwable th) {
            this.zzb.zzb.unregisterReceiver(zzeqcVar);
            throw th;
        }
    }
}
