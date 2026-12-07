package com.heytap.health.step.detail.ui.stephistory2.fragment;

import com.heytap.health.step.detail.ui.stephistory2.fragment.CalendarPanelFragment;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.step.detail.ui.stephistory2.fragment.CalendarPanelFragment$SimpleAdapter", f = "CalendarPanelFragment.kt", i = {0}, l = {270}, m = "countReachGoalDays", n = {"date"}, s = {"L$0"})
/* loaded from: classes11.dex */
public final class CalendarPanelFragment$SimpleAdapter$countReachGoalDays$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CalendarPanelFragment.SimpleAdapter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CalendarPanelFragment$SimpleAdapter$countReachGoalDays$1(CalendarPanelFragment.SimpleAdapter simpleAdapter, Continuation<? super CalendarPanelFragment$SimpleAdapter$countReachGoalDays$1> continuation) {
        super(continuation);
        this.this$0 = simpleAdapter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.z(null, this);
    }
}
