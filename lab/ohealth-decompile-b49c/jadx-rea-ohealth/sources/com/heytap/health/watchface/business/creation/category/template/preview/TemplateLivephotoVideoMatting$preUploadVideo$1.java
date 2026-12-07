package com.heytap.health.watchface.business.creation.category.template.preview;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.TemplateLivephotoVideoMatting", f = "TemplateLivephotoVideoMatting.kt", i = {0, 0, 0}, l = {388}, m = "preUploadVideo", n = {"videoUri", "onProgress", "sessionId"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes2.dex */
public final class TemplateLivephotoVideoMatting$preUploadVideo$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TemplateLivephotoVideoMatting this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateLivephotoVideoMatting$preUploadVideo$1(TemplateLivephotoVideoMatting templateLivephotoVideoMatting, Continuation<? super TemplateLivephotoVideoMatting$preUploadVideo$1> continuation) {
        super(continuation);
        this.this$0 = templateLivephotoVideoMatting;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.N(null, null, this);
    }
}
