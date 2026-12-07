package com.heytap.health.watchface.business.creation.category.template.preview;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.TemplateLivephotoVideoMatting", f = "TemplateLivephotoVideoMatting.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {305, 313}, m = "mattingCoverImage", n = {"coverUri", "maskWriteBack", "onProgress", "sessionId", "coverWidth", "coverHeight", "coverUri", "maskWriteBack", "onProgress", "sessionId", "response", "subject", "cloudMaskUrl", "maskUri", "coverWidth", "coverHeight"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "I$1"})
/* loaded from: classes2.dex */
public final class TemplateLivephotoVideoMatting$mattingCoverImage$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TemplateLivephotoVideoMatting this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateLivephotoVideoMatting$mattingCoverImage$1(TemplateLivephotoVideoMatting templateLivephotoVideoMatting, Continuation<? super TemplateLivephotoVideoMatting$mattingCoverImage$1> continuation) {
        super(continuation);
        this.this$0 = templateLivephotoVideoMatting;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.C(null, 0, 0, null, null, this);
    }
}
