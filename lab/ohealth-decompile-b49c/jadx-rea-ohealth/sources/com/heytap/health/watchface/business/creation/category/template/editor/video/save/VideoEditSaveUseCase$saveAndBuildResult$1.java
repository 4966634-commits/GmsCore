package com.heytap.health.watchface.business.creation.category.template.editor.video.save;

import com.heytap.accessory.constant.Constants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.video.save.VideoEditSaveUseCase", f = "VideoEditSaveUseCase.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {64, 72}, m = "saveAndBuildResult", n = {Constants.EXTRA_PARAMS, "host", "slotKey", "template", "crop", "exportTemplate", "slotW", "slotH", "legacyW", "legacyH", "saveStartMs", Constants.EXTRA_PARAMS, "host", "slotKey", "template", "crop", "exportTemplate", "slotW", "slotH", "legacyW", "legacyH", "saveStartMs"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2", "I$3", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2", "I$3", "J$0"})
/* loaded from: classes2.dex */
public final class VideoEditSaveUseCase$saveAndBuildResult$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ VideoEditSaveUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoEditSaveUseCase$saveAndBuildResult$1(VideoEditSaveUseCase videoEditSaveUseCase, Continuation<? super VideoEditSaveUseCase$saveAndBuildResult$1> continuation) {
        super(continuation);
        this.this$0 = videoEditSaveUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a(null, this);
    }
}
