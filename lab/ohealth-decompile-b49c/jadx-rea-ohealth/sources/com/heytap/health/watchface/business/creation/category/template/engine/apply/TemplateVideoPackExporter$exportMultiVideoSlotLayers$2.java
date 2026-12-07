package com.heytap.health.watchface.business.creation.category.template.engine.apply;

import android.content.Context;
import com.heytap.health.video.model.ExportImageFormat;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateMultiStandaloneExport;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateVideoPackExporter;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.d;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.overlay.OverlayScene;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.video.VideoPackExportStageTimer;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.ExportTimeRange;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.m3n;
import com.oplus.aiunit.vision.q1n;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$c;", "<anonymous>", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$c;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateVideoPackExporter$exportMultiVideoSlotLayers$2", f = "TemplateVideoPackExporter.kt", i = {}, l = {469}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplateVideoPackExporter$exportMultiVideoSlotLayers$2 extends SuspendLambda implements Function1<Continuation<? super TemplateVideoPackExporter.SlotDepthExport>, Object> {
    final /* synthetic */ List<TemplateImageItem> $backplateItems;
    final /* synthetic */ ExportImageFormat $bgImageFormat;
    final /* synthetic */ Context $context;
    final /* synthetic */ List<TemplateImageItem> $imageItems;
    final /* synthetic */ d.SlotOverlayBundle $overlayBundle;
    final /* synthetic */ OverlayScene $overlayExportPolicy;
    final /* synthetic */ String $packRoot;
    final /* synthetic */ TemplateImageItem $referenceItem;
    final /* synthetic */ int $screenH;
    final /* synthetic */ int $screenW;
    final /* synthetic */ boolean $singleFrameExport;
    final /* synthetic */ String $templateTempDirPath;
    int label;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$c;", "<anonymous>", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$c;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateVideoPackExporter$exportMultiVideoSlotLayers$2$1", f = "TemplateVideoPackExporter.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {516}, m = "invokeSuspend", n = {"videoItems", "sdkLayout", "outputRoot", "timeRange", "videoTiming", "this_$iv", "name$iv", "$completion", "packSnapshot", "previewCoverExport", "dofEnabled", "$i$f$stageSuspend", "t0$iv", "$i$a$-stageSuspend-TemplateVideoPackExporter$exportMultiVideoSlotLayers$2$1$exportResult$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "Z$0", "I$0", "I$1", "J$0", "I$2"})
    @SourceDebugExtension({"SMAP\nTemplateVideoPackExporter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateVideoPackExporter.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$exportMultiVideoSlotLayers$2$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 VideoPackExportStageTimer.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/video/VideoPackExportStageTimer\n*L\n1#1,1959:1\n774#2:1960\n865#2,2:1961\n1869#2,2:1963\n1761#2,3:1965\n32#3,6:1968\n*S KotlinDebug\n*F\n+ 1 TemplateVideoPackExporter.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$exportMultiVideoSlotLayers$2$1\n*L\n470#1:1960\n470#1:1961,2\n474#1:1963,2\n498#1:1965,3\n514#1:1968,6\n*E\n"})
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateVideoPackExporter$exportMultiVideoSlotLayers$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super TemplateVideoPackExporter.SlotDepthExport>, Object> {
        final /* synthetic */ List<TemplateImageItem> $backplateItems;
        final /* synthetic */ ExportImageFormat $bgImageFormat;
        final /* synthetic */ Context $context;
        final /* synthetic */ List<TemplateImageItem> $imageItems;
        final /* synthetic */ d.SlotOverlayBundle $overlayBundle;
        final /* synthetic */ OverlayScene $overlayExportPolicy;
        final /* synthetic */ String $packRoot;
        final /* synthetic */ TemplateImageItem $referenceItem;
        final /* synthetic */ int $screenH;
        final /* synthetic */ int $screenW;
        final /* synthetic */ boolean $singleFrameExport;
        final /* synthetic */ String $templateTempDirPath;
        int I$0;
        int I$1;
        int I$2;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(List<TemplateImageItem> list, OverlayScene overlayScene, boolean z, String str, String str2, List<TemplateImageItem> list2, int i, int i2, TemplateImageItem templateImageItem, Context context, d.SlotOverlayBundle slotOverlayBundle, ExportImageFormat exportImageFormat, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$imageItems = list;
            this.$overlayExportPolicy = overlayScene;
            this.$singleFrameExport = z;
            this.$templateTempDirPath = str;
            this.$packRoot = str2;
            this.$backplateItems = list2;
            this.$screenW = i;
            this.$screenH = i2;
            this.$referenceItem = templateImageItem;
            this.$context = context;
            this.$overlayBundle = slotOverlayBundle;
            this.$bgImageFormat = exportImageFormat;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.$imageItems, this.$overlayExportPolicy, this.$singleFrameExport, this.$templateTempDirPath, this.$packRoot, this.$backplateItems, this.$screenW, this.$screenH, this.$referenceItem, this.$context, this.$overlayBundle, this.$bgImageFormat, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:57:0x01b2 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:58:0x01b3  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            List<TemplateImageItem> arrayList;
            PackDepthSplitLayout packDepthSplitLayoutD;
            String strF;
            int i;
            VideoPackExportStageTimer videoPackExportStageTimer;
            String str;
            long jCurrentTimeMillis;
            ExportTimeRange exportTimeRange;
            boolean z;
            boolean z2;
            Object objG;
            VideoPackExportStageTimer videoPackExportStageTimer2;
            VideoPackExportStageTimer videoPackExportStageTimer3;
            String str2;
            long j;
            Throwable th;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                List<TemplateImageItem> list = this.$imageItems;
                arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (((TemplateImageItem) obj2).isVideoSlot()) {
                        arrayList.add(obj2);
                    }
                }
                if (arrayList.isEmpty()) {
                    throw new IllegalStateException("multi video export requires at least one video slot");
                }
                String str3 = this.$templateTempDirPath;
                String str4 = this.$packRoot;
                for (TemplateImageItem templateImageItem : arrayList) {
                    String strL = m3n.a.l(templateImageItem.getSourceUri(), str3, str4);
                    if (strL == null || StringsKt.isBlank(strL)) {
                        throw new IllegalStateException("multi video export path missing widgetId=" + templateImageItem.getWidgetId());
                    }
                }
                boolean zG = TemplatePackExportOverlayBinder.a.g(this.$overlayExportPolicy);
                packDepthSplitLayoutD = zG ? b.a.d((TemplateImageItem) CollectionsKt.first(arrayList), true, this.$singleFrameExport, true) : PackDepthSplitLayout.DEPTH_OFF_OVERLAY_SPLIT;
                List<TemplateImageItem> list2 = this.$imageItems;
                if ((list2 instanceof Collection) && list2.isEmpty()) {
                    i = 0;
                    File fileP = q1n.a.P(this.$templateTempDirPath, "0");
                    TemplateVideoPackExporter templateVideoPackExporter = TemplateVideoPackExporter.a;
                    ExportTimeRange exportTimeRangeP = templateVideoPackExporter.p(this.$templateTempDirPath, this.$packRoot, arrayList);
                    videoPackExportStageTimer = new VideoPackExportStageTimer(0, "exportMultiVideoSlotLayers");
                    templateVideoPackExporter.U(fileP);
                    str = "multiStandaloneExport";
                    TemplateImageItem templateImageItem2 = this.$referenceItem;
                    Context context = this.$context;
                    List<TemplateImageItem> list3 = this.$imageItems;
                    List<TemplateImageItem> list4 = this.$backplateItems;
                    int i3 = this.$screenW;
                    int i4 = this.$screenH;
                    d.SlotOverlayBundle slotOverlayBundle = this.$overlayBundle;
                    OverlayScene overlayScene = this.$overlayExportPolicy;
                    boolean z3 = this.$singleFrameExport;
                    ExportImageFormat exportImageFormat = this.$bgImageFormat;
                    jCurrentTimeMillis = System.currentTimeMillis();
                    TemplatePackExportSnapshot templatePackExportSnapshotA = TemplatePackExportSnapshot.INSTANCE.a(templateImageItem2);
                    TemplateMultiStandaloneExport templateMultiStandaloneExport = TemplateMultiStandaloneExport.a;
                    TemplateMultiStandaloneExport.Params params = new TemplateMultiStandaloneExport.Params(context, list3, list4, templateImageItem2, i3, i4, fileP, exportTimeRangeP, templatePackExportSnapshotA, slotOverlayBundle, overlayScene, z3, exportImageFormat, false, 8192, null);
                    exportTimeRange = exportTimeRangeP;
                    this.L$0 = arrayList;
                    this.L$1 = packDepthSplitLayoutD;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(fileP);
                    this.L$3 = exportTimeRange;
                    this.L$4 = videoPackExportStageTimer;
                    this.L$5 = videoPackExportStageTimer;
                    this.L$6 = "multiStandaloneExport";
                    this.L$7 = SpillingKt.nullOutSpilledVariable(this);
                    this.L$8 = SpillingKt.nullOutSpilledVariable(templatePackExportSnapshotA);
                    this.Z$0 = zG;
                    this.I$0 = i;
                    z = false;
                    this.I$1 = 0;
                    this.J$0 = jCurrentTimeMillis;
                    this.I$2 = 0;
                    z2 = true;
                    this.label = 1;
                    objG = templateMultiStandaloneExport.g(params, this);
                    if (objG != coroutine_suspended) {
                    }
                } else {
                    for (TemplateImageItem templateImageItem3 : list2) {
                        if (templateImageItem3.isVideoSlot() && templateImageItem3.getDofEnabled() && (strF = m3n.a.f(templateImageItem3)) != null && !StringsKt.isBlank(strF)) {
                            i = 1;
                            break;
                        }
                    }
                    i = 0;
                    File fileP2 = q1n.a.P(this.$templateTempDirPath, "0");
                    TemplateVideoPackExporter templateVideoPackExporter2 = TemplateVideoPackExporter.a;
                    ExportTimeRange exportTimeRangeP2 = templateVideoPackExporter2.p(this.$templateTempDirPath, this.$packRoot, arrayList);
                    videoPackExportStageTimer = new VideoPackExportStageTimer(0, "exportMultiVideoSlotLayers");
                    templateVideoPackExporter2.U(fileP2);
                    str = "multiStandaloneExport";
                    TemplateImageItem templateImageItem22 = this.$referenceItem;
                    Context context2 = this.$context;
                    List<TemplateImageItem> list32 = this.$imageItems;
                    List<TemplateImageItem> list42 = this.$backplateItems;
                    int i32 = this.$screenW;
                    int i42 = this.$screenH;
                    d.SlotOverlayBundle slotOverlayBundle2 = this.$overlayBundle;
                    OverlayScene overlayScene2 = this.$overlayExportPolicy;
                    boolean z32 = this.$singleFrameExport;
                    ExportImageFormat exportImageFormat2 = this.$bgImageFormat;
                    jCurrentTimeMillis = System.currentTimeMillis();
                    try {
                        TemplatePackExportSnapshot templatePackExportSnapshotA2 = TemplatePackExportSnapshot.INSTANCE.a(templateImageItem22);
                        TemplateMultiStandaloneExport templateMultiStandaloneExport2 = TemplateMultiStandaloneExport.a;
                        TemplateMultiStandaloneExport.Params params2 = new TemplateMultiStandaloneExport.Params(context2, list32, list42, templateImageItem22, i32, i42, fileP2, exportTimeRangeP2, templatePackExportSnapshotA2, slotOverlayBundle2, overlayScene2, z32, exportImageFormat2, false, 8192, null);
                        exportTimeRange = exportTimeRangeP2;
                        this.L$0 = arrayList;
                        this.L$1 = packDepthSplitLayoutD;
                        this.L$2 = SpillingKt.nullOutSpilledVariable(fileP2);
                        this.L$3 = exportTimeRange;
                        this.L$4 = videoPackExportStageTimer;
                        this.L$5 = videoPackExportStageTimer;
                        this.L$6 = "multiStandaloneExport";
                        this.L$7 = SpillingKt.nullOutSpilledVariable(this);
                        this.L$8 = SpillingKt.nullOutSpilledVariable(templatePackExportSnapshotA2);
                        this.Z$0 = zG;
                        this.I$0 = i;
                        z = false;
                        this.I$1 = 0;
                        this.J$0 = jCurrentTimeMillis;
                        this.I$2 = 0;
                        z2 = true;
                        this.label = 1;
                        objG = templateMultiStandaloneExport2.g(params2, this);
                        if (objG != coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        videoPackExportStageTimer2 = videoPackExportStageTimer;
                    } catch (Throwable th2) {
                        th = th2;
                        j = jCurrentTimeMillis;
                        str2 = str;
                        videoPackExportStageTimer3 = videoPackExportStageTimer;
                        videoPackExportStageTimer3.d(str2, System.currentTimeMillis() - j);
                        throw th;
                    }
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = this.J$0;
                i = this.I$0;
                str2 = (String) this.L$6;
                videoPackExportStageTimer3 = (VideoPackExportStageTimer) this.L$5;
                VideoPackExportStageTimer videoPackExportStageTimer4 = (VideoPackExportStageTimer) this.L$4;
                exportTimeRange = (ExportTimeRange) this.L$3;
                packDepthSplitLayoutD = (PackDepthSplitLayout) this.L$1;
                arrayList = (List) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    z2 = true;
                    objG = obj;
                    z = false;
                    jCurrentTimeMillis = j;
                    videoPackExportStageTimer2 = videoPackExportStageTimer4;
                    videoPackExportStageTimer = videoPackExportStageTimer3;
                    str = str2;
                } catch (Throwable th3) {
                    th = th3;
                    videoPackExportStageTimer3.d(str2, System.currentTimeMillis() - j);
                    throw th;
                }
            }
            ExportTimeRange exportTimeRange2 = exportTimeRange;
            PackDepthSplitLayout packDepthSplitLayout = packDepthSplitLayoutD;
            TemplateMultiStandaloneExport.Result result = (TemplateMultiStandaloneExport.Result) objG;
            TemplateVideoPackExporter.ExportPhaseResult exportPhaseResult = new TemplateVideoPackExporter.ExportPhaseResult(result.getBgDir(), result.getPortraitDir(), "standalone-multi-segments", 0, 0, false, result.b());
            videoPackExportStageTimer.d(str, System.currentTimeMillis() - jCurrentTimeMillis);
            String source = exportPhaseResult.getSource();
            int size = this.$imageItems.size();
            int size2 = arrayList.size();
            int size3 = this.$backplateItems.size();
            boolean z4 = this.$singleFrameExport;
            boolean z5 = i != 0 ? z2 : z;
            int i5 = this.$screenW;
            int i6 = this.$screenH;
            TemplateVideoPackExporter templateVideoPackExporter3 = TemplateVideoPackExporter.a;
            int i7 = i;
            hnp.d("TemplateVideoPackExporter", "exportMultiVideoSlotLayers source=" + source + " slots=" + size + " video=" + size2 + " backplate=" + size3 + " sdkLayout=" + packDepthSplitLayout + " singleFrame=" + z4 + " dof=" + z5 + " exportSize=" + i5 + "x" + i6 + " " + TemplateVideoPackExporter.E(templateVideoPackExporter3, packDepthSplitLayout, exportPhaseResult.getBgDir(), exportPhaseResult.getPortraitDir(), null, 8, null));
            TemplateVideoPackExporter.SlotDepthExport slotDepthExport = new TemplateVideoPackExporter.SlotDepthExport(exportPhaseResult.getBgDir(), exportPhaseResult.getPortraitDir(), null, packDepthSplitLayout, exportTimeRange2, exportPhaseResult.getSource(), true, i7 != 0, exportPhaseResult.getRetryCount(), exportPhaseResult.getSessionRecreateCount(), exportPhaseResult.b(), 4, null);
            boolean z6 = this.$singleFrameExport;
            videoPackExportStageTimer2.b("source=" + exportPhaseResult.getSource() + " videoSlots=" + arrayList.size() + " bgFrames=" + templateVideoPackExporter3.T(exportPhaseResult.getBgDir()).size() + " portraitFrames=" + templateVideoPackExporter3.T(exportPhaseResult.getPortraitDir()).size() + " fps=" + exportTimeRange2.getFps() + " singleFrame=" + z6);
            return slotDepthExport;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super TemplateVideoPackExporter.SlotDepthExport> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateVideoPackExporter$exportMultiVideoSlotLayers$2(List<TemplateImageItem> list, OverlayScene overlayScene, boolean z, String str, String str2, List<TemplateImageItem> list2, int i, int i2, TemplateImageItem templateImageItem, Context context, d.SlotOverlayBundle slotOverlayBundle, ExportImageFormat exportImageFormat, Continuation<? super TemplateVideoPackExporter$exportMultiVideoSlotLayers$2> continuation) {
        super(1, continuation);
        this.$imageItems = list;
        this.$overlayExportPolicy = overlayScene;
        this.$singleFrameExport = z;
        this.$templateTempDirPath = str;
        this.$packRoot = str2;
        this.$backplateItems = list2;
        this.$screenW = i;
        this.$screenH = i2;
        this.$referenceItem = templateImageItem;
        this.$context = context;
        this.$overlayBundle = slotOverlayBundle;
        this.$bgImageFormat = exportImageFormat;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new TemplateVideoPackExporter$exportMultiVideoSlotLayers$2(this.$imageItems, this.$overlayExportPolicy, this.$singleFrameExport, this.$templateTempDirPath, this.$packRoot, this.$backplateItems, this.$screenW, this.$screenH, this.$referenceItem, this.$context, this.$overlayBundle, this.$bgImageFormat, continuation);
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
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$imageItems, this.$overlayExportPolicy, this.$singleFrameExport, this.$templateTempDirPath, this.$packRoot, this.$backplateItems, this.$screenW, this.$screenH, this.$referenceItem, this.$context, this.$overlayBundle, this.$bgImageFormat, null);
        this.label = 1;
        Object objA = slotExportDispatcher.a(0, anonymousClass1, this);
        return objA == coroutine_suspended ? coroutine_suspended : objA;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super TemplateVideoPackExporter.SlotDepthExport> continuation) {
        return ((TemplateVideoPackExporter$exportMultiVideoSlotLayers$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
