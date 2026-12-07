package com.heytap.health.watchface.business.creation.category.template.engine.apply.video;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 176)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.engine.apply.video.VideoPackExportStageTimer", f = "VideoPackExportStageTimer.kt", i = {0, 0, 0, 0}, l = {34}, m = "stageSuspend", n = {"name", "block", "$i$f$stageSuspend", "t0"}, s = {"L$0", "L$1", "I$0", "J$0"})
@SourceDebugExtension({"SMAP\nVideoPackExportStageTimer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoPackExportStageTimer.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/video/VideoPackExportStageTimer$stageSuspend$1\n*L\n1#1,55:1\n*E\n"})
/* loaded from: classes2.dex */
public final class VideoPackExportStageTimer$stageSuspend$1<T> extends ContinuationImpl {
    int I$0;
    long J$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ VideoPackExportStageTimer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoPackExportStageTimer$stageSuspend$1(VideoPackExportStageTimer videoPackExportStageTimer, Continuation<? super VideoPackExportStageTimer$stageSuspend$1> continuation) {
        super(continuation);
        this.this$0 = videoPackExportStageTimer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.e(null, null, this);
    }
}
