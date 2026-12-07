package com.heytap.device.data.sporthealth;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.device.data.sporthealth.ActionPrSnapshotRepository", f = "ActionPrSnapshotRepository.kt", i = {0, 0}, l = {45}, m = "loadSnapshot", n = {"ssoid", "option"}, s = {"L$0", "L$1"})
/* loaded from: classes8.dex */
public final class ActionPrSnapshotRepository$loadSnapshot$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ActionPrSnapshotRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActionPrSnapshotRepository$loadSnapshot$1(ActionPrSnapshotRepository actionPrSnapshotRepository, Continuation<? super ActionPrSnapshotRepository$loadSnapshot$1> continuation) {
        super(continuation);
        this.this$0 = actionPrSnapshotRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a(this);
    }
}
