package com.oplus.aiunit.aikit.base.plugin.utils.pipelining;

import com.alibaba.fastjson.asm.Opcodes;
import com.oplus.aiunit.aikit.base.plugin.utils.pipelining.WorkerPoolTaskExecutor;
import com.oplus.aiunit.vision.buc;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@DebugMetadata(c = "com.oplus.aiunit.aikit.base.plugin.utils.pipelining.WorkerPoolTaskExecutor$Worker$run$1", f = "WorkerPoolTaskExecutor.kt", i = {0, 0}, l = {Opcodes.IFLE}, m = "invokeSuspend", n = {"currTask", "fairness"}, s = {"L$0", "I$0"})
/* loaded from: classes7.dex */
public final class WorkerPoolTaskExecutor$Worker$run$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int I$0;
    public Object L$0;
    public int label;
    public final /* synthetic */ WorkerPoolTaskExecutor.Worker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkerPoolTaskExecutor$Worker$run$1(WorkerPoolTaskExecutor.Worker worker, Continuation<? super WorkerPoolTaskExecutor$Worker$run$1> continuation) {
        super(2, continuation);
        this.this$0 = worker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new WorkerPoolTaskExecutor$Worker$run$1(this.this$0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0096  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x004f -> B:18:0x0052). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) {
        int i;
        a aVarF;
        WorkerPoolTaskExecutor workerPoolTaskExecutor;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            i = 0;
            if (i >= 16) {
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = this.I$0;
            a aVar = (a) this.L$0;
            ResultKt.throwOnFailure(obj);
            Boolean bool = (Boolean) obj;
            if (!this.this$0.f()) {
                if (Intrinsics.areEqual(bool, Boxing.boxBoolean(true)) && (aVarF = aVar.f()) != null && (workerPoolTaskExecutor = (WorkerPoolTaskExecutor) this.this$0.k.get()) != null) {
                    workerPoolTaskExecutor.B(aVarF);
                }
                a aVarD = this.this$0.j.d();
                if (aVarD == null) {
                    return Unit.INSTANCE;
                }
                this.this$0.i = aVarD;
                i++;
                if (i >= 16) {
                    this.this$0.j.a();
                    WorkerPoolTaskExecutor workerPoolTaskExecutor2 = (WorkerPoolTaskExecutor) this.this$0.k.get();
                    if (workerPoolTaskExecutor2 != null) {
                        workerPoolTaskExecutor2.B(this.this$0.i);
                    }
                    return Unit.INSTANCE;
                }
                if (!this.this$0.f()) {
                    return Unit.INSTANCE;
                }
                aVar = this.this$0.i;
                buc bucVarC = aVar.c();
                long timeout = bucVarC.getTimeout();
                WorkerPoolTaskExecutor$Worker$run$1$result$1$1 workerPoolTaskExecutor$Worker$run$1$result$1$1 = new WorkerPoolTaskExecutor$Worker$run$1$result$1$1(bucVarC, null);
                this.L$0 = aVar;
                this.I$0 = i;
                this.label = 1;
                obj = TimeoutKt.withTimeoutOrNull(timeout, workerPoolTaskExecutor$Worker$run$1$result$1$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Boolean bool2 = (Boolean) obj;
                if (!this.this$0.f()) {
                    return Unit.INSTANCE;
                }
            }
        }
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((WorkerPoolTaskExecutor$Worker$run$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
