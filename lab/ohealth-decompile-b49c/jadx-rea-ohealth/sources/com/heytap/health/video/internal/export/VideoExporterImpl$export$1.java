package com.heytap.health.video.internal.export;

import com.oplus.aiunit.vision.ib7;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.video.internal.export.VideoExporterImpl", f = "VideoExporterImpl.kt", i = {0, 0, 1, 1, 2, 2, 3, 3, 4, 4, 5, 5, 6, 6, 7, 7}, l = {38, 40, 42, 44, 46, 48, 50, 52}, m = "export", n = {"request", "onProgress", "request", "onProgress", "request", "onProgress", "request", "onProgress", "request", "onProgress", "request", "onProgress", "request", "onProgress", "request", "onProgress"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes10.dex */
public final class VideoExporterImpl$export$1<R extends ib7> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ VideoExporterImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoExporterImpl$export$1(VideoExporterImpl videoExporterImpl, Continuation<? super VideoExporterImpl$export$1> continuation) {
        super(continuation);
        this.this$0 = videoExporterImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.b(null, null, this);
    }
}
