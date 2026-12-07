package com.heytap.health.watchface.business.creation.category.template.editor.video.usecase;

import com.heytap.accessory.constant.Constants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoStrokeApplyCoordinator", f = "VideoStrokeApplyCoordinator.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3}, l = {350, 359, 359, 366}, m = "applyStrokeDisabled", n = {"sessionContext", "item", Constants.EXTRA_PARAMS, "fileStore", "session", "cleared", "dofEnabled", "applyGeneration", "sessionContext", "item", Constants.EXTRA_PARAMS, "fileStore", "session", "cleared", "dofEnabled", "applyGeneration", "sessionContext", "item", Constants.EXTRA_PARAMS, "fileStore", "session", "cleared", "dofEnabled", "applyGeneration", "sessionContext", "item", Constants.EXTRA_PARAMS, "fileStore", "session", "cleared", "swapped", "dofEnabled", "applyGeneration"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "I$0"})
/* loaded from: classes2.dex */
public final class VideoStrokeApplyCoordinator$applyStrokeDisabled$1 extends ContinuationImpl {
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
    final /* synthetic */ VideoStrokeApplyCoordinator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoStrokeApplyCoordinator$applyStrokeDisabled$1(VideoStrokeApplyCoordinator videoStrokeApplyCoordinator, Continuation<? super VideoStrokeApplyCoordinator$applyStrokeDisabled$1> continuation) {
        super(continuation);
        this.this$0 = videoStrokeApplyCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.g(null, null, null, false, null, 0, this);
    }
}
