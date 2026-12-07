package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.sync.Mutex;

/* loaded from: classes3.dex */
final class zzgbz extends SuspendLambda implements Function2 {
    Object zza;
    Object zzb;
    Object zzc;
    int zzd;
    /* synthetic */ boolean zze;
    final /* synthetic */ zzgch zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgbz(zzgch zzgchVar, Continuation continuation) {
        super(2, continuation);
        this.zzf = zzgchVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzgbz zzgbzVar = new zzgbz(this.zzf, continuation);
        zzgbzVar.zze = ((Boolean) obj).booleanValue();
        return zzgbzVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((zzgbz) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0085, code lost:
    
        if (r1.emit(r8, r7) != r0) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0074 A[Catch: all -> 0x0088, TRY_LEAVE, TryCatch #1 {all -> 0x0088, blocks: (B:23:0x0069, B:25:0x0074), top: B:41:0x0069 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Mutex mutex;
        zzgch zzgchVar;
        boolean z;
        Throwable th;
        Mutex mutex2;
        zzgch zzgchVar2;
        Mutex mutex3;
        zzgcx zzgcxVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzd;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                boolean z2 = this.zze;
                zzgch zzgchVar3 = this.zzf;
                mutex = zzgchVar3.zzm;
                this.zza = mutex;
                this.zzb = zzgchVar3;
                this.zzd = 1;
                if (mutex.lock(null, this) != coroutine_suspended) {
                    zzgchVar = zzgchVar3;
                    z = z2;
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i != 2) {
                    mutex2 = (Mutex) this.zza;
                    try {
                        ResultKt.throwOnFailure(obj);
                        Unit unit = Unit.INSTANCE;
                        mutex2.unlock(null);
                        return Unit.INSTANCE;
                    } catch (Throwable th2) {
                        th = th2;
                        mutex2.unlock(null);
                        throw th;
                    }
                }
                zzgchVar = (zzgch) this.zzc;
                zzgchVar2 = (zzgch) this.zzb;
                mutex3 = (Mutex) this.zza;
                try {
                    ResultKt.throwOnFailure(obj);
                    try {
                        zzgchVar.zzp = (zzgcx) obj;
                        zzgcxVar = zzgchVar2.zzp;
                        if (zzgcxVar != null) {
                            MutableSharedFlow mutableSharedFlow = zzgchVar2.zzq;
                            this.zza = mutex3;
                            this.zzb = null;
                            this.zzc = null;
                            this.zzd = 3;
                        }
                        mutex2 = mutex3;
                        Unit unit2 = Unit.INSTANCE;
                        mutex2.unlock(null);
                        return Unit.INSTANCE;
                    } catch (Throwable th3) {
                        th = th3;
                        mutex2 = mutex3;
                        mutex2.unlock(null);
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    mutex2 = mutex3;
                    mutex2.unlock(null);
                    throw th;
                }
            }
            boolean z3 = this.zze;
            zzgch zzgchVar4 = (zzgch) this.zzb;
            mutex = (Mutex) this.zza;
            ResultKt.throwOnFailure(obj);
            z = z3;
            zzgchVar = zzgchVar4;
            this.zza = mutex;
            this.zzb = zzgchVar;
            this.zzc = zzgchVar;
            this.zzd = 2;
            obj = zzgchVar.zzz(z, this);
            if (obj != coroutine_suspended) {
                zzgchVar2 = zzgchVar;
                mutex3 = mutex;
                zzgchVar.zzp = (zzgcx) obj;
                zzgcxVar = zzgchVar2.zzp;
                if (zzgcxVar != null) {
                }
                mutex2 = mutex3;
                Unit unit22 = Unit.INSTANCE;
                mutex2.unlock(null);
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        } catch (Throwable th5) {
            th = th5;
            mutex2 = mutex;
            mutex2.unlock(null);
            throw th;
        }
    }
}
