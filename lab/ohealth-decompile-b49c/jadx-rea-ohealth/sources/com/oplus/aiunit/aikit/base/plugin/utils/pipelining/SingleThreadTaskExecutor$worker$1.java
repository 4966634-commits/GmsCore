package com.oplus.aiunit.aikit.base.plugin.utils.pipelining;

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

@DebugMetadata(c = "com.oplus.aiunit.aikit.base.plugin.utils.pipelining.SingleThreadTaskExecutor$worker$1", f = "SingleThreadTaskExecutor.kt", i = {1}, l = {33, 35, 51}, m = "invokeSuspend", n = {"currTask"}, s = {"L$0"})
/* loaded from: classes7.dex */
final class SingleThreadTaskExecutor$worker$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Object L$0;
    public int label;
    public final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleThreadTaskExecutor$worker$1(b bVar, Continuation<? super SingleThreadTaskExecutor$worker$1> continuation) {
        super(2, continuation);
        this.this$0 = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new SingleThreadTaskExecutor$worker$1(this.this$0, continuation);
    }

    /* JADX WARN: Path cross not found for [B:33:0x0082, B:13:0x002a], limit reached: 31 */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0070  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0046 -> B:13:0x002a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0078 -> B:13:0x002a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x007f -> B:13:0x002a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x008c -> B:13:0x002a). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) {
        a aVar;
        a aVarF;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                aVar = (a) obj;
                if (aVar == null) {
                }
                return coroutine_suspended;
            }
            if (i == 2) {
                aVar = (a) this.L$0;
                ResultKt.throwOnFailure(obj);
                Boolean bool = (Boolean) obj;
                if (this.this$0.i.getAcquire()) {
                    if (Intrinsics.areEqual(bool, Boxing.boxBoolean(true)) && (aVarF = aVar.f()) != null) {
                        b bVar = this.this$0;
                        this.L$0 = null;
                        this.label = 3;
                        if (bVar.S(aVarF, this) != coroutine_suspended) {
                        }
                        return coroutine_suspended;
                    }
                    if (!this.this$0.i.getAcquire()) {
                        b bVar2 = this.this$0;
                        this.L$0 = null;
                        this.label = 1;
                        obj = bVar2.T(this);
                        if (obj != coroutine_suspended) {
                            aVar = (a) obj;
                            if (aVar == null) {
                                buc bucVarC = aVar.c();
                                long timeout = bucVarC.getTimeout();
                                SingleThreadTaskExecutor$worker$1$result$1$1 singleThreadTaskExecutor$worker$1$result$1$1 = new SingleThreadTaskExecutor$worker$1$result$1$1(bucVarC, null);
                                this.L$0 = aVar;
                                this.label = 2;
                                obj = TimeoutKt.withTimeoutOrNull(timeout, singleThreadTaskExecutor$worker$1$result$1$1, this);
                                if (obj != coroutine_suspended) {
                                    Boolean bool2 = (Boolean) obj;
                                    if (this.this$0.i.getAcquire()) {
                                    }
                                }
                            } else if (!this.this$0.i.getAcquire()) {
                            }
                        }
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
        ResultKt.throwOnFailure(obj);
        if (!this.this$0.i.getAcquire()) {
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((SingleThreadTaskExecutor$worker$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
