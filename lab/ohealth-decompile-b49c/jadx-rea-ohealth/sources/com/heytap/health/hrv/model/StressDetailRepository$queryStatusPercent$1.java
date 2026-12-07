package com.heytap.health.hrv.model;

import com.heytap.accessory.constant.Constants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.hrv.model.StressDetailRepository", f = "StressDetailRepository.kt", i = {0, 0, 0}, l = {194}, m = "queryStatusPercent", n = {Constants.EXTRA_PARAMS, "avgStatus", "$i$a$-runCatching-StressDetailRepository$queryStatusPercent$2"}, s = {"L$0", "I$0", "I$1"})
/* loaded from: classes10.dex */
public final class StressDetailRepository$queryStatusPercent$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ StressDetailRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StressDetailRepository$queryStatusPercent$1(StressDetailRepository stressDetailRepository, Continuation<? super StressDetailRepository$queryStatusPercent$1> continuation) {
        super(continuation);
        this.this$0 = stressDetailRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.h(0, this);
    }
}
