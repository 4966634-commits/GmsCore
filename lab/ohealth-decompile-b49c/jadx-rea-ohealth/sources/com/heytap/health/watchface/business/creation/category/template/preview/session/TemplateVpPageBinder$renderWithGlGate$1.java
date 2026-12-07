package com.heytap.health.watchface.business.creation.category.template.preview.session;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.session.TemplateVpPageBinder", f = "TemplateVpPageBinder.kt", i = {0, 0, 0, 1, 1, 1}, l = {997, 1001}, m = "renderWithGlGate", n = {TypedValues.AttributesType.S_FRAME, "priority", "generation", TypedValues.AttributesType.S_FRAME, "priority", "generation"}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "I$0"})
/* loaded from: classes2.dex */
public final class TemplateVpPageBinder$renderWithGlGate$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TemplateVpPageBinder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateVpPageBinder$renderWithGlGate$1(TemplateVpPageBinder templateVpPageBinder, Continuation<? super TemplateVpPageBinder$renderWithGlGate$1> continuation) {
        super(continuation);
        this.this$0 = templateVpPageBinder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.j1(null, 0, this);
    }
}
