package com.heytap.health.watchface.business.creation.category.template.editor.video.preview;

import com.heytap.health.watchface.business.creation.category.template.preview.session.a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;", "<unused var>", "", "<anonymous>", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.video.preview.VideoEditPreviewCoordinator$controller$4", f = "VideoEditPreviewCoordinator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class VideoEditPreviewCoordinator$controller$4 extends SuspendLambda implements Function2<a, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ VideoEditPreviewCoordinator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoEditPreviewCoordinator$controller$4(VideoEditPreviewCoordinator videoEditPreviewCoordinator, Continuation<? super VideoEditPreviewCoordinator$controller$4> continuation) {
        super(2, continuation);
        this.this$0 = videoEditPreviewCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoEditPreviewCoordinator$controller$4(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(a aVar, Continuation<? super Unit> continuation) {
        return ((VideoEditPreviewCoordinator$controller$4) create(aVar, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        int width = this.this$0.previewHost.getWidth();
        int height = this.this$0.previewHost.getHeight();
        if (width > 0 && height > 0) {
            this.this$0.t(width, height);
        }
        return Unit.INSTANCE;
    }
}
