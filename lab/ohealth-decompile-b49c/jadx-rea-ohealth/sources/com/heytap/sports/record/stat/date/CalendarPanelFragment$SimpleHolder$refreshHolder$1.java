package com.heytap.sports.record.stat.date;

import android.view.View;
import android.view.ViewGroup;
import com.heytap.sports.record.stat.date.CalendarPanelFragment;
import com.oplus.aiunit.vision.uv7;
import java.time.LocalDate;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.stat.date.CalendarPanelFragment$SimpleHolder$refreshHolder$1", f = "CalendarPanelFragment.kt", i = {}, l = {354}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class CalendarPanelFragment$SimpleHolder$refreshHolder$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ LocalDate $firstDayOfMonth;
    final /* synthetic */ uv7 $monthBuilder;
    int label;
    final /* synthetic */ CalendarPanelFragment this$0;
    final /* synthetic */ CalendarPanelFragment.SimpleHolder this$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CalendarPanelFragment$SimpleHolder$refreshHolder$1(CalendarPanelFragment calendarPanelFragment, LocalDate localDate, uv7 uv7Var, CalendarPanelFragment.SimpleHolder simpleHolder, Continuation<? super CalendarPanelFragment$SimpleHolder$refreshHolder$1> continuation) {
        super(2, continuation);
        this.this$0 = calendarPanelFragment;
        this.$firstDayOfMonth = localDate;
        this.$monthBuilder = uv7Var;
        this.this$1 = simpleHolder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CalendarPanelFragment$SimpleHolder$refreshHolder$1(this.this$0, this.$firstDayOfMonth, this.$monthBuilder, this.this$1, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CalendarPanelFragment calendarPanelFragment = this.this$0;
            LocalDate localDate = this.$firstDayOfMonth;
            Intrinsics.checkNotNull(localDate);
            this.label = 1;
            obj = calendarPanelFragment.fetchCurMonthStatData(localDate, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        uv7 uv7Var = this.$monthBuilder;
        View view = this.this$1.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        LocalDate date = this.this$1.getDate();
        Intrinsics.checkNotNull(date);
        uv7Var.d((ViewGroup) view, date, (Set) obj);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CalendarPanelFragment$SimpleHolder$refreshHolder$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
