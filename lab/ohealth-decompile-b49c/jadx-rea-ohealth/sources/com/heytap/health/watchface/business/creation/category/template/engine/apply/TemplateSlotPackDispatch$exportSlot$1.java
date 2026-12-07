package com.heytap.health.watchface.business.creation.category.template.engine.apply;

import com.heytap.accessory.constant.Constants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateSlotPackDispatch", f = "TemplateSlotPackDispatch.kt", i = {0, 0, 0}, l = {33}, m = "exportSlot", n = {Constants.EXTRA_PARAMS, "port", "isLinkage"}, s = {"L$0", "L$1", "Z$0"})
/* loaded from: classes2.dex */
public final class TemplateSlotPackDispatch$exportSlot$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TemplateSlotPackDispatch this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateSlotPackDispatch$exportSlot$1(TemplateSlotPackDispatch templateSlotPackDispatch, Continuation<? super TemplateSlotPackDispatch$exportSlot$1> continuation) {
        super(continuation);
        this.this$0 = templateSlotPackDispatch;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a(null, false, this);
    }
}
