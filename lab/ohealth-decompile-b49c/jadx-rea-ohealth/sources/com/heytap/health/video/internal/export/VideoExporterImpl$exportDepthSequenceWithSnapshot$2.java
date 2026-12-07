package com.heytap.health.video.internal.export;

import android.net.Uri;
import com.heytap.health.video.api.MainContentExportTrack;
import com.heytap.health.video.model.ExportImageFormat;
import com.oplus.aiunit.vision.DepthBackgroundExportSource;
import com.oplus.aiunit.vision.DepthStaticLayerExportSource;
import com.oplus.aiunit.vision.ExportEditorSnapshot;
import com.oplus.aiunit.vision.ExportEncodingSpec;
import com.oplus.aiunit.vision.ExportFramesResult;
import com.oplus.aiunit.vision.ExportPresentationShape;
import com.oplus.aiunit.vision.ExportResolution;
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
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/cvj;", "core", "Lcom/oplus/aiunit/vision/ia7;", "<anonymous>", "(Lcom/oplus/aiunit/vision/cvj;)Lcom/oplus/aiunit/vision/ia7;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.video.internal.export.VideoExporterImpl$exportDepthSequenceWithSnapshot$2", f = "VideoExporterImpl.kt", i = {0}, l = {335}, m = "invokeSuspend", n = {"core"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class VideoExporterImpl$exportDepthSequenceWithSnapshot$2 extends SuspendLambda implements Function2<cvj, Continuation<? super ExportFramesResult>, Object> {
    final /* synthetic */ ExportTimeRange $effectiveTimeRange;
    final /* synthetic */ ExportEncodingSpec $encoding;
    final /* synthetic */ MainContentExportTrack $mainContentExportTrack;
    final /* synthetic */ Function2<Integer, Continuation<? super Unit>, Object> $onProgress;
    final /* synthetic */ sa7.a.Sequence $output;
    final /* synthetic */ ExportResolution $resolution;
    final /* synthetic */ List<SegmentRequest> $segments;
    final /* synthetic */ ExportEditorSnapshot $snapshot;
    final /* synthetic */ Uri $videoUri;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public VideoExporterImpl$exportDepthSequenceWithSnapshot$2(Uri uri, ExportTimeRange exportTimeRange, ExportResolution exportResolution, ExportEditorSnapshot exportEditorSnapshot, ExportEncodingSpec exportEncodingSpec, sa7.a.Sequence sequence, Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, MainContentExportTrack mainContentExportTrack, List<SegmentRequest> list, Continuation<? super VideoExporterImpl$exportDepthSequenceWithSnapshot$2> continuation) {
        super(2, continuation);
        this.$videoUri = uri;
        this.$effectiveTimeRange = exportTimeRange;
        this.$resolution = exportResolution;
        this.$snapshot = exportEditorSnapshot;
        this.$encoding = exportEncodingSpec;
        this.$output = sequence;
        this.$onProgress = function2;
        this.$mainContentExportTrack = mainContentExportTrack;
        this.$segments = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VideoExporterImpl$exportDepthSequenceWithSnapshot$2 videoExporterImpl$exportDepthSequenceWithSnapshot$2 = new VideoExporterImpl$exportDepthSequenceWithSnapshot$2(this.$videoUri, this.$effectiveTimeRange, this.$resolution, this.$snapshot, this.$encoding, this.$output, this.$onProgress, this.$mainContentExportTrack, this.$segments, continuation);
        videoExporterImpl$exportDepthSequenceWithSnapshot$2.L$0 = obj;
        return videoExporterImpl$exportDepthSequenceWithSnapshot$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(cvj cvjVar, Continuation<? super ExportFramesResult> continuation) {
        return ((VideoExporterImpl$exportDepthSequenceWithSnapshot$2) create(cvjVar, continuation)).invokeSuspend(Unit.INSTANCE);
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
        Intrinsics.checkNotNull(uri);
        int fps = this.$effectiveTimeRange.getFps();
        long startMs = this.$effectiveTimeRange.getStartMs();
        Long endMs = this.$effectiveTimeRange.getEndMs();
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
        ExportImageFormat imageFormat = this.$encoding.getImageFormat();
        int maxImageBytes = this.$encoding.getMaxImageBytes();
        ExportImageFormat bgImageFormat = this.$encoding.getBgImageFormat();
        DepthStaticLayerExportSource depthStaticLayerExportSource = this.$snapshot.getDepthStaticLayerExportSource();
        DepthBackgroundExportSource depthBackgroundExportSource = this.$snapshot.getDepthBackgroundExportSource();
        boolean staticBgPortraitVideoHybrid = this.$snapshot.getStaticBgPortraitVideoHybrid();
        boolean requiresVideoTimelineForExport = this.$snapshot.getRequiresVideoTimelineForExport();
        sa7.a.Sequence sequence = this.$output;
        Function2<Integer, Continuation<? super Unit>, Object> function2 = this.$onProgress;
        MainContentExportTrack mainContentExportTrack = this.$mainContentExportTrack;
        List<SegmentRequest> list = this.$segments;
        this.L$0 = SpillingKt.nullOutSpilledVariable(cvjVar);
        this.label = 1;
        Object objD = cvjVar.d(uri, fps, startMs, endMs, width, height, textureWindowState, presentationShape, portraitTopOverlayCompositor, wasMainPlaying, slotMaskExportEnabled, cutoutEnabled, cutoutColor, userMaskEffectEnabled, depthEffectEnabled, outlineEffectEnabled, outlineParams, useSplitVideoSampling, fusedStageHalfBgMode, isFusedStage, maskThreshold, maskSoftness, imageFormat, maxImageBytes, bgImageFormat, depthStaticLayerExportSource, depthBackgroundExportSource, staticBgPortraitVideoHybrid, requiresVideoTimelineForExport, sequence, function2, mainContentExportTrack, list, this);
        return objD == coroutine_suspended ? coroutine_suspended : objD;
    }
}
