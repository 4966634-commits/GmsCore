package com.heytap.health.watchface.business.creation.category.template.editor.video.session;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.video.session.VideoEditSessionHelper", f = "VideoEditSessionHelper.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {58}, m = "bindVideoTemplate", n = {"context", "gate", "template", "bgColorBitmap", "cache", "normalized", "it", "loadPreviewFrameIfAbsent", "$i$a$-let-VideoEditSessionHelper$bindVideoTemplate$key$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "I$0"})
/* loaded from: classes2.dex */
public final class VideoEditSessionHelper$bindVideoTemplate$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ VideoEditSessionHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoEditSessionHelper$bindVideoTemplate$1(VideoEditSessionHelper videoEditSessionHelper, Continuation<? super VideoEditSessionHelper$bindVideoTemplate$1> continuation) {
        super(continuation);
        this.this$0 = videoEditSessionHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.b(null, null, null, null, false, this);
    }
}
