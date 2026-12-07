package com.heytap.health.watchface.business.creation.category.template.fragment.image;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController", f = "TemplateEditPreviewController.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {2280, 2307}, m = "reapplyCropRegionAfterDepthOff", n = {"session", "template", "fallbackRegion", "perfStartMs", "session", "template", "fallbackRegion", "offTemplate", "remapped", TypedValues.AttributesType.S_TARGET, "perfStartMs", "w", CmcdData.STREAMING_FORMAT_HLS}, s = {"L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "I$0", "I$1"})
/* loaded from: classes2.dex */
public final class TemplateEditPreviewController$reapplyCropRegionAfterDepthOff$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TemplateEditPreviewController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateEditPreviewController$reapplyCropRegionAfterDepthOff$1(TemplateEditPreviewController templateEditPreviewController, Continuation<? super TemplateEditPreviewController$reapplyCropRegionAfterDepthOff$1> continuation) {
        super(continuation);
        this.this$0 = templateEditPreviewController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.h1(null, null, null, this);
    }
}
