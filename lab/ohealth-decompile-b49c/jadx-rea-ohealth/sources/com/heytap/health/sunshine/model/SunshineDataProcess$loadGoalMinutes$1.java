package com.heytap.health.sunshine.model;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.sunshine.model.SunshineDataProcess", f = "SunshineDataProcess.kt", i = {0}, l = {63}, m = "loadGoalMinutes", n = {"ssoid"}, s = {"L$0"})
/* loaded from: classes11.dex */
public final class SunshineDataProcess$loadGoalMinutes$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SunshineDataProcess this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SunshineDataProcess$loadGoalMinutes$1(SunshineDataProcess sunshineDataProcess, Continuation<? super SunshineDataProcess$loadGoalMinutes$1> continuation) {
        super(continuation);
        this.this$0 = sunshineDataProcess;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.e(this);
    }
}
