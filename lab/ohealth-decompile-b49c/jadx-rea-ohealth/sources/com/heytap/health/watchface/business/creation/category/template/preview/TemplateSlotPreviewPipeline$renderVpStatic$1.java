package com.heytap.health.watchface.business.creation.category.template.preview;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.heytap.health.protocol.userinfo.UserInfoProto$UserInfoCmdId;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.TemplateSlotPreviewPipeline", f = "TemplateSlotPreviewPipeline.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {220, UserInfoProto$UserInfoCmdId.CID_RECEIVER_USER_INFO_FROM_DEVICE_VALUE, 276}, m = "renderVpStatic", n = {"session", "item", TypedValues.AttributesType.S_FRAME, "logTag", "liveMask", "previewHostWidth", "previewHostHeight", "session", "item", TypedValues.AttributesType.S_FRAME, "logTag", "strokeState", "liveMask", "previewHostWidth", "previewHostHeight", "session", "item", TypedValues.AttributesType.S_FRAME, "logTag", "slot", "state", "layers", "background", "liveMask", "previewHostWidth", "previewHostHeight", "depthOn"}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "Z$0", "I$0", "I$1", "I$2"})
/* loaded from: classes2.dex */
public final class TemplateSlotPreviewPipeline$renderVpStatic$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TemplateSlotPreviewPipeline this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateSlotPreviewPipeline$renderVpStatic$1(TemplateSlotPreviewPipeline templateSlotPreviewPipeline, Continuation<? super TemplateSlotPreviewPipeline$renderVpStatic$1> continuation) {
        super(continuation);
        this.this$0 = templateSlotPreviewPipeline;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.i(null, null, null, null, false, 0, 0, this);
    }
}
