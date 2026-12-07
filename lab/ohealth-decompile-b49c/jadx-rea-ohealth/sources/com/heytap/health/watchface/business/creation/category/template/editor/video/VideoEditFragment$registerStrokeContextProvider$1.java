package com.heytap.health.watchface.business.creation.category.template.editor.video;

import android.content.Context;
import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.StrokeParams;
import com.heytap.health.watchface.business.creation.category.template.editor.video.VideoEditFragment$registerStrokeContextProvider$1;
import com.heytap.health.watchface.business.creation.category.template.editor.video.preview.VideoEditPreviewCoordinator;
import com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoStrokeApplyCoordinator;
import com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateStrokeParams;
import com.oplus.aiunit.vision.nsh;
import com.oplus.aiunit.vision.yio;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class VideoEditFragment$registerStrokeContextProvider$1 implements yio {
    public final /* synthetic */ VideoEditFragment a;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u001e\u0010\n\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007H\n¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "restoreItem", "placeholderItem", "Lcom/oplus/aiunit/vision/nsh;", "fileStore", "", "allowCachedStrokeCover", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "prepareMountedItem", "<anonymous>", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/nsh;ZLkotlin/jvm/functions/Function1;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.video.VideoEditFragment$registerStrokeContextProvider$1$4", f = "VideoEditFragment.kt", i = {0, 0, 0, 0, 0}, l = {241}, m = "invokeSuspend", n = {"restoreItem", "placeholderItem", "fileStore", "prepareMountedItem", "allowCachedStrokeCover"}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0"})
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.video.VideoEditFragment$registerStrokeContextProvider$1$4, reason: invalid class name */
    public static final class AnonymousClass4 extends SuspendLambda implements Function6<TemplateImageItem, TemplateImageItem, nsh, Boolean, Function1<? super Continuation<? super TemplateImageItem>, ? extends Object>, Continuation<? super TemplateImageItem>, Object> {
        final /* synthetic */ VideoEditPreviewCoordinator $coord;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        /* synthetic */ Object L$2;
        /* synthetic */ Object L$3;
        /* synthetic */ boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(VideoEditPreviewCoordinator videoEditPreviewCoordinator, Continuation<? super AnonymousClass4> continuation) {
            super(6, continuation);
            this.$coord = videoEditPreviewCoordinator;
        }

        public final Object invoke(TemplateImageItem templateImageItem, TemplateImageItem templateImageItem2, nsh nshVar, boolean z, Function1<? super Continuation<? super TemplateImageItem>, ? extends Object> function1, Continuation<? super TemplateImageItem> continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.$coord, continuation);
            anonymousClass4.L$0 = templateImageItem;
            anonymousClass4.L$1 = templateImageItem2;
            anonymousClass4.L$2 = nshVar;
            anonymousClass4.Z$0 = z;
            anonymousClass4.L$3 = function1;
            return anonymousClass4.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            TemplateImageItem templateImageItem = (TemplateImageItem) this.L$0;
            TemplateImageItem templateImageItem2 = (TemplateImageItem) this.L$1;
            nsh nshVar = (nsh) this.L$2;
            boolean z = this.Z$0;
            Function1<? super Continuation<? super TemplateImageItem>, ? extends Object> function1 = (Function1) this.L$3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            TemplateEditPreviewController controller = this.$coord.getController();
            this.L$0 = SpillingKt.nullOutSpilledVariable(templateImageItem);
            this.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
            this.L$2 = SpillingKt.nullOutSpilledVariable(nshVar);
            this.L$3 = SpillingKt.nullOutSpilledVariable(function1);
            this.Z$0 = z;
            this.label = 1;
            Object objN1 = controller.N1(templateImageItem, templateImageItem2, nshVar, z, function1, this);
            return objN1 == coroutine_suspended ? coroutine_suspended : objN1;
        }

        @Override // kotlin.jvm.functions.Function6
        public /* bridge */ /* synthetic */ Object invoke(TemplateImageItem templateImageItem, TemplateImageItem templateImageItem2, nsh nshVar, Boolean bool, Function1<? super Continuation<? super TemplateImageItem>, ? extends Object> function1, Continuation<? super TemplateImageItem> continuation) {
            return invoke(templateImageItem, templateImageItem2, nshVar, bool.booleanValue(), function1, continuation);
        }
    }

    public VideoEditFragment$registerStrokeContextProvider$1(VideoEditFragment videoEditFragment) {
        this.a = videoEditFragment;
    }

    public static final Unit f(VideoEditFragment videoEditFragment, final TemplateImageItem updated, boolean z, TemplateStrokeParams templateStrokeParams) {
        Intrinsics.checkNotNullParameter(updated, "updated");
        Intrinsics.checkNotNullParameter(templateStrokeParams, "<unused var>");
        videoEditFragment.getViewModel().x1(new Function1() { // from class: com.oplus.aiunit.vision.ggo
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VideoEditFragment$registerStrokeContextProvider$1.g(updated, (TemplateImageItem) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final TemplateImageItem g(TemplateImageItem templateImageItem, TemplateImageItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return templateImageItem;
    }

    public static final Unit h(VideoEditPreviewCoordinator videoEditPreviewCoordinator, com.heytap.health.watchface.business.creation.category.template.preview.session.a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        videoEditPreviewCoordinator.h();
        return Unit.INSTANCE;
    }

    public static final Unit i(com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<unused var>");
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.yio
    public final Object a(TemplateImageItem templateImageItem, StrokeParams strokeParams, nsh nshVar, Continuation<? super TemplateImageItem> continuation) {
        final VideoEditPreviewCoordinator videoEditPreviewCoordinator = this.a.coordinator;
        if (videoEditPreviewCoordinator == null) {
            return null;
        }
        com.heytap.health.watchface.business.creation.category.template.preview.session.a aVarN = videoEditPreviewCoordinator.n();
        VideoStrokeApplyCoordinator videoStrokeApplyCoordinator = this.a.videoStrokeApplyCoordinator;
        Context contextRequireContext = this.a.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        boolean dofState = this.a.getViewModel().D0().getValue().getDofState();
        final VideoEditFragment videoEditFragment = this.a;
        return videoStrokeApplyCoordinator.f(new VideoStrokeApplyCoordinator.SessionContext(contextRequireContext, aVarN, dofState, new Function3() { // from class: com.oplus.aiunit.vision.dgo
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return VideoEditFragment$registerStrokeContextProvider$1.f(videoEditFragment, (TemplateImageItem) obj, ((Boolean) obj2).booleanValue(), (TemplateStrokeParams) obj3);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.ego
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VideoEditFragment$registerStrokeContextProvider$1.h(videoEditPreviewCoordinator, (com.heytap.health.watchface.business.creation.category.template.preview.session.a) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.fgo
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VideoEditFragment$registerStrokeContextProvider$1.i((com.heytap.health.watchface.business.creation.category.template.preview.session.a) obj);
            }
        }, new AnonymousClass4(videoEditPreviewCoordinator, null)), templateImageItem, strokeParams, nshVar, continuation);
    }
}
