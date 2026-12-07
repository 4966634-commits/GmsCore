package com.heytap.health.watchface.business.creation.category.template.preview.editplaceholder;

import com.heytap.health.watchface.business.creation.category.template.preview.editplaceholder.TemplateEditPlaceholderComposer;
import com.heytap.health.watchface.business.creation.category.template.preview.editplaceholder.TemplateEditPlaceholderController;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/CompletableDeferred;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderController$b;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lkotlinx/coroutines/CompletableDeferred;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.editplaceholder.TemplateEditPlaceholderController$awaitAndShow$pending$1", f = "TemplateEditPlaceholderController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplateEditPlaceholderController$awaitAndShow$pending$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CompletableDeferred<TemplateEditPlaceholderController.Entry>>, Object> {
    final /* synthetic */ TemplateEditPlaceholderController.PlaceholderKey $key;
    final /* synthetic */ TemplateEditPlaceholderComposer.Request $request;
    int label;
    final /* synthetic */ TemplateEditPlaceholderController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateEditPlaceholderController$awaitAndShow$pending$1(TemplateEditPlaceholderController templateEditPlaceholderController, TemplateEditPlaceholderController.PlaceholderKey placeholderKey, TemplateEditPlaceholderComposer.Request request, Continuation<? super TemplateEditPlaceholderController$awaitAndShow$pending$1> continuation) {
        super(2, continuation);
        this.this$0 = templateEditPlaceholderController;
        this.$key = placeholderKey;
        this.$request = request;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateEditPlaceholderController$awaitAndShow$pending$1(this.this$0, this.$key, this.$request, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.holding = true;
        this.this$0.desiredKey = this.$key;
        if (this.this$0.E()) {
            return null;
        }
        this.this$0.D(this.$request, true);
        return this.this$0.pendingReady;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super CompletableDeferred<TemplateEditPlaceholderController.Entry>> continuation) {
        return ((TemplateEditPlaceholderController$awaitAndShow$pending$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
