package com.heytap.health.watchface.business.creation.category.template;

import com.oplus.aiunit.vision.TemplateEditSessionContext;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity$loadTemplateAsync$1$templateLoadRootDir$1", f = "TemplateEditActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplateEditActivity$loadTemplateAsync$1$templateLoadRootDir$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ TemplateEditSessionContext $session;
    int label;
    final /* synthetic */ TemplateEditActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateEditActivity$loadTemplateAsync$1$templateLoadRootDir$1(TemplateEditActivity templateEditActivity, TemplateEditSessionContext templateEditSessionContext, Continuation<? super TemplateEditActivity$loadTemplateAsync$1$templateLoadRootDir$1> continuation) {
        super(2, continuation);
        this.this$0 = templateEditActivity;
        this.$session = templateEditSessionContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateEditActivity$loadTemplateAsync$1$templateLoadRootDir$1(this.this$0, this.$session, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.this$0.ud(this.$session);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((TemplateEditActivity$loadTemplateAsync$1$templateLoadRootDir$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
