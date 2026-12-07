package com.heytap.health.video.internal.export;

import com.oplus.aiunit.vision.iho;
import com.oplus.aiunit.vision.qc3;
import com.oplus.aiunit.vision.tho;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.video.internal.export.SplitDepthPngExporter$export$2$frameCount$4", f = "SplitDepthPngExporter.kt", i = {}, l = {401}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class SplitDepthPngExporter$export$2$frameCount$4 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
    final /* synthetic */ long $frameAwaitMs;
    final /* synthetic */ boolean $isSingleFrameExport;
    final /* synthetic */ qc3 $localPipeline;
    int label;
    final /* synthetic */ SplitDepthPngExporter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplitDepthPngExporter$export$2$frameCount$4(qc3 qc3Var, SplitDepthPngExporter splitDepthPngExporter, boolean z, long j, Continuation<? super SplitDepthPngExporter$export$2$frameCount$4> continuation) {
        super(1, continuation);
        this.$localPipeline = qc3Var;
        this.this$0 = splitDepthPngExporter;
        this.$isSingleFrameExport = z;
        this.$frameAwaitMs = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new SplitDepthPngExporter$export$2$frameCount$4(this.$localPipeline, this.this$0, this.$isSingleFrameExport, this.$frameAwaitMs, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean zBooleanValue = true;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.$localPipeline.getUseStaticLayerExport()) {
                qc3 qc3Var = this.$localPipeline;
                long j = this.$frameAwaitMs;
                this.label = 1;
                obj = SplitDepthPngExporter$export$2.invokeSuspend$awaitExportFrame(qc3Var, j, 3, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            if (!zBooleanValue) {
                tho.e(this.this$0.tag, "onConsumeSurface fail singleFrame=" + this.$isSingleFrameExport + " windowSurface=" + iho.a.i());
            }
            return Boxing.boxBoolean(zBooleanValue);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        zBooleanValue = ((Boolean) obj).booleanValue();
        if (!zBooleanValue) {
        }
        return Boxing.boxBoolean(zBooleanValue);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Boolean> continuation) {
        return ((SplitDepthPngExporter$export$2$frameCount$4) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
