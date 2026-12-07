package com.heytap.sports.home;

import com.oplus.aiunit.vision.SportsHomeCalendarData;
import com.oplus.aiunit.vision.f2b;
import java.util.List;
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
@DebugMetadata(c = "com.heytap.sports.home.SportsHomeViewModel$queryCurrentMonthCalendar$1", f = "SportsHomeViewModel.kt", i = {}, l = {458}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class SportsHomeViewModel$queryCurrentMonthCalendar$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ SportsHomeViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportsHomeViewModel$queryCurrentMonthCalendar$1(SportsHomeViewModel sportsHomeViewModel, Continuation<? super SportsHomeViewModel$queryCurrentMonthCalendar$1> continuation) {
        super(2, continuation);
        this.this$0 = sportsHomeViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SportsHomeViewModel$queryCurrentMonthCalendar$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SportsHomeRepository sportsHomeRepository = this.this$0.repository;
            this.label = 1;
            obj = SportsHomeRepository.j(sportsHomeRepository, null, this, 1, null);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        SportsHomeViewModel sportsHomeViewModel = this.this$0;
        List list = (List) obj;
        f2b.o("SportsHomeViewModel", "sports home current month calendar:" + list.size());
        sportsHomeViewModel.D().postValue(new SportsHomeCalendarData(0L, list, 1, null));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SportsHomeViewModel$queryCurrentMonthCalendar$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
