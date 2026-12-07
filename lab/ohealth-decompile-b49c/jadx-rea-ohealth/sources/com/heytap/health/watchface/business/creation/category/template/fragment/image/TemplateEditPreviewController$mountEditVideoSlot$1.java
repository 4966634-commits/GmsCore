package com.heytap.health.watchface.business.creation.category.template.fragment.image;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController", f = "TemplateEditPreviewController.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {826}, m = "mountEditVideoSlot", n = {"session", "template", "spec", "syncSingleImageTimeLayerZ", "hostW", "hostH", "newId"}, s = {"L$0", "L$1", "L$2", "Z$0", "I$0", "I$1", "J$0"})
/* loaded from: classes2.dex */
public final class TemplateEditPreviewController$mountEditVideoSlot$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TemplateEditPreviewController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateEditPreviewController$mountEditVideoSlot$1(TemplateEditPreviewController templateEditPreviewController, Continuation<? super TemplateEditPreviewController$mountEditVideoSlot$1> continuation) {
        super(continuation);
        this.this$0 = templateEditPreviewController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.T0(null, null, false, this);
    }
}
