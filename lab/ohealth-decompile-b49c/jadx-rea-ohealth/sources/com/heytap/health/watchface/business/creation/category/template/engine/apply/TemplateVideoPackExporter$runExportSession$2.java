package com.heytap.health.watchface.business.creation.category.template.engine.apply;

import android.content.Context;
import androidx.compose.foundation.BasicTooltipDefaults;
import com.heytap.health.video.model.ExportImageFormat;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateMultiStandaloneExport;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateVideoPackExporter;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.d;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.overlay.OverlayScene;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.video.VideoPackExportStageTimer;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.ExportTimeRange;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.kym;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$a;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$a;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateVideoPackExporter$runExportSession$2", f = "TemplateVideoPackExporter.kt", i = {0, 0, 1, 1, 1, 1, 1, 1}, l = {1002, 1040}, m = "invokeSuspend", n = {"contextWaitMs", "contextStartMs", "exportContext", "packSnapshot", "sdkLayout", "contextWaitMs", "contextStartMs", "previewCoverExport"}, s = {"J$0", "J$1", "L$0", "L$1", "L$2", "J$0", "J$1", "Z$0"})
/* loaded from: classes2.dex */
public final class TemplateVideoPackExporter$runExportSession$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TemplateVideoPackExporter.ExportPhaseResult>, Object> {
    final /* synthetic */ ExportImageFormat $bgImageFormat;
    final /* synthetic */ Context $context;
    final /* synthetic */ boolean $dofEnabled;
    final /* synthetic */ TemplateImageItem $item;
    final /* synthetic */ File $outputRoot;
    final /* synthetic */ d.SlotOverlayBundle $overlayBundle;
    final /* synthetic */ OverlayScene $overlayExportPolicy;
    final /* synthetic */ kym $packEditorProvider;
    final /* synthetic */ int $screenH;
    final /* synthetic */ int $screenW;
    final /* synthetic */ boolean $singleFrameExport;
    final /* synthetic */ int $slotIndex;
    final /* synthetic */ ExportTimeRange $timeRange;
    final /* synthetic */ VideoPackExportStageTimer $videoTiming;
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateVideoPackExporter$runExportSession$2(kym kymVar, int i, TemplateImageItem templateImageItem, VideoPackExportStageTimer videoPackExportStageTimer, OverlayScene overlayScene, boolean z, boolean z2, File file, Context context, int i2, int i3, ExportTimeRange exportTimeRange, d.SlotOverlayBundle slotOverlayBundle, ExportImageFormat exportImageFormat, Continuation<? super TemplateVideoPackExporter$runExportSession$2> continuation) {
        super(2, continuation);
        this.$packEditorProvider = kymVar;
        this.$slotIndex = i;
        this.$item = templateImageItem;
        this.$videoTiming = videoPackExportStageTimer;
        this.$overlayExportPolicy = overlayScene;
        this.$dofEnabled = z;
        this.$singleFrameExport = z2;
        this.$outputRoot = file;
        this.$context = context;
        this.$screenW = i2;
        this.$screenH = i3;
        this.$timeRange = exportTimeRange;
        this.$overlayBundle = slotOverlayBundle;
        this.$bgImageFormat = exportImageFormat;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateVideoPackExporter$runExportSession$2(this.$packEditorProvider, this.$slotIndex, this.$item, this.$videoTiming, this.$overlayExportPolicy, this.$dofEnabled, this.$singleFrameExport, this.$outputRoot, this.$context, this.$screenW, this.$screenH, this.$timeRange, this.$overlayBundle, this.$bgImageFormat, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x01a9  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        long jCurrentTimeMillis;
        Object objWithTimeoutOrNull;
        long j;
        PackDepthSplitLayout packDepthSplitLayoutD;
        Object objG;
        PackDepthSplitLayout packDepthSplitLayout;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            long jCoerceAtMost = RangesKt.coerceAtMost(BasicTooltipDefaults.TooltipDuration, 12000L);
            jCurrentTimeMillis = System.currentTimeMillis();
            TemplateVideoPackExporter$runExportSession$2$exportContext$1 templateVideoPackExporter$runExportSession$2$exportContext$1 = new TemplateVideoPackExporter$runExportSession$2$exportContext$1(this.$packEditorProvider, this.$slotIndex, jCoerceAtMost, null);
            this.J$0 = jCoerceAtMost;
            this.J$1 = jCurrentTimeMillis;
            this.label = 1;
            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(jCoerceAtMost, templateVideoPackExporter$runExportSession$2$exportContext$1, this);
            if (objWithTimeoutOrNull != coroutine_suspended) {
                j = jCoerceAtMost;
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            PackDepthSplitLayout packDepthSplitLayout2 = (PackDepthSplitLayout) this.L$2;
            ResultKt.throwOnFailure(obj);
            objG = obj;
            packDepthSplitLayout = packDepthSplitLayout2;
            TemplateMultiStandaloneExport.Result result = (TemplateMultiStandaloneExport.Result) objG;
            File bgDir = result.getBgDir();
            File portraitDir = result.getPortraitDir();
            TemplateVideoPackExporter templateVideoPackExporter = TemplateVideoPackExporter.a;
            int i2 = this.$slotIndex;
            int iCoerceAtLeast = RangesKt.coerceAtLeast(this.$screenW, 1);
            int iCoerceAtLeast2 = RangesKt.coerceAtLeast(this.$screenH, 1);
            b bVar = b.a;
            templateVideoPackExporter.h0(i2, packDepthSplitLayout, bgDir, portraitDir, iCoerceAtLeast, iCoerceAtLeast2, true, !b.p(bVar, this.$item, false, false, 6, null) && bVar.a(packDepthSplitLayout), result.d(), result.b());
            return new TemplateVideoPackExporter.ExportPhaseResult(bgDir, portraitDir, "standalone-overlay-segments", 0, 0, false, result.b());
        }
        jCurrentTimeMillis = this.J$1;
        j = this.J$0;
        ResultKt.throwOnFailure(obj);
        objWithTimeoutOrNull = obj;
        TemplatePackExportContext templatePackExportContextW7 = (TemplatePackExportContext) objWithTimeoutOrNull;
        if (templatePackExportContextW7 == null) {
            kym kymVar = this.$packEditorProvider;
            templatePackExportContextW7 = kymVar != null ? kymVar.w7(this.$slotIndex) : null;
            if (templatePackExportContextW7 == null) {
                templatePackExportContextW7 = TemplatePackExportContext.INSTANCE.a(this.$slotIndex, this.$item);
            }
        }
        VideoPackExportStageTimer videoPackExportStageTimer = this.$videoTiming;
        if (videoPackExportStageTimer != null) {
            videoPackExportStageTimer.d("session.exportContext", System.currentTimeMillis() - jCurrentTimeMillis);
        }
        if (!templatePackExportContextW7.getSourceState().a()) {
            TemplatePackExportContext templatePackExportContext = templatePackExportContextW7;
            throw new IllegalStateException("slot=" + this.$slotIndex + " phase=context no export source state=" + templatePackExportContext.getSourceState() + " contextVersion=" + templatePackExportContext.getContextVersion());
        }
        TemplatePackExportSnapshot templatePackExportSnapshotG = this.$packEditorProvider != null ? templatePackExportContextW7.getSnapshot().g(this.$item) : TemplatePackExportSnapshot.INSTANCE.a(this.$item);
        boolean zG = TemplatePackExportOverlayBinder.a.g(this.$overlayExportPolicy);
        if (this.$dofEnabled) {
            packDepthSplitLayoutD = b.a.d(this.$item, true, this.$singleFrameExport && zG, zG);
        } else {
            packDepthSplitLayoutD = PackDepthSplitLayout.DEPTH_OFF_OVERLAY_SPLIT;
        }
        TemplateVideoPackExporter.a.U(this.$outputRoot);
        int i3 = this.$slotIndex;
        boolean z = this.$dofEnabled;
        boolean z2 = this.$singleFrameExport;
        long contextVersion = templatePackExportContextW7.getContextVersion();
        StringBuilder sb = new StringBuilder();
        TemplatePackExportContext templatePackExportContext2 = templatePackExportContextW7;
        sb.append("runExportSession overlayStandalone slot=");
        sb.append(i3);
        sb.append(" layout=");
        sb.append(packDepthSplitLayoutD);
        sb.append(" dof=");
        sb.append(z);
        sb.append(" singleFrame=");
        sb.append(z2);
        sb.append(" contextVersion=");
        sb.append(contextVersion);
        hnp.d("TemplateVideoPackExporter", sb.toString());
        TemplateMultiStandaloneExport templateMultiStandaloneExport = TemplateMultiStandaloneExport.a;
        PackDepthSplitLayout packDepthSplitLayout3 = packDepthSplitLayoutD;
        TemplateMultiStandaloneExport.Params params = new TemplateMultiStandaloneExport.Params(this.$context, CollectionsKt.listOf(this.$item), CollectionsKt.emptyList(), this.$item, RangesKt.coerceAtLeast(this.$screenW, 1), RangesKt.coerceAtLeast(this.$screenH, 1), this.$outputRoot, this.$timeRange, templatePackExportSnapshotG, this.$overlayBundle, this.$overlayExportPolicy, this.$singleFrameExport, this.$bgImageFormat, false);
        this.L$0 = SpillingKt.nullOutSpilledVariable(templatePackExportContext2);
        this.L$1 = SpillingKt.nullOutSpilledVariable(templatePackExportSnapshotG);
        this.L$2 = packDepthSplitLayout3;
        this.J$0 = j;
        this.J$1 = jCurrentTimeMillis;
        this.Z$0 = zG;
        this.label = 2;
        objG = templateMultiStandaloneExport.g(params, this);
        if (objG != coroutine_suspended) {
            packDepthSplitLayout = packDepthSplitLayout3;
            TemplateMultiStandaloneExport.Result result2 = (TemplateMultiStandaloneExport.Result) objG;
            File bgDir2 = result2.getBgDir();
            File portraitDir2 = result2.getPortraitDir();
            TemplateVideoPackExporter templateVideoPackExporter2 = TemplateVideoPackExporter.a;
            int i22 = this.$slotIndex;
            int iCoerceAtLeast3 = RangesKt.coerceAtLeast(this.$screenW, 1);
            int iCoerceAtLeast22 = RangesKt.coerceAtLeast(this.$screenH, 1);
            b bVar2 = b.a;
            templateVideoPackExporter2.h0(i22, packDepthSplitLayout, bgDir2, portraitDir2, iCoerceAtLeast3, iCoerceAtLeast22, true, !b.p(bVar2, this.$item, false, false, 6, null) && bVar2.a(packDepthSplitLayout), result2.d(), result2.b());
            return new TemplateVideoPackExporter.ExportPhaseResult(bgDir2, portraitDir2, "standalone-overlay-segments", 0, 0, false, result2.b());
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TemplateVideoPackExporter.ExportPhaseResult> continuation) {
        return ((TemplateVideoPackExporter$runExportSession$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
