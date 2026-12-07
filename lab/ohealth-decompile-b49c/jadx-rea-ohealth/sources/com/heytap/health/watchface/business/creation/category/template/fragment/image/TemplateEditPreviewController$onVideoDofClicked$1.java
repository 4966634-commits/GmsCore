package com.heytap.health.watchface.business.creation.category.template.fragment.image;

import android.content.Context;
import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.StrokeParams;
import com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoEffectPipeline;
import com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateVideoMattingException;
import com.heytap.health.watchface.business.creation.category.template.preview.VideoSwitchPlaceholderBinder;
import com.oplus.aiunit.vision.e3n;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.ic4;
import com.oplus.aiunit.vision.kql;
import com.oplus.aiunit.vision.nsh;
import java.util.concurrent.CancellationException;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController$onVideoDofClicked$1", f = "TemplateEditPreviewController.kt", i = {1, 2, 3, 3, 4, 4, 5, 5, 6, 6, 6, 7, 7, 7, 7, 8, 8, 8, 8}, l = {1878, 1884, 1886, 1892, 1893, 1898, 1919, 1930, 1936}, m = "invokeSuspend", n = {"placeholderItem", "placeholderItem", "placeholderItem", "savedRegion", "placeholderItem", "savedRegion", "placeholderItem", "savedRegion", "placeholderItem", "savedRegion", "e", "placeholderItem", "savedRegion", "ready", "fusedPath", "placeholderItem", "savedRegion", "ready", "fusedPath"}, s = {"L$0", "L$0", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes2.dex */
public final class TemplateEditPreviewController$onVideoDofClicked$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $currentDof;
    final /* synthetic */ nsh $fileStore;
    final /* synthetic */ Function2<Boolean, Boolean, Unit> $onResult;
    final /* synthetic */ int $opGen;
    final /* synthetic */ String $saveDir;
    final /* synthetic */ com.heytap.health.watchface.business.creation.category.template.preview.session.a $session;
    final /* synthetic */ TemplateImageItem $template;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ TemplateEditPreviewController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TemplateEditPreviewController$onVideoDofClicked$1(TemplateEditPreviewController templateEditPreviewController, com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar, TemplateImageItem templateImageItem, Function2<? super Boolean, ? super Boolean, Unit> function2, nsh nshVar, int i, String str, boolean z, Continuation<? super TemplateEditPreviewController$onVideoDofClicked$1> continuation) {
        super(2, continuation);
        this.this$0 = templateEditPreviewController;
        this.$session = aVar;
        this.$template = templateImageItem;
        this.$onResult = function2;
        this.$fileStore = nshVar;
        this.$opGen = i;
        this.$saveDir = str;
        this.$currentDof = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(TemplateEditPreviewController templateEditPreviewController, int i) {
        templateEditPreviewController.callbacks.e(i);
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateEditPreviewController$onVideoDofClicked$1(this.this$0, this.$session, this.$template, this.$onResult, this.$fileStore, this.$opGen, this.$saveDir, this.$currentDof, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:105:0x03b8, code lost:
    
        if (r3.x1(r4, r6, r7, r5) == r15) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x01ce, code lost:
    
        if (r1.x1(r2, r3, r4, r5) == r15) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0226, code lost:
    
        if (r0.x1(r2, r3, r4, r5) == r15) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x02f5, code lost:
    
        if (com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController.F0(r0, r1, r0, r3, r4, r17, r6, false, r8, r9, r10, r11, r5, 64, null) == r15) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0331, code lost:
    
        if (r0.x1(r1, r3, r6, r5) == r15) goto L106;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x023a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0197 A[PHI: r0 r1
  0x0197: PHI (r0v13 com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem) = 
  (r0v11 com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem)
  (r0v18 com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem)
 binds: [B:29:0x0193, B:19:0x009e] A[DONT_GENERATE, DONT_INLINE]
  0x0197: PHI (r1v16 java.lang.Object) = (r1v15 java.lang.Object), (r1v25 java.lang.Object) binds: [B:29:0x0193, B:19:0x009e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0309  */
    /* JADX WARN: Type inference failed for: r14v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v15 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objE;
        TemplateImageItem templateImageItem;
        Object objL1;
        ic4 ic4VarX;
        Object objL12;
        TemplateImageItem templateImageItem2;
        boolean z;
        boolean z2;
        TemplateImageItem templateImageItem3;
        VideoEffectPipeline videoEffectPipeline;
        Context context;
        TemplateImageItem templateImageItem4;
        boolean enabled;
        String str;
        nsh nshVar;
        Function1 function1;
        ic4 ic4Var;
        boolean z3;
        Object objF;
        boolean z4;
        boolean z5;
        String strG;
        String str2;
        boolean z6;
        ?? r14;
        TemplateEditPreviewController$onVideoDofClicked$1 templateEditPreviewController$onVideoDofClicked$1 = this;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (templateEditPreviewController$onVideoDofClicked$1.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    if (templateEditPreviewController$onVideoDofClicked$1.this$0.P0(templateEditPreviewController$onVideoDofClicked$1.$session, "onVideoDofClicked", templateEditPreviewController$onVideoDofClicked$1.$template)) {
                        templateEditPreviewController$onVideoDofClicked$1.$onResult.invoke(Boxing.boxBoolean(false), Boxing.boxBoolean(true));
                        return Unit.INSTANCE;
                    }
                    templateEditPreviewController$onVideoDofClicked$1.this$0.c1(templateEditPreviewController$onVideoDofClicked$1.$session);
                    VideoSwitchPlaceholderBinder videoSwitchPlaceholderBinder = VideoSwitchPlaceholderBinder.a;
                    Context context2 = templateEditPreviewController$onVideoDofClicked$1.this$0.context;
                    TemplateImageItem templateImageItemCopy$default = TemplateImageItem.copy$default(templateEditPreviewController$onVideoDofClicked$1.$template, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, true, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -268435457, -1, 3, null);
                    nsh nshVar2 = templateEditPreviewController$onVideoDofClicked$1.$fileStore;
                    templateEditPreviewController$onVideoDofClicked$1.label = 1;
                    objE = videoSwitchPlaceholderBinder.e(context2, templateImageItemCopy$default, nshVar2, true, templateEditPreviewController$onVideoDofClicked$1);
                    if (objE != coroutine_suspended) {
                        templateImageItem = (TemplateImageItem) objE;
                        TemplateEditPreviewController templateEditPreviewController = templateEditPreviewController$onVideoDofClicked$1.this$0;
                        templateEditPreviewController$onVideoDofClicked$1.L$0 = SpillingKt.nullOutSpilledVariable(templateImageItem);
                        templateEditPreviewController$onVideoDofClicked$1.label = 2;
                        objL1 = templateEditPreviewController.L1(templateImageItem, templateEditPreviewController$onVideoDofClicked$1);
                        if (objL1 != coroutine_suspended) {
                            if (((Boolean) objL1).booleanValue()) {
                                hnp.b("TemplateEditPreviewCtrl", "onVideoDofClicked placeholder failed widgetId=" + templateEditPreviewController$onVideoDofClicked$1.$template.getWidgetId());
                                TemplateEditPreviewController templateEditPreviewController2 = templateEditPreviewController$onVideoDofClicked$1.this$0;
                                com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar = templateEditPreviewController$onVideoDofClicked$1.$session;
                                TemplateImageItem templateImageItem5 = templateEditPreviewController$onVideoDofClicked$1.$template;
                                int i = templateEditPreviewController$onVideoDofClicked$1.$opGen;
                                templateEditPreviewController$onVideoDofClicked$1.L$0 = SpillingKt.nullOutSpilledVariable(templateImageItem);
                                templateEditPreviewController$onVideoDofClicked$1.label = 3;
                                break;
                            } else {
                                ic4VarX = templateEditPreviewController$onVideoDofClicked$1.$session.x();
                                TemplateEditPreviewController templateEditPreviewController3 = templateEditPreviewController$onVideoDofClicked$1.this$0;
                                com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar2 = templateEditPreviewController$onVideoDofClicked$1.$session;
                                TemplateImageItem templateImageItem6 = templateEditPreviewController$onVideoDofClicked$1.$template;
                                templateEditPreviewController$onVideoDofClicked$1.L$0 = SpillingKt.nullOutSpilledVariable(templateImageItem);
                                templateEditPreviewController$onVideoDofClicked$1.L$1 = ic4VarX;
                                templateEditPreviewController$onVideoDofClicked$1.label = 4;
                                objL12 = templateEditPreviewController3.l1(aVar2, templateImageItem6, templateEditPreviewController$onVideoDofClicked$1);
                                if (objL12 != coroutine_suspended) {
                                    templateImageItem2 = templateImageItem;
                                    if (((Boolean) objL12).booleanValue()) {
                                        TemplateEditPreviewController templateEditPreviewController4 = templateEditPreviewController$onVideoDofClicked$1.this$0;
                                        com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar3 = templateEditPreviewController$onVideoDofClicked$1.$session;
                                        TemplateImageItem templateImageItem7 = templateEditPreviewController$onVideoDofClicked$1.$template;
                                        int i2 = templateEditPreviewController$onVideoDofClicked$1.$opGen;
                                        templateEditPreviewController$onVideoDofClicked$1.L$0 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                                        templateEditPreviewController$onVideoDofClicked$1.L$1 = SpillingKt.nullOutSpilledVariable(ic4VarX);
                                        templateEditPreviewController$onVideoDofClicked$1.label = 5;
                                        break;
                                    } else {
                                        try {
                                            videoEffectPipeline = VideoEffectPipeline.a;
                                            context = templateEditPreviewController$onVideoDofClicked$1.this$0.context;
                                            templateImageItem4 = templateEditPreviewController$onVideoDofClicked$1.$template;
                                            enabled = templateImageItem4.getStrokeParams().getEnabled();
                                            str = templateEditPreviewController$onVideoDofClicked$1.$saveDir;
                                            try {
                                                nshVar = templateEditPreviewController$onVideoDofClicked$1.$fileStore;
                                                final TemplateEditPreviewController templateEditPreviewController5 = templateEditPreviewController$onVideoDofClicked$1.this$0;
                                                try {
                                                    function1 = new Function1() { // from class: com.heytap.health.watchface.business.creation.category.template.fragment.image.a
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj2) {
                                                            return TemplateEditPreviewController$onVideoDofClicked$1.invokeSuspend$lambda$0(templateEditPreviewController5, ((Integer) obj2).intValue());
                                                        }
                                                    };
                                                    templateEditPreviewController$onVideoDofClicked$1.L$0 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                                                    templateEditPreviewController$onVideoDofClicked$1.L$1 = ic4VarX;
                                                    templateEditPreviewController$onVideoDofClicked$1.label = 6;
                                                    ic4Var = ic4VarX;
                                                    z = false;
                                                    z3 = true;
                                                } catch (Exception e) {
                                                    e = e;
                                                    z = false;
                                                    z2 = true;
                                                    templateImageItem3 = templateImageItem2;
                                                    z4 = z2;
                                                    hnp.b("TemplateEditPreviewCtrl", "onVideoDofClicked ensureReady failed: " + e.getMessage());
                                                    if (!templateEditPreviewController$onVideoDofClicked$1.this$0.Q1(templateEditPreviewController$onVideoDofClicked$1.$opGen)) {
                                                        TemplateEditPreviewController templateEditPreviewController6 = templateEditPreviewController$onVideoDofClicked$1.this$0;
                                                        com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar4 = templateEditPreviewController$onVideoDofClicked$1.$session;
                                                        TemplateImageItem templateImageItem8 = templateEditPreviewController$onVideoDofClicked$1.$template;
                                                        int i3 = templateEditPreviewController$onVideoDofClicked$1.$opGen;
                                                        templateEditPreviewController$onVideoDofClicked$1.L$0 = SpillingKt.nullOutSpilledVariable(templateImageItem3);
                                                        templateEditPreviewController$onVideoDofClicked$1.L$1 = SpillingKt.nullOutSpilledVariable(ic4VarX);
                                                        templateEditPreviewController$onVideoDofClicked$1.L$2 = e;
                                                        templateEditPreviewController$onVideoDofClicked$1.label = 7;
                                                        z6 = z4;
                                                        break;
                                                    } else {
                                                        return Unit.INSTANCE;
                                                    }
                                                }
                                            } catch (Exception e2) {
                                                e = e2;
                                                z = false;
                                                z2 = true;
                                            }
                                        } catch (Exception e3) {
                                            e = e3;
                                            z = false;
                                            z2 = true;
                                        }
                                        try {
                                            objF = videoEffectPipeline.f(context, templateImageItem4, true, enabled, str, (64 & 32) != 0 ? null : nshVar, (64 & 64) != 0 ? StrokeParams.copy$default(kql.a(templateImageItem4.getStrokeParams()), enabled, false, 0, 0.0f, 0.0f, 0, 0, 126, null) : null, (64 & 128) != 0 ? new Function1() { // from class: com.oplus.aiunit.vision.fho
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj2) {
                                                    return VideoEffectPipeline.h(((Integer) obj2).intValue());
                                                }
                                            } : function1, this);
                                            templateEditPreviewController$onVideoDofClicked$1 = this;
                                            if (objF != coroutine_suspended) {
                                                templateImageItem3 = templateImageItem2;
                                                ic4VarX = ic4Var;
                                                z5 = z3;
                                                try {
                                                    TemplateImageItem templateImageItem9 = (TemplateImageItem) objF;
                                                    strG = e3n.g(templateImageItem9, z5, templateImageItem9.getStrokeParams().getEnabled());
                                                    if (strG == null) {
                                                        strG = templateImageItem9.getVideoFusedUri();
                                                    }
                                                    str2 = strG;
                                                    if (str2 == null && !StringsKt.isBlank(str2)) {
                                                        if (!templateEditPreviewController$onVideoDofClicked$1.this$0.Q1(templateEditPreviewController$onVideoDofClicked$1.$opGen)) {
                                                            return Unit.INSTANCE;
                                                        }
                                                        String strI = e3n.i(templateImageItem9);
                                                        String videoContentKey = templateImageItem9.getVideoContentKey();
                                                        TemplateEditPreviewController templateEditPreviewController7 = templateEditPreviewController$onVideoDofClicked$1.this$0;
                                                        ic4 ic4Var2 = ic4VarX;
                                                        com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar5 = templateEditPreviewController$onVideoDofClicked$1.$session;
                                                        TemplateImageItem templateImageItem10 = templateEditPreviewController$onVideoDofClicked$1.$template;
                                                        boolean z7 = templateEditPreviewController$onVideoDofClicked$1.$currentDof;
                                                        int i4 = templateEditPreviewController$onVideoDofClicked$1.$opGen;
                                                        Function2<Boolean, Boolean, Unit> function2 = templateEditPreviewController$onVideoDofClicked$1.$onResult;
                                                        templateEditPreviewController$onVideoDofClicked$1.L$0 = SpillingKt.nullOutSpilledVariable(templateImageItem3);
                                                        templateEditPreviewController$onVideoDofClicked$1.L$1 = SpillingKt.nullOutSpilledVariable(ic4Var2);
                                                        templateEditPreviewController$onVideoDofClicked$1.L$2 = SpillingKt.nullOutSpilledVariable(templateImageItem9);
                                                        templateEditPreviewController$onVideoDofClicked$1.L$3 = SpillingKt.nullOutSpilledVariable(str2);
                                                        templateEditPreviewController$onVideoDofClicked$1.label = 9;
                                                        break;
                                                    } else {
                                                        ic4 ic4Var3 = ic4VarX;
                                                        TemplateImageItem templateImageItem11 = templateImageItem3;
                                                        if (!templateEditPreviewController$onVideoDofClicked$1.this$0.Q1(templateEditPreviewController$onVideoDofClicked$1.$opGen)) {
                                                            TemplateEditPreviewController templateEditPreviewController8 = templateEditPreviewController$onVideoDofClicked$1.this$0;
                                                            com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar6 = templateEditPreviewController$onVideoDofClicked$1.$session;
                                                            TemplateImageItem templateImageItem12 = templateEditPreviewController$onVideoDofClicked$1.$template;
                                                            int i5 = templateEditPreviewController$onVideoDofClicked$1.$opGen;
                                                            templateEditPreviewController$onVideoDofClicked$1.L$0 = SpillingKt.nullOutSpilledVariable(templateImageItem11);
                                                            templateEditPreviewController$onVideoDofClicked$1.L$1 = SpillingKt.nullOutSpilledVariable(ic4Var3);
                                                            templateEditPreviewController$onVideoDofClicked$1.L$2 = SpillingKt.nullOutSpilledVariable(templateImageItem9);
                                                            templateEditPreviewController$onVideoDofClicked$1.L$3 = SpillingKt.nullOutSpilledVariable(str2);
                                                            templateEditPreviewController$onVideoDofClicked$1.label = 8;
                                                            r14 = z5;
                                                            break;
                                                        } else {
                                                            return Unit.INSTANCE;
                                                        }
                                                    }
                                                } catch (Exception e4) {
                                                    e = e4;
                                                    z4 = z5;
                                                    hnp.b("TemplateEditPreviewCtrl", "onVideoDofClicked ensureReady failed: " + e.getMessage());
                                                    if (!templateEditPreviewController$onVideoDofClicked$1.this$0.Q1(templateEditPreviewController$onVideoDofClicked$1.$opGen)) {
                                                    }
                                                }
                                            }
                                        } catch (CancellationException e5) {
                                            e = e5;
                                            templateEditPreviewController$onVideoDofClicked$1 = this;
                                            if (templateEditPreviewController$onVideoDofClicked$1.this$0.Q1(templateEditPreviewController$onVideoDofClicked$1.$opGen)) {
                                                templateEditPreviewController$onVideoDofClicked$1.this$0.d(templateEditPreviewController$onVideoDofClicked$1.$session);
                                                templateEditPreviewController$onVideoDofClicked$1.this$0.editPlaceholderController.y();
                                            } else {
                                                hnp.d("TemplateEditPreviewCtrl", "onVideoDofClicked cancel stale gen=" + templateEditPreviewController$onVideoDofClicked$1.$opGen + " current=" + templateEditPreviewController$onVideoDofClicked$1.this$0.videoFocusGen);
                                                templateEditPreviewController$onVideoDofClicked$1.this$0.e(templateEditPreviewController$onVideoDofClicked$1.$session);
                                            }
                                            throw e;
                                        } catch (Exception e6) {
                                            e = e6;
                                            templateEditPreviewController$onVideoDofClicked$1 = this;
                                            templateImageItem3 = templateImageItem2;
                                            ic4VarX = ic4Var;
                                            z4 = z3;
                                            hnp.b("TemplateEditPreviewCtrl", "onVideoDofClicked ensureReady failed: " + e.getMessage());
                                            if (!templateEditPreviewController$onVideoDofClicked$1.this$0.Q1(templateEditPreviewController$onVideoDofClicked$1.$opGen)) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return coroutine_suspended;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    objE = obj;
                    templateImageItem = (TemplateImageItem) objE;
                    TemplateEditPreviewController templateEditPreviewController9 = templateEditPreviewController$onVideoDofClicked$1.this$0;
                    templateEditPreviewController$onVideoDofClicked$1.L$0 = SpillingKt.nullOutSpilledVariable(templateImageItem);
                    templateEditPreviewController$onVideoDofClicked$1.label = 2;
                    objL1 = templateEditPreviewController9.L1(templateImageItem, templateEditPreviewController$onVideoDofClicked$1);
                    if (objL1 != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                case 2:
                    templateImageItem = (TemplateImageItem) templateEditPreviewController$onVideoDofClicked$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    objL1 = obj;
                    if (((Boolean) objL1).booleanValue()) {
                    }
                    return coroutine_suspended;
                case 3:
                    ResultKt.throwOnFailure(obj);
                    templateEditPreviewController$onVideoDofClicked$1.$onResult.invoke(Boxing.boxBoolean(false), Boxing.boxBoolean(true));
                    return Unit.INSTANCE;
                case 4:
                    ic4 ic4Var4 = (ic4) templateEditPreviewController$onVideoDofClicked$1.L$1;
                    TemplateImageItem templateImageItem13 = (TemplateImageItem) templateEditPreviewController$onVideoDofClicked$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    objL12 = obj;
                    templateImageItem2 = templateImageItem13;
                    ic4VarX = ic4Var4;
                    if (((Boolean) objL12).booleanValue()) {
                    }
                    return coroutine_suspended;
                case 5:
                    ResultKt.throwOnFailure(obj);
                    templateEditPreviewController$onVideoDofClicked$1.$onResult.invoke(Boxing.boxBoolean(false), Boxing.boxBoolean(true));
                    return Unit.INSTANCE;
                case 6:
                    ic4VarX = (ic4) templateEditPreviewController$onVideoDofClicked$1.L$1;
                    templateImageItem3 = (TemplateImageItem) templateEditPreviewController$onVideoDofClicked$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        objF = obj;
                        z = false;
                        z5 = true;
                        TemplateImageItem templateImageItem92 = (TemplateImageItem) objF;
                        strG = e3n.g(templateImageItem92, z5, templateImageItem92.getStrokeParams().getEnabled());
                        if (strG == null) {
                        }
                        str2 = strG;
                        if (str2 == null) {
                            break;
                        }
                        ic4 ic4Var32 = ic4VarX;
                        TemplateImageItem templateImageItem112 = templateImageItem3;
                        if (!templateEditPreviewController$onVideoDofClicked$1.this$0.Q1(templateEditPreviewController$onVideoDofClicked$1.$opGen)) {
                        }
                    } catch (Exception e7) {
                        e = e7;
                        z = false;
                        z4 = true;
                        hnp.b("TemplateEditPreviewCtrl", "onVideoDofClicked ensureReady failed: " + e.getMessage());
                        if (!templateEditPreviewController$onVideoDofClicked$1.this$0.Q1(templateEditPreviewController$onVideoDofClicked$1.$opGen)) {
                        }
                    }
                    break;
                case 7:
                    e = (Exception) templateEditPreviewController$onVideoDofClicked$1.L$2;
                    ResultKt.throwOnFailure(obj);
                    z = false;
                    z6 = true;
                    TemplateEditPreviewController.a aVar7 = templateEditPreviewController$onVideoDofClicked$1.this$0.callbacks;
                    TemplateVideoMattingException templateVideoMattingException = e instanceof TemplateVideoMattingException ? (TemplateVideoMattingException) e : null;
                    aVar7.i(templateVideoMattingException != null ? templateVideoMattingException.getErrorCode() : null);
                    templateEditPreviewController$onVideoDofClicked$1.$onResult.invoke(Boxing.boxBoolean(z), Boxing.boxBoolean(z6));
                    return Unit.INSTANCE;
                case 8:
                    ResultKt.throwOnFailure(obj);
                    z = false;
                    r14 = 1;
                    TemplateEditPreviewController.a.a(templateEditPreviewController$onVideoDofClicked$1.this$0.callbacks, null, r14, null);
                    templateEditPreviewController$onVideoDofClicked$1.$onResult.invoke(Boxing.boxBoolean(z), Boxing.boxBoolean(r14));
                    return Unit.INSTANCE;
                case 9:
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (CancellationException e8) {
            e = e8;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateEditPreviewController$onVideoDofClicked$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
