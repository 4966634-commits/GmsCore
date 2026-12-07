package com.heytap.health.video.depth.export;

import com.oplus.aiunit.vision.tho;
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
@DebugMetadata(c = "com.heytap.health.video.depth.export.DepthPreviewExportBridge$awaitStageFrameForExport$2", f = "DepthPreviewExportBridge.kt", i = {1, 2}, l = {41, 44, 61}, m = "invokeSuspend", n = {"overlayTimeline", "overlayTimeline"}, s = {"Z$0", "Z$0"})
/* loaded from: classes10.dex */
public final class DepthPreviewExportBridge$awaitStageFrameForExport$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ int $frameIndex;
    final /* synthetic */ long $frameIntervalMs;
    final /* synthetic */ long $targetMs;
    boolean Z$0;
    int label;
    final /* synthetic */ DepthPreviewExportBridge this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DepthPreviewExportBridge$awaitStageFrameForExport$2(DepthPreviewExportBridge depthPreviewExportBridge, long j, int i, long j2, Continuation<? super DepthPreviewExportBridge$awaitStageFrameForExport$2> continuation) {
        super(2, continuation);
        this.this$0 = depthPreviewExportBridge;
        this.$targetMs = j;
        this.$frameIndex = i;
        this.$frameIntervalMs = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DepthPreviewExportBridge$awaitStageFrameForExport$2(this.this$0, this.$targetMs, this.$frameIndex, this.$frameIntervalMs, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0058, code lost:
    
        if (r0 == r8) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0105 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0106 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws InterruptedException {
        boolean zF;
        Object objE;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DepthPreviewExportBridge depthPreviewExportBridge = this.this$0;
            this.label = 1;
            if (depthPreviewExportBridge.A(this) != coroutine_suspended) {
            }
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            boolean z = this.Z$0;
            ResultKt.throwOnFailure(obj);
            zF = z;
            objE = obj;
            if (((Boolean) objE).booleanValue()) {
                this.this$0.host.k();
                this.this$0.host.b().p2();
                this.Z$0 = zF;
                this.label = 3;
                Object objI = this.this$0.i(this.$targetMs, this.$frameIntervalMs, this.$frameIndex, !zF, this);
                return objI != coroutine_suspended ? coroutine_suspended : objI;
            }
            tho.e("DepthCompositePlayer", "previewGl seek timeout frameIndex=" + this.$frameIndex + " seekMs=" + this.$targetMs + " reason=overlaySeekFailed");
            return Boxing.boxBoolean(false);
        }
        ResultKt.throwOnFailure(obj);
        zF = this.this$0.F();
        if (zF) {
            DepthPreviewExportBridge depthPreviewExportBridge2 = this.this$0;
            long j = this.$targetMs;
            this.Z$0 = zF;
            this.label = 2;
            objE = DepthPreviewExportBridge.E(depthPreviewExportBridge2, j, false, this, 2, null);
        } else {
            if (!this.this$0.host.g().Q(this.$targetMs, this.$frameIntervalMs)) {
                tho.e("DepthCompositePlayer", "previewGl seek timeout frameIndex=" + this.$frameIndex + " seekMs=" + this.$targetMs + " pos=" + this.this$0.host.getCurrentPositionMs() + " reason=decodePumpFailed");
                return Boxing.boxBoolean(false);
            }
            this.Z$0 = zF;
            this.label = 3;
            Object objI2 = this.this$0.i(this.$targetMs, this.$frameIntervalMs, this.$frameIndex, !zF, this);
            if (objI2 != coroutine_suspended) {
            }
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((DepthPreviewExportBridge$awaitStageFrameForExport$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
