package com.heytap.sports.fatmax;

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
@DebugMetadata(c = "com.heytap.sports.fatmax.FatMaxTrendFragment$dateVM$2$1$1", f = "FatMaxTrendFragment.kt", i = {0, 0}, l = {59}, m = "invokeSuspend", n = {TtmlNode.START, TtmlNode.END}, s = {"J$0", "J$1"})
/* loaded from: classes7.dex */
public final class FatMaxTrendFragment$dateVM$2$1$1 extends SuspendLambda implements Function4<Integer, Long, Long, Continuation<? super Set<? extends LocalDate>>, Object> {
    /* synthetic */ long J$0;
    /* synthetic */ long J$1;
    int label;
    final /* synthetic */ FatMaxTrendFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FatMaxTrendFragment$dateVM$2$1$1(FatMaxTrendFragment fatMaxTrendFragment, Continuation<? super FatMaxTrendFragment$dateVM$2$1$1> continuation) {
        super(4, continuation);
        this.this$0 = fatMaxTrendFragment;
    }

    public final Object invoke(int i, long j, long j2, Continuation<? super Set<LocalDate>> continuation) {
        FatMaxTrendFragment$dateVM$2$1$1 fatMaxTrendFragment$dateVM$2$1$1 = new FatMaxTrendFragment$dateVM$2$1$1(this.this$0, continuation);
        fatMaxTrendFragment$dateVM$2$1$1.J$0 = j;
        fatMaxTrendFragment$dateVM$2$1$1.J$1 = j2;
        return fatMaxTrendFragment$dateVM$2$1$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long j = this.J$0;
        long j2 = this.J$1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        FatMaxTrendSharedViewModel fatMaxTrendSharedViewModelO1 = this.this$0.o1();
        this.J$0 = j;
        this.J$1 = j2;
        this.label = 1;
        Object objT = fatMaxTrendSharedViewModelO1.t(j, j2, this);
        return objT == coroutine_suspended ? coroutine_suspended : objT;
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Object invoke(Integer num, Long l, Long l2, Continuation<? super Set<? extends LocalDate>> continuation) {
        return invoke(num.intValue(), l.longValue(), l2.longValue(), (Continuation<? super Set<LocalDate>>) continuation);
    }
}
