package com.heytap.health.cervical_vertebra.repository;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.cervical_vertebra.repository.CSRepository", f = "CSRepository.kt", i = {0, 0, 0, 0}, l = {63}, m = "fetchCSData", n = {"dataList", "type", "startTime", "endTime"}, s = {"L$0", "I$0", "J$0", "J$1"})
/* loaded from: classes8.dex */
public final class CSRepository$fetchCSData$1 extends ContinuationImpl {
    int I$0;
    long J$0;
    long J$1;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CSRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CSRepository$fetchCSData$1(CSRepository cSRepository, Continuation<? super CSRepository$fetchCSData$1> continuation) {
        super(continuation);
        this.this$0 = cSRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a(0, 0L, 0L, this);
    }
}
