package com.heytap.health.video.internal.export;

import android.net.Uri;
import com.oplus.aiunit.vision.DepthBackgroundExportSource;
import com.oplus.aiunit.vision.DepthStaticLayerExportSource;
import com.oplus.aiunit.vision.ExportEditorSnapshot;
import com.oplus.aiunit.vision.ExportPresentationShape;
import com.oplus.aiunit.vision.ExportResolution;
import com.oplus.aiunit.vision.ExportSplitVideoResult;
import com.oplus.aiunit.vision.ExportTimeRange;
import com.oplus.aiunit.vision.OutlineMaskParams;
import com.oplus.aiunit.vision.SegmentRequest;
import com.oplus.aiunit.vision.TextureWindowState;
import com.oplus.aiunit.vision.cvj;
import com.oplus.aiunit.vision.sa7;
import com.oplus.aiunit.vision.sre;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/cvj;", "core", "Lcom/oplus/aiunit/vision/pb7;", "<anonymous>", "(Lcom/oplus/aiunit/vision/cvj;)Lcom/oplus/aiunit/vision/pb7;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.video.internal.export.VideoExporterImpl$exportDepthVideoWithSnapshot$2", f = "VideoExporterImpl.kt", i = {0}, l = {383}, m = "invokeSuspend", n = {"core"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class VideoExporterImpl$exportDepthVideoWithSnapshot$2 extends SuspendLambda implements Function2<cvj, Continuation<? super ExportSplitVideoResult>, Object> {
    final /* synthetic */ Function2<Integer, Continuation<? super Unit>, Object> $onProgress;
    final /* synthetic */ sa7.a.b $output;
    final /* synthetic */ ExportTimeRange $requestTimeRange;
    final /* synthetic */ ExportResolution $resolution;
    final /* synthetic */ List<SegmentRequest> $segments;
    final /* synthetic */ ExportEditorSnapshot $snapshot;
    final /* synthetic */ Uri $videoUri;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public VideoExporterImpl$exportDepthVideoWithSnapshot$2(Uri uri, ExportTimeRange exportTimeRange, ExportResolution exportResolution, ExportEditorSnapshot exportEditorSnapshot, sa7.a.b bVar, Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, List<SegmentRequest> list, Continuation<? super VideoExporterImpl$exportDepthVideoWithSnapshot$2> continuation) {
        super(2, continuation);
        this.$videoUri = uri;
        this.$requestTimeRange = exportTimeRange;
        this.$resolution = exportResolution;
        this.$snapshot = exportEditorSnapshot;
        this.$onProgress = function2;
        this.$segments = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VideoExporterImpl$exportDepthVideoWithSnapshot$2 videoExporterImpl$exportDepthVideoWithSnapshot$2 = new VideoExporterImpl$exportDepthVideoWithSnapshot$2(this.$videoUri, this.$requestTimeRange, this.$resolution, this.$snapshot, null, this.$onProgress, this.$segments, continuation);
        videoExporterImpl$exportDepthVideoWithSnapshot$2.L$0 = obj;
        return videoExporterImpl$exportDepthVideoWithSnapshot$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(cvj cvjVar, Continuation<? super ExportSplitVideoResult> continuation) {
        return ((VideoExporterImpl$exportDepthVideoWithSnapshot$2) create(cvjVar, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        cvj cvjVar = (cvj) this.L$0;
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
        Uri uri = this.$videoUri;
        int fps = this.$requestTimeRange.getFps();
        long startMs = this.$requestTimeRange.getStartMs();
        Long endMs = this.$requestTimeRange.getEndMs();
        Integer width = this.$resolution.getWidth();
        Integer height = this.$resolution.getHeight();
        TextureWindowState textureWindowState = this.$snapshot.getTextureWindowState();
        ExportPresentationShape presentationShape = this.$snapshot.getPresentationShape();
        sre portraitTopOverlayCompositor = this.$snapshot.getPortraitTopOverlayCompositor();
        boolean wasMainPlaying = this.$snapshot.getWasMainPlaying();
        boolean slotMaskExportEnabled = this.$snapshot.getSlotMaskExportEnabled();
        boolean cutoutEnabled = this.$snapshot.getCutoutEnabled();
        String cutoutColor = this.$snapshot.getCutoutColor();
        boolean userMaskEffectEnabled = this.$snapshot.getUserMaskEffectEnabled();
        boolean depthEffectEnabled = this.$snapshot.getDepthEffectEnabled();
        boolean outlineEffectEnabled = this.$snapshot.getOutlineEffectEnabled();
        OutlineMaskParams outlineParams = this.$snapshot.getOutlineParams();
        boolean useSplitVideoSampling = this.$snapshot.getUseSplitVideoSampling();
        boolean fusedStageHalfBgMode = this.$snapshot.getFusedStageHalfBgMode();
        boolean isFusedStage = this.$snapshot.getIsFusedStage();
        float maskThreshold = this.$snapshot.getMaskThreshold();
        float maskSoftness = this.$snapshot.getMaskSoftness();
        DepthStaticLayerExportSource depthStaticLayerExportSource = this.$snapshot.getDepthStaticLayerExportSource();
        DepthBackgroundExportSource depthBackgroundExportSource = this.$snapshot.getDepthBackgroundExportSource();
        boolean staticBgPortraitVideoHybrid = this.$snapshot.getStaticBgPortraitVideoHybrid();
        Function2<Integer, Continuation<? super Unit>, Object> function2 = this.$onProgress;
        List<SegmentRequest> list = this.$segments;
        this.L$0 = SpillingKt.nullOutSpilledVariable(cvjVar);
        this.label = 1;
        Object objE = cvjVar.e(uri, fps, startMs, endMs, width, height, textureWindowState, presentationShape, portraitTopOverlayCompositor, wasMainPlaying, slotMaskExportEnabled, cutoutEnabled, cutoutColor, userMaskEffectEnabled, depthEffectEnabled, outlineEffectEnabled, outlineParams, useSplitVideoSampling, fusedStageHalfBgMode, isFusedStage, maskThreshold, maskSoftness, depthStaticLayerExportSource, depthBackgroundExportSource, staticBgPortraitVideoHybrid, null, function2, list, this);
        return objE == coroutine_suspended ? coroutine_suspended : objE;
    }
}
