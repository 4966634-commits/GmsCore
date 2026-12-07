package com.heytap.health.watchface.business.creation.category.template.editor.video.datasource;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.video.datasource.VideoGalleryStrokeDataSource", f = "VideoGalleryStrokeDataSource.kt", i = {0, 0, 1, 1, 1}, l = {353, 213}, m = "ensureGalleryService", n = {"$this$withLock_u24default$iv", "$i$f$withLock", "$this$withLock_u24default$iv", "$i$f$withLock", "$i$a$-withLock$default-VideoGalleryStrokeDataSource$ensureGalleryService$3"}, s = {"L$0", "I$0", "L$0", "I$0", "I$1"})
/* loaded from: classes2.dex */
public final class VideoGalleryStrokeDataSource$ensureGalleryService$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ VideoGalleryStrokeDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoGalleryStrokeDataSource$ensureGalleryService$1(VideoGalleryStrokeDataSource videoGalleryStrokeDataSource, Continuation<? super VideoGalleryStrokeDataSource$ensureGalleryService$1> continuation) {
        super(continuation);
        this.this$0 = videoGalleryStrokeDataSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.h(this);
    }
}
