package com.heytap.health.watchface.business.creation.category.template.engine.apply;

import android.content.Context;
import com.heytap.health.video.model.ExportImageFormat;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateVideoPackExporter;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.d;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.overlay.OverlayScene;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.video.VideoPackExportStageTimer;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.ExportTimeRange;
import com.oplus.aiunit.vision.g3n;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.kym;
import com.oplus.aiunit.vision.m3n;
import com.oplus.aiunit.vision.q1n;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$c;", "<anonymous>", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$c;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateVideoPackExporter$exportSlotLayers$2", f = "TemplateVideoPackExporter.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {282, 315}, m = "invokeSuspend", n = {"itemPackLayout", "sdkLayout", "videoPath", "timeRange", "slotKey", "outputRoot", "isVideo", "dofEnabled", "previewCoverExport", "effectiveVideoDof", "slotDofEnabled", "itemPackLayout", "sdkLayout", "videoPath", "timeRange", "slotKey", "outputRoot", "videoTiming", "this_$iv", "name$iv", "$completion", "isVideo", "dofEnabled", "previewCoverExport", "effectiveVideoDof", "slotDofEnabled", "$i$f$stageSuspend", "t0$iv", "$i$a$-stageSuspend-TemplateVideoPackExporter$exportSlotLayers$2$exportResult$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "Z$1", "Z$2", "Z$3", "Z$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "Z$0", "Z$1", "Z$2", "Z$3", "Z$4", "I$0", "J$0", "I$1"})
@SourceDebugExtension({"SMAP\nTemplateVideoPackExporter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateVideoPackExporter.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$exportSlotLayers$2\n+ 2 VideoPackExportStageTimer.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/video/VideoPackExportStageTimer\n*L\n1#1,1959:1\n32#2,6:1960\n23#2,6:1966\n*S KotlinDebug\n*F\n+ 1 TemplateVideoPackExporter.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$exportSlotLayers$2\n*L\n314#1:1960,6\n335#1:1966,6\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateVideoPackExporter$exportSlotLayers$2 extends SuspendLambda implements Function1<Continuation<? super TemplateVideoPackExporter.SlotDepthExport>, Object> {
    final /* synthetic */ ExportImageFormat $bgImageFormat;
    final /* synthetic */ Context $context;
    final /* synthetic */ boolean $isLinkage;
    final /* synthetic */ TemplateImageItem $item;
    final /* synthetic */ d.SlotOverlayBundle $overlayBundle;
    final /* synthetic */ OverlayScene $overlayExportPolicy;
    final /* synthetic */ kym $packEditorProvider;
    final /* synthetic */ String $packRoot;
    final /* synthetic */ int $screenH;
    final /* synthetic */ int $screenW;
    final /* synthetic */ boolean $singleFrameExport;
    final /* synthetic */ int $slotIndex;
    final /* synthetic */ String $templateRootDirPath;
    final /* synthetic */ String $templateTempDirPath;
    int I$0;
    int I$1;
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
    Object L$9;
    boolean Z$0;
    boolean Z$1;
    boolean Z$2;
    boolean Z$3;
    boolean Z$4;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateVideoPackExporter$exportSlotLayers$2(TemplateImageItem templateImageItem, OverlayScene overlayScene, boolean z, String str, String str2, int i, String str3, Context context, int i2, int i3, d.SlotOverlayBundle slotOverlayBundle, boolean z2, kym kymVar, ExportImageFormat exportImageFormat, Continuation<? super TemplateVideoPackExporter$exportSlotLayers$2> continuation) {
        super(1, continuation);
        this.$item = templateImageItem;
        this.$overlayExportPolicy = overlayScene;
        this.$singleFrameExport = z;
        this.$templateTempDirPath = str;
        this.$packRoot = str2;
        this.$slotIndex = i;
        this.$templateRootDirPath = str3;
        this.$context = context;
        this.$screenW = i2;
        this.$screenH = i3;
        this.$overlayBundle = slotOverlayBundle;
        this.$isLinkage = z2;
        this.$packEditorProvider = kymVar;
        this.$bgImageFormat = exportImageFormat;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new TemplateVideoPackExporter$exportSlotLayers$2(this.$item, this.$overlayExportPolicy, this.$singleFrameExport, this.$templateTempDirPath, this.$packRoot, this.$slotIndex, this.$templateRootDirPath, this.$context, this.$screenW, this.$screenH, this.$overlayBundle, this.$isLinkage, this.$packEditorProvider, this.$bgImageFormat, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        String str;
        String str2;
        PackDepthSplitLayout packDepthSplitLayoutD;
        String str3;
        String str4;
        String strL;
        String str5;
        String str6;
        String str7;
        String str8;
        ExportTimeRange exportTimeRangeQ;
        String str9;
        String str10;
        String str11;
        long j;
        VideoPackExportStageTimer videoPackExportStageTimer;
        String str12;
        String str13;
        long j2;
        TemplateVideoPackExporter templateVideoPackExporter;
        int i;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        String str20;
        Object objD0;
        boolean z;
        ExportTimeRange exportTimeRange;
        VideoPackExportStageTimer videoPackExportStageTimer2;
        boolean z2;
        String str21;
        boolean z3;
        PackDepthSplitLayout packDepthSplitLayout;
        PackDepthSplitLayout packDepthSplitLayout2;
        String str22;
        int i2;
        String str23;
        String str24;
        boolean z4;
        Object objN;
        PackDepthSplitLayout packDepthSplitLayout3;
        PackDepthSplitLayout packDepthSplitLayout4;
        boolean z5;
        long jCurrentTimeMillis;
        TemplateVideoPackExporter$exportSlotLayers$2 templateVideoPackExporter$exportSlotLayers$2 = this;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = templateVideoPackExporter$exportSlotLayers$2.label;
        if (i3 != 0) {
            if (i3 == 1) {
                boolean z6 = templateVideoPackExporter$exportSlotLayers$2.Z$1;
                PackDepthSplitLayout packDepthSplitLayout5 = (PackDepthSplitLayout) templateVideoPackExporter$exportSlotLayers$2.L$1;
                packDepthSplitLayout4 = (PackDepthSplitLayout) templateVideoPackExporter$exportSlotLayers$2.L$0;
                ResultKt.throwOnFailure(obj);
                str = "x";
                str2 = " exportSize=";
                str3 = " sdkMaskExport=";
                str4 = " sdkLayout=";
                str5 = " itemPackLayout=";
                str6 = " slot=";
                str8 = "exportSlotLayers source=";
                str24 = "TemplateVideoPackExporter";
                packDepthSplitLayout3 = packDepthSplitLayout5;
                str23 = " ";
                str22 = " frameDirBg=";
                z4 = false;
                i2 = 2;
                z5 = z6;
                objN = obj;
                TemplateVideoPackExporter.SlotDepthExport slotDepthExport = (TemplateVideoPackExporter.SlotDepthExport) objN;
                String exportSource = slotDepthExport.getExportSource();
                int i4 = templateVideoPackExporter$exportSlotLayers$2.$slotIndex;
                b bVar = b.a;
                hnp.d(str24, str8 + exportSource + str6 + i4 + str5 + packDepthSplitLayout4 + str4 + packDepthSplitLayout3 + str3 + b.t(bVar, templateVideoPackExporter$exportSlotLayers$2.$item, z4, i2, null) + " video=false dof=" + z5 + str2 + templateVideoPackExporter$exportSlotLayers$2.$screenW + str + templateVideoPackExporter$exportSlotLayers$2.$screenH + str22 + bVar.b(TemplateVideoPackExporter.PackLayer.BACKGROUND, packDepthSplitLayout3, templateVideoPackExporter$exportSlotLayers$2.$item) + str23 + TemplateVideoPackExporter.E(TemplateVideoPackExporter.a, packDepthSplitLayout3, slotDepthExport.getBgDir(), slotDepthExport.getPortraitDir(), null, 8, null));
                return slotDepthExport;
            }
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j2 = templateVideoPackExporter$exportSlotLayers$2.J$0;
            boolean z7 = templateVideoPackExporter$exportSlotLayers$2.Z$4;
            boolean z8 = templateVideoPackExporter$exportSlotLayers$2.Z$1;
            boolean z9 = templateVideoPackExporter$exportSlotLayers$2.Z$0;
            String str25 = (String) templateVideoPackExporter$exportSlotLayers$2.L$8;
            VideoPackExportStageTimer videoPackExportStageTimer3 = (VideoPackExportStageTimer) templateVideoPackExporter$exportSlotLayers$2.L$7;
            VideoPackExportStageTimer videoPackExportStageTimer4 = (VideoPackExportStageTimer) templateVideoPackExporter$exportSlotLayers$2.L$6;
            ExportTimeRange exportTimeRange2 = (ExportTimeRange) templateVideoPackExporter$exportSlotLayers$2.L$3;
            PackDepthSplitLayout packDepthSplitLayout6 = (PackDepthSplitLayout) templateVideoPackExporter$exportSlotLayers$2.L$1;
            PackDepthSplitLayout packDepthSplitLayout7 = (PackDepthSplitLayout) templateVideoPackExporter$exportSlotLayers$2.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                packDepthSplitLayout2 = packDepthSplitLayout7;
                packDepthSplitLayout = packDepthSplitLayout6;
                str16 = " sdkMaskExport=";
                str17 = " sdkLayout=";
                str11 = " itemPackLayout=";
                str14 = " slot=";
                str10 = "exportSlotLayers source=";
                str15 = "TemplateVideoPackExporter";
                z2 = z9;
                z = z7;
                z3 = z8;
                str21 = str25;
                videoPackExportStageTimer2 = videoPackExportStageTimer3;
                exportTimeRange = exportTimeRange2;
                str19 = "x";
                str18 = " exportSize=";
                str9 = " ";
                str20 = " frameDirBg=";
                videoPackExportStageTimer = videoPackExportStageTimer4;
                i = 2;
                objD0 = obj;
                videoPackExportStageTimer2.d(str21, System.currentTimeMillis() - j2);
                TemplateVideoPackExporter.ExportPhaseResult exportPhaseResult = (TemplateVideoPackExporter.ExportPhaseResult) objD0;
                File bgDir = exportPhaseResult.getBgDir();
                File portraitDir = exportPhaseResult.getPortraitDir();
                TemplateImageItem templateImageItem = templateVideoPackExporter$exportSlotLayers$2.$item;
                jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    TemplateVideoPackExporter templateVideoPackExporter2 = TemplateVideoPackExporter.a;
                    PackDepthSplitLayout packDepthSplitLayoutW = templateVideoPackExporter2.W(templateImageItem, packDepthSplitLayout, bgDir, portraitDir);
                    videoPackExportStageTimer.d("resolveLayout", System.currentTimeMillis() - jCurrentTimeMillis);
                    String source = exportPhaseResult.getSource();
                    hnp.d(str15, str10 + source + str14 + templateVideoPackExporter$exportSlotLayers$2.$slotIndex + str11 + packDepthSplitLayout2 + str17 + packDepthSplitLayoutW + str16 + b.t(b.a, templateVideoPackExporter$exportSlotLayers$2.$item, false, i, null) + " retryCount=" + exportPhaseResult.getRetryCount() + " sessionRecreateCount=" + exportPhaseResult.getSessionRecreateCount() + " video=true dof=" + z3 + str18 + templateVideoPackExporter$exportSlotLayers$2.$screenW + str19 + templateVideoPackExporter$exportSlotLayers$2.$screenH + str20 + templateVideoPackExporter2.V(packDepthSplitLayoutW, templateVideoPackExporter$exportSlotLayers$2.$item, exportPhaseResult.b()) + str9 + templateVideoPackExporter2.D(packDepthSplitLayoutW, bgDir, portraitDir, exportPhaseResult.b()));
                    TemplateVideoPackExporter.SlotDepthExport slotDepthExport2 = new TemplateVideoPackExporter.SlotDepthExport(bgDir, portraitDir, null, packDepthSplitLayoutW, exportTimeRange, source, z2, z, exportPhaseResult.getRetryCount(), exportPhaseResult.getSessionRecreateCount(), exportPhaseResult.b(), 4, null);
                    int retryCount = exportPhaseResult.getRetryCount();
                    int size = templateVideoPackExporter2.T(bgDir).size();
                    int size2 = templateVideoPackExporter2.T(portraitDir).size();
                    int fps = exportTimeRange.getFps();
                    StringBuilder sb = new StringBuilder();
                    sb.append("source=");
                    sb.append(source);
                    sb.append(" retry=");
                    sb.append(retryCount);
                    sb.append(" bgFrames=");
                    sb.append(size);
                    sb.append(" portraitFrames=");
                    sb.append(size2);
                    sb.append(" fps=");
                    sb.append(fps);
                    sb.append(" dof=");
                    sb.append(z);
                    videoPackExportStageTimer.b(sb.toString());
                    return slotDepthExport2;
                } catch (Throwable th) {
                    videoPackExportStageTimer.d("resolveLayout", System.currentTimeMillis() - jCurrentTimeMillis);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                str13 = str25;
                videoPackExportStageTimer = videoPackExportStageTimer3;
                videoPackExportStageTimer.d(str13, System.currentTimeMillis() - j2);
                throw th;
            }
        }
        ResultKt.throwOnFailure(obj);
        boolean zIsVideoSlot = templateVideoPackExporter$exportSlotLayers$2.$item.isVideoSlot();
        boolean dofEnabled = templateVideoPackExporter$exportSlotLayers$2.$item.getDofEnabled();
        boolean zG = TemplatePackExportOverlayBinder.a.g(templateVideoPackExporter$exportSlotLayers$2.$overlayExportPolicy);
        if (!zIsVideoSlot || templateVideoPackExporter$exportSlotLayers$2.$item.getDofEnabled()) {
            str = "x";
            str2 = " exportSize=";
            packDepthSplitLayoutD = b.a.d(templateVideoPackExporter$exportSlotLayers$2.$item, zIsVideoSlot, templateVideoPackExporter$exportSlotLayers$2.$singleFrameExport && zG, zG);
        } else {
            packDepthSplitLayoutD = PackDepthSplitLayout.DEPTH_OFF_OVERLAY_SPLIT;
            str = "x";
            str2 = " exportSize=";
        }
        if (zIsVideoSlot) {
            str3 = " sdkMaskExport=";
            str4 = " sdkLayout=";
            strL = m3n.a.l(templateVideoPackExporter$exportSlotLayers$2.$item.getSourceUri(), templateVideoPackExporter$exportSlotLayers$2.$templateTempDirPath, templateVideoPackExporter$exportSlotLayers$2.$packRoot);
        } else {
            str3 = " sdkMaskExport=";
            str4 = " sdkLayout=";
            strL = null;
        }
        if (zIsVideoSlot && strL == null) {
            throw new IllegalStateException("slot=" + templateVideoPackExporter$exportSlotLayers$2.$slotIndex + " video path missing");
        }
        g3n g3nVar = g3n.a;
        str5 = " itemPackLayout=";
        boolean zA = g3nVar.a(templateVideoPackExporter$exportSlotLayers$2.$item, null, null);
        str6 = " slot=";
        if (zIsVideoSlot && g3nVar.f(templateVideoPackExporter$exportSlotLayers$2.$item, null, null) && !zA) {
            throw new IllegalStateException("slot=" + templateVideoPackExporter$exportSlotLayers$2.$slotIndex + " portrait split missing with dof enabled");
        }
        boolean z10 = zIsVideoSlot ? zA : dofEnabled;
        if (zIsVideoSlot) {
            str7 = "TemplateVideoPackExporter";
            str8 = "exportSlotLayers source=";
        } else {
            str7 = "TemplateVideoPackExporter";
            str8 = "exportSlotLayers source=";
            if (m3n.a.d(templateVideoPackExporter$exportSlotLayers$2.$item, templateVideoPackExporter$exportSlotLayers$2.$packRoot, templateVideoPackExporter$exportSlotLayers$2.$templateRootDirPath) == null) {
                throw new IllegalStateException("slot=" + templateVideoPackExporter$exportSlotLayers$2.$slotIndex + " static origin missing");
            }
        }
        if (!zIsVideoSlot || strL == null || StringsKt.isBlank(strL)) {
            exportTimeRangeQ = TemplateVideoPackExporter.STATIC_TIME_RANGE;
        } else {
            TemplateVideoPackExporter templateVideoPackExporter3 = TemplateVideoPackExporter.a;
            Intrinsics.checkNotNull(strL);
            exportTimeRangeQ = templateVideoPackExporter3.q(strL);
        }
        q1n q1nVar = q1n.a;
        String strC = q1nVar.C(templateVideoPackExporter$exportSlotLayers$2.$item, templateVideoPackExporter$exportSlotLayers$2.$slotIndex);
        File fileP = zIsVideoSlot ? q1nVar.P(templateVideoPackExporter$exportSlotLayers$2.$templateTempDirPath, strC) : q1nVar.M(templateVideoPackExporter$exportSlotLayers$2.$templateTempDirPath, strC);
        if (!zIsVideoSlot) {
            TemplateVideoPackExporter templateVideoPackExporter4 = TemplateVideoPackExporter.a;
            templateVideoPackExporter4.U(fileP);
            String str26 = strL;
            Context context = templateVideoPackExporter$exportSlotLayers$2.$context;
            ExportTimeRange exportTimeRange3 = exportTimeRangeQ;
            TemplateImageItem templateImageItem2 = templateVideoPackExporter$exportSlotLayers$2.$item;
            int i5 = templateVideoPackExporter$exportSlotLayers$2.$slotIndex;
            int i6 = templateVideoPackExporter$exportSlotLayers$2.$screenW;
            int i7 = templateVideoPackExporter$exportSlotLayers$2.$screenH;
            d.SlotOverlayBundle slotOverlayBundle = templateVideoPackExporter$exportSlotLayers$2.$overlayBundle;
            String str27 = templateVideoPackExporter$exportSlotLayers$2.$templateTempDirPath;
            String str28 = templateVideoPackExporter$exportSlotLayers$2.$packRoot;
            boolean z11 = templateVideoPackExporter$exportSlotLayers$2.$isLinkage;
            templateVideoPackExporter$exportSlotLayers$2.L$0 = packDepthSplitLayoutD;
            templateVideoPackExporter$exportSlotLayers$2.L$1 = packDepthSplitLayoutD;
            templateVideoPackExporter$exportSlotLayers$2.L$2 = SpillingKt.nullOutSpilledVariable(str26);
            templateVideoPackExporter$exportSlotLayers$2.L$3 = SpillingKt.nullOutSpilledVariable(exportTimeRange3);
            templateVideoPackExporter$exportSlotLayers$2.L$4 = SpillingKt.nullOutSpilledVariable(strC);
            templateVideoPackExporter$exportSlotLayers$2.L$5 = SpillingKt.nullOutSpilledVariable(fileP);
            templateVideoPackExporter$exportSlotLayers$2.Z$0 = zIsVideoSlot;
            templateVideoPackExporter$exportSlotLayers$2.Z$1 = dofEnabled;
            templateVideoPackExporter$exportSlotLayers$2.Z$2 = zG;
            templateVideoPackExporter$exportSlotLayers$2.Z$3 = zA;
            templateVideoPackExporter$exportSlotLayers$2.Z$4 = z10;
            templateVideoPackExporter$exportSlotLayers$2.label = 1;
            str22 = " frameDirBg=";
            i2 = 2;
            PackDepthSplitLayout packDepthSplitLayout8 = packDepthSplitLayoutD;
            str23 = " ";
            str24 = str7;
            z4 = false;
            objN = templateVideoPackExporter4.N(context, templateImageItem2, i5, i6, i7, packDepthSplitLayout8, fileP, slotOverlayBundle, str27, str28, z11, templateVideoPackExporter$exportSlotLayers$2);
            if (objN == coroutine_suspended) {
                return coroutine_suspended;
            }
            packDepthSplitLayout3 = packDepthSplitLayout8;
            packDepthSplitLayout4 = packDepthSplitLayout3;
            z5 = dofEnabled;
            TemplateVideoPackExporter.SlotDepthExport slotDepthExport3 = (TemplateVideoPackExporter.SlotDepthExport) objN;
            String exportSource2 = slotDepthExport3.getExportSource();
            int i42 = templateVideoPackExporter$exportSlotLayers$2.$slotIndex;
            b bVar2 = b.a;
            hnp.d(str24, str8 + exportSource2 + str6 + i42 + str5 + packDepthSplitLayout4 + str4 + packDepthSplitLayout3 + str3 + b.t(bVar2, templateVideoPackExporter$exportSlotLayers$2.$item, z4, i2, null) + " video=false dof=" + z5 + str2 + templateVideoPackExporter$exportSlotLayers$2.$screenW + str + templateVideoPackExporter$exportSlotLayers$2.$screenH + str22 + bVar2.b(TemplateVideoPackExporter.PackLayer.BACKGROUND, packDepthSplitLayout3, templateVideoPackExporter$exportSlotLayers$2.$item) + str23 + TemplateVideoPackExporter.E(TemplateVideoPackExporter.a, packDepthSplitLayout3, slotDepthExport3.getBgDir(), slotDepthExport3.getPortraitDir(), null, 8, null));
            return slotDepthExport3;
        }
        String str29 = strL;
        ExportTimeRange exportTimeRange4 = exportTimeRangeQ;
        PackDepthSplitLayout packDepthSplitLayout9 = packDepthSplitLayoutD;
        str9 = " ";
        String str30 = str3;
        VideoPackExportStageTimer videoPackExportStageTimer5 = new VideoPackExportStageTimer(templateVideoPackExporter$exportSlotLayers$2.$slotIndex, "exportSlotLayers");
        Context context2 = templateVideoPackExporter$exportSlotLayers$2.$context;
        TemplateImageItem templateImageItem3 = templateVideoPackExporter$exportSlotLayers$2.$item;
        int i8 = templateVideoPackExporter$exportSlotLayers$2.$slotIndex;
        int i9 = templateVideoPackExporter$exportSlotLayers$2.$screenW;
        str10 = str8;
        int i10 = templateVideoPackExporter$exportSlotLayers$2.$screenH;
        str11 = str5;
        kym kymVar = templateVideoPackExporter$exportSlotLayers$2.$packEditorProvider;
        d.SlotOverlayBundle slotOverlayBundle2 = templateVideoPackExporter$exportSlotLayers$2.$overlayBundle;
        boolean z12 = templateVideoPackExporter$exportSlotLayers$2.$singleFrameExport;
        OverlayScene overlayScene = templateVideoPackExporter$exportSlotLayers$2.$overlayExportPolicy;
        ExportImageFormat exportImageFormat = templateVideoPackExporter$exportSlotLayers$2.$bgImageFormat;
        boolean z13 = templateVideoPackExporter$exportSlotLayers$2.$isLinkage;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        try {
            templateVideoPackExporter = TemplateVideoPackExporter.a;
            templateVideoPackExporter$exportSlotLayers$2.L$0 = packDepthSplitLayout9;
            templateVideoPackExporter$exportSlotLayers$2.L$1 = packDepthSplitLayout9;
            templateVideoPackExporter$exportSlotLayers$2.L$2 = SpillingKt.nullOutSpilledVariable(str29);
            templateVideoPackExporter$exportSlotLayers$2.L$3 = exportTimeRange4;
            templateVideoPackExporter$exportSlotLayers$2.L$4 = SpillingKt.nullOutSpilledVariable(strC);
            templateVideoPackExporter$exportSlotLayers$2.L$5 = SpillingKt.nullOutSpilledVariable(fileP);
            templateVideoPackExporter$exportSlotLayers$2.L$6 = videoPackExportStageTimer5;
            templateVideoPackExporter$exportSlotLayers$2.L$7 = videoPackExportStageTimer5;
            templateVideoPackExporter$exportSlotLayers$2.L$8 = "exportSession";
            templateVideoPackExporter$exportSlotLayers$2.L$9 = SpillingKt.nullOutSpilledVariable(templateVideoPackExporter$exportSlotLayers$2);
            templateVideoPackExporter$exportSlotLayers$2.Z$0 = zIsVideoSlot;
            templateVideoPackExporter$exportSlotLayers$2.Z$1 = dofEnabled;
            templateVideoPackExporter$exportSlotLayers$2.Z$2 = zG;
            templateVideoPackExporter$exportSlotLayers$2.Z$3 = zA;
            templateVideoPackExporter$exportSlotLayers$2.Z$4 = z10;
            templateVideoPackExporter$exportSlotLayers$2.I$0 = 0;
            templateVideoPackExporter$exportSlotLayers$2.J$0 = jCurrentTimeMillis2;
            templateVideoPackExporter$exportSlotLayers$2.I$1 = 0;
            templateVideoPackExporter$exportSlotLayers$2.label = 2;
            i = 2;
            str14 = str6;
            str15 = str7;
            str12 = "exportSession";
            str16 = str30;
            str17 = str4;
            videoPackExportStageTimer = videoPackExportStageTimer5;
            str18 = str2;
            j = jCurrentTimeMillis2;
            str19 = str;
            str20 = " frameDirBg=";
        } catch (Throwable th3) {
            th = th3;
            j = jCurrentTimeMillis2;
            videoPackExportStageTimer = videoPackExportStageTimer5;
            str12 = "exportSession";
        }
        try {
            objD0 = templateVideoPackExporter.d0(context2, templateImageItem3, i8, i9, i10, z10, fileP, exportTimeRange4, kymVar, slotOverlayBundle2, z12, overlayScene, videoPackExportStageTimer, exportImageFormat, z13, templateVideoPackExporter$exportSlotLayers$2);
            templateVideoPackExporter$exportSlotLayers$2 = templateVideoPackExporter$exportSlotLayers$2;
            if (objD0 == coroutine_suspended) {
                return coroutine_suspended;
            }
            z = z10;
            exportTimeRange = exportTimeRange4;
            videoPackExportStageTimer2 = videoPackExportStageTimer;
            z2 = zIsVideoSlot;
            str21 = str12;
            j2 = j;
            z3 = dofEnabled;
            packDepthSplitLayout = packDepthSplitLayout9;
            packDepthSplitLayout2 = packDepthSplitLayout;
            videoPackExportStageTimer2.d(str21, System.currentTimeMillis() - j2);
            TemplateVideoPackExporter.ExportPhaseResult exportPhaseResult2 = (TemplateVideoPackExporter.ExportPhaseResult) objD0;
            File bgDir2 = exportPhaseResult2.getBgDir();
            File portraitDir2 = exportPhaseResult2.getPortraitDir();
            TemplateImageItem templateImageItem4 = templateVideoPackExporter$exportSlotLayers$2.$item;
            jCurrentTimeMillis = System.currentTimeMillis();
            TemplateVideoPackExporter templateVideoPackExporter22 = TemplateVideoPackExporter.a;
            PackDepthSplitLayout packDepthSplitLayoutW2 = templateVideoPackExporter22.W(templateImageItem4, packDepthSplitLayout, bgDir2, portraitDir2);
            videoPackExportStageTimer.d("resolveLayout", System.currentTimeMillis() - jCurrentTimeMillis);
            String source2 = exportPhaseResult2.getSource();
            hnp.d(str15, str10 + source2 + str14 + templateVideoPackExporter$exportSlotLayers$2.$slotIndex + str11 + packDepthSplitLayout2 + str17 + packDepthSplitLayoutW2 + str16 + b.t(b.a, templateVideoPackExporter$exportSlotLayers$2.$item, false, i, null) + " retryCount=" + exportPhaseResult2.getRetryCount() + " sessionRecreateCount=" + exportPhaseResult2.getSessionRecreateCount() + " video=true dof=" + z3 + str18 + templateVideoPackExporter$exportSlotLayers$2.$screenW + str19 + templateVideoPackExporter$exportSlotLayers$2.$screenH + str20 + templateVideoPackExporter22.V(packDepthSplitLayoutW2, templateVideoPackExporter$exportSlotLayers$2.$item, exportPhaseResult2.b()) + str9 + templateVideoPackExporter22.D(packDepthSplitLayoutW2, bgDir2, portraitDir2, exportPhaseResult2.b()));
            TemplateVideoPackExporter.SlotDepthExport slotDepthExport22 = new TemplateVideoPackExporter.SlotDepthExport(bgDir2, portraitDir2, null, packDepthSplitLayoutW2, exportTimeRange, source2, z2, z, exportPhaseResult2.getRetryCount(), exportPhaseResult2.getSessionRecreateCount(), exportPhaseResult2.b(), 4, null);
            int retryCount2 = exportPhaseResult2.getRetryCount();
            int size3 = templateVideoPackExporter22.T(bgDir2).size();
            int size22 = templateVideoPackExporter22.T(portraitDir2).size();
            int fps2 = exportTimeRange.getFps();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("source=");
            sb2.append(source2);
            sb2.append(" retry=");
            sb2.append(retryCount2);
            sb2.append(" bgFrames=");
            sb2.append(size3);
            sb2.append(" portraitFrames=");
            sb2.append(size22);
            sb2.append(" fps=");
            sb2.append(fps2);
            sb2.append(" dof=");
            sb2.append(z);
            videoPackExportStageTimer.b(sb2.toString());
            return slotDepthExport22;
        } catch (Throwable th4) {
            th = th4;
            str13 = str12;
            j2 = j;
            videoPackExportStageTimer.d(str13, System.currentTimeMillis() - j2);
            throw th;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super TemplateVideoPackExporter.SlotDepthExport> continuation) {
        return ((TemplateVideoPackExporter$exportSlotLayers$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
