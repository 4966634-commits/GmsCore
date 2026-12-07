package com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.smartlayout.strategy;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.smartlayout.strategy.LegacySmartLayoutStrategy", f = "LegacySmartLayoutStrategy.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {25}, m = "apply", n = {"dofBitmap", "result", "bgMaskOpaqueBounds", "timeRect", "widgetId", "screenW", "screenH"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1"})
/* loaded from: classes2.dex */
public final class LegacySmartLayoutStrategy$apply$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LegacySmartLayoutStrategy this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LegacySmartLayoutStrategy$apply$1(LegacySmartLayoutStrategy legacySmartLayoutStrategy, Continuation<? super LegacySmartLayoutStrategy$apply$1> continuation) {
        super(continuation);
        this.this$0 = legacySmartLayoutStrategy;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a(null, null, 0, 0, null, null, this);
    }
}
