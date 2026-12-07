package com.heytap.sports.recommend.ui;

import com.heytap.sports.recommend.repo.RecommendRepo;
import com.oplus.aiunit.vision.euf;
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
@DebugMetadata(c = "com.heytap.sports.recommend.ui.DataShowKt$showSelectGoalWindow$dialogBuilder$1$2$1", f = "DataShow.kt", i = {0}, l = {326}, m = "invokeSuspend", n = {"repo"}, s = {"L$0"})
/* loaded from: classes7.dex */
public final class DataShowKt$showSelectGoalWindow$dialogBuilder$1$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ UploadSelectedData $uploadSelectedData;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataShowKt$showSelectGoalWindow$dialogBuilder$1$2$1(UploadSelectedData uploadSelectedData, Continuation<? super DataShowKt$showSelectGoalWindow$dialogBuilder$1$2$1> continuation) {
        super(2, continuation);
        this.$uploadSelectedData = uploadSelectedData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DataShowKt$showSelectGoalWindow$dialogBuilder$1$2$1(this.$uploadSelectedData, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        RecommendRepo recommendRepo;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            RecommendRepo recommendRepo2 = new RecommendRepo();
            UploadSelectedData uploadSelectedData = this.$uploadSelectedData;
            this.L$0 = recommendRepo2;
            this.label = 1;
            Object objC = recommendRepo2.c(uploadSelectedData, this);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
            recommendRepo = recommendRepo2;
            obj = objC;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            recommendRepo = (RecommendRepo) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            euf.a.F(true, this.$uploadSelectedData);
            recommendRepo.b(DataShowKt.t0(this.$uploadSelectedData));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DataShowKt$showSelectGoalWindow$dialogBuilder$1$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
