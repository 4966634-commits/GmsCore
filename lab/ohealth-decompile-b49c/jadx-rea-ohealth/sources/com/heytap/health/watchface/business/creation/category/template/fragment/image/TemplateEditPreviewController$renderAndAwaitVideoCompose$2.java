package com.heytap.health.watchface.business.creation.category.template.fragment.image;

import com.heytap.health.watchface.business.creation.category.template.fragment.image.ImgTempEditViewModel;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.hnp;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController$renderAndAwaitVideoCompose$2", f = "TemplateEditPreviewController.kt", i = {1, 2, 3, 3, 4, 4}, l = {1187, 1195, 1202, 1212, 1213}, m = "invokeSuspend", n = {"composeItem", "composeItem", "composeItem", "ok", "composeItem", "ok"}, s = {"L$0", "L$0", "L$0", "Z$0", "L$0", "Z$0"})
/* loaded from: classes2.dex */
public final class TemplateEditPreviewController$renderAndAwaitVideoCompose$2 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
    final /* synthetic */ int $opGen;
    final /* synthetic */ com.heytap.health.watchface.business.creation.category.template.preview.session.a $session;
    final /* synthetic */ ImgTempEditViewModel.UIEditData $state;
    final /* synthetic */ TemplateImageItem $template;
    Object L$0;
    boolean Z$0;
    int label;
    final /* synthetic */ TemplateEditPreviewController this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController$renderAndAwaitVideoCompose$2$2", f = "TemplateEditPreviewController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController$renderAndAwaitVideoCompose$2$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $opGen;
        int label;
        final /* synthetic */ TemplateEditPreviewController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(TemplateEditPreviewController templateEditPreviewController, int i, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = templateEditPreviewController;
            this.$opGen = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$opGen, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.this$0.Q1(this.$opGen)) {
                this.this$0.callbacks.d();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateEditPreviewController$renderAndAwaitVideoCompose$2(TemplateEditPreviewController templateEditPreviewController, ImgTempEditViewModel.UIEditData uIEditData, TemplateImageItem templateImageItem, com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar, int i, Continuation<? super TemplateEditPreviewController$renderAndAwaitVideoCompose$2> continuation) {
        super(1, continuation);
        this.this$0 = templateEditPreviewController;
        this.$state = uIEditData;
        this.$template = templateImageItem;
        this.$session = aVar;
        this.$opGen = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new TemplateEditPreviewController$renderAndAwaitVideoCompose$2(this.this$0, this.$state, this.$template, this.$session, this.$opGen, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0126, code lost:
    
        if (r6 == r1) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0160 A[PHI: r2 r5
  0x0160: PHI (r2v9 com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem) = 
  (r2v6 com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem)
  (r2v18 com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem)
 binds: [B:33:0x015d, B:13:0x003d] A[DONT_GENERATE, DONT_INLINE]
  0x0160: PHI (r5v2 java.lang.Object) = (r5v1 java.lang.Object), (r5v12 java.lang.Object) binds: [B:33:0x015d, B:13:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01de  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        TemplateImageItem templateImageItemCopy$default;
        Object objL1;
        Object objS1;
        boolean zBooleanValue;
        Object objE1;
        TemplateImageItem templateImageItem;
        boolean z;
        boolean z2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            TemplateEditPreviewController templateEditPreviewController = this.this$0;
            this.label = 1;
            if (templateEditPreviewController.m0(this) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i == 2) {
                templateImageItemCopy$default = (TemplateImageItem) this.L$0;
                ResultKt.throwOnFailure(obj);
                objL1 = obj;
                if (!((Boolean) objL1).booleanValue()) {
                    hnp.b("TemplateEditPreviewCtrl", "renderAndAwaitVideoCompose placeholder failed widgetId=" + this.$template.getWidgetId());
                    return Boxing.boxBoolean(false);
                }
                TemplateEditPreviewController templateEditPreviewController2 = this.this$0;
                com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar = this.$session;
                this.L$0 = templateImageItemCopy$default;
                this.label = 3;
                objS1 = templateEditPreviewController2.s1(aVar, templateImageItemCopy$default, false, this);
                if (objS1 != coroutine_suspended) {
                    zBooleanValue = ((Boolean) objS1).booleanValue();
                    if (zBooleanValue) {
                    }
                }
                return coroutine_suspended;
            }
            if (i == 3) {
                templateImageItemCopy$default = (TemplateImageItem) this.L$0;
                ResultKt.throwOnFailure(obj);
                objS1 = obj;
                zBooleanValue = ((Boolean) objS1).booleanValue();
                if (zBooleanValue) {
                    if (this.this$0.Q1(this.$opGen)) {
                        this.this$0.editPlaceholderController.y();
                        hnp.b("TemplateEditPreviewCtrl", "video compose awaited failed widgetId=" + this.$template.getWidgetId());
                    }
                    return Boxing.boxBoolean(zBooleanValue);
                }
                String strR0 = this.this$0.r0(templateImageItemCopy$default);
                if (strR0 != null) {
                    TemplateEditPreviewController templateEditPreviewController3 = this.this$0;
                    templateEditPreviewController3.lastLoadKey = strR0;
                    templateEditPreviewController3.lastVideoComposeSucceeded = true;
                }
                TemplateEditPreviewController templateEditPreviewController4 = this.this$0;
                com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar2 = this.$session;
                int i2 = this.$opGen;
                this.L$0 = SpillingKt.nullOutSpilledVariable(templateImageItemCopy$default);
                this.Z$0 = zBooleanValue;
                this.label = 4;
                objE1 = templateEditPreviewController4.e1(aVar2, i2, this);
                if (objE1 != coroutine_suspended) {
                    templateImageItem = templateImageItemCopy$default;
                    z = zBooleanValue;
                    if (((Boolean) objE1).booleanValue()) {
                    }
                }
                return coroutine_suspended;
            }
            if (i != 4) {
                if (i != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z2 = this.Z$0;
                ResultKt.throwOnFailure(obj);
                zBooleanValue = z2;
                hnp.a("TemplateEditPreviewCtrl", "video compose awaited ok widgetId=" + this.$template.getWidgetId());
                return Boxing.boxBoolean(zBooleanValue);
            }
            z = this.Z$0;
            TemplateImageItem templateImageItem2 = (TemplateImageItem) this.L$0;
            ResultKt.throwOnFailure(obj);
            templateImageItem = templateImageItem2;
            objE1 = obj;
            if (((Boolean) objE1).booleanValue()) {
                zBooleanValue = z;
                hnp.a("TemplateEditPreviewCtrl", "video compose awaited ok widgetId=" + this.$template.getWidgetId());
                return Boxing.boxBoolean(zBooleanValue);
            }
            MainCoroutineDispatcher immediate = Dispatchers.getMain().getImmediate();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, this.$opGen, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(templateImageItem);
            this.Z$0 = z;
            this.label = 5;
            if (BuildersKt.withContext(immediate, anonymousClass2, this) != coroutine_suspended) {
                z2 = z;
                zBooleanValue = z2;
                hnp.a("TemplateEditPreviewCtrl", "video compose awaited ok widgetId=" + this.$template.getWidgetId());
                return Boxing.boxBoolean(zBooleanValue);
            }
            return coroutine_suspended;
        }
        ResultKt.throwOnFailure(obj);
        templateImageItemCopy$default = TemplateImageItem.copy$default(this.$template, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, this.$state.getDof(), false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, this.$state.getStrokeParams(), null, null, null, null, null, -268435457, -268435457, 3, null);
        if (this.this$0.P0(this.$session, "renderAndAwaitVideoCompose", this.$template)) {
            return Boxing.boxBoolean(false);
        }
        if (this.this$0.editPlaceholderController.x()) {
            TemplateEditPreviewController templateEditPreviewController22 = this.this$0;
            com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar3 = this.$session;
            this.L$0 = templateImageItemCopy$default;
            this.label = 3;
            objS1 = templateEditPreviewController22.s1(aVar3, templateImageItemCopy$default, false, this);
            if (objS1 != coroutine_suspended) {
            }
        } else {
            TemplateEditPreviewController templateEditPreviewController5 = this.this$0;
            this.L$0 = templateImageItemCopy$default;
            this.label = 2;
            objL1 = templateEditPreviewController5.L1(templateImageItemCopy$default, this);
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Boolean> continuation) {
        return ((TemplateEditPreviewController$renderAndAwaitVideoCompose$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
