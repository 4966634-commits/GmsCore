package com.heytap.health.watchface.business.creation.category.template.editor.video;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.video.VideoEditFragment$registerStrokeVisualSyncProvider$1", f = "VideoEditFragment.kt", i = {0, 0}, l = {260}, m = "syncStrokeVisual", n = {"strokeParams", "session"}, s = {"L$0", "L$1"})
/* loaded from: classes2.dex */
public final class VideoEditFragment$registerStrokeVisualSyncProvider$1$syncStrokeVisual$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ VideoEditFragment$registerStrokeVisualSyncProvider$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoEditFragment$registerStrokeVisualSyncProvider$1$syncStrokeVisual$1(VideoEditFragment$registerStrokeVisualSyncProvider$1 videoEditFragment$registerStrokeVisualSyncProvider$1, Continuation<? super VideoEditFragment$registerStrokeVisualSyncProvider$1$syncStrokeVisual$1> continuation) {
        super(continuation);
        this.this$0 = videoEditFragment$registerStrokeVisualSyncProvider$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a(null, this);
    }
}
