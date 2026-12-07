package com.heytap.health.step.detail.ui.stephistory2.fragment;

import com.heytap.health.step.detail.ui.stephistory2.fragment.CalendarPanelFragment;
import com.heytap.health.watch.watchface.proto.Proto;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.step.detail.ui.stephistory2.fragment.CalendarPanelFragment$SimpleAdapter", f = "CalendarPanelFragment.kt", i = {0, 0, 1}, l = {Proto.SyncEventMessage.VIDEO_WF_VERSION_FIELD_NUMBER, 264}, m = "getMonthDes", n = {"firstDayOfMonth", "continueDays", "firstDayOfMonth"}, s = {"L$0", "I$0", "L$0"})
/* loaded from: classes11.dex */
public final class CalendarPanelFragment$SimpleAdapter$getMonthDes$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CalendarPanelFragment.SimpleAdapter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CalendarPanelFragment$SimpleAdapter$getMonthDes$1(CalendarPanelFragment.SimpleAdapter simpleAdapter, Continuation<? super CalendarPanelFragment$SimpleAdapter$getMonthDes$1> continuation) {
        super(continuation);
        this.this$0 = simpleAdapter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.B(null, this);
    }
}
