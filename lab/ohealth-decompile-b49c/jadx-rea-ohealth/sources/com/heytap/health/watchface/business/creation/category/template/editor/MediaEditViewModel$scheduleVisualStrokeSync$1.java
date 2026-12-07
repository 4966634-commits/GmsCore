package com.heytap.health.watchface.business.creation.category.template.editor;

import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.StrokeParams;
import com.heytap.health.watchface.business.creation.category.template.editor.video.VideoEditActionStrategy;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateStrokeParams;
import com.oplus.aiunit.vision.ejo;
import com.oplus.aiunit.vision.kql;
import com.oplus.aiunit.vision.vnb;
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
import kotlinx.coroutines.Dispatchers;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.MediaEditViewModel$scheduleVisualStrokeSync$1", f = "MediaEditViewModel.kt", i = {0, 1, 1}, l = {902, 904}, m = "invokeSuspend", n = {"provider", "provider", "working"}, s = {"L$0", "L$0", "L$1"})
/* loaded from: classes2.dex */
public final class MediaEditViewModel$scheduleVisualStrokeSync$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ StrokeParams $nextParams;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ MediaEditViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaEditViewModel$scheduleVisualStrokeSync$1(MediaEditViewModel mediaEditViewModel, StrokeParams strokeParams, Continuation<? super MediaEditViewModel$scheduleVisualStrokeSync$1> continuation) {
        super(2, continuation);
        this.this$0 = mediaEditViewModel;
        this.$nextParams = strokeParams;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MediaEditViewModel$scheduleVisualStrokeSync$1(this.this$0, this.$nextParams, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x008e, code lost:
    
        if (r2 == r1) goto L26;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ejo strokeVisualSyncProvider;
        Object objWithContext;
        TemplateImageItem templateImageItem;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            vnb vnbVarC1 = this.this$0.c1();
            VideoEditActionStrategy videoEditActionStrategy = vnbVarC1 instanceof VideoEditActionStrategy ? (VideoEditActionStrategy) vnbVarC1 : null;
            if (videoEditActionStrategy == null || (strokeVisualSyncProvider = videoEditActionStrategy.getStrokeVisualSyncProvider()) == null) {
                return Unit.INSTANCE;
            }
            TemplateStrokeParams templateStrokeParamsB = kql.b(this.$nextParams);
            this.L$0 = SpillingKt.nullOutSpilledVariable(strokeVisualSyncProvider);
            this.label = 1;
            if (strokeVisualSyncProvider.a(templateStrokeParamsB, this) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objWithContext = obj;
            TemplateImageItem templateImageItem2 = (TemplateImageItem) objWithContext;
            if (templateImageItem2 != null && (templateImageItem = (TemplateImageItem) this.this$0._templateItem.getValue()) != null) {
                this.this$0._templateItem.setValue(TemplateImageItem.copy$default(templateImageItem, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, templateImageItem2.getBorderDofBitmapPath(), templateImageItem2.getStrokeCoverImagePath(), null, templateImageItem2.getBorderDofBitmap(), null, -1, -1610612737, 2, null));
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
        strokeVisualSyncProvider = (ejo) this.L$0;
        ResultKt.throwOnFailure(obj);
        TemplateImageItem templateImageItem3 = (TemplateImageItem) this.this$0._templateItem.getValue();
        if (templateImageItem3 == null) {
            return Unit.INSTANCE;
        }
        CoroutineDispatcher io2 = Dispatchers.getIO();
        MediaEditViewModel$scheduleVisualStrokeSync$1$recolored$1 mediaEditViewModel$scheduleVisualStrokeSync$1$recolored$1 = new MediaEditViewModel$scheduleVisualStrokeSync$1$recolored$1(templateImageItem3, this.$nextParams, this.this$0, null);
        this.L$0 = SpillingKt.nullOutSpilledVariable(strokeVisualSyncProvider);
        this.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem3);
        this.label = 2;
        objWithContext = BuildersKt.withContext(io2, mediaEditViewModel$scheduleVisualStrokeSync$1$recolored$1, this);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MediaEditViewModel$scheduleVisualStrokeSync$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
