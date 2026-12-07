package com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui.SleepAllRestViewModel", f = "SleepAllRestViewModel.kt", i = {0, 1}, l = {71, 71}, m = "deleteSelectedRest", n = {"delDatas", "delDatas"}, s = {"L$0", "L$0"})
/* loaded from: classes11.dex */
public final class SleepAllRestViewModel$deleteSelectedRest$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SleepAllRestViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SleepAllRestViewModel$deleteSelectedRest$1(SleepAllRestViewModel sleepAllRestViewModel, Continuation<? super SleepAllRestViewModel$deleteSelectedRest$1> continuation) {
        super(continuation);
        this.this$0 = sleepAllRestViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.N0(this);
    }
}
