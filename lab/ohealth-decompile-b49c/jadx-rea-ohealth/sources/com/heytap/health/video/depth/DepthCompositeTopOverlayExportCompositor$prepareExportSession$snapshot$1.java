package com.heytap.health.video.depth;

import com.oplus.aiunit.vision.TopOverlayExportSnapshot;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/oplus/aiunit/vision/zin;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/oplus/aiunit/vision/zin;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.video.depth.DepthCompositeTopOverlayExportCompositor$prepareExportSession$snapshot$1", f = "DepthCompositeTopOverlayExportCompositor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class DepthCompositeTopOverlayExportCompositor$prepareExportSession$snapshot$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TopOverlayExportSnapshot>, Object> {
    final /* synthetic */ boolean $wasMainPlaying;
    int label;
    final /* synthetic */ DepthCompositeTopOverlayExportCompositor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DepthCompositeTopOverlayExportCompositor$prepareExportSession$snapshot$1(DepthCompositeTopOverlayExportCompositor depthCompositeTopOverlayExportCompositor, boolean z, Continuation<? super DepthCompositeTopOverlayExportCompositor$prepareExportSession$snapshot$1> continuation) {
        super(2, continuation);
        this.this$0 = depthCompositeTopOverlayExportCompositor;
        this.$wasMainPlaying = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DepthCompositeTopOverlayExportCompositor$prepareExportSession$snapshot$1(this.this$0, this.$wasMainPlaying, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.depthView.J1(this.$wasMainPlaying);
        return j.INSTANCE.b(this.this$0.depthView);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TopOverlayExportSnapshot> continuation) {
        return ((DepthCompositeTopOverlayExportCompositor$prepareExportSession$snapshot$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
