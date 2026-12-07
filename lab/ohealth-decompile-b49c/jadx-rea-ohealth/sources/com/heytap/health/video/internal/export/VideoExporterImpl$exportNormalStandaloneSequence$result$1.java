package com.heytap.health.video.internal.export;

import android.net.Uri;
import com.heytap.health.video.model.ExportImageFormat;
import com.oplus.aiunit.vision.ExportPresentationShape;
import com.oplus.aiunit.vision.NormalSequenceExportResult;
import com.oplus.aiunit.vision.TextureWindowState;
import com.oplus.aiunit.vision.cvj;
import com.oplus.aiunit.vision.gb7;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/cvj;", "core", "Lcom/oplus/aiunit/vision/gwc;", "<anonymous>", "(Lcom/oplus/aiunit/vision/cvj;)Lcom/oplus/aiunit/vision/gwc;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.video.internal.export.VideoExporterImpl$exportNormalStandaloneSequence$result$1", f = "VideoExporterImpl.kt", i = {0}, l = {123}, m = "invokeSuspend", n = {"core"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class VideoExporterImpl$exportNormalStandaloneSequence$result$1 extends SuspendLambda implements Function2<cvj, Continuation<? super NormalSequenceExportResult>, Object> {
    final /* synthetic */ Function2<Integer, Continuation<? super Unit>, Object> $onProgress;
    final /* synthetic */ gb7.Sequence $request;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ VideoExporterImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public VideoExporterImpl$exportNormalStandaloneSequence$result$1(gb7.Sequence sequence, VideoExporterImpl videoExporterImpl, Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super VideoExporterImpl$exportNormalStandaloneSequence$result$1> continuation) {
        super(2, continuation);
        this.$request = sequence;
        this.this$0 = videoExporterImpl;
        this.$onProgress = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VideoExporterImpl$exportNormalStandaloneSequence$result$1 videoExporterImpl$exportNormalStandaloneSequence$result$1 = new VideoExporterImpl$exportNormalStandaloneSequence$result$1(this.$request, this.this$0, this.$onProgress, continuation);
        videoExporterImpl$exportNormalStandaloneSequence$result$1.L$0 = obj;
        return videoExporterImpl$exportNormalStandaloneSequence$result$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(cvj cvjVar, Continuation<? super NormalSequenceExportResult> continuation) {
        return ((VideoExporterImpl$exportNormalStandaloneSequence$result$1) create(cvjVar, continuation)).invokeSuspend(Unit.INSTANCE);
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
        Uri videoUri = this.$request.getVideoUri();
        int fps = this.$request.getTimeRange().getFps();
        long startMs = this.$request.getTimeRange().getStartMs();
        Long endMs = this.$request.getTimeRange().getEndMs();
        Integer width = this.$request.getResolution().getWidth();
        Integer height = this.$request.getResolution().getHeight();
        TextureWindowState textureWindowStateE = this.this$0.E(this.$request.getCrop());
        ExportPresentationShape exportPresentationShapeD = this.this$0.D(this.$request.getPresentationShape(), this.$request.getReferenceLayoutWidthPx(), this.$request.getReferenceLayoutHeightPx());
        ExportImageFormat imageFormat = this.$request.getEncoding().getImageFormat();
        int maxImageBytes = this.$request.getEncoding().getMaxImageBytes();
        this.$request.c();
        Function2<Integer, Continuation<? super Unit>, Object> function2 = this.$onProgress;
        this.L$0 = SpillingKt.nullOutSpilledVariable(cvjVar);
        this.label = 1;
        Object objC = cvjVar.c(videoUri, fps, startMs, endMs, width, height, textureWindowStateE, exportPresentationShapeD, imageFormat, maxImageBytes, null, function2, this);
        return objC == coroutine_suspended ? coroutine_suspended : objC;
    }
}
