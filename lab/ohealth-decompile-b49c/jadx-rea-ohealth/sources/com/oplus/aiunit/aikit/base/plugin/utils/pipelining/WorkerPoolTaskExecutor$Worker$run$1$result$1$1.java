package com.oplus.aiunit.aikit.base.plugin.utils.pipelining;

import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.vision.buc;
import com.oplus.aiunit.vision.bvc;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@DebugMetadata(c = "com.oplus.aiunit.aikit.base.plugin.utils.pipelining.WorkerPoolTaskExecutor$Worker$run$1$result$1$1", f = "WorkerPoolTaskExecutor.kt", i = {0}, l = {ScreenMirrorSportProto.OPPO_SPORT_TYPE.STAIR_CLIMBER_VALUE}, m = "invokeSuspend", n = {"$this$withTimeoutOrNull"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nWorkerPoolTaskExecutor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WorkerPoolTaskExecutor.kt\ncom/oplus/aiunit/aikit/base/plugin/utils/pipelining/WorkerPoolTaskExecutor$Worker$run$1$result$1$1\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 FuncUtils.kt\ncom/oplus/aiunit/aikit/base/plugin/utils/pipelining/FuncUtilsKt\n*L\n1#1,231:1\n314#2,9:232\n323#2,2:249\n10#3,8:241\n*S KotlinDebug\n*F\n+ 1 WorkerPoolTaskExecutor.kt\ncom/oplus/aiunit/aikit/base/plugin/utils/pipelining/WorkerPoolTaskExecutor$Worker$run$1$result$1$1\n*L\n159#1:232,9\n159#1:249,2\n161#1:241,8\n*E\n"})
/* loaded from: classes7.dex */
public final class WorkerPoolTaskExecutor$Worker$run$1$result$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ buc $node;
    private /* synthetic */ Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkerPoolTaskExecutor$Worker$run$1$result$1$1(buc bucVar, Continuation<? super WorkerPoolTaskExecutor$Worker$run$1$result$1$1> continuation) {
        super(2, continuation);
        this.$node = bucVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        WorkerPoolTaskExecutor$Worker$run$1$result$1$1 workerPoolTaskExecutor$Worker$run$1$result$1$1 = new WorkerPoolTaskExecutor$Worker$run$1$result$1$1(this.$node, continuation);
        workerPoolTaskExecutor$Worker$run$1$result$1$1.L$0 = obj;
        return workerPoolTaskExecutor$Worker$run$1$result$1$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws InterruptedException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        buc bucVar = this.$node;
        this.L$0 = coroutineScope;
        this.L$1 = bucVar;
        this.label = 1;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(this), 1);
        cancellableContinuationImpl.initCancellability();
        bvc bvcVar = new bvc(coroutineScope, JobKt.getJob(coroutineScope.getCoroutineContext()), cancellableContinuationImpl);
        try {
            Result.Companion companion = Result.INSTANCE;
            bucVar.b(bvcVar);
            Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (InterruptedException e) {
            throw e;
        } catch (CancellationException e2) {
            throw e2;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(this);
        }
        return result == coroutine_suspended ? coroutine_suspended : result;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Boolean> continuation) {
        return ((WorkerPoolTaskExecutor$Worker$run$1$result$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
