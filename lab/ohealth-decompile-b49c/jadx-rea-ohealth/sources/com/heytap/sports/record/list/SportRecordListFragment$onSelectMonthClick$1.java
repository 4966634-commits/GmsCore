package com.heytap.sports.record.list;

import com.heytap.sports.record.list.vm.SportRecordListViewModel;
import java.time.LocalDate;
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
@DebugMetadata(c = "com.heytap.sports.record.list.SportRecordListFragment$onSelectMonthClick$1", f = "SportRecordListFragment.kt", i = {}, l = {451}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class SportRecordListFragment$onSelectMonthClick$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ LocalDate $selectDate;
    Object L$0;
    int label;
    final /* synthetic */ SportRecordListFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportRecordListFragment$onSelectMonthClick$1(SportRecordListFragment sportRecordListFragment, LocalDate localDate, Continuation<? super SportRecordListFragment$onSelectMonthClick$1> continuation) {
        super(2, continuation);
        this.this$0 = sportRecordListFragment;
        this.$selectDate = localDate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SportRecordListFragment$onSelectMonthClick$1(this.this$0, this.$selectDate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SportRecordListFragment sportRecordListFragment;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SportRecordListFragment sportRecordListFragment2 = this.this$0;
            SportRecordListViewModel sportRecordListViewModelM2 = sportRecordListFragment2.m2();
            int i2 = this.this$0.mSportMode;
            this.L$0 = sportRecordListFragment2;
            this.label = 1;
            Object objW = sportRecordListViewModelM2.w(i2, this);
            if (objW == coroutine_suspended) {
                return coroutine_suspended;
            }
            sportRecordListFragment = sportRecordListFragment2;
            obj = objW;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sportRecordListFragment = (SportRecordListFragment) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        sportRecordListFragment.mRecordStartTime = (Long) obj;
        SportRecordListFragment sportRecordListFragment3 = this.this$0;
        LocalDate localDate = this.$selectDate;
        Intrinsics.checkNotNull(localDate);
        sportRecordListFragment3.d3(localDate);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SportRecordListFragment$onSelectMonthClick$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
