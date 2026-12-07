package com.heytap.health.watchface.business.creation.category.template.editor.video;

import com.heytap.health.watchface.business.creation.category.template.editor.io.VideoEditDraftIo;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.CommitChangesRequest;
import com.oplus.aiunit.vision.yr6;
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

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.video.VideoEditActionStrategy$promoteStashedSlot$2", f = "VideoEditActionStrategy.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nVideoEditActionStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoEditActionStrategy.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/VideoEditActionStrategy$promoteStashedSlot$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,733:1\n1#2:734\n*E\n"})
/* loaded from: classes2.dex */
public final class VideoEditActionStrategy$promoteStashedSlot$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TemplateImageItem>, Object> {
    final /* synthetic */ CommitChangesRequest $request;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoEditActionStrategy$promoteStashedSlot$2(CommitChangesRequest commitChangesRequest, Continuation<? super VideoEditActionStrategy$promoteStashedSlot$2> continuation) {
        super(2, continuation);
        this.$request = commitChangesRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoEditActionStrategy$promoteStashedSlot$2(this.$request, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        String widgetId = this.$request.getItem().getWidgetId();
        if (widgetId == null) {
            widgetId = "idx_no";
        } else {
            if (StringsKt.isBlank(widgetId)) {
                widgetId = null;
            }
            if (widgetId == null) {
            }
        }
        TemplateImageItem templateImageItemO = VideoEditDraftIo.a.o(this.$request.getFileStore(), widgetId, this.$request.getItem());
        yr6.a.d("VideoEditActionStrategy", "commitChanges promote stashed widgetId=" + this.$request.getItem().getWidgetId() + " sourceUri=" + templateImageItemO.getSourceUri());
        return templateImageItemO;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TemplateImageItem> continuation) {
        return ((VideoEditActionStrategy$promoteStashedSlot$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
