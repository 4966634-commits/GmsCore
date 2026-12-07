package com.heytap.sports.recommend.viewmodel;

import com.heytap.sports.recommend.repo.RecommendRepo;
import com.heytap.sports.recommend.ui.SelectItemDetail;
import com.heytap.sports.recommend.ui.UploadSelectedData;
import com.oplus.aiunit.vision.euf;
import com.oplus.aiunit.vision.f2b;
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
@DebugMetadata(c = "com.heytap.sports.recommend.viewmodel.GuideVM$updateGuideState$1", f = "GuideVM.kt", i = {0, 0}, l = {74}, m = "invokeSuspend", n = {"mRepo", "uploadSelectedData"}, s = {"L$0", "L$1"})
/* loaded from: classes7.dex */
public final class GuideVM$updateGuideState$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<List<SelectItemDetail>> $selectedAll;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ GuideVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public GuideVM$updateGuideState$1(GuideVM guideVM, List<? extends List<SelectItemDetail>> list, Continuation<? super GuideVM$updateGuideState$1> continuation) {
        super(2, continuation);
        this.this$0 = guideVM;
        this.$selectedAll = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GuideVM$updateGuideState$1(this.this$0, this.$selectedAll, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        RecommendRepo recommendRepo;
        UploadSelectedData uploadSelectedData;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            recommendRepo = new RecommendRepo();
            UploadSelectedData uploadSelectedDataS = this.this$0.s(this.$selectedAll);
            this.L$0 = recommendRepo;
            this.L$1 = uploadSelectedDataS;
            this.label = 1;
            Object objC = recommendRepo.c(uploadSelectedDataS, this);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
            uploadSelectedData = uploadSelectedDataS;
            obj = objC;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            uploadSelectedData = (UploadSelectedData) this.L$1;
            recommendRepo = (RecommendRepo) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        if (!((Boolean) obj).booleanValue()) {
            f2b.g("GuideVM", "updateGuideState: fail");
            return Unit.INSTANCE;
        }
        euf.a.F(true, uploadSelectedData);
        recommendRepo.b(this.this$0.t(this.$selectedAll));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((GuideVM$updateGuideState$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
