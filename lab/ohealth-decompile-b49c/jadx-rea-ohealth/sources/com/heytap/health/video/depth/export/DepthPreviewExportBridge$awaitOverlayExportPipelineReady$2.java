package com.heytap.health.video.depth.export;

import com.oplus.aiunit.vision.tho;
import com.oplus.aiunit.vision.vm5;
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
@DebugMetadata(c = "com.heytap.health.video.depth.export.DepthPreviewExportBridge$awaitOverlayExportPipelineReady$2", f = "DepthPreviewExportBridge.kt", i = {0, 0, 1, 1}, l = {79, 82}, m = "invokeSuspend", n = {"deadline", "maskReady", "deadline", "maskReady"}, s = {"J$0", "I$0", "J$0", "Z$0"})
/* loaded from: classes10.dex */
public final class DepthPreviewExportBridge$awaitOverlayExportPipelineReady$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ long $timeoutMs;
    int I$0;
    long J$0;
    boolean Z$0;
    int label;
    final /* synthetic */ DepthPreviewExportBridge this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DepthPreviewExportBridge$awaitOverlayExportPipelineReady$2(DepthPreviewExportBridge depthPreviewExportBridge, long j, Continuation<? super DepthPreviewExportBridge$awaitOverlayExportPipelineReady$2> continuation) {
        super(2, continuation);
        this.this$0 = depthPreviewExportBridge;
        this.$timeoutMs = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DepthPreviewExportBridge$awaitOverlayExportPipelineReady$2(this.this$0, this.$timeoutMs, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0087, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(16, r9) == r0) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0099  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0087 -> B:7:0x0016). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws InterruptedException {
        long jCurrentTimeMillis;
        int i;
        boolean zT1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.this$0.F()) {
                return Boxing.boxBoolean(true);
            }
            this.this$0.host.k();
            jCurrentTimeMillis = System.currentTimeMillis() + this.$timeoutMs;
            i = 0;
            if (System.currentTimeMillis() < jCurrentTimeMillis) {
            }
            if (i != 0) {
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                boolean z = this.Z$0;
                jCurrentTimeMillis = this.J$0;
                ResultKt.throwOnFailure(obj);
                int i3 = z;
                i = i3;
                if (System.currentTimeMillis() < jCurrentTimeMillis) {
                    this.this$0.host.p();
                    vm5 vm5Var = this.this$0.host;
                    this.J$0 = jCurrentTimeMillis;
                    this.I$0 = i;
                    this.label = 1;
                    if (vm5Var.F(this) != coroutine_suspended) {
                        zT1 = this.this$0.host.b().t1();
                        if (zT1 != 0) {
                            this.J$0 = jCurrentTimeMillis;
                            this.Z$0 = zT1;
                            this.label = 2;
                            i3 = zT1;
                        } else {
                            i = zT1 ? 1 : 0;
                        }
                    }
                    return coroutine_suspended;
                }
                if (i != 0) {
                    tho.e("DepthCompositePlayer", "overlayExportPipelineReady timeout maskReady=false videoMetaReady=false");
                    return Boxing.boxBoolean(false);
                }
                tho.d("DepthCompositePlayer", "overlayExportPipelineReady maskReady=true videoMetaReady=true");
                return Boxing.boxBoolean(true);
            }
            jCurrentTimeMillis = this.J$0;
            ResultKt.throwOnFailure(obj);
            zT1 = this.this$0.host.b().t1();
            if (zT1 != 0) {
            }
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((DepthPreviewExportBridge$awaitOverlayExportPipelineReady$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
