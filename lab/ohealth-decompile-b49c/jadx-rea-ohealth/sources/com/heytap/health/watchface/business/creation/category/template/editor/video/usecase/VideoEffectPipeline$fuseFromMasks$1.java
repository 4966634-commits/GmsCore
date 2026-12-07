package com.heytap.health.watchface.business.creation.category.template.editor.video.usecase;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoEffectPipeline", f = "VideoEffectPipeline.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {224}, m = "fuseFromMasks", n = {"context", "item", "saveDirPath", "onProgress", "mode", "artifacts", "$this$fuseFromMasks_u24lambda_u243", "targetDof", "targetStroke", "$i$a$-runCatching-VideoEffectPipeline$fuseFromMasks$3"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "Z$1", "I$0"})
/* loaded from: classes2.dex */
public final class VideoEffectPipeline$fuseFromMasks$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    boolean Z$0;
    boolean Z$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ VideoEffectPipeline this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoEffectPipeline$fuseFromMasks$1(VideoEffectPipeline videoEffectPipeline, Continuation<? super VideoEffectPipeline$fuseFromMasks$1> continuation) {
        super(continuation);
        this.this$0 = videoEffectPipeline;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.j(null, null, false, false, null, null, this);
    }
}
