package com.heytap.health.watchface.business.creation.category.template.fragment;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.BaseTemplateTabFragment", f = "BaseTemplateTabFragment.kt", i = {}, l = {115}, m = "awaitPreviewFramesReady", n = {}, s = {})
/* loaded from: classes2.dex */
public final class BaseTemplateTabFragment$awaitPreviewFramesReady$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BaseTemplateTabFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseTemplateTabFragment$awaitPreviewFramesReady$1(BaseTemplateTabFragment baseTemplateTabFragment, Continuation<? super BaseTemplateTabFragment$awaitPreviewFramesReady$1> continuation) {
        super(continuation);
        this.this$0 = baseTemplateTabFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.j0(this);
    }
}
