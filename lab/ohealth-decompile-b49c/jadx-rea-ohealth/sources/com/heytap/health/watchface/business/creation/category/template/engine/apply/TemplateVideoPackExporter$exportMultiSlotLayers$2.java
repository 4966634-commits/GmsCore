package com.heytap.health.watchface.business.creation.category.template.engine.apply;

import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateVideoPackExporter;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.d;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.q1n;
import com.oplus.aiunit.vision.stm;
import java.io.File;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$c;", "<anonymous>", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$c;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateVideoPackExporter$exportMultiSlotLayers$2", f = "TemplateVideoPackExporter.kt", i = {}, l = {400}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplateVideoPackExporter$exportMultiSlotLayers$2 extends SuspendLambda implements Function1<Continuation<? super TemplateVideoPackExporter.SlotDepthExport>, Object> {
    final /* synthetic */ List<TemplateImageItem> $backplateItems;
    final /* synthetic */ List<TemplateImageItem> $imageItems;
    final /* synthetic */ d.SlotOverlayBundle $overlayBundle;
    final /* synthetic */ String $primaryWidgetId;
    final /* synthetic */ TemplateImageItem $referenceItem;
    final /* synthetic */ int $screenH;
    final /* synthetic */ int $screenW;
    final /* synthetic */ String $templateTempDirPath;
    int label;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$c;", "<anonymous>", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$c;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateVideoPackExporter$exportMultiSlotLayers$2$1", f = "TemplateVideoPackExporter.kt", i = {0, 0, 0}, l = {415}, m = "invokeSuspend", n = {"sdkLayout", "outputRoot", "dofEnabled"}, s = {"L$0", "L$1", "I$0"})
    @SourceDebugExtension({"SMAP\nTemplateVideoPackExporter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateVideoPackExporter.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$exportMultiSlotLayers$2$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1959:1\n1761#2,3:1960\n*S KotlinDebug\n*F\n+ 1 TemplateVideoPackExporter.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$exportMultiSlotLayers$2$1\n*L\n405#1:1960,3\n*E\n"})
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateVideoPackExporter$exportMultiSlotLayers$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super TemplateVideoPackExporter.SlotDepthExport>, Object> {
        final /* synthetic */ List<TemplateImageItem> $backplateItems;
        final /* synthetic */ List<TemplateImageItem> $imageItems;
        final /* synthetic */ d.SlotOverlayBundle $overlayBundle;
        final /* synthetic */ String $primaryWidgetId;
        final /* synthetic */ TemplateImageItem $referenceItem;
        final /* synthetic */ int $screenH;
        final /* synthetic */ int $screenW;
        final /* synthetic */ String $templateTempDirPath;
        int I$0;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(List<TemplateImageItem> list, List<TemplateImageItem> list2, String str, TemplateImageItem templateImageItem, int i, int i2, String str2, d.SlotOverlayBundle slotOverlayBundle, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$imageItems = list;
            this.$backplateItems = list2;
            this.$templateTempDirPath = str;
            this.$referenceItem = templateImageItem;
            this.$screenW = i;
            this.$screenH = i2;
            this.$primaryWidgetId = str2;
            this.$overlayBundle = slotOverlayBundle;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.$imageItems, this.$backplateItems, this.$templateTempDirPath, this.$referenceItem, this.$screenW, this.$screenH, this.$primaryWidgetId, this.$overlayBundle, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:30:0x00a8 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:31:0x00a9  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            int i;
            Object objI;
            PackDepthSplitLayout packDepthSplitLayout;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$imageItems.isEmpty() && this.$backplateItems.isEmpty()) {
                    throw new IllegalStateException("multi export items empty");
                }
                PackDepthSplitLayout packDepthSplitLayout2 = PackDepthSplitLayout.DEPTH_OFF_OVERLAY_SPLIT;
                List<TemplateImageItem> list = this.$imageItems;
                if ((list instanceof Collection) && list.isEmpty()) {
                    i = 0;
                    File fileM = q1n.a.M(this.$templateTempDirPath, "0");
                    TemplateVideoPackExporter templateVideoPackExporter = TemplateVideoPackExporter.a;
                    templateVideoPackExporter.U(fileM);
                    List<TemplateImageItem> list2 = this.$imageItems;
                    List<TemplateImageItem> list3 = this.$backplateItems;
                    TemplateImageItem templateImageItem = this.$referenceItem;
                    int i3 = this.$screenW;
                    int i4 = this.$screenH;
                    String str = this.$primaryWidgetId;
                    d.SlotOverlayBundle slotOverlayBundle = this.$overlayBundle;
                    this.L$0 = packDepthSplitLayout2;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(fileM);
                    this.I$0 = i;
                    this.label = 1;
                    objI = templateVideoPackExporter.I(list2, list3, templateImageItem, i3, i4, packDepthSplitLayout2, str, fileM, slotOverlayBundle, this);
                    if (objI != coroutine_suspended) {
                    }
                } else {
                    for (TemplateImageItem templateImageItem2 : list) {
                        if (templateImageItem2.getDofEnabled() && stm.a.a(templateImageItem2)) {
                            i = 1;
                            break;
                        }
                    }
                    i = 0;
                    File fileM2 = q1n.a.M(this.$templateTempDirPath, "0");
                    TemplateVideoPackExporter templateVideoPackExporter2 = TemplateVideoPackExporter.a;
                    templateVideoPackExporter2.U(fileM2);
                    List<TemplateImageItem> list22 = this.$imageItems;
                    List<TemplateImageItem> list32 = this.$backplateItems;
                    TemplateImageItem templateImageItem3 = this.$referenceItem;
                    int i32 = this.$screenW;
                    int i42 = this.$screenH;
                    String str2 = this.$primaryWidgetId;
                    d.SlotOverlayBundle slotOverlayBundle2 = this.$overlayBundle;
                    this.L$0 = packDepthSplitLayout2;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(fileM2);
                    this.I$0 = i;
                    this.label = 1;
                    objI = templateVideoPackExporter2.I(list22, list32, templateImageItem3, i32, i42, packDepthSplitLayout2, str2, fileM2, slotOverlayBundle2, this);
                    if (objI != coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    packDepthSplitLayout = packDepthSplitLayout2;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i5 = this.I$0;
                PackDepthSplitLayout packDepthSplitLayout3 = (PackDepthSplitLayout) this.L$0;
                ResultKt.throwOnFailure(obj);
                i = i5;
                packDepthSplitLayout = packDepthSplitLayout3;
                objI = obj;
            }
            TemplateVideoPackExporter.SlotDepthExport slotDepthExport = (TemplateVideoPackExporter.SlotDepthExport) objI;
            String exportSource = slotDepthExport.getExportSource();
            int size = this.$imageItems.size();
            int size2 = this.$backplateItems.size();
            boolean z = i != 0;
            hnp.d("TemplateVideoPackExporter", "exportMultiSlotLayers source=" + exportSource + " slots=" + size + " backplate=" + size2 + " sdkLayout=" + packDepthSplitLayout + " dof=" + z + " exportSize=" + this.$screenW + "x" + this.$screenH + " " + TemplateVideoPackExporter.E(TemplateVideoPackExporter.a, packDepthSplitLayout, slotDepthExport.getBgDir(), slotDepthExport.getPortraitDir(), null, 8, null));
            return slotDepthExport;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super TemplateVideoPackExporter.SlotDepthExport> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateVideoPackExporter$exportMultiSlotLayers$2(List<TemplateImageItem> list, List<TemplateImageItem> list2, String str, TemplateImageItem templateImageItem, int i, int i2, String str2, d.SlotOverlayBundle slotOverlayBundle, Continuation<? super TemplateVideoPackExporter$exportMultiSlotLayers$2> continuation) {
        super(1, continuation);
        this.$imageItems = list;
        this.$backplateItems = list2;
        this.$templateTempDirPath = str;
        this.$referenceItem = templateImageItem;
        this.$screenW = i;
        this.$screenH = i2;
        this.$primaryWidgetId = str2;
        this.$overlayBundle = slotOverlayBundle;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new TemplateVideoPackExporter$exportMultiSlotLayers$2(this.$imageItems, this.$backplateItems, this.$templateTempDirPath, this.$referenceItem, this.$screenW, this.$screenH, this.$primaryWidgetId, this.$overlayBundle, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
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
        TemplateVideoPackExporter.SlotExportDispatcher slotExportDispatcher = TemplateVideoPackExporter.SlotExportDispatcher.a;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$imageItems, this.$backplateItems, this.$templateTempDirPath, this.$referenceItem, this.$screenW, this.$screenH, this.$primaryWidgetId, this.$overlayBundle, null);
        this.label = 1;
        Object objA = slotExportDispatcher.a(0, anonymousClass1, this);
        return objA == coroutine_suspended ? coroutine_suspended : objA;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super TemplateVideoPackExporter.SlotDepthExport> continuation) {
        return ((TemplateVideoPackExporter$exportMultiSlotLayers$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
