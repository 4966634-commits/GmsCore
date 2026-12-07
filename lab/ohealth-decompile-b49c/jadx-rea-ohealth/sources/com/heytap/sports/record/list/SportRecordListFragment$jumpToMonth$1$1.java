package com.heytap.sports.record.list;

import androidx.compose.foundation.lazy.LazyListState;
import com.cloud.sdk.cloudstorage.http.ServerException;
import com.oplus.aiunit.vision.f2b;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.list.SportRecordListFragment$jumpToMonth$1$1", f = "SportRecordListFragment.kt", i = {}, l = {ServerException.SERVICE_BLOCK_PUT_FAILED}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
final class SportRecordListFragment$jumpToMonth$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.IntRef $index;
    int label;
    final /* synthetic */ SportRecordListFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportRecordListFragment$jumpToMonth$1$1(Ref.IntRef intRef, SportRecordListFragment sportRecordListFragment, Continuation<? super SportRecordListFragment$jumpToMonth$1$1> continuation) {
        super(2, continuation);
        this.$index = intRef;
        this.this$0 = sportRecordListFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SportRecordListFragment$jumpToMonth$1$1(this.$index, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            f2b.c("SportRecordListFragment", "jumpToMonth(): scrollToItem=" + this.$index.element);
            LazyListState recordsListState = this.this$0.getRecordsListState();
            if (recordsListState != null) {
                int i2 = this.$index.element + 1;
                this.label = 1;
                if (LazyListState.scrollToItem$default(recordsListState, i2, 0, this, 2, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SportRecordListFragment$jumpToMonth$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
