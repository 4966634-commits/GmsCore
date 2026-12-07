package com.heytap.health.video.internal.export;

import com.oplus.aiunit.vision.qc3;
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
@DebugMetadata(c = "com.heytap.health.video.internal.export.SplitDepthMp4Exporter$export$2$frameCount$3", f = "SplitDepthMp4Exporter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class SplitDepthMp4Exporter$export$2$frameCount$3 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
    final /* synthetic */ qc3 $localPipeline;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplitDepthMp4Exporter$export$2$frameCount$3(qc3 qc3Var, Continuation<? super SplitDepthMp4Exporter$export$2$frameCount$3> continuation) {
        super(1, continuation);
        this.$localPipeline = qc3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new SplitDepthMp4Exporter$export$2$frameCount$3(this.$localPipeline, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return Boxing.boxBoolean(this.$localPipeline.getUseStaticLayerExport() ? true : qc3.x(this.$localPipeline, 0L, 1, null));
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Boolean> continuation) {
        return ((SplitDepthMp4Exporter$export$2$frameCount$3) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
