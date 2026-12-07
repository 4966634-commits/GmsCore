package com.heytap.health.watchface.business.creation.category.template.preview;

import com.oplus.aiunit.vision.y6a;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.TemplateEditViewModel", f = "TemplateEditViewModel.kt", i = {0, 0, 1, 1, 2, 2, 3, 3, 4, 4, 4, 5, 5, 5, 6, 6, 6}, l = {329, y6a.PRIORITY_HIGH_30, 331, 332, 336, 339, 342}, m = "prepareChromeForApply", n = {"screenWidth", "screenHeight", "screenWidth", "screenHeight", "screenWidth", "screenHeight", "screenWidth", "screenHeight", "screenWidth", "screenHeight", "hasTimePalette", "screenWidth", "screenHeight", "hasTimePalette", "screenWidth", "screenHeight", "hasTimePalette"}, s = {"I$0", "I$1", "I$0", "I$1", "I$0", "I$1", "I$0", "I$1", "I$0", "I$1", "I$2", "I$0", "I$1", "I$2", "I$0", "I$1", "I$2"})
/* loaded from: classes2.dex */
public final class TemplateEditViewModel$prepareChromeForApply$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TemplateEditViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateEditViewModel$prepareChromeForApply$1(TemplateEditViewModel templateEditViewModel, Continuation<? super TemplateEditViewModel$prepareChromeForApply$1> continuation) {
        super(continuation);
        this.this$0 = templateEditViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.s1(0, 0, this);
    }
}
