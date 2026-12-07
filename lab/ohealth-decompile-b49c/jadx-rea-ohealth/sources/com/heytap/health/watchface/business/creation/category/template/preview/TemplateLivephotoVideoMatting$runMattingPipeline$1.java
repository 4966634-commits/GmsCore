package com.heytap.health.watchface.business.creation.category.template.preview;

import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.TemplateLivephotoVideoMatting", f = "TemplateLivephotoVideoMatting.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {FitnessProto$FitnessCmdId.CMD_MCU_BUTTON_TO_PAUSE_OR_RESUME_VALUE, 219, FitnessProto$FitnessCmdId.HRV_SKIP_TODAY_VALUE}, m = "runMattingPipeline", n = {"sourceVideoUri", "maskOutputFile", "videoKey", "artifactStore", "callback", "videoUri", "cover", "coverUri", "imageMaskWriteBack", "coverWidth", "coverHeight", "sourceVideoUri", "maskOutputFile", "videoKey", "artifactStore", "callback", "videoUri", "cover", "coverUri", "imageMaskWriteBack", "imageStep", "$this$runMattingPipeline_u24lambda_u245", "coverWidth", "coverHeight", "$i$a$-runCatching-TemplateLivephotoVideoMatting$runMattingPipeline$preUpload$1", "sourceVideoUri", "maskOutputFile", "videoKey", "artifactStore", "callback", "videoUri", "cover", "coverUri", "imageMaskWriteBack", "imageStep", "preUpload", "maskWriteBackUri", "coverWidth", "coverHeight"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1"})
/* loaded from: classes2.dex */
public final class TemplateLivephotoVideoMatting$runMattingPipeline$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TemplateLivephotoVideoMatting this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateLivephotoVideoMatting$runMattingPipeline$1(TemplateLivephotoVideoMatting templateLivephotoVideoMatting, Continuation<? super TemplateLivephotoVideoMatting$runMattingPipeline$1> continuation) {
        super(continuation);
        this.this$0 = templateLivephotoVideoMatting;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.S(null, null, null, null, null, this);
    }
}
