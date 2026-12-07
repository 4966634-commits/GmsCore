package com.heytap.health.watchface.business.creation.category.template.preview.vp.video;

import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.hnp;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.vp.video.TemplateVpPlaceholderController$awaitAndShow$2", f = "TemplateVpPlaceholderController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplateVpPlaceholderController$awaitAndShow$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ TemplatePreviewFrame $frame;
    final /* synthetic */ int $hostHeight;
    final /* synthetic */ int $hostWidth;
    int label;
    final /* synthetic */ TemplateVpPlaceholderController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateVpPlaceholderController$awaitAndShow$2(TemplateVpPlaceholderController templateVpPlaceholderController, TemplatePreviewFrame templatePreviewFrame, int i, int i2, Continuation<? super TemplateVpPlaceholderController$awaitAndShow$2> continuation) {
        super(2, continuation);
        this.this$0 = templateVpPlaceholderController;
        this.$frame = templatePreviewFrame;
        this.$hostWidth = i;
        this.$hostHeight = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateVpPlaceholderController$awaitAndShow$2(this.this$0, this.$frame, this.$hostWidth, this.$hostHeight, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.q(this.$frame, this.$hostWidth, this.$hostHeight);
        if (this.this$0.s()) {
            return Boxing.boxBoolean(true);
        }
        this.this$0.n();
        hnp.g("TemplateVpPlaceholder", "placeholder skip bind video page=" + this.$frame.getPageId() + " host=" + this.$hostWidth + "x" + this.$hostHeight);
        return Boxing.boxBoolean(true);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((TemplateVpPlaceholderController$awaitAndShow$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
