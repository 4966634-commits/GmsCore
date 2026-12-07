package com.heytap.health.watchface.business.creation.category.template.editor.video;

import com.heytap.health.watchface.business.creation.category.template.editor.io.VideoEditDraftIo;
import com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoCoverAssetPrepareUseCase;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.DetectRequest;
import com.oplus.aiunit.vision.nsh;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoCoverAssetPrepareUseCase$b;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoCoverAssetPrepareUseCase$b;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.video.VideoEditActionStrategy$detect$coverPrepare$1", f = "VideoEditActionStrategy.kt", i = {0}, l = {107}, m = "invokeSuspend", n = {"slotKey"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nVideoEditActionStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoEditActionStrategy.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/VideoEditActionStrategy$detect$coverPrepare$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,733:1\n1#2:734\n*E\n"})
/* loaded from: classes2.dex */
public final class VideoEditActionStrategy$detect$coverPrepare$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super VideoCoverAssetPrepareUseCase.Result>, Object> {
    final /* synthetic */ DetectRequest $request;
    Object L$0;
    int label;
    final /* synthetic */ VideoEditActionStrategy this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoEditActionStrategy$detect$coverPrepare$1(DetectRequest detectRequest, VideoEditActionStrategy videoEditActionStrategy, Continuation<? super VideoEditActionStrategy$detect$coverPrepare$1> continuation) {
        super(2, continuation);
        this.$request = detectRequest;
        this.this$0 = videoEditActionStrategy;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoEditActionStrategy$detect$coverPrepare$1(this.$request, this.this$0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0053 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0054  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objQ;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String widgetId = this.$request.getItem().getWidgetId();
            if (widgetId == null) {
                widgetId = "idx_no";
                VideoCoverAssetPrepareUseCase videoCoverAssetPrepareUseCase = this.this$0.coverAssetPrepareUseCase;
                TemplateImageItem item = this.$request.getItem();
                nsh fileStore = this.$request.getFileStore();
                this.L$0 = widgetId;
                this.label = 1;
                objQ = videoCoverAssetPrepareUseCase.q(item, fileStore, this);
                if (objQ != coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = widgetId;
                obj = objQ;
            } else {
                if (StringsKt.isBlank(widgetId)) {
                    widgetId = null;
                }
                if (widgetId == null) {
                }
                VideoCoverAssetPrepareUseCase videoCoverAssetPrepareUseCase2 = this.this$0.coverAssetPrepareUseCase;
                TemplateImageItem item2 = this.$request.getItem();
                nsh fileStore2 = this.$request.getFileStore();
                this.L$0 = widgetId;
                this.label = 1;
                objQ = videoCoverAssetPrepareUseCase2.q(item2, fileStore2, this);
                if (objQ != coroutine_suspended) {
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        VideoCoverAssetPrepareUseCase.Result result = (VideoCoverAssetPrepareUseCase.Result) obj;
        return VideoCoverAssetPrepareUseCase.Result.b(result, this.this$0.coverAssetPrepareUseCase.j(VideoEditDraftIo.a.u(this.$request.getFileStore(), str, result.getTemplateItem()), this.$request.getFileStore()), null, 2, null);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super VideoCoverAssetPrepareUseCase.Result> continuation) {
        return ((VideoEditActionStrategy$detect$coverPrepare$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
