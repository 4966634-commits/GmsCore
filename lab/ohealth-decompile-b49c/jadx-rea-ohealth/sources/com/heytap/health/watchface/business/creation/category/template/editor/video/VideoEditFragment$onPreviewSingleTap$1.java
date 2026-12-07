package com.heytap.health.watchface.business.creation.category.template.editor.video;

import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.hnp;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.video.VideoEditFragment$onPreviewSingleTap$1", f = "VideoEditFragment.kt", i = {}, l = {682}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class VideoEditFragment$onPreviewSingleTap$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TemplateImageItem $current;
    final /* synthetic */ int $gen;
    final /* synthetic */ String $outgoingId;
    final /* synthetic */ boolean $readLiveCrop;
    final /* synthetic */ String $widgetId;
    int label;
    final /* synthetic */ VideoEditFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoEditFragment$onPreviewSingleTap$1(VideoEditFragment videoEditFragment, TemplateImageItem templateImageItem, boolean z, int i, String str, String str2, Continuation<? super VideoEditFragment$onPreviewSingleTap$1> continuation) {
        super(2, continuation);
        this.this$0 = videoEditFragment;
        this.$current = templateImageItem;
        this.$readLiveCrop = z;
        this.$gen = i;
        this.$outgoingId = str;
        this.$widgetId = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TemplateImageItem invokeSuspend$lambda$1(TemplateImageItem templateImageItem, TemplateImageItem templateImageItem2) {
        return templateImageItem;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoEditFragment$onPreviewSingleTap$1(this.this$0, this.$current, this.$readLiveCrop, this.$gen, this.$outgoingId, this.$widgetId, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            VideoEditFragment videoEditFragment = this.this$0;
            TemplateImageItem templateImageItem = this.$current;
            boolean z = this.$readLiveCrop;
            this.label = 1;
            obj = videoEditFragment.M2(templateImageItem, z, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        final TemplateImageItem templateImageItem2 = (TemplateImageItem) obj;
        if (this.$gen != this.this$0.focusGen) {
            hnp.d("VideoEditFragment", "onPreviewSingleTap drop stale gen=" + this.$gen + " current=" + this.this$0.focusGen + " from=" + this.$outgoingId + " target=" + this.$widgetId);
            return Unit.INSTANCE;
        }
        if (templateImageItem2 != null && Intrinsics.areEqual(templateImageItem2.getWidgetId(), this.$outgoingId)) {
            this.this$0.getViewModel().x1(new Function1() { // from class: com.heytap.health.watchface.business.creation.category.template.editor.video.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return VideoEditFragment$onPreviewSingleTap$1.invokeSuspend$lambda$1(templateImageItem2, (TemplateImageItem) obj2);
                }
            });
            this.this$0.getViewModel().p1(this.$widgetId);
            return Unit.INSTANCE;
        }
        String str = this.$outgoingId;
        String widgetId = templateImageItem2 != null ? templateImageItem2.getWidgetId() : null;
        hnp.g("VideoEditFragment", "onPreviewSingleTap stash failed from=" + str + " stash=" + widgetId + " target=" + this.$widgetId);
        if (this.$gen == this.this$0.focusGen) {
            this.this$0.focusSwitchTargetWidgetId = null;
            TemplateImageItem value = this.this$0.getViewModel().B0().getValue();
            if (value != null) {
                VideoEditFragment videoEditFragment2 = this.this$0;
                if (value.isVideoSlot()) {
                    videoEditFragment2.L2(value);
                }
            }
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VideoEditFragment$onPreviewSingleTap$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
