package com.heytap.health.watchface.business.creation.category.template.fragment;

import com.heytap.health.watch.watchface.business.album.bean.ImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.TemplateFrameItem;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.ImageNormalTabFragment$appendPickedImagesFromQueue$2$draft$1", f = "ImageNormalTabFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ImageNormalTabFragment$appendPickedImagesFromQueue$2$draft$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TemplateImageItem>, Object> {
    final /* synthetic */ ImageItem $addImg;
    final /* synthetic */ TemplateFrameItem $frameItem;
    final /* synthetic */ String $widgetId;
    int label;
    final /* synthetic */ ImageNormalTabFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageNormalTabFragment$appendPickedImagesFromQueue$2$draft$1(ImageNormalTabFragment imageNormalTabFragment, String str, ImageItem imageItem, TemplateFrameItem templateFrameItem, Continuation<? super ImageNormalTabFragment$appendPickedImagesFromQueue$2$draft$1> continuation) {
        super(2, continuation);
        this.this$0 = imageNormalTabFragment;
        this.$widgetId = str;
        this.$addImg = imageItem;
        this.$frameItem = templateFrameItem;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImageNormalTabFragment$appendPickedImagesFromQueue$2$draft$1(this.this$0, this.$widgetId, this.$addImg, this.$frameItem, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.this$0.P3(this.$widgetId, this.$addImg, this.$frameItem);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TemplateImageItem> continuation) {
        return ((ImageNormalTabFragment$appendPickedImagesFromQueue$2$draft$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
