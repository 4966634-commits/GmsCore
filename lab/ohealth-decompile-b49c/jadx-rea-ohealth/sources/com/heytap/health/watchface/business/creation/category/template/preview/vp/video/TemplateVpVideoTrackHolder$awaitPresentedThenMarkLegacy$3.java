package com.heytap.health.watchface.business.creation.category.template.preview.vp.video;

import com.oplus.aiunit.vision.TemplatePreviewFrame;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.vp.video.TemplateVpVideoTrackHolder$awaitPresentedThenMarkLegacy$3", f = "TemplateVpVideoTrackHolder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nTemplateVpVideoTrackHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateVpVideoTrackHolder.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpVideoTrackHolder$awaitPresentedThenMarkLegacy$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,930:1\n1#2:931\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateVpVideoTrackHolder$awaitPresentedThenMarkLegacy$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ TemplateVpVideoTrackHolder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateVpVideoTrackHolder$awaitPresentedThenMarkLegacy$3(TemplateVpVideoTrackHolder templateVpVideoTrackHolder, Continuation<? super TemplateVpVideoTrackHolder$awaitPresentedThenMarkLegacy$3> continuation) {
        super(2, continuation);
        this.this$0 = templateVpVideoTrackHolder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateVpVideoTrackHolder$awaitPresentedThenMarkLegacy$3(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.this$0.packExportCoverActive) {
            return Unit.INSTANCE;
        }
        if (!this.this$0.G()) {
            TemplatePreviewFrame templatePreviewFrame = this.this$0.coverHoldFrame;
            if (templatePreviewFrame != null) {
                this.this$0.B(templatePreviewFrame);
            } else {
                this.this$0.A();
            }
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateVpVideoTrackHolder$awaitPresentedThenMarkLegacy$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
