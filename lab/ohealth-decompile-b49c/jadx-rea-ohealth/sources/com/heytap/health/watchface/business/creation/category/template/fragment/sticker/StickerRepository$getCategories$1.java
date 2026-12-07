package com.heytap.health.watchface.business.creation.category.template.fragment.sticker;

import androidx.media3.exoplayer.RendererCapabilities;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.sticker.StickerRepository", f = "StickerRepository.kt", i = {0, 1, 1, 1, 1, 1, 1}, l = {376, RendererCapabilities.DECODER_SUPPORT_MASK}, m = "getCategories", n = {"context", "context", "packageCats", "$this$getCategories_u24lambda_u242", "gallery3dVersion", "galleryVersion", "$i$a$-runCatching-StickerRepository$getCategories$albumCats$1"}, s = {"L$0", "L$0", "L$1", "L$2", "I$0", "I$1", "I$2"})
/* loaded from: classes2.dex */
public final class StickerRepository$getCategories$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ StickerRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerRepository$getCategories$1(StickerRepository stickerRepository, Continuation<? super StickerRepository$getCategories$1> continuation) {
        super(continuation);
        this.this$0 = stickerRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.f(null, this);
    }
}
