package com.heytap.health.watchface.business.creation.category.template.editor;

import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.StrokeParams;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.djo;
import com.oplus.aiunit.vision.kql;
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
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.MediaEditViewModel$scheduleVisualStrokeSync$1$recolored$1", f = "MediaEditViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class MediaEditViewModel$scheduleVisualStrokeSync$1$recolored$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TemplateImageItem>, Object> {
    final /* synthetic */ StrokeParams $nextParams;
    final /* synthetic */ TemplateImageItem $working;
    int label;
    final /* synthetic */ MediaEditViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaEditViewModel$scheduleVisualStrokeSync$1$recolored$1(TemplateImageItem templateImageItem, StrokeParams strokeParams, MediaEditViewModel mediaEditViewModel, Continuation<? super MediaEditViewModel$scheduleVisualStrokeSync$1$recolored$1> continuation) {
        super(2, continuation);
        this.$working = templateImageItem;
        this.$nextParams = strokeParams;
        this.this$0 = mediaEditViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MediaEditViewModel$scheduleVisualStrokeSync$1$recolored$1(this.$working, this.$nextParams, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return djo.a.j(TemplateImageItem.copy$default(this.$working, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, kql.b(this.$nextParams), null, null, null, null, null, -1, -268435457, 3, null), this.this$0.r0());
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TemplateImageItem> continuation) {
        return ((MediaEditViewModel$scheduleVisualStrokeSync$1$recolored$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
