package com.heytap.sports.record.load;

import com.oplus.aiunit.vision.y67;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.load.ExerciseLoadFragment$onDateChange$1", f = "ExerciseLoadFragment.kt", i = {0}, l = {129}, m = "invokeSuspend", n = {"timePair"}, s = {"L$0"})
/* loaded from: classes7.dex */
public final class ExerciseLoadFragment$onDateChange$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ ExerciseLoadFragment this$0;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ExerciseLoadPage.values().length];
            try {
                iArr[ExerciseLoadPage.WEEK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ExerciseLoadPage.MONTH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ExerciseLoadPage.YEAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExerciseLoadFragment$onDateChange$1(ExerciseLoadFragment exerciseLoadFragment, Continuation<? super ExerciseLoadFragment$onDateChange$1> continuation) {
        super(2, continuation);
        this.this$0 = exerciseLoadFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ExerciseLoadFragment$onDateChange$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Pair<Long, Long> pairB;
        ExerciseLoadFragment$onDateChange$1 exerciseLoadFragment$onDateChange$1;
        Pair<Long, Long> pair;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            int i2 = a.$EnumSwitchMapping$0[this.this$0.page.ordinal()];
            if (i2 == 1) {
                pairB = y67.b(this.this$0.mSelectTime);
            } else if (i2 == 2) {
                pairB = y67.a(this.this$0.mSelectTime);
            } else {
                if (i2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                pairB = y67.c(this.this$0.mSelectTime);
            }
            ExerciseLoadViewModel exerciseLoadViewModelZ0 = this.this$0.Z0();
            long jLongValue = pairB.getFirst().longValue();
            long jLongValue2 = pairB.getSecond().longValue();
            this.L$0 = pairB;
            this.label = 1;
            exerciseLoadFragment$onDateChange$1 = this;
            if (exerciseLoadViewModelZ0.O(jLongValue, jLongValue2, exerciseLoadFragment$onDateChange$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            pair = pairB;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            pair = (Pair) this.L$0;
            ResultKt.throwOnFailure(obj);
            exerciseLoadFragment$onDateChange$1 = this;
        }
        exerciseLoadFragment$onDateChange$1.this$0.F0(pair);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ExerciseLoadFragment$onDateChange$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
