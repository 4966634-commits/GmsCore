package com.heytap.sports.fatmax;

import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.z45;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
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
@DebugMetadata(c = "com.heytap.sports.fatmax.FatMaxTrendSharedViewModel$loadRecordBounds$1", f = "FatMaxTrendSharedViewModel.kt", i = {}, l = {30}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class FatMaxTrendSharedViewModel$loadRecordBounds$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ FatMaxTrendSharedViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FatMaxTrendSharedViewModel$loadRecordBounds$1(FatMaxTrendSharedViewModel fatMaxTrendSharedViewModel, Continuation<? super FatMaxTrendSharedViewModel$loadRecordBounds$1> continuation) {
        super(2, continuation);
        this.this$0 = fatMaxTrendSharedViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FatMaxTrendSharedViewModel$loadRecordBounds$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long jN;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FatMaxRepository fatMaxRepository = this.this$0.repository;
            this.label = 1;
            obj = fatMaxRepository.j(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Long l = (Long) obj;
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        long jF = z45.f(localDateNow);
        if (l != null) {
            jN = l.longValue();
        } else {
            LocalDate localDateNow2 = LocalDate.now();
            Intrinsics.checkNotNullExpressionValue(localDateNow2, "now(...)");
            jN = z45.n(localDateNow2);
        }
        f2b.o("FatMaxTrendSharedVM", "loadRecordBounds earliest=" + l);
        this.this$0._recordMinMaxMillis.postValue(TuplesKt.to(Boxing.boxLong(jN), Boxing.boxLong(jF)));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FatMaxTrendSharedViewModel$loadRecordBounds$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
