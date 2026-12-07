package com.heytap.sports.record.list;

import androidx.compose.runtime.MutableState;
import com.heytap.databaseengine.model.TrackMetadataStat;
import java.util.LinkedHashMap;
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
@DebugMetadata(c = "com.heytap.sports.record.list.SportRecordListFragment$onLoadMoreSuccess$1", f = "SportRecordListFragment.kt", i = {}, l = {757}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class SportRecordListFragment$onLoadMoreSuccess$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<TrackMetadataStat> $list;
    Object L$0;
    int label;
    final /* synthetic */ SportRecordListFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SportRecordListFragment$onLoadMoreSuccess$1(SportRecordListFragment sportRecordListFragment, List<? extends TrackMetadataStat> list, Continuation<? super SportRecordListFragment$onLoadMoreSuccess$1> continuation) {
        super(2, continuation);
        this.this$0 = sportRecordListFragment;
        this.$list = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SportRecordListFragment$onLoadMoreSuccess$1(this.this$0, this.$list, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableState mutableState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MutableState mutableState2 = this.this$0.allRecordsData;
            SportRecordListFragment sportRecordListFragment = this.this$0;
            LinkedHashMap linkedHashMap = (LinkedHashMap) sportRecordListFragment.allRecordsData.getValue();
            List<TrackMetadataStat> list = this.$list;
            this.L$0 = mutableState2;
            this.label = 1;
            Object objJ2 = sportRecordListFragment.J2(linkedHashMap, list, this);
            if (objJ2 == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objJ2;
            mutableState = mutableState2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutableState = (MutableState) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        mutableState.setValue(obj);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SportRecordListFragment$onLoadMoreSuccess$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
