package com.heytap.health.watchface.business.creation.category.template.editor;

import com.heytap.accessory.constant.Constants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.MediaEditViewModel", f = "MediaEditViewModel.kt", i = {0, 0, 0, 0}, l = {1165}, m = "doWithLoadingDialogSuspend", n = {"loadingMessageRes", "onError", Constants.EXTRA_INTENT_ACTION, "withProgress"}, s = {"L$0", "L$1", "L$2", "Z$0"})
/* loaded from: classes2.dex */
public final class MediaEditViewModel$doWithLoadingDialogSuspend$1<D> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MediaEditViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaEditViewModel$doWithLoadingDialogSuspend$1(MediaEditViewModel mediaEditViewModel, Continuation<? super MediaEditViewModel$doWithLoadingDialogSuspend$1> continuation) {
        super(continuation);
        this.this$0 = mediaEditViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.k0(null, false, null, null, this);
    }
}
