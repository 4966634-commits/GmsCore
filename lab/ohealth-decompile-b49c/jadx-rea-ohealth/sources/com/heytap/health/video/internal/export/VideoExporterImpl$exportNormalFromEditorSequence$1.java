package com.heytap.health.video.internal.export;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.video.internal.export.VideoExporterImpl", f = "VideoExporterImpl.kt", i = {0, 0, 1, 1, 1, 1}, l = {72, 74}, m = "exportNormalFromEditorSequence", n = {"request", "onProgress", "request", "onProgress", "snapshot", "videoUri"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes10.dex */
public final class VideoExporterImpl$exportNormalFromEditorSequence$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ VideoExporterImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoExporterImpl$exportNormalFromEditorSequence$1(VideoExporterImpl videoExporterImpl, Continuation<? super VideoExporterImpl$exportNormalFromEditorSequence$1> continuation) {
        super(continuation);
        this.this$0 = videoExporterImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.w(null, null, this);
    }
}
