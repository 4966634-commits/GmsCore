package com.google.android.gms.internal.wear_companion;

import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* loaded from: classes3.dex */
final class zzeez {
    private final Function1 zza;
    private final Mutex zzb;
    private zzeex zzc;

    public zzeez(Function1 producer) {
        Intrinsics.checkNotNullParameter(producer, "producer");
        this.zza = producer;
        this.zzb = MutexKt.Mutex$default(false, 1, null);
        this.zzc = new zzeew();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzc(Continuation continuation) throws Throwable {
        zzeey zzeeyVar;
        Mutex mutex;
        Mutex mutex2;
        Object objZza;
        if (continuation instanceof zzeey) {
            zzeeyVar = (zzeey) continuation;
            int i = zzeeyVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzeeyVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzeeyVar = new zzeey(this, continuation);
            }
        }
        Object obj = zzeeyVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzeeyVar.zzd;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                mutex = this.zzb;
                zzeeyVar.zza = mutex;
                zzeeyVar.zzd = 1;
                if (mutex.lock(null, zzeeyVar) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex2 = (Mutex) zzeeyVar.zza;
                try {
                    ResultKt.throwOnFailure(obj);
                    this.zzc = new zzeev(obj);
                    objZza = obj;
                    mutex = mutex2;
                    mutex.unlock(null);
                    return objZza;
                } catch (Throwable th) {
                    th = th;
                    mutex2.unlock(null);
                    throw th;
                }
            }
            Mutex mutex3 = (Mutex) zzeeyVar.zza;
            ResultKt.throwOnFailure(obj);
            mutex = mutex3;
            zzeex zzeexVar = this.zzc;
            if (zzeexVar instanceof zzeev) {
                objZza = ((zzeev) zzeexVar).zza();
                mutex.unlock(null);
                return objZza;
            }
            if (!(zzeexVar instanceof zzeew)) {
                throw new NoWhenBranchMatchedException();
            }
            Function1 function1 = this.zza;
            zzeeyVar.zza = mutex;
            zzeeyVar.zzd = 2;
            Object objInvoke = function1.invoke(zzeeyVar);
            if (objInvoke != coroutine_suspended) {
                mutex2 = mutex;
                obj = objInvoke;
                this.zzc = new zzeev(obj);
                objZza = obj;
                mutex = mutex2;
                mutex.unlock(null);
                return objZza;
            }
            return coroutine_suspended;
        } catch (Throwable th2) {
            th = th2;
            mutex2 = mutex;
            mutex2.unlock(null);
            throw th;
        }
    }

    public final Object zza(Continuation continuation) {
        zzeex zzeexVar = this.zzc;
        if (zzeexVar instanceof zzeev) {
            return ((zzeev) zzeexVar).zza();
        }
        if (zzeexVar instanceof zzeew) {
            return zzc(continuation);
        }
        throw new NoWhenBranchMatchedException();
    }
}
