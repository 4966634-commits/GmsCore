package com.heytap.health.watchface.provider.nfc;

import com.heytap.health.watch.watchface.business.album.bean.ImageItem;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.provider.nfc.BaseNfcShareAction$handleSelectedImage$1$1$1", f = "BaseNfcShareAction.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class BaseNfcShareAction$handleSelectedImage$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ String $baseCachePath;
    final /* synthetic */ float $cropPreviewScale;
    final /* synthetic */ ImageItem $imageItem;
    final /* synthetic */ boolean $isSupportLivePhoto;
    final /* synthetic */ int $screenHeight;
    final /* synthetic */ int $screenWidth;
    int label;
    final /* synthetic */ BaseNfcShareAction this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseNfcShareAction$handleSelectedImage$1$1$1(BaseNfcShareAction baseNfcShareAction, ImageItem imageItem, int i, int i2, String str, float f, boolean z, Continuation<? super BaseNfcShareAction$handleSelectedImage$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = baseNfcShareAction;
        this.$imageItem = imageItem;
        this.$screenWidth = i;
        this.$screenHeight = i2;
        this.$baseCachePath = str;
        this.$cropPreviewScale = f;
        this.$isSupportLivePhoto = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseNfcShareAction$handleSelectedImage$1$1$1(this.this$0, this.$imageItem, this.$screenWidth, this.$screenHeight, this.$baseCachePath, this.$cropPreviewScale, this.$isSupportLivePhoto, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return Boxing.boxBoolean(this.this$0.N(this.$imageItem, this.$screenWidth, this.$screenHeight, this.$baseCachePath, this.$cropPreviewScale, this.$isSupportLivePhoto));
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((BaseNfcShareAction$handleSelectedImage$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
