package com.heytap.sports.record.load.cards;

import androidx.compose.runtime.MutableState;
import com.heytap.databaseengine.model.exerciseload.ExerciseLoad;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.load.cards.ExerciseLoadChartCard$MyChart$8$1", f = "ExerciseLoadChartCard.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class ExerciseLoadChartCard$MyChart$8$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<ExerciseLoad> $list;
    final /* synthetic */ MutableState<Boolean> $shouldSetDefaultMarker;
    int label;
    final /* synthetic */ ExerciseLoadChartCard this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExerciseLoadChartCard$MyChart$8$1(MutableState<Boolean> mutableState, List<ExerciseLoad> list, ExerciseLoadChartCard exerciseLoadChartCard, Continuation<? super ExerciseLoadChartCard$MyChart$8$1> continuation) {
        super(2, continuation);
        this.$shouldSetDefaultMarker = mutableState;
        this.$list = list;
        this.this$0 = exerciseLoadChartCard;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ExerciseLoadChartCard$MyChart$8$1(this.$shouldSetDefaultMarker, this.$list, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.$shouldSetDefaultMarker.setValue(Boxing.boxBoolean(!this.$list.isEmpty() && Intrinsics.areEqual(this.this$0.clickMarker.getValue(), ExerciseLoadChartCard.D)));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ExerciseLoadChartCard$MyChart$8$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
