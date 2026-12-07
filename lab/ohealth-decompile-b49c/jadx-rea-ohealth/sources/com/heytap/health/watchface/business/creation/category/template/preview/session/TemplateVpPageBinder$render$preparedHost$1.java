package com.heytap.health.watchface.business.creation.category.template.preview.session;

import com.heytap.health.watchface.business.creation.category.template.preview.session.TemplateVpPageBinder;
import com.oplus.aiunit.vision.TemplatePreviewFrame;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/TemplateVpPageBinder$b;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/heytap/health/watchface/business/creation/category/template/preview/session/TemplateVpPageBinder$b;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.session.TemplateVpPageBinder$render$preparedHost$1", f = "TemplateVpPageBinder.kt", i = {}, l = {2220}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplateVpPageBinder$render$preparedHost$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TemplateVpPageBinder.PreparedPreviewHost>, Object> {
    final /* synthetic */ TemplatePreviewFrame $frame;
    final /* synthetic */ int $generation;
    final /* synthetic */ TemplateVpPreviewScene $scene;
    int label;
    final /* synthetic */ TemplateVpPageBinder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateVpPageBinder$render$preparedHost$1(TemplateVpPageBinder templateVpPageBinder, TemplatePreviewFrame templatePreviewFrame, int i, TemplateVpPreviewScene templateVpPreviewScene, Continuation<? super TemplateVpPageBinder$render$preparedHost$1> continuation) {
        super(2, continuation);
        this.this$0 = templateVpPageBinder;
        this.$frame = templatePreviewFrame;
        this.$generation = i;
        this.$scene = templateVpPreviewScene;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateVpPageBinder$render$preparedHost$1(this.this$0, this.$frame, this.$generation, this.$scene, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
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
        this.this$0.lastPrepareFailedDueToSurfaceDefer = false;
        TemplateVpPageBinder templateVpPageBinder = this.this$0;
        TemplatePreviewFrame templatePreviewFrame = this.$frame;
        int i2 = this.$generation;
        TemplateVpPreviewScene templateVpPreviewScene = this.$scene;
        this.label = 1;
        Object objR0 = templateVpPageBinder.R0(templatePreviewFrame, i2, templateVpPreviewScene, this);
        return objR0 == coroutine_suspended ? coroutine_suspended : objR0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TemplateVpPageBinder.PreparedPreviewHost> continuation) {
        return ((TemplateVpPageBinder$render$preparedHost$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
