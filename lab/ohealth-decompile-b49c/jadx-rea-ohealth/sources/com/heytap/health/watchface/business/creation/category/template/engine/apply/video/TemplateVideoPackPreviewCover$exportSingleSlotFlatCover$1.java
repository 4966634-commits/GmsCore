package com.heytap.health.watchface.business.creation.category.template.engine.apply.video;

import com.heytap.accessory.constant.Constants;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.engine.apply.video.TemplateVideoPackPreviewCover", f = "TemplateVideoPackPreviewCover.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {FitnessProto$FitnessCmdId.CMD_MCU_READ_SPORT_HEALTH_SETTING_VALUE}, m = "exportSingleSlotFlatCover", n = {Constants.EXTRA_PARAMS, "imageItems", "item", "overlayBundle", "packSnapshot", "scopedRoot", "outputRoot", "$this$exportSingleSlotFlatCover_u24lambda_u249", "exportW", "exportH", "videoItemIndex", "editorSlotIndex", "$i$a$-runCatching-TemplateVideoPackPreviewCover$exportSingleSlotFlatCover$exported$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "I$1", "I$2", "I$3", "I$4"})
/* loaded from: classes2.dex */
public final class TemplateVideoPackPreviewCover$exportSingleSlotFlatCover$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TemplateVideoPackPreviewCover this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateVideoPackPreviewCover$exportSingleSlotFlatCover$1(TemplateVideoPackPreviewCover templateVideoPackPreviewCover, Continuation<? super TemplateVideoPackPreviewCover$exportSingleSlotFlatCover$1> continuation) {
        super(continuation);
        this.this$0 = templateVideoPackPreviewCover;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.g(null, null, 0, 0, this);
    }
}
