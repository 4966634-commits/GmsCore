package com.heytap.health.sunshine.model;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.sunshine.model.SunshineRepository", f = "SunshineRepository.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {109, 123}, m = "fetchStatData", n = {"details", "dataReadOption", "startTime", "endTime", "groupUnitType", "details", "dataReadOption", "startTime", "endTime", "groupUnitType"}, s = {"L$0", "L$1", "J$0", "J$1", "I$0", "L$0", "L$1", "J$0", "J$1", "I$0"})
/* loaded from: classes11.dex */
public final class SunshineRepository$fetchStatData$1 extends ContinuationImpl {
    int I$0;
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SunshineRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SunshineRepository$fetchStatData$1(SunshineRepository sunshineRepository, Continuation<? super SunshineRepository$fetchStatData$1> continuation) {
        super(continuation);
        this.this$0 = sunshineRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.g(0L, 0L, 0, this);
    }
}
