package com.heytap.health.watchface.business.creation.category.template.editor.video;

import com.heytap.accessory.constant.Constants;
import com.heytap.health.watchface.business.creation.category.template.editor.video.save.VideoEditSaveUseCase;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.CommitChangesRequest;
import com.oplus.aiunit.vision.VideoEditSaveParams;
import com.oplus.aiunit.vision.ic4;
import com.oplus.aiunit.vision.nsh;
import com.oplus.aiunit.vision.qgo;
import com.oplus.aiunit.vision.yr6;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.video.VideoEditActionStrategy$commitChanges$2", f = "VideoEditActionStrategy.kt", i = {0, 1, 1}, l = {547, 556}, m = "invokeSuspend", n = {"$this$withContext", "$this$withContext", Constants.EXTRA_PARAMS}, s = {"L$0", "L$0", "L$1"})
/* loaded from: classes2.dex */
public final class VideoEditActionStrategy$commitChanges$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TemplateImageItem>, Object> {
    final /* synthetic */ qgo $provider;
    final /* synthetic */ CommitChangesRequest $request;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoEditActionStrategy$commitChanges$2(qgo qgoVar, CommitChangesRequest commitChangesRequest, Continuation<? super VideoEditActionStrategy$commitChanges$2> continuation) {
        super(2, continuation);
        this.$provider = qgoVar;
        this.$request = commitChangesRequest;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(ic4 ic4Var) {
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VideoEditActionStrategy$commitChanges$2 videoEditActionStrategy$commitChanges$2 = new VideoEditActionStrategy$commitChanges$2(this.$provider, this.$request, continuation);
        videoEditActionStrategy$commitChanges$2.L$0 = obj;
        return videoEditActionStrategy$commitChanges$2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x00db, code lost:
    
        if (r1 == r2) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objA;
        Object objA2;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            qgo qgoVar = this.$provider;
            nsh fileStore = this.$request.getFileStore();
            boolean dofState = this.$request.getState().getDofState();
            Function1<? super ic4, Unit> function1 = new Function1() { // from class: com.heytap.health.watchface.business.creation.category.template.editor.video.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return VideoEditActionStrategy$commitChanges$2.invokeSuspend$lambda$0((ic4) obj2);
                }
            };
            this.L$0 = coroutineScope;
            this.label = 1;
            objA = qgoVar.a(fileStore, dofState, function1, this);
            if (objA != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objA2 = obj;
            TemplateImageItem templateImageItem = (TemplateImageItem) objA2;
            if (templateImageItem != null) {
                return templateImageItem;
            }
            yr6.a.f("VideoEditActionStrategy", "commitChanges save failed widgetId=" + this.$request.getItem().getWidgetId());
            return this.$request.getItem();
        }
        ResultKt.throwOnFailure(obj);
        objA = obj;
        VideoEditSaveParams videoEditSaveParams = (VideoEditSaveParams) objA;
        if (videoEditSaveParams == null) {
            CommitChangesRequest commitChangesRequest = this.$request;
            yr6.a.f("VideoEditActionStrategy", "commitChanges buildSaveParams null widgetId=" + commitChangesRequest.getItem().getWidgetId());
            return commitChangesRequest.getItem();
        }
        VideoEditSaveUseCase videoEditSaveUseCase = VideoEditSaveUseCase.a;
        VideoEditSaveParams videoEditSaveParamsD = VideoEditSaveParams.d(videoEditSaveParams, null, this.$request.getItem(), this.$request.getState().getDofState(), this.$request.getState().getStroke().getParams().getEnabled(), this.$request.getFileStore(), 0, 0, 0, null, null, null, null, null, null, null, null, false, false, 262113, null);
        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
        this.L$1 = SpillingKt.nullOutSpilledVariable(videoEditSaveParams);
        this.label = 2;
        objA2 = videoEditSaveUseCase.a(videoEditSaveParamsD, this);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TemplateImageItem> continuation) {
        return ((VideoEditActionStrategy$commitChanges$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
