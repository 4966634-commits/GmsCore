package com.heytap.health.watchface.business.creation.category.template.editor.video;

import android.content.Context;
import android.widget.FrameLayout;
import com.heytap.health.watchface.business.creation.category.template.editor.video.preview.VideoEditPreviewCoordinator;
import com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.VideoEditGateContext;
import com.oplus.aiunit.vision.VideoEditSaveParams;
import com.oplus.aiunit.vision.ic4;
import com.oplus.aiunit.vision.nsh;
import com.oplus.aiunit.vision.osh;
import java.io.File;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/oplus/aiunit/vision/sgo;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/oplus/aiunit/vision/sgo;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.video.VideoEditFragment$buildSaveParams$2", f = "VideoEditFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nVideoEditFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoEditFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/VideoEditFragment$buildSaveParams$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1024:1\n1#2:1025\n*E\n"})
/* loaded from: classes2.dex */
public final class VideoEditFragment$buildSaveParams$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super VideoEditSaveParams>, Object> {
    final /* synthetic */ boolean $dofEnabled;
    final /* synthetic */ nsh $fileStore;
    final /* synthetic */ Function1<ic4, Unit> $onSyncCrop;
    int label;
    final /* synthetic */ VideoEditFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public VideoEditFragment$buildSaveParams$2(VideoEditFragment videoEditFragment, boolean z, nsh nshVar, Function1<? super ic4, Unit> function1, Continuation<? super VideoEditFragment$buildSaveParams$2> continuation) {
        super(2, continuation);
        this.this$0 = videoEditFragment;
        this.$dofEnabled = z;
        this.$fileStore = nshVar;
        this.$onSyncCrop = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1(VideoEditFragment videoEditFragment, Function1 function1, ic4 ic4Var) {
        videoEditFragment.O2(ic4Var);
        function1.invoke(ic4Var);
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoEditFragment$buildSaveParams$2(this.this$0, this.$dofEnabled, this.$fileStore, this.$onSyncCrop, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003e  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        VideoEditPreviewCoordinator videoEditPreviewCoordinator;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        TemplateImageItem value = this.this$0.getViewModel().B0().getValue();
        if (value == null || (videoEditPreviewCoordinator = this.this$0.coordinator) == null) {
            return null;
        }
        com.heytap.health.watchface.business.creation.category.template.preview.session.a aVarN = videoEditPreviewCoordinator.n();
        String widgetId = value.getWidgetId();
        if (widgetId == null) {
            widgetId = "idx_no";
        } else {
            if (StringsKt.isBlank(widgetId)) {
                widgetId = null;
            }
            if (widgetId == null) {
            }
        }
        FrameLayout frameLayout = this.this$0.previewHost;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewHost");
            frameLayout = null;
        }
        int width = frameLayout.getWidth();
        FrameLayout frameLayout2 = this.this$0.previewHost;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewHost");
            frameLayout2 = null;
        }
        int height = frameLayout2.getHeight();
        String widgetId2 = value.getWidgetId();
        boolean z = (widgetId2 == null || StringsKt.isBlank(widgetId2) || !Intrinsics.areEqual(value.getWidgetId(), this.this$0.presentedWidgetId)) ? false : true;
        Context contextRequireContext = this.this$0.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        boolean z2 = this.$dofEnabled;
        boolean enabled = this.this$0.getViewModel().D0().getValue().getStroke().getParams().getEnabled();
        int iHashCode = 1;
        nsh nshVar = this.$fileStore;
        String widgetId3 = value.getWidgetId();
        if (widgetId3 != null) {
            iHashCode = widgetId3.hashCode();
        }
        VideoEditGateContext videoEditGateContextA = this.this$0.t1().A(this.$fileStore);
        TemplateEditPreviewController controller = videoEditPreviewCoordinator.getController();
        FrameLayout frameLayout3 = this.this$0.previewHost;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewHost");
            frameLayout3 = null;
        }
        File fileG = osh.g(this.$fileStore, widgetId);
        ic4 ic4Var = this.this$0.pendingVideoCropOnGestureEnd;
        final VideoEditFragment videoEditFragment = this.this$0;
        final Function1<ic4, Unit> function1 = this.$onSyncCrop;
        return new VideoEditSaveParams(contextRequireContext, value, z2, enabled, nshVar, width, height, iHashCode, videoEditGateContextA, aVarN, controller, frameLayout3, fileG, ic4Var, new Function1() { // from class: com.heytap.health.watchface.business.creation.category.template.editor.video.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return VideoEditFragment$buildSaveParams$2.invokeSuspend$lambda$1(videoEditFragment, function1, (ic4) obj2);
            }
        }, null, false, z, 98304, null);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super VideoEditSaveParams> continuation) {
        return ((VideoEditFragment$buildSaveParams$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
