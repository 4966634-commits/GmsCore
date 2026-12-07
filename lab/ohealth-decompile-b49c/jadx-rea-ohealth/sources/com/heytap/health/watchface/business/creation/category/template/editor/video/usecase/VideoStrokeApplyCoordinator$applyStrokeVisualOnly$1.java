package com.heytap.health.watchface.business.creation.category.template.editor.video.usecase;

import com.heytap.accessory.constant.Constants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoStrokeApplyCoordinator", f = "VideoStrokeApplyCoordinator.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2}, l = {241, 249, 260}, m = "applyStrokeVisualOnly", n = {"sessionContext", "item", Constants.EXTRA_PARAMS, "fileStore", "colored", "sessionContext", "item", Constants.EXTRA_PARAMS, "fileStore", "colored", "sessionContext", "item", Constants.EXTRA_PARAMS, "fileStore", "colored", "withRing", "result"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"})
/* loaded from: classes2.dex */
public final class VideoStrokeApplyCoordinator$applyStrokeVisualOnly$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ VideoStrokeApplyCoordinator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoStrokeApplyCoordinator$applyStrokeVisualOnly$1(VideoStrokeApplyCoordinator videoStrokeApplyCoordinator, Continuation<? super VideoStrokeApplyCoordinator$applyStrokeVisualOnly$1> continuation) {
        super(continuation);
        this.this$0 = videoStrokeApplyCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.h(null, null, null, null, this);
    }
}
