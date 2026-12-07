package com.heytap.health.video.depth;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.video.depth.DepthCompositePlayerView$awaitOverlayPreviewReady$2", f = "DepthCompositePlayerView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class DepthCompositePlayerView$awaitOverlayPreviewReady$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ DepthCompositePlayerView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DepthCompositePlayerView$awaitOverlayPreviewReady$2(DepthCompositePlayerView depthCompositePlayerView, Continuation<? super DepthCompositePlayerView$awaitOverlayPreviewReady$2> continuation) {
        super(2, continuation);
        this.this$0 = depthCompositePlayerView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(DepthCompositePlayerView depthCompositePlayerView) {
        if (depthCompositePlayerView.getGlView().h2()) {
            depthCompositePlayerView.overlayPreviewReadyNotifier.c();
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DepthCompositePlayerView$awaitOverlayPreviewReady$2(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        SingleVideoDepthCompositeView glView = this.this$0.getGlView();
        final DepthCompositePlayerView depthCompositePlayerView = this.this$0;
        glView.p(500L, new Function0() { // from class: com.heytap.health.video.depth.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DepthCompositePlayerView$awaitOverlayPreviewReady$2.invokeSuspend$lambda$0(depthCompositePlayerView);
            }
        });
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DepthCompositePlayerView$awaitOverlayPreviewReady$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
