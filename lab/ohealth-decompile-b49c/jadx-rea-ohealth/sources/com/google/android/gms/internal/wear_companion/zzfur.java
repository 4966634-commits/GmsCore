package com.google.android.gms.internal.wear_companion;

import android.bluetooth.BluetoothGatt;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.sync.Mutex;

/* loaded from: classes3.dex */
final class zzfur extends SuspendLambda implements Function2 {
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zzfut zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfur(zzfut zzfutVar, Continuation continuation) {
        super(2, continuation);
        this.zzd = zzfutVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzfur(this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfur) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        zzfut zzfutVar;
        Mutex mutex;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.zzc != 0) {
            zzfutVar = (zzfut) this.zzb;
            mutex = (Mutex) this.zza;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            zzfut zzfutVar2 = this.zzd;
            JobKt__JobKt.cancelChildren$default((Job) zzfutVar2.zzi, (CancellationException) null, 1, (Object) null);
            Mutex mutex2 = zzfutVar2.zzg;
            this.zza = mutex2;
            this.zzb = zzfutVar2;
            this.zzc = 1;
            if (mutex2.lock(null, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            zzfutVar = zzfutVar2;
            mutex = mutex2;
        }
        try {
            Iterator it = zzfutVar.zzd().values().iterator();
            while (it.hasNext()) {
                ((BluetoothGatt) it.next()).close();
            }
            zzfutVar.zzd().clear();
            zzfutVar.zzk = 0;
            Unit unit = Unit.INSTANCE;
            mutex.unlock(null);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            mutex.unlock(null);
            throw th;
        }
    }
}
