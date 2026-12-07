package com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.smartlayout;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.smartlayout.SaveTemplateImageItem", f = "SmartLayoutChain.kt", i = {0, 0, 0}, l = {193}, m = "intercept", n = {"chain", "request", "fileStore"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes2.dex */
public final class SaveTemplateImageItem$intercept$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SaveTemplateImageItem this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SaveTemplateImageItem$intercept$1(SaveTemplateImageItem saveTemplateImageItem, Continuation<? super SaveTemplateImageItem$intercept$1> continuation) {
        super(continuation);
        this.this$0 = saveTemplateImageItem;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a(null, this);
    }
}
