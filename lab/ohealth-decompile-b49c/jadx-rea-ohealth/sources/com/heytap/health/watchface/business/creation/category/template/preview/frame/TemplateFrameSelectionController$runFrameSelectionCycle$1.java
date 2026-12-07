package com.heytap.health.watchface.business.creation.category.template.preview.frame;

import com.alibaba.fastjson.asm.Opcodes;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.frame.TemplateFrameSelectionController", f = "TemplateFrameSelectionController.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6}, l = {Opcodes.IFLE, 177, 192, 194, 220, FitnessProto$FitnessCmdId.HRV_SKIP_TODAY_VALUE, FitnessProto$FitnessCmdId.HRV_SKIP_TODAY_VALUE}, m = "runFrameSelectionCycle", n = {"request", "frameItem", "images", "previewItems", "visibleItem", "isMultiImage", "vpPageCount", "visibleSlotIndex", "maskRevision", "needsLiveWait", "frameSession", "request", "frameItem", "images", "previewItems", "visibleItem", "isMultiImage", "vpPageCount", "visibleSlotIndex", "maskRevision", "needsLiveWait", "frameSession", "request", "frameItem", "images", "previewItems", "visibleItem", "templateRoot", "rebakeOrder", "maskedItem", "isMultiImage", "vpPageCount", "visibleSlotIndex", "maskRevision", "needsLiveWait", "frameSession", "rebakeFailed", "index", "request", "frameItem", "images", "previewItems", "visibleItem", "templateRoot", "rebakeOrder", "maskedItem", "isMultiImage", "vpPageCount", "visibleSlotIndex", "maskRevision", "needsLiveWait", "frameSession", "rebakeFailed", "index", "request", "frameItem", "images", "previewItems", "visibleItem", "templateRoot", "rebakeOrder", "maskedItem", "rebaked", "isMultiImage", "vpPageCount", "visibleSlotIndex", "maskRevision", "needsLiveWait", "frameSession", "rebakeFailed", "index", "request", "frameItem", "images", "previewItems", "visibleItem", "isMultiImage", "vpPageCount", "visibleSlotIndex", "maskRevision", "needsLiveWait", "frameSession", "request", "frameItem", "images", "previewItems", "visibleItem", "isMultiImage", "vpPageCount", "visibleSlotIndex", "maskRevision", "needsLiveWait", "frameSession"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "I$2", "J$0", "I$3", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "I$2", "J$0", "I$3", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$8", "I$0", "I$1", "I$2", "J$0", "I$3", "J$1", "I$4", "I$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$8", "I$0", "I$1", "I$2", "J$0", "I$3", "J$1", "I$4", "I$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$8", "L$9", "I$0", "I$1", "I$2", "J$0", "I$3", "J$1", "I$4", "I$5", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "I$2", "J$0", "I$3", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "I$2", "J$0", "I$3", "J$1"})
/* loaded from: classes2.dex */
public final class TemplateFrameSelectionController$runFrameSelectionCycle$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    int I$5;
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
    Object L$8;
    Object L$9;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TemplateFrameSelectionController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateFrameSelectionController$runFrameSelectionCycle$1(TemplateFrameSelectionController templateFrameSelectionController, Continuation<? super TemplateFrameSelectionController$runFrameSelectionCycle$1> continuation) {
        super(continuation);
        this.this$0 = templateFrameSelectionController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.e(null, this);
    }
}
