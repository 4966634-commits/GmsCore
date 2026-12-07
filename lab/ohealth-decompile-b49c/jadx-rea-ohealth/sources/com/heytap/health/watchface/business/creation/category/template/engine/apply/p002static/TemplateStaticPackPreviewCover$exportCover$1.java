package com.heytap.health.watchface.business.creation.category.template.engine.apply.p002static;

import com.heytap.accessory.constant.Constants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.engine.apply.static.TemplateStaticPackPreviewCover", f = "TemplateStaticPackPreviewCover.kt", i = {0}, l = {19}, m = "exportCover", n = {Constants.EXTRA_PARAMS}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class TemplateStaticPackPreviewCover$exportCover$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TemplateStaticPackPreviewCover this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateStaticPackPreviewCover$exportCover$1(TemplateStaticPackPreviewCover templateStaticPackPreviewCover, Continuation<? super TemplateStaticPackPreviewCover$exportCover$1> continuation) {
        super(continuation);
        this.this$0 = templateStaticPackPreviewCover;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a(null, this);
    }
}
