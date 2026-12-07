package com.heytap.health.watchface.business.creation.category.template.preview.vp.video;

import android.content.Context;
import com.heytap.health.watchface.business.creation.category.template.preview.vp.video.TemplateVpPlaceholderComposer;
import com.oplus.aiunit.vision.TemplatePreviewFrame;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpPlaceholderComposer$b;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpPlaceholderComposer$b;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.vp.video.TemplateVpPlaceholderController$mountCoverNow$result$1", f = "TemplateVpPlaceholderController.kt", i = {}, l = {252}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplateVpPlaceholderController$mountCoverNow$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TemplateVpPlaceholderComposer.b>, Object> {
    final /* synthetic */ TemplatePreviewFrame $frame;
    final /* synthetic */ int $hostHeight;
    final /* synthetic */ int $hostWidth;
    int label;
    final /* synthetic */ TemplateVpPlaceholderController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateVpPlaceholderController$mountCoverNow$result$1(TemplateVpPlaceholderController templateVpPlaceholderController, TemplatePreviewFrame templatePreviewFrame, int i, int i2, Continuation<? super TemplateVpPlaceholderController$mountCoverNow$result$1> continuation) {
        super(2, continuation);
        this.this$0 = templateVpPlaceholderController;
        this.$frame = templatePreviewFrame;
        this.$hostWidth = i;
        this.$hostHeight = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateVpPlaceholderController$mountCoverNow$result$1(this.this$0, this.$frame, this.$hostWidth, this.$hostHeight, continuation);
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
        TemplateVpPlaceholderComposer templateVpPlaceholderComposer = TemplateVpPlaceholderComposer.a;
        Context context = this.this$0.appContext;
        Intrinsics.checkNotNullExpressionValue(context, "access$getAppContext$p(...)");
        TemplatePreviewFrame templatePreviewFrame = this.$frame;
        int i2 = this.$hostWidth;
        int i3 = this.$hostHeight;
        this.label = 1;
        Object objE = templateVpPlaceholderComposer.e(context, templatePreviewFrame, i2, i3, this);
        return objE == coroutine_suspended ? coroutine_suspended : objE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TemplateVpPlaceholderComposer.b> continuation) {
        return ((TemplateVpPlaceholderController$mountCoverNow$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
