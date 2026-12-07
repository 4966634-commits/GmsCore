package com.heytap.health.watchface.business.creation.category.template.preview.session;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.session.TemplatePreviewGlGate", f = "TemplatePreviewGlGate.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {59, 34}, m = "withSession", n = {"owner", "priority", "block", "$this$withLock_u24default$iv", "$i$f$withLock", "owner", "priority", "block", "$this$withLock_u24default$iv", "$i$f$withLock", "$i$a$-withLock$default-TemplatePreviewGlGate$withSession$2"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1"})
/* loaded from: classes2.dex */
public final class TemplatePreviewGlGate$withSession$1<T> extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TemplatePreviewGlGate this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplatePreviewGlGate$withSession$1(TemplatePreviewGlGate templatePreviewGlGate, Continuation<? super TemplatePreviewGlGate$withSession$1> continuation) {
        super(continuation);
        this.this$0 = templatePreviewGlGate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.d(null, null, null, this);
    }
}
