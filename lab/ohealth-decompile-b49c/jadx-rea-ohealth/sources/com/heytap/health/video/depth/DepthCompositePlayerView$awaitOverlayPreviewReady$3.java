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
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.video.depth.DepthCompositePlayerView$awaitOverlayPreviewReady$3", f = "DepthCompositePlayerView.kt", i = {}, l = {1210}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class DepthCompositePlayerView$awaitOverlayPreviewReady$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ CompletableDeferred<Unit> $deferred;
    int label;
    final /* synthetic */ DepthCompositePlayerView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DepthCompositePlayerView$awaitOverlayPreviewReady$3(CompletableDeferred<Unit> completableDeferred, DepthCompositePlayerView depthCompositePlayerView, Continuation<? super DepthCompositePlayerView$awaitOverlayPreviewReady$3> continuation) {
        super(2, continuation);
        this.$deferred = completableDeferred;
        this.this$0 = depthCompositePlayerView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invokeSuspend$lambda$0(DepthCompositePlayerView depthCompositePlayerView) {
        return depthCompositePlayerView.getGlView().h2();
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DepthCompositePlayerView$awaitOverlayPreviewReady$3(this.$deferred, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CompletableDeferred<Unit> completableDeferred = this.$deferred;
            this.label = 1;
            if (completableDeferred.await(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        SingleVideoDepthCompositeView glView = this.this$0.getGlView();
        final DepthCompositePlayerView depthCompositePlayerView = this.this$0;
        return glView.p(500L, new Function0() { // from class: com.heytap.health.video.depth.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(DepthCompositePlayerView$awaitOverlayPreviewReady$3.invokeSuspend$lambda$0(depthCompositePlayerView));
            }
        });
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((DepthCompositePlayerView$awaitOverlayPreviewReady$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
