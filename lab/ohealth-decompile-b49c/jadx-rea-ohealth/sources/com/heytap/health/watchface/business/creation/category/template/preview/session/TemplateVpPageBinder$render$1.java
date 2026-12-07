package com.heytap.health.watchface.business.creation.category.template.preview.session;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.session.TemplateVpPageBinder", f = "TemplateVpPageBinder.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4}, l = {2218, 2252, 2254, 2256, 2291}, m = "render", n = {TypedValues.AttributesType.S_FRAME, "item", "scene", "generation", "isMultiStatic", TypedValues.AttributesType.S_FRAME, "item", "scene", "preparedHost", "generation", "isMultiStatic", "liveMask", TypedValues.AttributesType.S_FRAME, "item", "scene", "preparedHost", "generation", "isMultiStatic", "liveMask", TypedValues.AttributesType.S_FRAME, "item", "scene", "preparedHost", "generation", "isMultiStatic", "liveMask", TypedValues.AttributesType.S_FRAME, "item", "scene", "preparedHost", "generation", "isMultiStatic", "liveMask", "mainTrackOk"}, s = {"L$0", "L$1", "L$2", "I$0", "Z$0", "L$0", "L$1", "L$2", "L$3", "I$0", "Z$0", "I$1", "L$0", "L$1", "L$2", "L$3", "I$0", "Z$0", "I$1", "L$0", "L$1", "L$2", "L$3", "I$0", "Z$0", "I$1", "L$0", "L$1", "L$2", "L$3", "I$0", "Z$0", "I$1", "Z$1"})
/* loaded from: classes2.dex */
public final class TemplateVpPageBinder$render$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    boolean Z$0;
    boolean Z$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TemplateVpPageBinder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateVpPageBinder$render$1(TemplateVpPageBinder templateVpPageBinder, Continuation<? super TemplateVpPageBinder$render$1> continuation) {
        super(continuation);
        this.this$0 = templateVpPageBinder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.g1(null, 0, this);
    }
}
