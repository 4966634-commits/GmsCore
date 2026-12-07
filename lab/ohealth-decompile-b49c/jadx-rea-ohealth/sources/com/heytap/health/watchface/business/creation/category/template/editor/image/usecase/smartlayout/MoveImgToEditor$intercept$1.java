package com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.smartlayout;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.smartlayout.MoveImgToEditor", f = "SmartLayoutChain.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {56, 64}, m = "intercept", n = {"chain", "request", "fileStore", "chain", "request", "fileStore", "result"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes2.dex */
public final class MoveImgToEditor$intercept$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MoveImgToEditor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MoveImgToEditor$intercept$1(MoveImgToEditor moveImgToEditor, Continuation<? super MoveImgToEditor$intercept$1> continuation) {
        super(continuation);
        this.this$0 = moveImgToEditor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a(null, this);
    }
}
