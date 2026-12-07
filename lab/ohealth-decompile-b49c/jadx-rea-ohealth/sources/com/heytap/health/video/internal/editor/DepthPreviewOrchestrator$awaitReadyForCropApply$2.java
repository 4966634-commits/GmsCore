package com.heytap.health.video.internal.editor;

import com.oplus.aiunit.vision.xgo;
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
@DebugMetadata(c = "com.heytap.health.video.internal.editor.DepthPreviewOrchestrator$awaitReadyForCropApply$2", f = "DepthPreviewOrchestrator.kt", i = {}, l = {51, 52, 53, 55, 56}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class DepthPreviewOrchestrator$awaitReadyForCropApply$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ boolean $isVideoSlot;
    int label;
    final /* synthetic */ DepthPreviewOrchestrator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DepthPreviewOrchestrator$awaitReadyForCropApply$2(DepthPreviewOrchestrator depthPreviewOrchestrator, boolean z, Continuation<? super DepthPreviewOrchestrator$awaitReadyForCropApply$2> continuation) {
        super(2, continuation);
        this.this$0 = depthPreviewOrchestrator;
        this.$isVideoSlot = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DepthPreviewOrchestrator$awaitReadyForCropApply$2(this.this$0, this.$isVideoSlot, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x007a, code lost:
    
        if (r8.F(r7) != r0) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005f  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        DepthPreviewOrchestrator depthPreviewOrchestrator;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DepthPreviewOrchestrator depthPreviewOrchestrator2 = this.this$0;
            this.label = 1;
            if (depthPreviewOrchestrator2.j(this) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            if (i == 2) {
                ResultKt.throwOnFailure(obj);
                depthPreviewOrchestrator = this.this$0;
                this.label = 3;
                if (depthPreviewOrchestrator.m(this) != coroutine_suspended) {
                    if (this.$isVideoSlot) {
                    }
                    return Boxing.boxBoolean(true);
                }
                return coroutine_suspended;
            }
            if (i == 3) {
                ResultKt.throwOnFailure(obj);
                if (this.$isVideoSlot) {
                    xgo xgoVar = this.this$0.editor;
                    this.label = 4;
                    if (xgoVar.e0(this) != coroutine_suspended) {
                        xgo xgoVar2 = this.this$0.editor;
                        this.label = 5;
                    }
                    return coroutine_suspended;
                }
                return Boxing.boxBoolean(true);
            }
            if (i != 4) {
                if (i != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(true);
            }
            ResultKt.throwOnFailure(obj);
            xgo xgoVar22 = this.this$0.editor;
            this.label = 5;
        }
        xgo xgoVar3 = this.this$0.editor;
        this.label = 2;
        if (xgoVar3.F(this) != coroutine_suspended) {
            depthPreviewOrchestrator = this.this$0;
            this.label = 3;
            if (depthPreviewOrchestrator.m(this) != coroutine_suspended) {
            }
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((DepthPreviewOrchestrator$awaitReadyForCropApply$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
