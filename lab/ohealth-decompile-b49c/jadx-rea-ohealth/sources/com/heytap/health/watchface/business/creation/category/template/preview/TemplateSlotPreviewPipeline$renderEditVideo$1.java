package com.heytap.health.watchface.business.creation.category.template.preview;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alibaba.fastjson.asm.Opcodes;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.TemplateSlotPreviewPipeline", f = "TemplateSlotPreviewPipeline.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4}, l = {Opcodes.IF_ICMPEQ, 163, 167, FitnessProto$FitnessCmdId.CMD_MCU_EXERCISE_TIME_GOAL_VALUE, 193}, m = "renderEditVideo", n = {"session", "previewHost", "template", "onFocusedOverlayAdded", "onFocusedOverlayId", "spec", "contentSize", TtmlNode.ATTR_TTS_ORIGIN, "shouldPlay", "maskOutsideVideoAlpha", "hostW", "hostH", "aspectW", "aspectH", "session", "previewHost", "template", "onFocusedOverlayAdded", "onFocusedOverlayId", "spec", "contentSize", TtmlNode.ATTR_TTS_ORIGIN, "shouldPlay", "maskOutsideVideoAlpha", "hostW", "hostH", "aspectW", "aspectH", "session", "previewHost", "template", "onFocusedOverlayAdded", "onFocusedOverlayId", "spec", "contentSize", TtmlNode.ATTR_TTS_ORIGIN, "shouldPlay", "maskOutsideVideoAlpha", "hostW", "hostH", "aspectW", "aspectH", "session", "previewHost", "template", "onFocusedOverlayAdded", "onFocusedOverlayId", "spec", "contentSize", TtmlNode.ATTR_TTS_ORIGIN, "overlayId", "shouldPlay", "maskOutsideVideoAlpha", "hostW", "hostH", "aspectW", "aspectH", "session", "previewHost", "template", "onFocusedOverlayAdded", "onFocusedOverlayId", "spec", "contentSize", TtmlNode.ATTR_TTS_ORIGIN, "overlayId", "shouldPlay", "maskOutsideVideoAlpha", "hostW", "hostH", "aspectW", "aspectH", "applied"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "Z$0", "F$0", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "Z$0", "F$0", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "Z$0", "F$0", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "Z$0", "F$0", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "Z$0", "F$0", "I$0", "I$1", "I$2", "I$3", "Z$1"})
/* loaded from: classes2.dex */
public final class TemplateSlotPreviewPipeline$renderEditVideo$1 extends ContinuationImpl {
    float F$0;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    boolean Z$0;
    boolean Z$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TemplateSlotPreviewPipeline this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateSlotPreviewPipeline$renderEditVideo$1(TemplateSlotPreviewPipeline templateSlotPreviewPipeline, Continuation<? super TemplateSlotPreviewPipeline$renderEditVideo$1> continuation) {
        super(continuation);
        this.this$0 = templateSlotPreviewPipeline;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.d(null, null, null, false, 0.0f, null, null, this);
    }
}
