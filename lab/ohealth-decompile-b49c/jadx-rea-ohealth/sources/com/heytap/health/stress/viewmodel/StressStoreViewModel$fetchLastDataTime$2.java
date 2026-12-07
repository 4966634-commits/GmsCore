package com.heytap.health.stress.viewmodel;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.stress.viewmodel.StressStoreViewModel", f = "StressStoreViewModel.kt", i = {}, l = {76}, m = "fetchLastDataTime", n = {}, s = {})
/* loaded from: classes11.dex */
public final class StressStoreViewModel$fetchLastDataTime$2 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ StressStoreViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StressStoreViewModel$fetchLastDataTime$2(StressStoreViewModel stressStoreViewModel, Continuation<? super StressStoreViewModel$fetchLastDataTime$2> continuation) {
        super(continuation);
        this.this$0 = stressStoreViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.w(this);
    }
}
