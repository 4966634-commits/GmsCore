package com.heytap.health.watchface.business.creation.category.template.editor.video.usecase;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoEffectPipeline", f = "VideoEffectPipeline.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {163, 178, 188}, m = "ensureReady", n = {"context", "item", "artifactsDirPath", "fileStore", "strokeParams", "onProgress", "artifacts", "targetDof", "targetStroke", "context", "item", "artifactsDirPath", "fileStore", "strokeParams", "onProgress", "artifacts", "covered", "switched", "step", "targetDof", "targetStroke", "context", "item", "artifactsDirPath", "fileStore", "strokeParams", "onProgress", "artifacts", "covered", "switched", "step", "targetDof", "targetStroke"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "Z$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "Z$0", "Z$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "Z$0", "Z$1"})
/* loaded from: classes2.dex */
public final class VideoEffectPipeline$ensureReady$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    boolean Z$0;
    boolean Z$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ VideoEffectPipeline this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoEffectPipeline$ensureReady$1(VideoEffectPipeline videoEffectPipeline, Continuation<? super VideoEffectPipeline$ensureReady$1> continuation) {
        super(continuation);
        this.this$0 = videoEffectPipeline;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.f(null, null, false, false, null, null, null, null, this);
    }
}
