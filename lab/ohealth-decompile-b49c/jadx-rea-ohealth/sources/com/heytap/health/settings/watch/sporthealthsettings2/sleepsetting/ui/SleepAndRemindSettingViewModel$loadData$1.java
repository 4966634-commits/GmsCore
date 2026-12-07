package com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui.SleepAndRemindSettingViewModel", f = "SleepAndRemindViewModel.kt", i = {0, 0}, l = {126}, m = "loadData", n = {"stateHandle", "wait"}, s = {"L$0", "L$1"})
/* loaded from: classes11.dex */
public final class SleepAndRemindSettingViewModel$loadData$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SleepAndRemindSettingViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SleepAndRemindSettingViewModel$loadData$1(SleepAndRemindSettingViewModel sleepAndRemindSettingViewModel, Continuation<? super SleepAndRemindSettingViewModel$loadData$1> continuation) {
        super(continuation);
        this.this$0 = sleepAndRemindSettingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.I(null, this);
    }
}
