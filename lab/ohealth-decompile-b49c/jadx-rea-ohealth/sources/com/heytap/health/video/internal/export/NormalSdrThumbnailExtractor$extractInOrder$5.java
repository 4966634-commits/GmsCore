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
@DebugMetadata(c = "com.heytap.health.video.internal.export.NormalSdrThumbnailExtractor$extractInOrder$5", f = "NormalSdrThumbnailExtractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class NormalSdrThumbnailExtractor$extractInOrder$5 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
    int label;
    final /* synthetic */ NormalSdrThumbnailExtractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NormalSdrThumbnailExtractor$extractInOrder$5(NormalSdrThumbnailExtractor normalSdrThumbnailExtractor, Continuation<? super NormalSdrThumbnailExtractor$extractInOrder$5> continuation) {
        super(1, continuation);
        this.this$0 = normalSdrThumbnailExtractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new NormalSdrThumbnailExtractor$extractInOrder$5(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return Boxing.boxBoolean(qc3.x(this.this$0.i, 0L, 1, null));
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Boolean> continuation) {
        return ((NormalSdrThumbnailExtractor$extractInOrder$5) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
