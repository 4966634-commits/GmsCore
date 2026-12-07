package com.heytap.sports.record.load;

import androidx.media3.extractor.text.ttml.TtmlNode;
import java.time.LocalDate;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\n"}, d2 = {"<anonymous>", "", "Ljava/time/LocalDate;", "<unused var>", "", TtmlNode.START, "", TtmlNode.END}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.load.ExerciseLoadFragment$dateVM$2$1$1", f = "ExerciseLoadFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class ExerciseLoadFragment$dateVM$2$1$1 extends SuspendLambda implements Function4<Integer, Long, Long, Continuation<? super Set<? extends LocalDate>>, Object> {
    /* synthetic */ long J$0;
    /* synthetic */ long J$1;
    int label;
    final /* synthetic */ ExerciseLoadFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExerciseLoadFragment$dateVM$2$1$1(ExerciseLoadFragment exerciseLoadFragment, Continuation<? super ExerciseLoadFragment$dateVM$2$1$1> continuation) {
        super(4, continuation);
        this.this$0 = exerciseLoadFragment;
    }

    public final Object invoke(int i, long j, long j2, Continuation<? super Set<LocalDate>> continuation) {
        ExerciseLoadFragment$dateVM$2$1$1 exerciseLoadFragment$dateVM$2$1$1 = new ExerciseLoadFragment$dateVM$2$1$1(this.this$0, continuation);
        exerciseLoadFragment$dateVM$2$1$1.J$0 = j;
        exerciseLoadFragment$dateVM$2$1$1.J$1 = j2;
        return exerciseLoadFragment$dateVM$2$1$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long j = this.J$0;
        long j2 = this.J$1;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.this$0.Z0().N(j, j2);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Object invoke(Integer num, Long l, Long l2, Continuation<? super Set<? extends LocalDate>> continuation) {
        return invoke(num.intValue(), l.longValue(), l2.longValue(), (Continuation<? super Set<LocalDate>>) continuation);
    }
}
