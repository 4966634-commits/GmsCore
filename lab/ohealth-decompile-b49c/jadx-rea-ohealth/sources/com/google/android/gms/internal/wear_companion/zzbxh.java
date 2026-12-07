package com.google.android.gms.internal.wear_companion;

import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;

/* loaded from: classes3.dex */
final class zzbxh extends SuspendLambda implements Function2 {
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zzbxj zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbxh(zzbxj zzbxjVar, Continuation continuation) {
        super(2, continuation);
        this.zzd = zzbxjVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzbxh(this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbxh) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0067 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:6:0x0014, B:16:0x005b, B:18:0x0067, B:20:0x0078, B:19:0x006e), top: B:30:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006e A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:6:0x0014, B:16:0x005b, B:18:0x0067, B:20:0x0078, B:19:0x006e), top: B:30:0x0014 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        zzbxj zzbxjVar;
        Mutex mutex;
        Throwable th;
        Mutex mutex2;
        zzbxj zzbxjVar2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzc;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                zzbxjVar = this.zzd;
                mutex = zzbxjVar.zzl;
                this.zza = mutex;
                this.zzb = zzbxjVar;
                this.zzc = 1;
                if (mutex.lock(null, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                zzbxjVar2 = (zzbxj) this.zzb;
                mutex2 = (Mutex) this.zza;
                try {
                    ResultKt.throwOnFailure(obj);
                    if (((Set) obj).contains(zzbxjVar2.zzg)) {
                        zzbxjVar2.zzp = false;
                        zzbxjVar2.zzF(null);
                        zzbxjVar2.zzD();
                    } else {
                        zzbxjVar2.zzp = true;
                        zzbxjVar2.zzG();
                    }
                    Unit unit = Unit.INSTANCE;
                    mutex2.unlock(null);
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    mutex2.unlock(null);
                    throw th;
                }
            }
            zzbxj zzbxjVar3 = (zzbxj) this.zzb;
            Mutex mutex3 = (Mutex) this.zza;
            ResultKt.throwOnFailure(obj);
            zzbxjVar = zzbxjVar3;
            mutex = mutex3;
            zzbib zzbibVar = zzbxjVar.zzc;
            String str = zzbxj.zzt;
            Intrinsics.checkNotNullExpressionValue(str, "access$getBATTERY_API_V2_CAPABILITY$cp(...)");
            this.zza = mutex;
            this.zzb = zzbxjVar;
            this.zzc = 2;
            Object objZzc = zzbibVar.zzc(str, true, this);
            if (objZzc != coroutine_suspended) {
                zzbxjVar2 = zzbxjVar;
                obj = objZzc;
                mutex2 = mutex;
                if (((Set) obj).contains(zzbxjVar2.zzg)) {
                }
                Unit unit2 = Unit.INSTANCE;
                mutex2.unlock(null);
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        } catch (Throwable th3) {
            th = th3;
            mutex2 = mutex;
            mutex2.unlock(null);
            throw th;
        }
    }
}
