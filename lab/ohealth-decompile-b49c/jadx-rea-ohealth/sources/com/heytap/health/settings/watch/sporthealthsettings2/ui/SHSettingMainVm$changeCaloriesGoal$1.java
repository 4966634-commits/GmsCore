package com.heytap.health.settings.watch.sporthealthsettings2.ui;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingMainVm", f = "SHSettingMainVm.kt", i = {0, 1}, l = {187, 183}, m = "changeCaloriesGoal", n = {"caloriesGoal", "caloriesGoal"}, s = {"I$0", "I$0"})
/* loaded from: classes11.dex */
public final class SHSettingMainVm$changeCaloriesGoal$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SHSettingMainVm this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SHSettingMainVm$changeCaloriesGoal$1(SHSettingMainVm sHSettingMainVm, Continuation<? super SHSettingMainVm$changeCaloriesGoal$1> continuation) {
        super(continuation);
        this.this$0 = sHSettingMainVm;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.J0(0, this);
    }
}
