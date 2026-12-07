package com.heytap.health.watch.watchface.business.mine.sharecode.card;

import com.heytap.health.watch.watchface.network.bean.share.ShareStatusResp;
import com.oplus.aiunit.vision.hnp;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watch.watchface.business.mine.sharecode.card.TemplateShareTaskManager$queryStatusOnce$1", f = "TemplateShareTaskManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nTemplateShareTaskManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateShareTaskManager.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/card/TemplateShareTaskManager$queryStatusOnce$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1092:1\n1#2:1093\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateShareTaskManager$queryStatusOnce$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $shareId;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateShareTaskManager$queryStatusOnce$1(long j, Continuation<? super TemplateShareTaskManager$queryStatusOnce$1> continuation) {
        super(2, continuation);
        this.$shareId = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TemplateShareTaskManager$queryStatusOnce$1 templateShareTaskManager$queryStatusOnce$1 = new TemplateShareTaskManager$queryStatusOnce$1(this.$shareId, continuation);
        templateShareTaskManager$queryStatusOnce$1.L$0 = obj;
        return templateShareTaskManager$queryStatusOnce$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM4889constructorimpl;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        long j = this.$shareId;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(TemplateShareTaskManager.a.i0(j));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        long j2 = this.$shareId;
        if (Result.m4896isSuccessimpl(objM4889constructorimpl)) {
            TemplateShareTaskManager.a.A(j2, (ShareStatusResp) objM4889constructorimpl);
        }
        long j3 = this.$shareId;
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            hnp.g("TemplateShareTaskManager", "query after create failed shareId=" + j3 + " " + thM4892exceptionOrNullimpl.getMessage());
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateShareTaskManager$queryStatusOnce$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
