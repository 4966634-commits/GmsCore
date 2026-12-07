package com.heytap.health.step.detail.ui.stephistory2.fragment;

import android.widget.TextView;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.health.step.detail.ui.stephistory2.fragment.CalendarPanelFragment;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.step.detail.ui.stephistory2.fragment.CalendarPanelFragment$SimpleAdapter$buildMonthViewAdapter$1$reflateMonthLayout$1", f = "CalendarPanelFragment.kt", i = {}, l = {FitnessProto$FitnessCmdId.CMD_SUNLIGHT_STAT_VALUE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class CalendarPanelFragment$SimpleAdapter$buildMonthViewAdapter$1$reflateMonthLayout$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ LocalDate $firstDayOfMonth;
    final /* synthetic */ TextView $textDescView;
    Object L$0;
    int label;
    final /* synthetic */ CalendarPanelFragment.SimpleAdapter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CalendarPanelFragment$SimpleAdapter$buildMonthViewAdapter$1$reflateMonthLayout$1(TextView textView, CalendarPanelFragment.SimpleAdapter simpleAdapter, LocalDate localDate, Continuation<? super CalendarPanelFragment$SimpleAdapter$buildMonthViewAdapter$1$reflateMonthLayout$1> continuation) {
        super(2, continuation);
        this.$textDescView = textView;
        this.this$0 = simpleAdapter;
        this.$firstDayOfMonth = localDate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CalendarPanelFragment$SimpleAdapter$buildMonthViewAdapter$1$reflateMonthLayout$1(this.$textDescView, this.this$0, this.$firstDayOfMonth, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TextView textView;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            TextView textView2 = this.$textDescView;
            if (textView2 != null) {
                CalendarPanelFragment.SimpleAdapter simpleAdapter = this.this$0;
                LocalDate localDate = this.$firstDayOfMonth;
                this.L$0 = textView2;
                this.label = 1;
                Object objB = simpleAdapter.B(localDate, this);
                if (objB == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objB;
                textView = textView2;
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        textView = (TextView) this.L$0;
        ResultKt.throwOnFailure(obj);
        textView.setText((CharSequence) obj);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CalendarPanelFragment$SimpleAdapter$buildMonthViewAdapter$1$reflateMonthLayout$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
