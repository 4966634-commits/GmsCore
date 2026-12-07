package com.heytap.health.sleep.snore.arithmetic;

import com.oplus.aiunit.vision.f2b;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.sync.Mutex;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.sleep.snore.arithmetic.OsaProcess$calculate2$1", f = "OsaProcess.kt", i = {0, 0, 1, 1, 1}, l = {276, 68}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$i$f$withLock", "$this$withLock_u24default$iv", "$i$f$withLock", "$i$a$-withLock$default-OsaProcess$calculate2$1$1"}, s = {"L$0", "I$0", "L$0", "I$0", "I$1"})
@SourceDebugExtension({"SMAP\nOsaProcess.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OsaProcess.kt\ncom/heytap/health/sleep/snore/arithmetic/OsaProcess$calculate2$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,270:1\n116#2,11:271\n*S KotlinDebug\n*F\n+ 1 OsaProcess.kt\ncom/heytap/health/sleep/snore/arithmetic/OsaProcess$calculate2$1\n*L\n67#1:271,11\n*E\n"})
/* loaded from: classes11.dex */
public final class OsaProcess$calculate2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $endTime;
    final /* synthetic */ long $startTime;
    int I$0;
    int I$1;
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ OsaProcess this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OsaProcess$calculate2$1(OsaProcess osaProcess, long j, long j2, Continuation<? super OsaProcess$calculate2$1> continuation) {
        super(2, continuation);
        this.this$0 = osaProcess;
        this.$startTime = j;
        this.$endTime = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OsaProcess$calculate2$1(this.this$0, this.$startTime, this.$endTime, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Mutex mutex;
        long j;
        long j2;
        OsaProcess osaProcess;
        int i;
        Throwable th;
        Mutex mutex2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                mutex = this.this$0.mutex;
                OsaProcess osaProcess2 = this.this$0;
                j = this.$startTime;
                long j3 = this.$endTime;
                this.L$0 = mutex;
                this.L$1 = osaProcess2;
                this.J$0 = j;
                this.J$1 = j3;
                this.I$0 = 0;
                this.label = 1;
                if (mutex.lock(null, this) != coroutine_suspended) {
                    j2 = j3;
                    osaProcess = osaProcess2;
                    i = 0;
                }
                return coroutine_suspended;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex2 = (Mutex) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    f2b.o("OsaProcess", "Result is " + ((Unit) obj));
                    Unit unit = Unit.INSTANCE;
                    mutex2.unlock(null);
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    mutex2.unlock(null);
                    throw th;
                }
            }
            i = this.I$0;
            long j4 = this.J$1;
            j = this.J$0;
            OsaProcess osaProcess3 = (OsaProcess) this.L$1;
            Mutex mutex3 = (Mutex) this.L$0;
            ResultKt.throwOnFailure(obj);
            mutex = mutex3;
            j2 = j4;
            osaProcess = osaProcess3;
            OsaProcess$calculate2$1$1$result$1 osaProcess$calculate2$1$1$result$1 = new OsaProcess$calculate2$1$1$result$1(osaProcess, j, j2, null);
            this.L$0 = mutex;
            this.L$1 = null;
            this.I$0 = i;
            this.I$1 = 0;
            this.label = 2;
            Object objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(20000L, osaProcess$calculate2$1$1$result$1, this);
            if (objWithTimeoutOrNull != coroutine_suspended) {
                Mutex mutex4 = mutex;
                obj = objWithTimeoutOrNull;
                mutex2 = mutex4;
                f2b.o("OsaProcess", "Result is " + ((Unit) obj));
                Unit unit2 = Unit.INSTANCE;
                mutex2.unlock(null);
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        } catch (Throwable th3) {
            Mutex mutex5 = mutex;
            th = th3;
            mutex2 = mutex5;
            mutex2.unlock(null);
            throw th;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OsaProcess$calculate2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
