package com.heytap.health.video.internal.export;

import android.net.Uri;
import com.oplus.aiunit.vision.ExportEditorSnapshot;
import com.oplus.aiunit.vision.ExportPresentationShape;
import com.oplus.aiunit.vision.NormalVideoExportResult;
import com.oplus.aiunit.vision.TextureWindowState;
import com.oplus.aiunit.vision.cvj;
import com.oplus.aiunit.vision.fb7;
import com.oplus.aiunit.vision.sa7;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/cvj;", "core", "Lcom/oplus/aiunit/vision/iwc;", "<anonymous>", "(Lcom/oplus/aiunit/vision/cvj;)Lcom/oplus/aiunit/vision/iwc;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.video.internal.export.VideoExporterImpl$exportNormalFromEditorVideo$result$1", f = "VideoExporterImpl.kt", i = {0}, l = {101}, m = "invokeSuspend", n = {"core"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class VideoExporterImpl$exportNormalFromEditorVideo$result$1 extends SuspendLambda implements Function2<cvj, Continuation<? super NormalVideoExportResult>, Object> {
    final /* synthetic */ Function2<Integer, Continuation<? super Unit>, Object> $onProgress;
    final /* synthetic */ fb7.Video $request;
    final /* synthetic */ ExportEditorSnapshot $snapshot;
    final /* synthetic */ Uri $videoUri;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public VideoExporterImpl$exportNormalFromEditorVideo$result$1(Uri uri, fb7.Video video, ExportEditorSnapshot exportEditorSnapshot, Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super VideoExporterImpl$exportNormalFromEditorVideo$result$1> continuation) {
        super(2, continuation);
        this.$videoUri = uri;
        this.$request = video;
        this.$snapshot = exportEditorSnapshot;
        this.$onProgress = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VideoExporterImpl$exportNormalFromEditorVideo$result$1 videoExporterImpl$exportNormalFromEditorVideo$result$1 = new VideoExporterImpl$exportNormalFromEditorVideo$result$1(this.$videoUri, this.$request, this.$snapshot, this.$onProgress, continuation);
        videoExporterImpl$exportNormalFromEditorVideo$result$1.L$0 = obj;
        return videoExporterImpl$exportNormalFromEditorVideo$result$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(cvj cvjVar, Continuation<? super NormalVideoExportResult> continuation) {
        return ((VideoExporterImpl$exportNormalFromEditorVideo$result$1) create(cvjVar, continuation)).invokeSuspend(Unit.INSTANCE);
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
        int fps = this.$request.getTimeRange().getFps();
        long startMs = this.$request.getTimeRange().getStartMs();
        Long endMs = this.$request.getTimeRange().getEndMs();
        Integer width = this.$request.getResolution().getWidth();
        Integer height = this.$request.getResolution().getHeight();
        TextureWindowState textureWindowState = this.$snapshot.getTextureWindowState();
        ExportPresentationShape presentationShape = this.$snapshot.getPresentationShape();
        sa7.b.Video output = this.$request.getOutput();
        Function2<Integer, Continuation<? super Unit>, Object> function2 = this.$onProgress;
        boolean packSourceProfile = this.$request.getPackSourceProfile();
        this.L$0 = SpillingKt.nullOutSpilledVariable(cvjVar);
        this.label = 1;
        Object objA = cvjVar.a(uri, fps, startMs, endMs, width, height, textureWindowState, presentationShape, output, function2, packSourceProfile, this);
        return objA == coroutine_suspended ? coroutine_suspended : objA;
    }
}
