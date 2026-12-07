package com.heytap.health.watchface.business.creation.category.template.preview.frame;

import com.heytap.health.watch.watchface.proto.Proto;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.frame.TemplateFrameSelectionController", f = "TemplateFrameSelectionController.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {Proto.SyncEventMessage.VIDEO_WF_VERSION_FIELD_NUMBER, 111}, m = "applyFrameSelection", n = {"context", "frameItem", "outputDirPath", "request", "$this$withLock_u24default$iv", "screenW", "screenH", "$i$f$withLock", "context", "frameItem", "outputDirPath", "request", "$this$withLock_u24default$iv", "screenW", "screenH", "$i$f$withLock", "$i$a$-withLock$default-TemplateFrameSelectionController$applyFrameSelection$2"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "I$2", "I$3"})
/* loaded from: classes2.dex */
public final class TemplateFrameSelectionController$applyFrameSelection$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TemplateFrameSelectionController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateFrameSelectionController$applyFrameSelection$1(TemplateFrameSelectionController templateFrameSelectionController, Continuation<? super TemplateFrameSelectionController$applyFrameSelection$1> continuation) {
        super(continuation);
        this.this$0 = templateFrameSelectionController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.d(null, null, 0, 0, null, this);
    }
}
