package com.heytap.health.watchface.business.creation.category.template.fragment.image;

import com.heytap.health.video.api.SessionGpuReleasedException;
import com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.session.TemplatePreviewGlGate;
import com.oplus.aiunit.vision.hnp;
import java.util.concurrent.CancellationException;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController$launchVideoComposeJob$1", f = "TemplateEditPreviewController.kt", i = {}, l = {1291, 1292, 1293, 1294, 1295}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplateEditPreviewController$launchVideoComposeJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $gen;
    final /* synthetic */ String $loadKey;
    final /* synthetic */ TemplateEditPreviewController.PendingVideoComposeRequest $request;
    final /* synthetic */ com.heytap.health.watchface.business.creation.category.template.preview.session.a $session;
    final /* synthetic */ TemplateImageItem $template;
    int label;
    final /* synthetic */ TemplateEditPreviewController this$0;

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController$launchVideoComposeJob$1$1", f = "TemplateEditPreviewController.kt", i = {4, 5, 6}, l = {1300, 1307, 1313, 1322, 1335, 1347, 1351}, m = "invokeSuspend", n = {"ok", "ok", "ok"}, s = {"Z$0", "Z$0", "Z$0"})
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController$launchVideoComposeJob$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ int $gen;
        final /* synthetic */ String $loadKey;
        final /* synthetic */ TemplateEditPreviewController.PendingVideoComposeRequest $request;
        final /* synthetic */ com.heytap.health.watchface.business.creation.category.template.preview.session.a $session;
        final /* synthetic */ TemplateImageItem $template;
        boolean Z$0;
        int label;
        final /* synthetic */ TemplateEditPreviewController this$0;

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController$launchVideoComposeJob$1$1$1", f = "TemplateEditPreviewController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController$launchVideoComposeJob$1$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C04511 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ int $gen;
            int label;
            final /* synthetic */ TemplateEditPreviewController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04511(TemplateEditPreviewController templateEditPreviewController, int i, Continuation<? super C04511> continuation) {
                super(2, continuation);
                this.this$0 = templateEditPreviewController;
                this.$gen = i;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C04511(this.this$0, this.$gen, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (!this.this$0.Q1(this.$gen)) {
                    return Unit.INSTANCE;
                }
                this.this$0.callbacks.d();
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C04511) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(TemplateEditPreviewController templateEditPreviewController, int i, TemplateImageItem templateImageItem, com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar, TemplateEditPreviewController.PendingVideoComposeRequest pendingVideoComposeRequest, String str, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.this$0 = templateEditPreviewController;
            this.$gen = i;
            this.$template = templateImageItem;
            this.$session = aVar;
            this.$request = pendingVideoComposeRequest;
            this.$loadKey = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$gen, this.$template, this.$session, this.$request, this.$loadKey, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:50:0x01b8, code lost:
        
            if (r13.v0(r2, r3, r12) != r0) goto L52;
         */
        /* JADX WARN: Removed duplicated region for block: B:23:0x00aa  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x00d3  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00ff A[PHI: r13
  0x00ff: PHI (r13v20 java.lang.Object) = (r13v19 java.lang.Object), (r13v0 java.lang.Object) binds: [B:27:0x00fb, B:9:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0107  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x013b  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x0177  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x01ee  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            TemplateEditPreviewController templateEditPreviewController;
            TemplateImageItem templateImageItem;
            TemplateEditPreviewController templateEditPreviewController2;
            com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar;
            TemplateImageItem templateImageItem2;
            String editDirPath;
            boolean zBooleanValue;
            boolean z;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    if (!this.this$0.Q1(this.$gen)) {
                        return Unit.INSTANCE;
                    }
                    TemplateEditPreviewController templateEditPreviewController3 = this.this$0;
                    this.label = 1;
                    if (templateEditPreviewController3.m0(this) != coroutine_suspended) {
                        hnp.d("TemplateEditPreviewCtrl", "renderEditVideo carrier+overlay widgetId=" + this.$template.getWidgetId() + " gen=" + this.$gen + " dof=" + this.$template.getDofEnabled() + " stroke=" + this.$template.getStrokeParams().getEnabled());
                        templateEditPreviewController = this.this$0;
                        templateImageItem = this.$template;
                        this.label = 2;
                        if (templateEditPreviewController.K1(templateImageItem, this) != coroutine_suspended) {
                            this.$session.V(this.this$0.t1(), true);
                            this.this$0.G0(this.$session);
                            templateEditPreviewController2 = this.this$0;
                            aVar = this.$session;
                            templateImageItem2 = this.$template;
                            editDirPath = this.$request.getEditDirPath();
                            this.label = 3;
                            if (templateEditPreviewController2.H0(aVar, templateImageItem2, editDirPath, this) != coroutine_suspended) {
                                this.this$0.l0(this.$template, this.$session, true, this.$request.getEditDirPath());
                                this.this$0.focusedVideoOverlayId = -1L;
                                TemplateEditPreviewController templateEditPreviewController4 = this.this$0;
                                com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar2 = this.$session;
                                TemplateImageItem templateImageItem3 = this.$template;
                                boolean z2 = !aVar2.O();
                                this.label = 4;
                                obj = templateEditPreviewController4.o1(aVar2, templateImageItem3, z2, this);
                                if (obj != coroutine_suspended) {
                                    zBooleanValue = ((Boolean) obj).booleanValue();
                                    if (!zBooleanValue) {
                                        this.this$0.l0(this.$template, this.$session, true, this.$request.getEditDirPath());
                                        this.this$0.M1(this.$session);
                                        TemplateEditPreviewController templateEditPreviewController5 = this.this$0;
                                        com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar3 = this.$session;
                                        TemplateImageItem templateImageItem4 = this.$template;
                                        this.Z$0 = zBooleanValue;
                                        this.label = 5;
                                        Object objN0 = templateEditPreviewController5.n0(aVar3, templateImageItem4, this);
                                        if (objN0 != coroutine_suspended) {
                                            z = zBooleanValue;
                                            obj = objN0;
                                            if (!((Boolean) obj).booleanValue()) {
                                                if (!this.this$0.Q1(this.$gen)) {
                                                    return Unit.INSTANCE;
                                                }
                                                this.this$0.lastLoadKey = this.$loadKey;
                                                this.this$0.lastVideoComposeSucceeded = true;
                                                MainCoroutineDispatcher main = Dispatchers.getMain();
                                                C04511 c04511 = new C04511(this.this$0, this.$gen, null);
                                                this.Z$0 = z;
                                                this.label = 6;
                                                if (BuildersKt.withContext(main, c04511, this) != coroutine_suspended) {
                                                    TemplateEditPreviewController templateEditPreviewController6 = this.this$0;
                                                    com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar4 = this.$session;
                                                    int i = this.$gen;
                                                    this.Z$0 = z;
                                                    this.label = 7;
                                                    break;
                                                }
                                            } else {
                                                if (this.this$0.Q1(this.$gen)) {
                                                    this.this$0.lastLoadKey = null;
                                                    this.this$0.lastVideoComposeSucceeded = false;
                                                    this.this$0.e(this.$session);
                                                }
                                                hnp.g("TemplateEditPreviewCtrl", "video compose plate failed loadKey=" + this.$loadKey + " gen=" + this.$gen);
                                                return Unit.INSTANCE;
                                            }
                                        }
                                    } else {
                                        if (this.this$0.Q1(this.$gen)) {
                                            this.this$0.lastLoadKey = null;
                                            this.this$0.lastVideoComposeSucceeded = false;
                                            this.this$0.e(this.$session);
                                            hnp.g("TemplateEditPreviewCtrl", "video compose failed loadKey=" + this.$loadKey + " gen=" + this.$gen);
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }
                            }
                        }
                    }
                    return coroutine_suspended;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    hnp.d("TemplateEditPreviewCtrl", "renderEditVideo carrier+overlay widgetId=" + this.$template.getWidgetId() + " gen=" + this.$gen + " dof=" + this.$template.getDofEnabled() + " stroke=" + this.$template.getStrokeParams().getEnabled());
                    templateEditPreviewController = this.this$0;
                    templateImageItem = this.$template;
                    this.label = 2;
                    if (templateEditPreviewController.K1(templateImageItem, this) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                case 2:
                    ResultKt.throwOnFailure(obj);
                    this.$session.V(this.this$0.t1(), true);
                    this.this$0.G0(this.$session);
                    templateEditPreviewController2 = this.this$0;
                    aVar = this.$session;
                    templateImageItem2 = this.$template;
                    editDirPath = this.$request.getEditDirPath();
                    this.label = 3;
                    if (templateEditPreviewController2.H0(aVar, templateImageItem2, editDirPath, this) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                case 3:
                    ResultKt.throwOnFailure(obj);
                    this.this$0.l0(this.$template, this.$session, true, this.$request.getEditDirPath());
                    this.this$0.focusedVideoOverlayId = -1L;
                    TemplateEditPreviewController templateEditPreviewController42 = this.this$0;
                    com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar22 = this.$session;
                    TemplateImageItem templateImageItem32 = this.$template;
                    boolean z22 = !aVar22.O();
                    this.label = 4;
                    obj = templateEditPreviewController42.o1(aVar22, templateImageItem32, z22, this);
                    if (obj != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                case 4:
                    ResultKt.throwOnFailure(obj);
                    zBooleanValue = ((Boolean) obj).booleanValue();
                    if (!zBooleanValue) {
                    }
                    break;
                case 5:
                    z = this.Z$0;
                    ResultKt.throwOnFailure(obj);
                    if (!((Boolean) obj).booleanValue()) {
                    }
                    break;
                case 6:
                    z = this.Z$0;
                    ResultKt.throwOnFailure(obj);
                    TemplateEditPreviewController templateEditPreviewController62 = this.this$0;
                    com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar42 = this.$session;
                    int i2 = this.$gen;
                    this.Z$0 = z;
                    this.label = 7;
                    break;
                case 7:
                    ResultKt.throwOnFailure(obj);
                    if (!this.this$0.Q1(this.$gen)) {
                        return Unit.INSTANCE;
                    }
                    this.this$0.d1(this.$template);
                    hnp.a("TemplateEditPreviewCtrl", "video compose ok loadKey=" + this.$loadKey + " gen=" + this.$gen);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateEditPreviewController$launchVideoComposeJob$1(TemplateEditPreviewController templateEditPreviewController, TemplateImageItem templateImageItem, int i, String str, com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar, TemplateEditPreviewController.PendingVideoComposeRequest pendingVideoComposeRequest, Continuation<? super TemplateEditPreviewController$launchVideoComposeJob$1> continuation) {
        super(2, continuation);
        this.this$0 = templateEditPreviewController;
        this.$template = templateImageItem;
        this.$gen = i;
        this.$loadKey = str;
        this.$session = aVar;
        this.$request = pendingVideoComposeRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateEditPreviewController$launchVideoComposeJob$1(this.this$0, this.$template, this.$gen, this.$loadKey, this.$session, this.$request, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00ca, code lost:
    
        if (r0.d(r1, r2, r14, r22) != r6) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0073 A[Catch: all -> 0x0024, Exception -> 0x0027, SessionGpuReleasedException -> 0x002a, CancellationException -> 0x002d, TryCatch #1 {CancellationException -> 0x002d, blocks: (B:9:0x001f, B:21:0x0038, B:39:0x0082, B:22:0x003c, B:36:0x0073, B:23:0x0040, B:33:0x0066, B:24:0x0044, B:30:0x0057, B:27:0x004b), top: B:77:0x0013, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0082 A[Catch: all -> 0x0024, Exception -> 0x0027, SessionGpuReleasedException -> 0x002a, CancellationException -> 0x002d, TRY_LEAVE, TryCatch #1 {CancellationException -> 0x002d, blocks: (B:9:0x001f, B:21:0x0038, B:39:0x0082, B:22:0x003c, B:36:0x0073, B:23:0x0040, B:33:0x0066, B:24:0x0044, B:30:0x0057, B:27:0x004b), top: B:77:0x0013, outer: #0 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        TemplateEditPreviewController templateEditPreviewController;
        TemplateImageItem templateImageItem;
        TemplatePreviewGlGate templatePreviewGlGate;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                try {
                    try {
                    } catch (CancellationException e) {
                        hnp.a("TemplateEditPreviewCtrl", "video compose cancelled loadKey=" + this.$loadKey);
                        throw e;
                    }
                } catch (Exception e2) {
                    if (this.this$0.Q1(this.$gen)) {
                        this.this$0.lastLoadKey = null;
                        this.this$0.lastVideoComposeSucceeded = false;
                    }
                    hnp.b("TemplateEditPreviewCtrl", "video compose error loadKey=" + this.$loadKey + " gen=" + this.$gen + ": " + e2.getMessage());
                    if (Intrinsics.areEqual(this.this$0.inFlightVideoLoadKey, this.$loadKey) && this.this$0.inFlightVideoGen == this.$gen) {
                    }
                }
            } catch (SessionGpuReleasedException e3) {
                if (this.this$0.Q1(this.$gen)) {
                    this.this$0.lastLoadKey = null;
                    this.this$0.lastVideoComposeSucceeded = false;
                }
                hnp.g("TemplateEditPreviewCtrl", "video compose gpu released loadKey=" + this.$loadKey + " gen=" + this.$gen + ": " + e3.getMessage());
                if (Intrinsics.areEqual(this.this$0.inFlightVideoLoadKey, this.$loadKey) && this.this$0.inFlightVideoGen == this.$gen) {
                }
            }
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                TemplateEditPreviewController templateEditPreviewController2 = this.this$0;
                this.label = 1;
                if (templateEditPreviewController2.m0(this) == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    templateEditPreviewController = this.this$0;
                    templateImageItem = this.$template;
                    this.label = 3;
                    if (templateEditPreviewController.K1(templateImageItem, this) == coroutine_suspended) {
                        templatePreviewGlGate = TemplatePreviewGlGate.a;
                        this.label = 4;
                        if (TemplatePreviewGlGate.c(templatePreviewGlGate, 0L, this, 1, null) == coroutine_suspended) {
                        }
                    }
                    return coroutine_suspended;
                }
                if (i == 3) {
                    ResultKt.throwOnFailure(obj);
                    templatePreviewGlGate = TemplatePreviewGlGate.a;
                    this.label = 4;
                    if (TemplatePreviewGlGate.c(templatePreviewGlGate, 0L, this, 1, null) == coroutine_suspended) {
                        TemplatePreviewGlGate templatePreviewGlGate2 = TemplatePreviewGlGate.a;
                        String str = "editVideo_" + this.$template.getWidgetId() + "#" + this.$gen;
                        TemplatePreviewGlGate.Priority priority = TemplatePreviewGlGate.Priority.EDIT_TAB;
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$gen, this.$template, this.$session, this.$request, this.$loadKey, null);
                        this.label = 5;
                    }
                    return coroutine_suspended;
                }
                if (i != 4) {
                    if (i != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                TemplatePreviewGlGate templatePreviewGlGate22 = TemplatePreviewGlGate.a;
                String str2 = "editVideo_" + this.$template.getWidgetId() + "#" + this.$gen;
                TemplatePreviewGlGate.Priority priority2 = TemplatePreviewGlGate.Priority.EDIT_TAB;
                AnonymousClass1 anonymousClass12 = new AnonymousClass1(this.this$0, this.$gen, this.$template, this.$session, this.$request, this.$loadKey, null);
                this.label = 5;
            }
            TemplateEditPreviewController.a aVar = this.this$0.callbacks;
            this.label = 2;
            if (aVar.h(this) != coroutine_suspended) {
                templateEditPreviewController = this.this$0;
                templateImageItem = this.$template;
                this.label = 3;
                if (templateEditPreviewController.K1(templateImageItem, this) == coroutine_suspended) {
                }
            }
            return coroutine_suspended;
        } finally {
            if (Intrinsics.areEqual(this.this$0.inFlightVideoLoadKey, this.$loadKey) && this.this$0.inFlightVideoGen == this.$gen) {
                this.this$0.inFlightVideoLoadKey = null;
                this.this$0.inFlightVideoGen = -1;
            }
            this.this$0.C0(this.$gen);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateEditPreviewController$launchVideoComposeJob$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
