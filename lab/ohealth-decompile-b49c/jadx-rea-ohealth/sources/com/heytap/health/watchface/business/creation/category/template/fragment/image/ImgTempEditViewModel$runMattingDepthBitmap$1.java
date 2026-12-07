package com.heytap.health.watchface.business.creation.category.template.fragment.image;

import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.image.ImgTempEditViewModel", f = "ImgTempEditViewModel.kt", i = {0, 0, 0, 0, 0}, l = {1130}, m = "runMattingDepthBitmap", n = {TtmlNode.ATTR_TTS_ORIGIN, "sourceUri", "outputDirPath", "fgBitmap", "persistedResultPath"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
/* loaded from: classes2.dex */
public final class ImgTempEditViewModel$runMattingDepthBitmap$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ImgTempEditViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImgTempEditViewModel$runMattingDepthBitmap$1(ImgTempEditViewModel imgTempEditViewModel, Continuation<? super ImgTempEditViewModel$runMattingDepthBitmap$1> continuation) {
        super(continuation);
        this.this$0 = imgTempEditViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.T(null, null, null, this);
    }
}
