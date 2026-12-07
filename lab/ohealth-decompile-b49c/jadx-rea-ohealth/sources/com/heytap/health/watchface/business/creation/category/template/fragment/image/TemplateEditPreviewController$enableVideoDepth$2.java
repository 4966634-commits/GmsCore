package com.heytap.health.watchface.business.creation.category.template.fragment.image;

import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.ic4;
import com.oplus.aiunit.vision.s98;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController$enableVideoDepth$2", f = "TemplateEditPreviewController.kt", i = {2, 3, 4, 5}, l = {2382, 2389, 2399, 2404, 2411, 2412}, m = "invokeSuspend", n = {"ok", "ok", "ok", "ok"}, s = {"Z$0", "Z$0", "Z$0", "Z$0"})
/* loaded from: classes2.dex */
public final class TemplateEditPreviewController$enableVideoDepth$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $currentDof;
    final /* synthetic */ s98 $fusedMode;
    final /* synthetic */ int $generation;
    final /* synthetic */ String $maskPath;
    final /* synthetic */ Function2<Boolean, Boolean, Unit> $onResult;
    final /* synthetic */ int $opGen;
    final /* synthetic */ String $portraitMattingKey;
    final /* synthetic */ String $portraitPath;
    final /* synthetic */ TemplateImageItem $restoreItem;
    final /* synthetic */ ic4 $savedRegion;
    final /* synthetic */ com.heytap.health.watchface.business.creation.category.template.preview.session.a $session;
    final /* synthetic */ boolean $skipInitialCompose;
    final /* synthetic */ TemplateImageItem $template;
    final /* synthetic */ Ref.ObjectRef<TemplateImageItem> $templateWithPortrait;
    boolean Z$0;
    int label;
    final /* synthetic */ TemplateEditPreviewController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TemplateEditPreviewController$enableVideoDepth$2(TemplateEditPreviewController templateEditPreviewController, int i, com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar, int i2, TemplateImageItem templateImageItem, String str, s98 s98Var, boolean z, boolean z2, TemplateImageItem templateImageItem2, Function2<? super Boolean, ? super Boolean, Unit> function2, Ref.ObjectRef<TemplateImageItem> objectRef, ic4 ic4Var, String str2, String str3, Continuation<? super TemplateEditPreviewController$enableVideoDepth$2> continuation) {
        super(2, continuation);
        this.this$0 = templateEditPreviewController;
        this.$opGen = i;
        this.$session = aVar;
        this.$generation = i2;
        this.$template = templateImageItem;
        this.$portraitPath = str;
        this.$fusedMode = s98Var;
        this.$skipInitialCompose = z;
        this.$currentDof = z2;
        this.$restoreItem = templateImageItem2;
        this.$onResult = function2;
        this.$templateWithPortrait = objectRef;
        this.$savedRegion = ic4Var;
        this.$maskPath = str2;
        this.$portraitMattingKey = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateEditPreviewController$enableVideoDepth$2(this.this$0, this.$opGen, this.$session, this.$generation, this.$template, this.$portraitPath, this.$fusedMode, this.$skipInitialCompose, this.$currentDof, this.$restoreItem, this.$onResult, this.$templateWithPortrait, this.$savedRegion, this.$maskPath, this.$portraitMattingKey, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x025b, code lost:
    
        if (r11 != r0) goto L111;
     */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00fb A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:6:0x0015, B:111:0x025e, B:113:0x0266, B:118:0x0275, B:120:0x028e, B:125:0x029d, B:127:0x02a1, B:130:0x02a8, B:131:0x02b3, B:133:0x02eb, B:11:0x001f, B:108:0x024c, B:14:0x0026, B:88:0x01ee, B:90:0x01f8, B:95:0x0207, B:97:0x0215, B:98:0x021d, B:100:0x0227, B:105:0x0236, B:15:0x002b, B:69:0x0195, B:71:0x019f, B:72:0x01ac, B:16:0x0030, B:64:0x015e, B:66:0x0166, B:77:0x01bb, B:79:0x01c5, B:84:0x01d4, B:17:0x0035, B:39:0x00f1, B:41:0x00fb, B:42:0x0108, B:20:0x003d, B:22:0x0047, B:27:0x0063, B:29:0x006d, B:34:0x007b, B:36:0x00c5, B:47:0x0117, B:49:0x0121, B:54:0x0130, B:56:0x013a, B:61:0x0149), top: B:143:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0116 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0166 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:6:0x0015, B:111:0x025e, B:113:0x0266, B:118:0x0275, B:120:0x028e, B:125:0x029d, B:127:0x02a1, B:130:0x02a8, B:131:0x02b3, B:133:0x02eb, B:11:0x001f, B:108:0x024c, B:14:0x0026, B:88:0x01ee, B:90:0x01f8, B:95:0x0207, B:97:0x0215, B:98:0x021d, B:100:0x0227, B:105:0x0236, B:15:0x002b, B:69:0x0195, B:71:0x019f, B:72:0x01ac, B:16:0x0030, B:64:0x015e, B:66:0x0166, B:77:0x01bb, B:79:0x01c5, B:84:0x01d4, B:17:0x0035, B:39:0x00f1, B:41:0x00fb, B:42:0x0108, B:20:0x003d, B:22:0x0047, B:27:0x0063, B:29:0x006d, B:34:0x007b, B:36:0x00c5, B:47:0x0117, B:49:0x0121, B:54:0x0130, B:56:0x013a, B:61:0x0149), top: B:143:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x019f A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:6:0x0015, B:111:0x025e, B:113:0x0266, B:118:0x0275, B:120:0x028e, B:125:0x029d, B:127:0x02a1, B:130:0x02a8, B:131:0x02b3, B:133:0x02eb, B:11:0x001f, B:108:0x024c, B:14:0x0026, B:88:0x01ee, B:90:0x01f8, B:95:0x0207, B:97:0x0215, B:98:0x021d, B:100:0x0227, B:105:0x0236, B:15:0x002b, B:69:0x0195, B:71:0x019f, B:72:0x01ac, B:16:0x0030, B:64:0x015e, B:66:0x0166, B:77:0x01bb, B:79:0x01c5, B:84:0x01d4, B:17:0x0035, B:39:0x00f1, B:41:0x00fb, B:42:0x0108, B:20:0x003d, B:22:0x0047, B:27:0x0063, B:29:0x006d, B:34:0x007b, B:36:0x00c5, B:47:0x0117, B:49:0x0121, B:54:0x0130, B:56:0x013a, B:61:0x0149), top: B:143:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01ba A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01bb A[Catch: all -> 0x001a, TRY_ENTER, TryCatch #0 {all -> 0x001a, blocks: (B:6:0x0015, B:111:0x025e, B:113:0x0266, B:118:0x0275, B:120:0x028e, B:125:0x029d, B:127:0x02a1, B:130:0x02a8, B:131:0x02b3, B:133:0x02eb, B:11:0x001f, B:108:0x024c, B:14:0x0026, B:88:0x01ee, B:90:0x01f8, B:95:0x0207, B:97:0x0215, B:98:0x021d, B:100:0x0227, B:105:0x0236, B:15:0x002b, B:69:0x0195, B:71:0x019f, B:72:0x01ac, B:16:0x0030, B:64:0x015e, B:66:0x0166, B:77:0x01bb, B:79:0x01c5, B:84:0x01d4, B:17:0x0035, B:39:0x00f1, B:41:0x00fb, B:42:0x0108, B:20:0x003d, B:22:0x0047, B:27:0x0063, B:29:0x006d, B:34:0x007b, B:36:0x00c5, B:47:0x0117, B:49:0x0121, B:54:0x0130, B:56:0x013a, B:61:0x0149), top: B:143:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01f8 A[Catch: all -> 0x001a, TRY_LEAVE, TryCatch #0 {all -> 0x001a, blocks: (B:6:0x0015, B:111:0x025e, B:113:0x0266, B:118:0x0275, B:120:0x028e, B:125:0x029d, B:127:0x02a1, B:130:0x02a8, B:131:0x02b3, B:133:0x02eb, B:11:0x001f, B:108:0x024c, B:14:0x0026, B:88:0x01ee, B:90:0x01f8, B:95:0x0207, B:97:0x0215, B:98:0x021d, B:100:0x0227, B:105:0x0236, B:15:0x002b, B:69:0x0195, B:71:0x019f, B:72:0x01ac, B:16:0x0030, B:64:0x015e, B:66:0x0166, B:77:0x01bb, B:79:0x01c5, B:84:0x01d4, B:17:0x0035, B:39:0x00f1, B:41:0x00fb, B:42:0x0108, B:20:0x003d, B:22:0x0047, B:27:0x0063, B:29:0x006d, B:34:0x007b, B:36:0x00c5, B:47:0x0117, B:49:0x0121, B:54:0x0130, B:56:0x013a, B:61:0x0149), top: B:143:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0207 A[Catch: all -> 0x001a, TRY_ENTER, TryCatch #0 {all -> 0x001a, blocks: (B:6:0x0015, B:111:0x025e, B:113:0x0266, B:118:0x0275, B:120:0x028e, B:125:0x029d, B:127:0x02a1, B:130:0x02a8, B:131:0x02b3, B:133:0x02eb, B:11:0x001f, B:108:0x024c, B:14:0x0026, B:88:0x01ee, B:90:0x01f8, B:95:0x0207, B:97:0x0215, B:98:0x021d, B:100:0x0227, B:105:0x0236, B:15:0x002b, B:69:0x0195, B:71:0x019f, B:72:0x01ac, B:16:0x0030, B:64:0x015e, B:66:0x0166, B:77:0x01bb, B:79:0x01c5, B:84:0x01d4, B:17:0x0035, B:39:0x00f1, B:41:0x00fb, B:42:0x0108, B:20:0x003d, B:22:0x0047, B:27:0x0063, B:29:0x006d, B:34:0x007b, B:36:0x00c5, B:47:0x0117, B:49:0x0121, B:54:0x0130, B:56:0x013a, B:61:0x0149), top: B:143:0x000a }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Unit unit;
        boolean zBooleanValue;
        boolean z;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    if (!this.this$0.Q1(this.$opGen)) {
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                    if (this.$session.X(this.$generation)) {
                        hnp.d("TemplateEditPreviewCtrl", "enableVideoDepth replaceSlot widgetId=" + this.$template.getWidgetId() + " fused=" + this.$portraitPath + " mode=" + this.$fusedMode + " skipInitial=" + this.$skipInitialCompose + " currentDof=" + this.$currentDof);
                        if (!this.$session.O()) {
                            if (!this.this$0.Q1(this.$opGen)) {
                                unit = Unit.INSTANCE;
                                if (!this.$session.X(this.$generation)) {
                                    return unit;
                                }
                            } else if (this.$session.X(this.$generation)) {
                                TemplateEditPreviewController templateEditPreviewController = this.this$0;
                                com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar = this.$session;
                                TemplateImageItem templateImageItem = this.$templateWithPortrait.element;
                                this.label = 2;
                                obj = templateEditPreviewController.T0(aVar, templateImageItem, true, this);
                                if (obj != coroutine_suspended) {
                                    zBooleanValue = ((Boolean) obj).booleanValue();
                                    if (!zBooleanValue) {
                                        if (this.this$0.Q1(this.$opGen)) {
                                            TemplateEditPreviewController templateEditPreviewController2 = this.this$0;
                                            com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar2 = this.$session;
                                            TemplateImageItem templateImageItem2 = this.$templateWithPortrait.element;
                                            ic4 ic4Var = this.$savedRegion;
                                            this.Z$0 = zBooleanValue;
                                            this.label = 4;
                                            if (templateEditPreviewController2.g1(aVar2, templateImageItem2, ic4Var, this) != coroutine_suspended) {
                                                z = zBooleanValue;
                                                if (!this.this$0.Q1(this.$opGen)) {
                                                    String strR0 = this.this$0.r0(this.$templateWithPortrait.element);
                                                    if (strR0 != null) {
                                                        TemplateEditPreviewController templateEditPreviewController3 = this.this$0;
                                                        templateEditPreviewController3.lastLoadKey = strR0;
                                                        templateEditPreviewController3.lastVideoComposeSucceeded = true;
                                                    }
                                                    if (this.this$0.Q1(this.$opGen)) {
                                                        TemplateEditPreviewController templateEditPreviewController4 = this.this$0;
                                                        com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar3 = this.$session;
                                                        TemplateImageItem templateImageItem3 = this.$templateWithPortrait.element;
                                                        this.Z$0 = z;
                                                        this.label = 5;
                                                        if (templateEditPreviewController4.i1(aVar3, templateImageItem3, this) != coroutine_suspended) {
                                                            TemplateEditPreviewController templateEditPreviewController5 = this.this$0;
                                                            com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar4 = this.$session;
                                                            int i = this.$opGen;
                                                            this.Z$0 = z;
                                                            this.label = 6;
                                                            obj = templateEditPreviewController5.e1(aVar4, i, this);
                                                            break;
                                                        }
                                                    } else {
                                                        unit = Unit.INSTANCE;
                                                        if (!this.$session.X(this.$generation)) {
                                                            return unit;
                                                        }
                                                    }
                                                } else {
                                                    unit = Unit.INSTANCE;
                                                    if (!this.$session.X(this.$generation)) {
                                                        return unit;
                                                    }
                                                }
                                            }
                                        } else {
                                            unit = Unit.INSTANCE;
                                            if (!this.$session.X(this.$generation)) {
                                                return unit;
                                            }
                                        }
                                    } else {
                                        hnp.b("TemplateEditPreviewCtrl", "enableVideoDepth mount slot failed widgetId=" + this.$template.getWidgetId());
                                        TemplateEditPreviewController templateEditPreviewController6 = this.this$0;
                                        com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar5 = this.$session;
                                        TemplateImageItem templateImageItem4 = this.$restoreItem;
                                        int i2 = this.$opGen;
                                        this.Z$0 = zBooleanValue;
                                        this.label = 3;
                                        if (templateEditPreviewController6.x1(aVar5, templateImageItem4, i2, this) == coroutine_suspended) {
                                        }
                                        if (this.this$0.Q1(this.$opGen)) {
                                            this.$onResult.invoke(Boxing.boxBoolean(false), Boxing.boxBoolean(true));
                                        }
                                        unit = Unit.INSTANCE;
                                        if (!this.$session.X(this.$generation)) {
                                            return unit;
                                        }
                                    }
                                }
                            } else {
                                unit = Unit.INSTANCE;
                                if (!this.$session.X(this.$generation)) {
                                    return unit;
                                }
                            }
                        } else {
                            hnp.b("TemplateEditPreviewCtrl", "enableVideoDepth blocked, coldStartHold active widgetId=" + this.$template.getWidgetId());
                            TemplateEditPreviewController templateEditPreviewController7 = this.this$0;
                            com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar6 = this.$session;
                            TemplateImageItem templateImageItem5 = this.$restoreItem;
                            int i3 = this.$opGen;
                            this.label = 1;
                            if (templateEditPreviewController7.x1(aVar6, templateImageItem5, i3, this) == coroutine_suspended) {
                            }
                            if (this.this$0.Q1(this.$opGen)) {
                                this.$onResult.invoke(Boxing.boxBoolean(false), Boxing.boxBoolean(true));
                            }
                            unit = Unit.INSTANCE;
                            if (!this.$session.X(this.$generation)) {
                                return unit;
                            }
                        }
                        return coroutine_suspended;
                    }
                    unit = Unit.INSTANCE;
                    if (!this.$session.X(this.$generation)) {
                        return unit;
                    }
                    return unit;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    if (this.this$0.Q1(this.$opGen)) {
                    }
                    unit = Unit.INSTANCE;
                    if (!this.$session.X(this.$generation)) {
                    }
                    return unit;
                case 2:
                    ResultKt.throwOnFailure(obj);
                    zBooleanValue = ((Boolean) obj).booleanValue();
                    if (!zBooleanValue) {
                    }
                    return coroutine_suspended;
                case 3:
                    ResultKt.throwOnFailure(obj);
                    if (this.this$0.Q1(this.$opGen)) {
                    }
                    unit = Unit.INSTANCE;
                    if (!this.$session.X(this.$generation)) {
                    }
                    return unit;
                case 4:
                    z = this.Z$0;
                    ResultKt.throwOnFailure(obj);
                    if (!this.this$0.Q1(this.$opGen)) {
                    }
                    return unit;
                case 5:
                    z = this.Z$0;
                    ResultKt.throwOnFailure(obj);
                    TemplateEditPreviewController templateEditPreviewController52 = this.this$0;
                    com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar42 = this.$session;
                    int i4 = this.$opGen;
                    this.Z$0 = z;
                    this.label = 6;
                    obj = templateEditPreviewController52.e1(aVar42, i4, this);
                    break;
                case 6:
                    ResultKt.throwOnFailure(obj);
                    if (((Boolean) obj).booleanValue()) {
                        this.this$0.callbacks.g(this.$templateWithPortrait.element);
                        if (this.this$0.Q1(this.$opGen)) {
                            String str = this.$maskPath;
                            if (str != null && !StringsKt.isBlank(str)) {
                                this.this$0.callbacks.c(this.$maskPath);
                            }
                            this.this$0.callbacks.b(this.$portraitPath, this.$fusedMode, this.$portraitMattingKey);
                            hnp.d("TemplateEditPreviewCtrl", "enableVideoDepth ok widgetId=" + this.$template.getWidgetId() + " usePortraitSplit=true");
                            if (this.this$0.Q1(this.$opGen)) {
                                this.$onResult.invoke(Boxing.boxBoolean(true), Boxing.boxBoolean(true));
                            }
                            if (this.$session.X(this.$generation)) {
                                this.$session.W0(false);
                                this.this$0.u0();
                                this.this$0.s0();
                            }
                            return Unit.INSTANCE;
                        }
                        unit = Unit.INSTANCE;
                        if (!this.$session.X(this.$generation)) {
                            return unit;
                        }
                    } else {
                        unit = Unit.INSTANCE;
                        if (!this.$session.X(this.$generation)) {
                            return unit;
                        }
                    }
                    return unit;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } finally {
            if (this.$session.X(this.$generation)) {
                this.$session.W0(false);
                this.this$0.u0();
                this.this$0.s0();
            }
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateEditPreviewController$enableVideoDepth$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
