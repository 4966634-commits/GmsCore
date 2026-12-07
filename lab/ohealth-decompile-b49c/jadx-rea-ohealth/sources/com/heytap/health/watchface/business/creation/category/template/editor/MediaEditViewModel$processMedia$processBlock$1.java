package com.heytap.health.watchface.business.creation.category.template.editor;

import android.net.Uri;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watchface.business.creation.category.template.editor.LocalMediaResolver;
import com.heytap.health.watchface.business.creation.category.template.editor.a;
import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.StrokeParams;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateSlotMediaType;
import com.oplus.aiunit.vision.DetectResult;
import com.oplus.aiunit.vision.MediaEditUiState;
import com.oplus.aiunit.vision.MediaStrokeBean;
import com.oplus.aiunit.vision.StrokeCapabilitySnapshot;
import com.oplus.aiunit.vision.hob;
import com.oplus.aiunit.vision.kql;
import com.oplus.aiunit.vision.nsh;
import com.oplus.aiunit.vision.vnb;
import com.oplus.aiunit.vision.xt7;
import com.oplus.aiunit.vision.yr6;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.MutableStateFlow;

@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.MediaEditViewModel$processMedia$processBlock$1", f = "MediaEditViewModel.kt", i = {}, l = {678}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class MediaEditViewModel$processMedia$processBlock$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ TemplateImageItem $templateItem;
    final /* synthetic */ Uri $uri;
    int label;
    final /* synthetic */ MediaEditViewModel this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.MediaEditViewModel$processMedia$processBlock$1$1", f = "MediaEditViewModel.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4}, l = {684, 720, 740, 762, 768}, m = "invokeSuspend", n = {"$this$coroutineScope", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-MediaEditViewModel$processMedia$processBlock$1$1$localized$1", "$this$coroutineScope", "localized", "result", "targetKind", "originDofState", "$this$coroutineScope", "localized", "result", "targetKind", "strategy", "detectDeferred", "strokeDeferred", "originDofState", "$this$coroutineScope", "localized", "result", "targetKind", "strategy", "detectDeferred", "strokeDeferred", "detectResult", "detected", "originDofState", "$this$coroutineScope", "localized", "result", "targetKind", "strategy", "detectDeferred", "strokeDeferred", "detectResult", "detected", "strokeCapability", "originDofState"}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "Z$0"})
    @SourceDebugExtension({"SMAP\nMediaEditViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaEditViewModel.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/MediaEditViewModel$processMedia$processBlock$1$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1218:1\n230#2,3:1219\n233#2,2:1223\n1#3:1222\n*S KotlinDebug\n*F\n+ 1 MediaEditViewModel.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/MediaEditViewModel$processMedia$processBlock$1$1\n*L\n791#1:1219,3\n791#1:1223,2\n*E\n"})
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.MediaEditViewModel$processMedia$processBlock$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ TemplateImageItem $templateItem;
        final /* synthetic */ Uri $uri;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        boolean Z$0;
        int label;
        final /* synthetic */ MediaEditViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Uri uri, TemplateImageItem templateImageItem, MediaEditViewModel mediaEditViewModel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$uri = uri;
            this.$templateItem = templateImageItem;
            this.this$0 = mediaEditViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$uri, this.$templateItem, this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Code restructure failed: missing block: B:64:0x04b4, code lost:
        
            if (r4 != r8) goto L10;
         */
        /* JADX WARN: Removed duplicated region for block: B:44:0x02d6  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x02fd  */
        /* JADX WARN: Removed duplicated region for block: B:58:0x03fc  */
        /* JADX WARN: Removed duplicated region for block: B:62:0x043f  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objM4889constructorimpl;
            LocalMediaResolver.LocalizeResult localizeResult;
            LocalMediaResolver.LocalizeResult localizeResultB;
            LocalMediaResolver.LocalizeResult localizeResult2;
            boolean z;
            MediaEditKind mediaEditKind;
            vnb vnbVarC1;
            boolean z2;
            String str;
            Deferred deferredAsync$default;
            Object objAwait;
            Deferred deferred;
            LocalMediaResolver.LocalizeResult localizeResult3;
            MediaEditKind mediaEditKind2;
            LocalMediaResolver.LocalizeResult localizeResult4;
            DetectResult detectResult;
            CoroutineScope coroutineScope;
            TemplateImageItem templateImageItem;
            LocalMediaResolver.LocalizeResult localizeResult5;
            LocalMediaResolver.LocalizeResult localizeResult6;
            MediaEditKind mediaEditKind3;
            Object objAwait2;
            vnb vnbVar;
            Deferred deferred2;
            LocalMediaResolver.LocalizeResult localizeResult7;
            LocalMediaResolver.LocalizeResult localizeResult8;
            MediaEditKind mediaEditKind4;
            DetectResult detectResult2;
            StrokeCapabilitySnapshot strokeCapabilitySnapshot;
            Boolean supportsStroke;
            Object objWithContext;
            Object objM;
            CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
            } catch (Throwable th) {
                Result.Companion companion = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                yr6.a.d("MediaEditVM", "processMedia uri=" + this.$uri + " widget=" + this.$templateItem.getWidgetId() + " source=" + this.$templateItem.getSourceUri());
                MediaEditViewModel mediaEditViewModel = this.this$0;
                Uri uri = this.$uri;
                TemplateImageItem templateImageItem2 = this.$templateItem;
                Result.Companion companion2 = Result.INSTANCE;
                LocalMediaResolver localMediaResolver = mediaEditViewModel.localMediaResolver;
                nsh nshVarR0 = mediaEditViewModel.r0();
                this.L$0 = coroutineScope2;
                this.L$1 = SpillingKt.nullOutSpilledVariable(coroutineScope2);
                this.I$0 = 0;
                this.label = 1;
                objM = localMediaResolver.m(uri, templateImageItem2, nshVarR0, this);
                if (objM == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
                objM = obj;
            } else {
                if (i == 2) {
                    z = this.Z$0;
                    MediaEditKind mediaEditKind5 = (MediaEditKind) this.L$3;
                    LocalMediaResolver.LocalizeResult localizeResult9 = (LocalMediaResolver.LocalizeResult) this.L$2;
                    LocalMediaResolver.LocalizeResult localizeResult10 = (LocalMediaResolver.LocalizeResult) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    mediaEditKind = mediaEditKind5;
                    localizeResult2 = localizeResult9;
                    localizeResult = localizeResult10;
                    vnbVarC1 = this.this$0.c1();
                    z2 = true;
                    str = "MediaEditVM";
                    deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope2, null, null, new MediaEditViewModel$processMedia$processBlock$1$1$detectDeferred$1(vnbVarC1, localizeResult2, this.this$0, null), 3, null);
                    Deferred deferredAsync$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope2, null, null, new MediaEditViewModel$processMedia$processBlock$1$1$strokeDeferred$1(vnbVarC1, null), 3, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope2);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(localizeResult);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(localizeResult2);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(mediaEditKind);
                    this.L$4 = vnbVarC1;
                    this.L$5 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
                    this.L$6 = deferredAsync$default2;
                    this.Z$0 = z;
                    this.label = 3;
                    objAwait = deferredAsync$default.await(this);
                    if (objAwait != coroutine_suspended) {
                        deferred = deferredAsync$default2;
                        localizeResult3 = localizeResult2;
                        mediaEditKind2 = mediaEditKind;
                        localizeResult4 = localizeResult;
                        detectResult = (DetectResult) objAwait;
                        yr6 yr6Var = yr6.a;
                        StringBuilder sb = new StringBuilder();
                        coroutineScope = coroutineScope2;
                        sb.append("processMedia done detectResult=");
                        sb.append(detectResult);
                        yr6Var.d(str, sb.toString());
                        TemplateImageItem templateItem = detectResult.getTemplateItem();
                        if (this.$uri == null) {
                        }
                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(localizeResult6);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(localizeResult5);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(mediaEditKind3);
                        this.L$4 = vnbVarC1;
                        this.L$5 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
                        this.L$6 = SpillingKt.nullOutSpilledVariable(deferred);
                        this.L$7 = detectResult;
                        this.L$8 = SpillingKt.nullOutSpilledVariable(templateImageItem);
                        this.Z$0 = z;
                        this.label = 4;
                        objAwait2 = deferred.await(this);
                        if (objAwait2 != coroutine_suspended) {
                        }
                    }
                    return coroutine_suspended;
                }
                if (i == 3) {
                    z = this.Z$0;
                    Deferred deferred3 = (Deferred) this.L$6;
                    Deferred deferred4 = (Deferred) this.L$5;
                    vnb vnbVar2 = (vnb) this.L$4;
                    MediaEditKind mediaEditKind6 = (MediaEditKind) this.L$3;
                    LocalMediaResolver.LocalizeResult localizeResult11 = (LocalMediaResolver.LocalizeResult) this.L$2;
                    LocalMediaResolver.LocalizeResult localizeResult12 = (LocalMediaResolver.LocalizeResult) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    deferred = deferred3;
                    localizeResult3 = localizeResult11;
                    vnbVarC1 = vnbVar2;
                    mediaEditKind2 = mediaEditKind6;
                    localizeResult4 = localizeResult12;
                    deferredAsync$default = deferred4;
                    str = "MediaEditVM";
                    z2 = true;
                    objAwait = obj;
                    detectResult = (DetectResult) objAwait;
                    yr6 yr6Var2 = yr6.a;
                    StringBuilder sb2 = new StringBuilder();
                    coroutineScope = coroutineScope2;
                    sb2.append("processMedia done detectResult=");
                    sb2.append(detectResult);
                    yr6Var2.d(str, sb2.toString());
                    TemplateImageItem templateItem2 = detectResult.getTemplateItem();
                    if (this.$uri == null) {
                        if (templateItem2.isCoop()) {
                            localizeResult5 = localizeResult3;
                            if (!Intrinsics.areEqual(detectResult.getSupportsDof(), Boxing.boxBoolean(z2))) {
                                xt7.l(R$string.watch_face_dof_not_support_coop);
                                return Unit.INSTANCE;
                            }
                        } else {
                            localizeResult5 = localizeResult3;
                        }
                        if (templateItem2.isVideoType()) {
                            this.this$0.j1(templateItem2);
                            String widgetId = templateItem2.getWidgetId();
                            String sourceUri = templateItem2.getSourceUri();
                            templateImageItem = templateItem2;
                            String cover = templateImageItem.getCover();
                            localizeResult6 = localizeResult4;
                            StringBuilder sb3 = new StringBuilder();
                            mediaEditKind3 = mediaEditKind2;
                            sb3.append("originItem refreshed from video detect widgetId=");
                            sb3.append(widgetId);
                            sb3.append(" sourceUri=");
                            sb3.append(sourceUri);
                            sb3.append(" cover=");
                            sb3.append(cover);
                            yr6Var2.d(str, sb3.toString());
                        } else {
                            templateImageItem = templateItem2;
                            localizeResult6 = localizeResult4;
                            mediaEditKind3 = mediaEditKind2;
                            this.this$0.j1(TemplateImageItem.copy$default(this.$templateItem, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -1, 3, null));
                        }
                    } else {
                        templateImageItem = templateItem2;
                        localizeResult5 = localizeResult3;
                        localizeResult6 = localizeResult4;
                        mediaEditKind3 = mediaEditKind2;
                    }
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(localizeResult6);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(localizeResult5);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(mediaEditKind3);
                    this.L$4 = vnbVarC1;
                    this.L$5 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
                    this.L$6 = SpillingKt.nullOutSpilledVariable(deferred);
                    this.L$7 = detectResult;
                    this.L$8 = SpillingKt.nullOutSpilledVariable(templateImageItem);
                    this.Z$0 = z;
                    this.label = 4;
                    objAwait2 = deferred.await(this);
                    if (objAwait2 != coroutine_suspended) {
                        vnbVar = vnbVarC1;
                        deferred2 = deferredAsync$default;
                        localizeResult7 = localizeResult5;
                        localizeResult8 = localizeResult6;
                        mediaEditKind4 = mediaEditKind3;
                        detectResult2 = detectResult;
                        strokeCapabilitySnapshot = (StrokeCapabilitySnapshot) objAwait2;
                        yr6.a.d(str, "processMedia done strokeCapability=" + strokeCapabilitySnapshot + " kind=" + vnbVar.getKind());
                        CoroutineDispatcher io2 = Dispatchers.getIO();
                        supportsStroke = null;
                        MediaEditViewModel$processMedia$processBlock$1$1$templateItem$1 mediaEditViewModel$processMedia$processBlock$1$1$templateItem$1 = new MediaEditViewModel$processMedia$processBlock$1$1$templateItem$1(detectResult2, null);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(localizeResult8);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(localizeResult7);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(mediaEditKind4);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(vnbVar);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(deferred2);
                        this.L$6 = SpillingKt.nullOutSpilledVariable(deferred);
                        this.L$7 = detectResult2;
                        this.L$8 = SpillingKt.nullOutSpilledVariable(templateImageItem);
                        this.L$9 = strokeCapabilitySnapshot;
                        this.Z$0 = z;
                        this.label = 5;
                        objWithContext = BuildersKt.withContext(io2, mediaEditViewModel$processMedia$processBlock$1$1$templateItem$1, this);
                    }
                    return coroutine_suspended;
                }
                if (i == 4) {
                    z = this.Z$0;
                    TemplateImageItem templateImageItem3 = (TemplateImageItem) this.L$8;
                    detectResult = (DetectResult) this.L$7;
                    deferred = (Deferred) this.L$6;
                    deferred2 = (Deferred) this.L$5;
                    vnbVar = (vnb) this.L$4;
                    mediaEditKind4 = (MediaEditKind) this.L$3;
                    localizeResult7 = (LocalMediaResolver.LocalizeResult) this.L$2;
                    localizeResult8 = (LocalMediaResolver.LocalizeResult) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    objAwait2 = obj;
                    coroutineScope = coroutineScope2;
                    templateImageItem = templateImageItem3;
                    str = "MediaEditVM";
                    z2 = true;
                    detectResult2 = detectResult;
                    strokeCapabilitySnapshot = (StrokeCapabilitySnapshot) objAwait2;
                    yr6.a.d(str, "processMedia done strokeCapability=" + strokeCapabilitySnapshot + " kind=" + vnbVar.getKind());
                    CoroutineDispatcher io22 = Dispatchers.getIO();
                    supportsStroke = null;
                    MediaEditViewModel$processMedia$processBlock$1$1$templateItem$1 mediaEditViewModel$processMedia$processBlock$1$1$templateItem$12 = new MediaEditViewModel$processMedia$processBlock$1$1$templateItem$1(detectResult2, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(localizeResult8);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(localizeResult7);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(mediaEditKind4);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(vnbVar);
                    this.L$5 = SpillingKt.nullOutSpilledVariable(deferred2);
                    this.L$6 = SpillingKt.nullOutSpilledVariable(deferred);
                    this.L$7 = detectResult2;
                    this.L$8 = SpillingKt.nullOutSpilledVariable(templateImageItem);
                    this.L$9 = strokeCapabilitySnapshot;
                    this.Z$0 = z;
                    this.label = 5;
                    objWithContext = BuildersKt.withContext(io22, mediaEditViewModel$processMedia$processBlock$1$1$templateItem$12, this);
                } else {
                    if (i != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z = this.Z$0;
                    strokeCapabilitySnapshot = (StrokeCapabilitySnapshot) this.L$9;
                    detectResult2 = (DetectResult) this.L$7;
                    ResultKt.throwOnFailure(obj);
                    objWithContext = obj;
                    str = "MediaEditVM";
                    z2 = true;
                    supportsStroke = null;
                    DetectResult detectResult3 = detectResult2;
                    TemplateImageItem templateImageItem4 = (TemplateImageItem) objWithContext;
                    this.this$0.r1(templateImageItem4);
                    this.this$0._templateItem.setValue(TemplateImageItem.copy$default(templateImageItem4, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, (z && templateImageItem4.getDofEnabled()) ? z2 : false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -268435457, -1, 3, null));
                    this.this$0.k1(Intrinsics.areEqual(detectResult3.getSupportsDof(), Boxing.boxBoolean(z2)));
                    if (detectResult3.getSupportsStroke() != null && strokeCapabilitySnapshot.getSupported()) {
                        supportsStroke = detectResult3.getSupportsStroke();
                    }
                    yr6 yr6Var3 = yr6.a;
                    String widgetId2 = templateImageItem4.getWidgetId();
                    String str2 = detectResult3.getSupportsStroke() == null ? "detectNull" : !strokeCapabilitySnapshot.getSupported() ? "strokeApiUnsupported" : "ok";
                    yr6Var3.d(str, "strokeGate widgetId=" + widgetId2 + " reason=" + str2 + " supported=" + strokeCapabilitySnapshot.getSupported() + " detectStroke=" + detectResult3.getSupportsStroke() + " resolved=" + supportsStroke);
                    MutableStateFlow mutableStateFlow = this.this$0._uiState;
                    while (true) {
                        Object value = mutableStateFlow.getValue();
                        MediaEditUiState mediaEditUiState = (MediaEditUiState) value;
                        Boolean supportsDof = detectResult3.getSupportsDof();
                        Boolean supportsCutout = detectResult3.getSupportsCutout();
                        boolean z3 = (z && templateImageItem4.getDofEnabled()) ? z2 : false;
                        boolean z4 = (z && Intrinsics.areEqual(detectResult3.getSupportsDof(), Boxing.boxBoolean(z2))) ? z2 : false;
                        StrokeParams strokeParamsA = kql.a(templateImageItem4.getStrokeParams());
                        boolean supportDynamic = strokeCapabilitySnapshot.getSupportDynamic();
                        List<Integer> listA = strokeCapabilitySnapshot.a();
                        if (listA.isEmpty()) {
                            listA = StrokeParams.INSTANCE.a();
                        }
                        Boolean bool = supportsStroke;
                        if (mutableStateFlow.compareAndSet(value, MediaEditUiState.b(mediaEditUiState, supportsDof, supportsCutout, bool, null, null, true, z3, z4, new MediaStrokeBean(strokeParamsA, supportDynamic, listA), false, false, 24, null))) {
                            return Unit.INSTANCE;
                        }
                        supportsStroke = bool;
                    }
                }
            }
            objM4889constructorimpl = Result.m4889constructorimpl((LocalMediaResolver.LocalizeResult) objM);
            TemplateImageItem templateImageItem5 = this.$templateItem;
            MediaEditViewModel mediaEditViewModel2 = this.this$0;
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl != null) {
                yr6.a.f("MediaEditVM", "processMedia localize failed widget=" + templateImageItem5.getWidgetId() + " source=" + templateImageItem5.getSourceUri() + " err=" + thM4892exceptionOrNullimpl.getMessage());
                mediaEditViewModel2.l0(new a.ShowToast(R$string.watch_face_video_save_fail));
                return Unit.INSTANCE;
            }
            localizeResult = (LocalMediaResolver.LocalizeResult) objM4889constructorimpl;
            if (!localizeResult.getImageItem().isVideoType() || localizeResult.getImageItem().getMotionEnabled()) {
                localizeResultB = localizeResult;
            } else {
                TemplateImageItem templateImageItemCopy$default = TemplateImageItem.copy$default(localizeResult.getImageItem(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, localizeResult.getImageItem().getCover(), null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, TemplateSlotMediaType.IMAGE, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -20971521, -65537, 3, null);
                yr6.a.d("MediaEditVM", "processMedia freeze-to-image widgetId=" + templateImageItemCopy$default.getWidgetId() + " cover=" + templateImageItemCopy$default.getCover() + " sourceUri=" + templateImageItemCopy$default.getSourceUri());
                localizeResultB = LocalMediaResolver.LocalizeResult.b(localizeResult, null, false, templateImageItemCopy$default, null, 11, null);
            }
            boolean dofEnabled = this.$templateItem.getDofEnabled();
            MediaEditKind mediaEditKindA = hob.a(localizeResultB.getImageItem());
            MediaEditViewModel mediaEditViewModel3 = this.this$0;
            String widgetId3 = localizeResultB.getImageItem().getWidgetId();
            this.L$0 = coroutineScope2;
            this.L$1 = SpillingKt.nullOutSpilledVariable(localizeResult);
            this.L$2 = localizeResultB;
            this.L$3 = SpillingKt.nullOutSpilledVariable(mediaEditKindA);
            this.Z$0 = dofEnabled;
            this.label = 2;
            if (mediaEditViewModel3.q1(mediaEditKindA, widgetId3, this) != coroutine_suspended) {
                localizeResult2 = localizeResultB;
                z = dofEnabled;
                mediaEditKind = mediaEditKindA;
                vnbVarC1 = this.this$0.c1();
                z2 = true;
                str = "MediaEditVM";
                deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope2, null, null, new MediaEditViewModel$processMedia$processBlock$1$1$detectDeferred$1(vnbVarC1, localizeResult2, this.this$0, null), 3, null);
                Deferred deferredAsync$default22 = BuildersKt__Builders_commonKt.async$default(coroutineScope2, null, null, new MediaEditViewModel$processMedia$processBlock$1$1$strokeDeferred$1(vnbVarC1, null), 3, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope2);
                this.L$1 = SpillingKt.nullOutSpilledVariable(localizeResult);
                this.L$2 = SpillingKt.nullOutSpilledVariable(localizeResult2);
                this.L$3 = SpillingKt.nullOutSpilledVariable(mediaEditKind);
                this.L$4 = vnbVarC1;
                this.L$5 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
                this.L$6 = deferredAsync$default22;
                this.Z$0 = z;
                this.label = 3;
                objAwait = deferredAsync$default.await(this);
                if (objAwait != coroutine_suspended) {
                }
            }
            return coroutine_suspended;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaEditViewModel$processMedia$processBlock$1(Uri uri, TemplateImageItem templateImageItem, MediaEditViewModel mediaEditViewModel, Continuation<? super MediaEditViewModel$processMedia$processBlock$1> continuation) {
        super(1, continuation);
        this.$uri = uri;
        this.$templateItem = templateImageItem;
        this.this$0 = mediaEditViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new MediaEditViewModel$processMedia$processBlock$1(this.$uri, this.$templateItem, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$uri, this.$templateItem, this.this$0, null);
            this.label = 1;
            if (CoroutineScopeKt.coroutineScope(anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((MediaEditViewModel$processMedia$processBlock$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
