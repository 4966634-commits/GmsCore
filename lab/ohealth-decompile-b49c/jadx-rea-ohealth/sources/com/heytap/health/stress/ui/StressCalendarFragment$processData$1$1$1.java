package com.heytap.health.stress.ui;

import androidx.recyclerview.widget.RecyclerView;
import com.heytap.databaseengine.model.stress.StressDataStat;
import com.heytap.health.stress.ui.StressCalendarFragment;
import com.oplus.aiunit.vision.f2b;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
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
@DebugMetadata(c = "com.heytap.health.stress.ui.StressCalendarFragment$processData$1$1$1", f = "StressCalendarFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class StressCalendarFragment$processData$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Map<LocalDate, List<StressDataStat>> $mapByData;
    final /* synthetic */ List<StressDataStat> $this_apply;
    int label;
    final /* synthetic */ StressCalendarFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public StressCalendarFragment$processData$1$1$1(StressCalendarFragment stressCalendarFragment, List<? extends StressDataStat> list, Map<LocalDate, ? extends List<? extends StressDataStat>> map, Continuation<? super StressCalendarFragment$processData$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = stressCalendarFragment;
        this.$this_apply = list;
        this.$mapByData = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StressCalendarFragment$processData$1$1$1(this.this$0, this.$this_apply, this.$mapByData, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        RecyclerView recyclerView = this.this$0.mRecyclerView;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView = null;
        }
        if (recyclerView.getAdapter() instanceof StressCalendarFragment.SimpleAdapter) {
            f2b.o(StressCalendarFragment.TAG, "refreshMonthView,data size:" + this.$this_apply.size());
            RecyclerView recyclerView3 = this.this$0.mRecyclerView;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            } else {
                recyclerView2 = recyclerView3;
            }
            RecyclerView.Adapter adapter = recyclerView2.getAdapter();
            Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.heytap.health.stress.ui.StressCalendarFragment.SimpleAdapter");
            ((StressCalendarFragment.SimpleAdapter) adapter).y(this.$mapByData);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((StressCalendarFragment$processData$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
