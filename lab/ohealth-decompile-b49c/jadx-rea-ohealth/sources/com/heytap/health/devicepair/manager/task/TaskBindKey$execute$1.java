package com.heytap.health.devicepair.manager.task;

import com.oplus.aiunit.vision.qkm;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.devicepair.manager.task.TaskBindKey", f = "TaskBindKey.kt", i = {1}, l = {39, 41}, m = "execute", n = {"resultData"}, s = {"L$0"})
/* loaded from: classes10.dex */
final class TaskBindKey$execute$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ qkm this$0;

    public TaskBindKey$execute$1(qkm qkmVar, Continuation<? super TaskBindKey$execute$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        throw null;
    }
}
