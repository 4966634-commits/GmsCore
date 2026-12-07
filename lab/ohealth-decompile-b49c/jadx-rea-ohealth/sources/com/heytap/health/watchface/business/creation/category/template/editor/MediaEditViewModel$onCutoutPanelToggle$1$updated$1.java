package com.heytap.health.watchface.business.creation.category.template.editor;

import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.ApplyCutoutRequest;
import com.oplus.aiunit.vision.vnb;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.MediaEditViewModel$onCutoutPanelToggle$1$updated$1", f = "MediaEditViewModel.kt", i = {}, l = {832}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class MediaEditViewModel$onCutoutPanelToggle$1$updated$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TemplateImageItem>, Object> {
    final /* synthetic */ Integer $bgColorInt;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ TemplateImageItem $item;
    int label;
    final /* synthetic */ MediaEditViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaEditViewModel$onCutoutPanelToggle$1$updated$1(MediaEditViewModel mediaEditViewModel, TemplateImageItem templateImageItem, boolean z, Integer num, Continuation<? super MediaEditViewModel$onCutoutPanelToggle$1$updated$1> continuation) {
        super(2, continuation);
        this.this$0 = mediaEditViewModel;
        this.$item = templateImageItem;
        this.$enabled = z;
        this.$bgColorInt = num;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MediaEditViewModel$onCutoutPanelToggle$1$updated$1(this.this$0, this.$item, this.$enabled, this.$bgColorInt, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        vnb vnbVarC1 = this.this$0.c1();
        ApplyCutoutRequest applyCutoutRequest = new ApplyCutoutRequest(this.$item, this.$enabled, this.$bgColorInt, this.this$0.r0(), this.this$0.getDeviceInfo());
        this.label = 1;
        Object objF = vnbVarC1.f(applyCutoutRequest, this);
        return objF == coroutine_suspended ? coroutine_suspended : objF;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TemplateImageItem> continuation) {
        return ((MediaEditViewModel$onCutoutPanelToggle$1$updated$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
