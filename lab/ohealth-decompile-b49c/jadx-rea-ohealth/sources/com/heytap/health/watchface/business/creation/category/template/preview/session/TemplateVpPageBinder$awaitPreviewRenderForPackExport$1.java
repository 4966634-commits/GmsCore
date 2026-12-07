package com.heytap.health.watchface.business.creation.category.template.preview.session;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.session.TemplateVpPageBinder", f = "TemplateVpPageBinder.kt", i = {0}, l = {2583}, m = "awaitPreviewRenderForPackExport", n = {"timeoutMs"}, s = {"J$0"})
/* loaded from: classes2.dex */
public final class TemplateVpPageBinder$awaitPreviewRenderForPackExport$1 extends ContinuationImpl {
    long J$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TemplateVpPageBinder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateVpPageBinder$awaitPreviewRenderForPackExport$1(TemplateVpPageBinder templateVpPageBinder, Continuation<? super TemplateVpPageBinder$awaitPreviewRenderForPackExport$1> continuation) {
        super(continuation);
        this.this$0 = templateVpPageBinder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.Y(0L, this);
    }
}
