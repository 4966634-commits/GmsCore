package com.heytap.health.watchface.business.creation.category.template.fragment.image.frame;

import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.oplus.aiunit.vision.nho;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.image.frame.VideoFrameRebakeStrategy", f = "VideoFrameRebakeStrategy.kt", i = {0, 0, 0}, l = {25}, m = "process", n = {"item", HttpHeaders.CTX, "maskedItem"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes2.dex */
final class VideoFrameRebakeStrategy$process$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ nho this$0;

    public VideoFrameRebakeStrategy$process$1(nho nhoVar, Continuation<? super VideoFrameRebakeStrategy$process$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        throw null;
    }
}
