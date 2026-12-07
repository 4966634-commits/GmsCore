package com.heytap.health.watchface.business.creation.category.template.editor.video.usecase;

import com.heytap.health.watchface.business.creation.category.template.editor.action.CloudProbeResult;
import com.heytap.health.watchface.business.creation.category.template.editor.io.VideoEditDraftIo;
import com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoCoverAssetPrepareUseCase;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.nsh;
import com.oplus.aiunit.vision.yr6;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoCoverAssetPrepareUseCase$b;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoCoverAssetPrepareUseCase$b;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoCoverAssetPrepareUseCase$probeCloud$3", f = "VideoCoverAssetPrepareUseCase.kt", i = {1, 1}, l = {126, 132}, m = "invokeSuspend", n = {"localResult", "artifactsDir"}, s = {"L$0", "L$1"})
/* loaded from: classes2.dex */
final class VideoCoverAssetPrepareUseCase$probeCloud$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super VideoCoverAssetPrepareUseCase.Result>, Object> {
    final /* synthetic */ nsh $fileStore;
    final /* synthetic */ Function1<Integer, Unit> $onProgress;
    final /* synthetic */ TemplateImageItem $template;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ VideoCoverAssetPrepareUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public VideoCoverAssetPrepareUseCase$probeCloud$3(VideoCoverAssetPrepareUseCase videoCoverAssetPrepareUseCase, TemplateImageItem templateImageItem, nsh nshVar, Function1<? super Integer, Unit> function1, Continuation<? super VideoCoverAssetPrepareUseCase$probeCloud$3> continuation) {
        super(2, continuation);
        this.this$0 = videoCoverAssetPrepareUseCase;
        this.$template = templateImageItem;
        this.$fileStore = nshVar;
        this.$onProgress = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoCoverAssetPrepareUseCase$probeCloud$3(this.this$0, this.$template, this.$fileStore, this.$onProgress, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0096  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objQ;
        VideoCoverAssetPrepareUseCase.Result result;
        Object objB;
        String str;
        CloudProbeResult cloudProbeResult;
        TemplateImageItem templateImageItemCopy$default;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            VideoCoverAssetPrepareUseCase videoCoverAssetPrepareUseCase = this.this$0;
            TemplateImageItem templateImageItem = this.$template;
            nsh nshVar = this.$fileStore;
            this.label = 1;
            objQ = videoCoverAssetPrepareUseCase.q(templateImageItem, nshVar, this);
            if (objQ != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) this.L$1;
            result = (VideoCoverAssetPrepareUseCase.Result) this.L$0;
            ResultKt.throwOnFailure(obj);
            objB = obj;
            cloudProbeResult = (CloudProbeResult) objB;
            if (cloudProbeResult != CloudProbeResult.SUPPORTED) {
                d dVarB = d.INSTANCE.b(str);
                templateImageItemCopy$default = dVarB != null ? this.this$0.k(result.getTemplateItem(), dVarB, this.$fileStore) : result.getTemplateItem();
            } else {
                this.this$0.m(this.$fileStore);
                templateImageItemCopy$default = TemplateImageItem.copy$default(result.getTemplateItem(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -36865, 3, null);
            }
            yr6 yr6Var = yr6.a;
            yr6Var.d("VideoCoverAssetPrepare", "probeCloud done widgetId=" + this.$template.getWidgetId() + " result=" + cloudProbeResult + " dof=" + yr6Var.a(templateImageItemCopy$default.getDofBitmap()));
            return new VideoCoverAssetPrepareUseCase.Result(templateImageItemCopy$default, cloudProbeResult);
        }
        ResultKt.throwOnFailure(obj);
        objQ = obj;
        result = (VideoCoverAssetPrepareUseCase.Result) objQ;
        String sourceUri = result.getTemplateItem().getSourceUri();
        if (sourceUri == null || StringsKt.isBlank(sourceUri)) {
            return result;
        }
        String strC = VideoEditDraftIo.a.c(this.$fileStore);
        VideoCoverMattingProbeUseCase videoCoverMattingProbeUseCase = this.this$0.coverMattingProbeUseCase;
        TemplateImageItem templateItem = result.getTemplateItem();
        Function1<Integer, Unit> function1 = this.$onProgress;
        this.L$0 = result;
        this.L$1 = strC;
        this.label = 2;
        objB = videoCoverMattingProbeUseCase.b(templateItem, strC, function1, this);
        if (objB != coroutine_suspended) {
            str = strC;
            cloudProbeResult = (CloudProbeResult) objB;
            if (cloudProbeResult != CloudProbeResult.SUPPORTED) {
            }
            yr6 yr6Var2 = yr6.a;
            yr6Var2.d("VideoCoverAssetPrepare", "probeCloud done widgetId=" + this.$template.getWidgetId() + " result=" + cloudProbeResult + " dof=" + yr6Var2.a(templateImageItemCopy$default.getDofBitmap()));
            return new VideoCoverAssetPrepareUseCase.Result(templateImageItemCopy$default, cloudProbeResult);
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super VideoCoverAssetPrepareUseCase.Result> continuation) {
        return ((VideoCoverAssetPrepareUseCase$probeCloud$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
