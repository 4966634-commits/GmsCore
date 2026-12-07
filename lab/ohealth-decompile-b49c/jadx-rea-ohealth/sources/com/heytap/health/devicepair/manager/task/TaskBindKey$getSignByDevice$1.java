package com.heytap.health.devicepair.manager.task;

import com.oplus.aiunit.vision.qkm;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.devicepair.manager.task.TaskBindKey", f = "TaskBindKey.kt", i = {0}, l = {82}, m = "getSignByDevice", n = {"$i$a$-runCatching-TaskBindKey$getSignByDevice$signRsp$1"}, s = {"I$0"})
/* loaded from: classes10.dex */
final class TaskBindKey$getSignByDevice$1 extends ContinuationImpl {
    int I$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ qkm this$0;

    public TaskBindKey$getSignByDevice$1(qkm qkmVar, Continuation<? super TaskBindKey$getSignByDevice$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return qkm.p(null, this);
    }
}
