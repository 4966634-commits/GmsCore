package com.heytap.health.watchface.business.creation.category.template.preview;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.TemplateEditViewModel", f = "TemplateEditViewModel.kt", i = {0}, l = {1989}, m = "applyEyedropperTextColorsForVisibleImages", n = {"slotId"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class TemplateEditViewModel$applyEyedropperTextColorsForVisibleImages$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TemplateEditViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateEditViewModel$applyEyedropperTextColorsForVisibleImages$1(TemplateEditViewModel templateEditViewModel, Continuation<? super TemplateEditViewModel$applyEyedropperTextColorsForVisibleImages$1> continuation) {
        super(continuation);
        this.this$0 = templateEditViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.i0(null, this);
    }
}
