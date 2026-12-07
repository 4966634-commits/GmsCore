package com.heytap.sports.record.stat.vm;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.stat.vm.CalendarPanelViewModel", f = "CalendarPanelViewModel.kt", i = {0, 0, 0, 0, 0}, l = {30}, m = "loadDataForDate", n = {"dateKey", "fun0", "sportType", "startTime", "endTime"}, s = {"L$0", "L$1", "I$0", "J$0", "J$1"})
/* loaded from: classes7.dex */
public final class CalendarPanelViewModel$loadDataForDate$1 extends ContinuationImpl {
    int I$0;
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CalendarPanelViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CalendarPanelViewModel$loadDataForDate$1(CalendarPanelViewModel calendarPanelViewModel, Continuation<? super CalendarPanelViewModel$loadDataForDate$1> continuation) {
        super(continuation);
        this.this$0 = calendarPanelViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.v(null, 0, 0L, 0L, this);
    }
}
