package com.heytap.health.watchface.business.creation.category.template.preview;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.TemplateEditViewModel", f = "TemplateEditViewModel.kt", i = {0, 0, 0, 0, 0, 0}, l = {2087}, m = "applyEyedropperTimeColorsForVisibleImages", n = {"colorHexByImageKey", "state", "template", "selectedImages", "basePrimary", "pickSource"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0"})
/* loaded from: classes2.dex */
public final class TemplateEditViewModel$applyEyedropperTimeColorsForVisibleImages$2 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TemplateEditViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateEditViewModel$applyEyedropperTimeColorsForVisibleImages$2(TemplateEditViewModel templateEditViewModel, Continuation<? super TemplateEditViewModel$applyEyedropperTimeColorsForVisibleImages$2> continuation) {
        super(continuation);
        this.this$0 = templateEditViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.j0(null, 0, this);
    }
}
