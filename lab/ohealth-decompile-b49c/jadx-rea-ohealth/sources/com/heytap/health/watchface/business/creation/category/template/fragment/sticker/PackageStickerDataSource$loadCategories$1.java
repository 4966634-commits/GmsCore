package com.heytap.health.watchface.business.creation.category.template.fragment.sticker;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.sticker.PackageStickerDataSource", f = "StickerRepository.kt", i = {0}, l = {55}, m = "loadCategories", n = {"context"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class PackageStickerDataSource$loadCategories$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PackageStickerDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PackageStickerDataSource$loadCategories$1(PackageStickerDataSource packageStickerDataSource, Continuation<? super PackageStickerDataSource$loadCategories$1> continuation) {
        super(continuation);
        this.this$0 = packageStickerDataSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.e(null, this);
    }
}
