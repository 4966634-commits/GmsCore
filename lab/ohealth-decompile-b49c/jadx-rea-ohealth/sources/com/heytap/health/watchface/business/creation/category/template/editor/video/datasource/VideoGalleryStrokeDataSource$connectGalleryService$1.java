package com.heytap.health.watchface.business.creation.category.template.editor.video.datasource;

import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.video.datasource.VideoGalleryStrokeDataSource", f = "VideoGalleryStrokeDataSource.kt", i = {0, 0, 0}, l = {ScreenMirrorSportProto.OPPO_SPORT_TYPE.LOWER_LIMB_TRAINING_VALUE}, m = "connectGalleryService", n = {"$this$connectGalleryService_u24lambda_u2412", "startMs", "$i$a$-runCatching-VideoGalleryStrokeDataSource$connectGalleryService$2"}, s = {"L$0", "J$0", "I$0"})
/* loaded from: classes2.dex */
public final class VideoGalleryStrokeDataSource$connectGalleryService$1 extends ContinuationImpl {
    int I$0;
    long J$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ VideoGalleryStrokeDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoGalleryStrokeDataSource$connectGalleryService$1(VideoGalleryStrokeDataSource videoGalleryStrokeDataSource, Continuation<? super VideoGalleryStrokeDataSource$connectGalleryService$1> continuation) {
        super(continuation);
        this.this$0 = videoGalleryStrokeDataSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.g(this);
    }
}
