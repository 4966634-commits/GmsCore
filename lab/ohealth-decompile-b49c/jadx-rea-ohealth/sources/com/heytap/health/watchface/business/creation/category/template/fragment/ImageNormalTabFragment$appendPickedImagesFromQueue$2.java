package com.heytap.health.watchface.business.creation.category.template.fragment;

import com.heytap.health.watch.watchface.business.album.bean.ImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.TemplateFrameItem;
import com.oplus.aiunit.vision.hnp;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.ImageNormalTabFragment$appendPickedImagesFromQueue$2", f = "ImageNormalTabFragment.kt", i = {0, 1, 1}, l = {994, 1005}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "draft"}, s = {"L$0", "L$0", "L$1"})
/* loaded from: classes2.dex */
public final class ImageNormalTabFragment$appendPickedImagesFromQueue$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ImageItem $addImg;
    final /* synthetic */ TemplateFrameItem $frameItem;
    final /* synthetic */ String $previewUrl;
    final /* synthetic */ String $widgetId;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ ImageNormalTabFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageNormalTabFragment$appendPickedImagesFromQueue$2(ImageNormalTabFragment imageNormalTabFragment, String str, String str2, ImageItem imageItem, TemplateFrameItem templateFrameItem, Continuation<? super ImageNormalTabFragment$appendPickedImagesFromQueue$2> continuation) {
        super(2, continuation);
        this.this$0 = imageNormalTabFragment;
        this.$previewUrl = str;
        this.$widgetId = str2;
        this.$addImg = imageItem;
        this.$frameItem = templateFrameItem;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ImageNormalTabFragment$appendPickedImagesFromQueue$2 imageNormalTabFragment$appendPickedImagesFromQueue$2 = new ImageNormalTabFragment$appendPickedImagesFromQueue$2(this.this$0, this.$previewUrl, this.$widgetId, this.$addImg, this.$frameItem, continuation);
        imageNormalTabFragment$appendPickedImagesFromQueue$2.L$0 = obj;
        return imageNormalTabFragment$appendPickedImagesFromQueue$2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x009c, code lost:
    
        if (r2.U1(r12, r4, r11) == r1) goto L22;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            ImageNormalTabFragment$appendPickedImagesFromQueue$2$draft$1 imageNormalTabFragment$appendPickedImagesFromQueue$2$draft$1 = new ImageNormalTabFragment$appendPickedImagesFromQueue$2$draft$1(this.this$0, this.$widgetId, this.$addImg, this.$frameItem, null);
            this.L$0 = coroutineScope;
            this.label = 1;
            obj = BuildersKt.withContext(io2, imageNormalTabFragment$appendPickedImagesFromQueue$2$draft$1, this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        TemplateImageItem templateImageItem = (TemplateImageItem) obj;
        if (!CoroutineScopeKt.isActive(coroutineScope)) {
            return Unit.INSTANCE;
        }
        if (templateImageItem == null) {
            hnp.g(this.this$0.TAG, "appendPickedImages decode fail: " + this.$previewUrl);
            this.this$0.v3();
            return Unit.INSTANCE;
        }
        this.this$0.p0().l1();
        this.this$0.s2();
        ImageNormalTabFragment imageNormalTabFragment = this.this$0;
        String str = this.$widgetId;
        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
        this.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem);
        this.label = 2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ImageNormalTabFragment$appendPickedImagesFromQueue$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
