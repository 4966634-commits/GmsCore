package com.heytap.health.menstrual_period.viewmodel;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.menstrual_period.viewmodel.PeriodSettingViewModel", f = "PeriodSettingViewModel.kt", i = {}, l = {77}, m = "clearPeriodDataWithCoroutine", n = {}, s = {})
/* loaded from: classes10.dex */
public final class PeriodSettingViewModel$clearPeriodDataWithCoroutine$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PeriodSettingViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PeriodSettingViewModel$clearPeriodDataWithCoroutine$1(PeriodSettingViewModel periodSettingViewModel, Continuation<? super PeriodSettingViewModel$clearPeriodDataWithCoroutine$1> continuation) {
        super(continuation);
        this.this$0 = periodSettingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.v(this);
    }
}
