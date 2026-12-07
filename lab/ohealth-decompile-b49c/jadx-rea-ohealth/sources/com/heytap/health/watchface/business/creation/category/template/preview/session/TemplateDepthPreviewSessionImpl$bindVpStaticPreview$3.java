package com.heytap.health.watchface.business.creation.category.template.preview.session;

import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.session.TemplateDepthPreviewSessionImpl$bindVpStaticPreview$3", f = "TemplateDepthPreviewSessionImpl.kt", i = {}, l = {456}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplateDepthPreviewSessionImpl$bindVpStaticPreview$3 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ int $hostHeight;
    final /* synthetic */ int $hostWidth;
    final /* synthetic */ TemplateImageItem $template;
    final /* synthetic */ String $windowAlreadyRestoredForKey;
    final /* synthetic */ String $windowRestoreKey;
    int label;
    final /* synthetic */ TemplateDepthPreviewSessionImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateDepthPreviewSessionImpl$bindVpStaticPreview$3(TemplateDepthPreviewSessionImpl templateDepthPreviewSessionImpl, TemplateImageItem templateImageItem, int i, int i2, String str, String str2, Continuation<? super TemplateDepthPreviewSessionImpl$bindVpStaticPreview$3> continuation) {
        super(1, continuation);
        this.this$0 = templateDepthPreviewSessionImpl;
        this.$template = templateImageItem;
        this.$hostWidth = i;
        this.$hostHeight = i2;
        this.$windowRestoreKey = str;
        this.$windowAlreadyRestoredForKey = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new TemplateDepthPreviewSessionImpl$bindVpStaticPreview$3(this.this$0, this.$template, this.$hostWidth, this.$hostHeight, this.$windowRestoreKey, this.$windowAlreadyRestoredForKey, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            TemplateDepthPreviewSessionImpl templateDepthPreviewSessionImpl = this.this$0;
            TemplateImageItem templateImageItem = this.$template;
            int i2 = this.$hostWidth;
            int i3 = this.$hostHeight;
            String str = this.$windowRestoreKey;
            String str2 = this.$windowAlreadyRestoredForKey;
            this.label = 1;
            if (templateDepthPreviewSessionImpl.t0(templateImageItem, i2, i3, str, str2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((TemplateDepthPreviewSessionImpl$bindVpStaticPreview$3) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
