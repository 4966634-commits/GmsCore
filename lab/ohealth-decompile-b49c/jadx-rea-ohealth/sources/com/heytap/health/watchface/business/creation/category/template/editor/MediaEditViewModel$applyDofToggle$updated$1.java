package com.heytap.health.watchface.business.creation.category.template.editor;

import com.coui.appcompat.lockview.COUINumericKeyboard;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.ApplyDofRequest;
import com.oplus.aiunit.vision.MediaEditDofTogglePlan;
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
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.MediaEditViewModel$applyDofToggle$updated$1", f = "MediaEditViewModel.kt", i = {}, l = {COUINumericKeyboard.FONT_VARIATION_DEFAULT}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class MediaEditViewModel$applyDofToggle$updated$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TemplateImageItem>, Object> {
    final /* synthetic */ TemplateImageItem $item;
    final /* synthetic */ MediaEditDofTogglePlan $plan;
    final /* synthetic */ vnb $strategy;
    int label;
    final /* synthetic */ MediaEditViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaEditViewModel$applyDofToggle$updated$1(vnb vnbVar, TemplateImageItem templateImageItem, MediaEditDofTogglePlan mediaEditDofTogglePlan, MediaEditViewModel mediaEditViewModel, Continuation<? super MediaEditViewModel$applyDofToggle$updated$1> continuation) {
        super(2, continuation);
        this.$strategy = vnbVar;
        this.$item = templateImageItem;
        this.$plan = mediaEditDofTogglePlan;
        this.this$0 = mediaEditViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MediaEditViewModel$applyDofToggle$updated$1(this.$strategy, this.$item, this.$plan, this.this$0, continuation);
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
        vnb vnbVar = this.$strategy;
        ApplyDofRequest applyDofRequest = new ApplyDofRequest(this.$item, this.$plan.getNextEnabled(), this.this$0.r0(), this.this$0.getDeviceInfo());
        this.label = 1;
        Object objK = vnbVar.k(applyDofRequest, this);
        return objK == coroutine_suspended ? coroutine_suspended : objK;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TemplateImageItem> continuation) {
        return ((MediaEditViewModel$applyDofToggle$updated$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
