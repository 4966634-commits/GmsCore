package com.heytap.health.watchface.business.creation.category.template.editor.video.usecase;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.IngestTrimmedVideoSlotUseCase", f = "IngestTrimmedVideoSlotUseCase.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {78}, m = "ingestTrimmed", n = {"widgetId", "trimmedVideoUri", "scopedRoot", "template", "selectedFrame", "coverUri", "mediaType", "draft", "widthPx", "heightPx", "supportsVideoDof", "supportsFrameSplit", "totalT0", "draftT0"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "I$1", "Z$0", "Z$1", "J$0", "J$1"})
/* loaded from: classes2.dex */
public final class IngestTrimmedVideoSlotUseCase$ingestTrimmed$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    boolean Z$0;
    boolean Z$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ IngestTrimmedVideoSlotUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IngestTrimmedVideoSlotUseCase$ingestTrimmed$1(IngestTrimmedVideoSlotUseCase ingestTrimmedVideoSlotUseCase, Continuation<? super IngestTrimmedVideoSlotUseCase$ingestTrimmed$1> continuation) {
        super(continuation);
        this.this$0 = ingestTrimmedVideoSlotUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.c(null, null, null, null, null, 0, 0, false, false, null, null, this);
    }
}
