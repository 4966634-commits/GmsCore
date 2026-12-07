package com.heytap.health.video.depth;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.video.depth.SingleVideoDepthCompositeView$awaitExportOverlayFramesReady$2", f = "SingleVideoDepthCompositeView.kt", i = {0}, l = {894}, m = "invokeSuspend", n = {"$i$f$suspendCancellableCoroutine"}, s = {"I$0"})
@SourceDebugExtension({"SMAP\nSingleVideoDepthCompositeView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SingleVideoDepthCompositeView.kt\ncom/heytap/health/video/depth/SingleVideoDepthCompositeView$awaitExportOverlayFramesReady$2\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,893:1\n351#2,11:894\n*S KotlinDebug\n*F\n+ 1 SingleVideoDepthCompositeView.kt\ncom/heytap/health/video/depth/SingleVideoDepthCompositeView$awaitExportOverlayFramesReady$2\n*L\n642#1:894,11\n*E\n"})
/* loaded from: classes10.dex */
public final class SingleVideoDepthCompositeView$awaitExportOverlayFramesReady$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ SingleVideoDepthCompositeView this$0;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Function0<Unit> {
        public final /* synthetic */ SingleVideoDepthCompositeView i;
        public final /* synthetic */ CancellableContinuation<Unit> j;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.health.video.depth.SingleVideoDepthCompositeView$awaitExportOverlayFramesReady$2$a$a, reason: collision with other inner class name */
        public static final class C0401a implements Function0<Unit> {
            public final /* synthetic */ SingleVideoDepthCompositeView i;
            public final /* synthetic */ CancellableContinuation<Unit> j;

            /* JADX WARN: Multi-variable type inference failed */
            public C0401a(SingleVideoDepthCompositeView singleVideoDepthCompositeView, CancellableContinuation<? super Unit> cancellableContinuation) {
                this.i = singleVideoDepthCompositeView;
                this.j = cancellableContinuation;
            }

            public final void a() {
                SingleVideoDepthCompositeView$awaitExportOverlayFramesReady$2.invokeSuspend$lambda$0$tryResumeIfReady(this.i, this.j);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                a();
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(SingleVideoDepthCompositeView singleVideoDepthCompositeView, CancellableContinuation<? super Unit> cancellableContinuation) {
            this.i = singleVideoDepthCompositeView;
            this.j = cancellableContinuation;
        }

        public final void a() {
            this.i.glRenderer.o1(new C0401a(this.i, this.j));
            SingleVideoDepthCompositeView$awaitExportOverlayFramesReady$2.invokeSuspend$lambda$0$tryResumeIfReady(this.i, this.j);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleVideoDepthCompositeView$awaitExportOverlayFramesReady$2(SingleVideoDepthCompositeView singleVideoDepthCompositeView, Continuation<? super SingleVideoDepthCompositeView$awaitExportOverlayFramesReady$2> continuation) {
        super(2, continuation);
        this.this$0 = singleVideoDepthCompositeView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0$tryResumeIfReady(SingleVideoDepthCompositeView singleVideoDepthCompositeView, CancellableContinuation<? super Unit> cancellableContinuation) {
        singleVideoDepthCompositeView.glRenderer.U0();
        if (singleVideoDepthCompositeView.glRenderer.v0()) {
            if (!singleVideoDepthCompositeView.glRenderer.K() || !singleVideoDepthCompositeView.glRenderer.M()) {
                return;
            }
        } else if (singleVideoDepthCompositeView.glRenderer.t0()) {
            return;
        }
        if (cancellableContinuation.isActive()) {
            singleVideoDepthCompositeView.glRenderer.X();
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m4889constructorimpl(Unit.INSTANCE));
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SingleVideoDepthCompositeView$awaitExportOverlayFramesReady$2(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SingleVideoDepthCompositeView singleVideoDepthCompositeView = this.this$0;
            this.L$0 = singleVideoDepthCompositeView;
            this.I$0 = 0;
            this.label = 1;
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            singleVideoDepthCompositeView.j(new a(singleVideoDepthCompositeView, cancellableContinuationImpl));
            singleVideoDepthCompositeView.a();
            Object result = cancellableContinuationImpl.getResult();
            if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (result == coroutine_suspended) {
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

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SingleVideoDepthCompositeView$awaitExportOverlayFramesReady$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
