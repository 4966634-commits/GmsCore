package com.heytap.health.watchface.business.creation.category.template.editor.video.usecase;

import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.nsh;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function6;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u00032\u001e\u0010\u0001\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "<unused var>", "Lcom/oplus/aiunit/vision/nsh;", "", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "", "<anonymous>", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/nsh;ZLkotlin/jvm/functions/Function1;)Ljava/lang/Void;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoStrokeApplyCoordinator$SessionContext$3", f = "VideoStrokeApplyCoordinator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
final class VideoStrokeApplyCoordinator$SessionContext$3 extends SuspendLambda implements Function6<TemplateImageItem, TemplateImageItem, nsh, Boolean, Function1<? super Continuation<? super TemplateImageItem>, ? extends Object>, Continuation, Object> {
    int label;

    public VideoStrokeApplyCoordinator$SessionContext$3(Continuation<? super VideoStrokeApplyCoordinator$SessionContext$3> continuation) {
        super(6, continuation);
    }

    public final Object invoke(TemplateImageItem templateImageItem, TemplateImageItem templateImageItem2, nsh nshVar, boolean z, Function1<? super Continuation<? super TemplateImageItem>, ? extends Object> function1, Continuation continuation) {
        return new VideoStrokeApplyCoordinator$SessionContext$3(continuation).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return null;
    }

    @Override // kotlin.jvm.functions.Function6
    public /* bridge */ /* synthetic */ Object invoke(TemplateImageItem templateImageItem, TemplateImageItem templateImageItem2, nsh nshVar, Boolean bool, Function1<? super Continuation<? super TemplateImageItem>, ? extends Object> function1, Continuation continuation) {
        return invoke(templateImageItem, templateImageItem2, nshVar, bool.booleanValue(), function1, continuation);
    }
}
