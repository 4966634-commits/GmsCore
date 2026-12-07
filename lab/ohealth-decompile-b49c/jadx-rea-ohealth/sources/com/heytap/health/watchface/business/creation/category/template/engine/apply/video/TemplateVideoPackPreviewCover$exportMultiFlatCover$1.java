package com.heytap.health.watchface.business.creation.category.template.engine.apply.video;

import com.heytap.accessory.constant.Constants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.engine.apply.video.TemplateVideoPackPreviewCover", f = "TemplateVideoPackPreviewCover.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {113}, m = "exportMultiFlatCover", n = {Constants.EXTRA_PARAMS, "imageItems", "imagePalette", "backplateItems", "primaryId", "referenceItem", "overlayBundle", "scopedRoot", "$this$exportMultiFlatCover_u24lambda_u244", "exportW", "exportH", "$i$a$-runCatching-TemplateVideoPackPreviewCover$exportMultiFlatCover$depth$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "I$1", "I$2"})
/* loaded from: classes2.dex */
public final class TemplateVideoPackPreviewCover$exportMultiFlatCover$1 extends ContinuationImpl {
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
    Object L$8;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TemplateVideoPackPreviewCover this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateVideoPackPreviewCover$exportMultiFlatCover$1(TemplateVideoPackPreviewCover templateVideoPackPreviewCover, Continuation<? super TemplateVideoPackPreviewCover$exportMultiFlatCover$1> continuation) {
        super(continuation);
        this.this$0 = templateVideoPackPreviewCover;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.f(null, null, null, 0, 0, this);
    }
}
