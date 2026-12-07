package com.heytap.health.watchface.business.creation.category.template.preview.vp.p003static;

import android.graphics.Bitmap;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplatePreviewComposer;
import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.hnp;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.vp.static.TemplateVpStaticTrackHolder$bindStaticComposer$1", f = "TemplateVpStaticTrackHolder.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplateVpStaticTrackHolder$bindStaticComposer$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TemplatePreviewFrame $frame;
    final /* synthetic */ int $generation;
    final /* synthetic */ int $liveTintGen;
    int label;
    final /* synthetic */ TemplateVpStaticTrackHolder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateVpStaticTrackHolder$bindStaticComposer$1(TemplatePreviewFrame templatePreviewFrame, int i, TemplateVpStaticTrackHolder templateVpStaticTrackHolder, int i2, Continuation<? super TemplateVpStaticTrackHolder$bindStaticComposer$1> continuation) {
        super(2, continuation);
        this.$frame = templatePreviewFrame;
        this.$generation = i;
        this.this$0 = templateVpStaticTrackHolder;
        this.$liveTintGen = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateVpStaticTrackHolder$bindStaticComposer$1(this.$frame, this.$generation, this.this$0, this.$liveTintGen, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String pageId = this.$frame.getPageId();
            TemplateImageItem templateImageItem = (TemplateImageItem) CollectionsKt.firstOrNull((List) this.$frame.e());
            hnp.a("TemplateEditActivity", "vp_preview staticCompose baked page=" + pageId + " widgetId=" + (templateImageItem != null ? templateImageItem.getWidgetId() : null));
            TemplatePreviewComposer templatePreviewComposer = TemplatePreviewComposer.a;
            TemplatePreviewFrame templatePreviewFrame = this.$frame;
            this.label = 1;
            obj = templatePreviewComposer.d(templatePreviewFrame, false, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Bitmap bitmap = (Bitmap) obj;
        if (this.$generation == this.this$0.staticComposeGeneration && !((Boolean) this.this$0.isBoundVideoTrack.invoke()).booleanValue()) {
            if (bitmap != null) {
                this.this$0.chromeHost.getPreviewImage().setImageBitmap(bitmap);
            }
            this.this$0.k();
            this.this$0.staticComposeReady = true;
            this.this$0.chromeHost.c(this.$liveTintGen);
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateVpStaticTrackHolder$bindStaticComposer$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
