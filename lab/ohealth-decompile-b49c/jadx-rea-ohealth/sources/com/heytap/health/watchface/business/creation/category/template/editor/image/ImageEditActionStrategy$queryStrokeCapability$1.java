package com.heytap.health.watchface.business.creation.category.template.editor.image;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.image.ImageEditActionStrategy", f = "ImageEditActionStrategy.kt", i = {}, l = {225}, m = "queryStrokeCapability", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ImageEditActionStrategy$queryStrokeCapability$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ImageEditActionStrategy this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageEditActionStrategy$queryStrokeCapability$1(ImageEditActionStrategy imageEditActionStrategy, Continuation<? super ImageEditActionStrategy$queryStrokeCapability$1> continuation) {
        super(continuation);
        this.this$0 = imageEditActionStrategy;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.c(this);
    }
}
