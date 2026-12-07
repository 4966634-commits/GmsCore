package com.heytap.health.video.internal.export;

import android.graphics.Bitmap;
import android.media.MediaFormat;
import android.net.Uri;
import com.heytap.health.video.api.ExportFrameTrack;
import com.heytap.health.video.api.MainContentExportTrack;
import com.heytap.health.video.internal.export.a;
import com.heytap.health.video.internal.export.b;
import com.heytap.health.video.model.ExportImageFormat;
import com.oplus.aiunit.vision.DepthBackgroundExportSource;
import com.oplus.aiunit.vision.DepthStaticLayerExportSource;
import com.oplus.aiunit.vision.ExportFramesResult;
import com.oplus.aiunit.vision.ExportPresentationShape;
import com.oplus.aiunit.vision.ExportSession;
import com.oplus.aiunit.vision.OutlineMaskParams;
import com.oplus.aiunit.vision.PortraitOverlayFrames;
import com.oplus.aiunit.vision.SegmentRequest;
import com.oplus.aiunit.vision.TextureWindowState;
import com.oplus.aiunit.vision.ea7;
import com.oplus.aiunit.vision.ha7;
import com.oplus.aiunit.vision.p97;
import com.oplus.aiunit.vision.qc3;
import com.oplus.aiunit.vision.rb7;
import com.oplus.aiunit.vision.sa7;
import com.oplus.aiunit.vision.sre;
import com.oplus.aiunit.vision.ta7;
import com.oplus.aiunit.vision.wuj;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/oplus/aiunit/vision/ia7;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/oplus/aiunit/vision/ia7;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.video.internal.export.SplitDepthPngExporter$export$2", f = "SplitDepthPngExporter.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7}, l = {130, 605, 143, 379, 382, 594, 605, 605}, m = "invokeSuspend", n = {"$this$withSession", "extractor", "codec", "pipeline", "outputRoot", "writePool", "trackTally", "session", "outputRootResolved", "bgDir", "portraitDir", "outputRoot", "t0", "trackIndex", "$this$withSession", "extractor", "codec", "pipeline", "outputRoot", "writePool", "trackTally", "$this$withSession", "extractor", "codec", "pipeline", "outputRoot", "writePool", "trackTally", "session", "outputRootResolved", "bgDir", "portraitDir", "outputRoot", "decodeExtractor", "t0", "trackIndex", "$this$withSession", "extractor", "codec", "pipeline", "outputRoot", "writePool", "textureSession", "trackTally", "session", "outputRootResolved", "bgDir", "portraitDir", "outputRoot", "decodeExtractor", "exportLayout", "portraitFormat", "bgFormat", "based", "localPipeline", "localCodec", "pngSizeLock", "frameBlankCount", "textures", "fileNameStem", "t0", "trackIndex", "useSegments", "frameAwaitMs", "isSingleFrameExport", "portraitIncludesDepthBase", "exported", "frameIndex", "exportPtsUs", "produced", "capped", "progress", "$this$withSession", "extractor", "codec", "pipeline", "outputRoot", "writePool", "textureSession", "trackTally", "session", "outputRootResolved", "bgDir", "portraitDir", "outputRoot", "decodeExtractor", "exportLayout", "portraitFormat", "bgFormat", "based", "localPipeline", "localCodec", "pngSizeLock", "frameBlankCount", "t0", "trackIndex", "useSegments", "frameAwaitMs", "isSingleFrameExport", "portraitIncludesDepthBase", "$this$withSession", "extractor", "codec", "pipeline", "outputRoot", "writePool", "textureSession", "trackTally", "session", "outputRootResolved", "bgDir", "portraitDir", "outputRoot", "decodeExtractor", "exportLayout", "portraitFormat", "bgFormat", "based", "localPipeline", "localCodec", "pngSizeLock", "frameBlankCount", "t0", "trackIndex", "useSegments", "frameAwaitMs", "isSingleFrameExport", "portraitIncludesDepthBase", "frameCount", "$this$withSession", "extractor", "codec", "pipeline", "outputRoot", "writePool", "textureSession", "trackTally", "$this$withSession", "extractor", "codec", "pipeline", "outputRoot", "writePool", "textureSession", "trackTally"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "J$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "J$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "L$21", "L$22", "L$23", "J$0", "I$0", "I$1", "J$1", "I$2", "I$3", "I$4", "I$5", "J$2", "I$7", "I$8", "I$9", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "L$21", "J$0", "I$0", "I$1", "J$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "L$21", "J$0", "I$0", "I$1", "J$1", "I$2", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7"})
@SourceDebugExtension({"SMAP\nSplitDepthPngExporter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SplitDepthPngExporter.kt\ncom/heytap/health/video/internal/export/SplitDepthPngExporter$export$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,937:1\n1#2:938\n295#3,2:939\n1374#3:941\n1460#3,5:942\n1563#3:947\n1634#3,3:948\n1563#3:951\n1634#3,3:952\n1563#3:955\n1634#3,3:956\n*S KotlinDebug\n*F\n+ 1 SplitDepthPngExporter.kt\ncom/heytap/health/video/internal/export/SplitDepthPngExporter$export$2\n*L\n200#1:939,2\n237#1:941\n237#1:942,5\n241#1:947\n241#1:948,3\n242#1:951\n242#1:952,3\n243#1:955\n243#1:956,3\n*E\n"})
/* loaded from: classes10.dex */
public final class SplitDepthPngExporter$export$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ExportFramesResult>, Object> {
    final /* synthetic */ ExportImageFormat $bgImageFormat;
    final /* synthetic */ String $cutoutColor;
    final /* synthetic */ boolean $cutoutEnabled;
    final /* synthetic */ DepthBackgroundExportSource $depthBackgroundExportSource;
    final /* synthetic */ boolean $depthEffectEnabled;
    final /* synthetic */ DepthStaticLayerExportSource $depthStaticLayerExportSource;
    final /* synthetic */ Long $endMs;
    final /* synthetic */ Integer $exportHeight;
    final /* synthetic */ Integer $exportWidth;
    final /* synthetic */ boolean $fusedStageHalfBgMode;
    final /* synthetic */ ExportImageFormat $imageFormat;
    final /* synthetic */ boolean $isFusedStage;
    final /* synthetic */ MainContentExportTrack $mainContentExportTrack;
    final /* synthetic */ float $maskSoftness;
    final /* synthetic */ float $maskThreshold;
    final /* synthetic */ int $maxImageBytes;
    final /* synthetic */ Function2<Integer, Continuation<? super Unit>, Object> $onProgress;
    final /* synthetic */ boolean $outlineEffectEnabled;
    final /* synthetic */ OutlineMaskParams $outlineParams;
    final /* synthetic */ sa7.a.Sequence $outputSpec;
    final /* synthetic */ sre $portraitTopOverlayCompositor;
    final /* synthetic */ ExportPresentationShape $presentationShape;
    final /* synthetic */ List<SegmentRequest> $segments;
    final /* synthetic */ boolean $slotMaskExportEnabled;
    final /* synthetic */ long $startMs;
    final /* synthetic */ boolean $staticBgPortraitVideoHybrid;
    final /* synthetic */ int $targetFps;
    final /* synthetic */ TextureWindowState $textureWindowState;
    final /* synthetic */ boolean $useSplitVideoSampling;
    final /* synthetic */ boolean $userMaskEffectEnabled;
    final /* synthetic */ Uri $videoUri;
    final /* synthetic */ boolean $wasMainPlaying;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    int I$5;
    int I$6;
    int I$7;
    int I$8;
    int I$9;
    long J$0;
    long J$1;
    long J$2;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$13;
    Object L$14;
    Object L$15;
    Object L$16;
    Object L$17;
    Object L$18;
    Object L$19;
    Object L$2;
    Object L$20;
    Object L$21;
    Object L$22;
    Object L$23;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    final /* synthetic */ SplitDepthPngExporter this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.video.internal.export.SplitDepthPngExporter$export$2$10", f = "SplitDepthPngExporter.kt", i = {}, l = {594}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.video.internal.export.SplitDepthPngExporter$export$2$10, reason: invalid class name */
    public static final class AnonymousClass10 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<Integer, Continuation<? super Unit>, Object> $onProgress;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass10(Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super AnonymousClass10> continuation) {
            super(2, continuation);
            this.$onProgress = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass10(this.$onProgress, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Function2<Integer, Continuation<? super Unit>, Object> function2 = this.$onProgress;
                Integer numBoxInt = Boxing.boxInt(100);
                this.label = 1;
                if (function2.invoke(numBoxInt, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass10) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.video.internal.export.SplitDepthPngExporter$export$2$3", f = "SplitDepthPngExporter.kt", i = {}, l = {130}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.video.internal.export.SplitDepthPngExporter$export$2$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<Integer, Continuation<? super Unit>, Object> $onProgress;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass3(Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$onProgress = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$onProgress, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Function2<Integer, Continuation<? super Unit>, Object> function2 = this.$onProgress;
                Integer numBoxInt = Boxing.boxInt(100);
                this.label = 1;
                if (function2.invoke(numBoxInt, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.video.internal.export.SplitDepthPngExporter$export$2$5, reason: invalid class name */
    public static final /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements Function0<Unit> {
        public AnonymousClass5(Object obj) {
            super(0, obj, qc3.class, "ensureContextCurrent", "ensureContextCurrent$lib_video_release()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((qc3) this.receiver).k0();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SplitDepthPngExporter$export$2(SplitDepthPngExporter splitDepthPngExporter, int i, long j, Long l, Integer num, Integer num2, boolean z, DepthStaticLayerExportSource depthStaticLayerExportSource, boolean z2, sa7.a.Sequence sequence, Uri uri, sre sreVar, boolean z3, boolean z4, ExportPresentationShape exportPresentationShape, TextureWindowState textureWindowState, boolean z5, boolean z6, String str, boolean z7, float f, float f2, boolean z8, boolean z9, OutlineMaskParams outlineMaskParams, DepthBackgroundExportSource depthBackgroundExportSource, boolean z10, ExportImageFormat exportImageFormat, ExportImageFormat exportImageFormat2, List<SegmentRequest> list, int i2, Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, MainContentExportTrack mainContentExportTrack, Continuation<? super SplitDepthPngExporter$export$2> continuation) {
        super(2, continuation);
        this.this$0 = splitDepthPngExporter;
        this.$targetFps = i;
        this.$startMs = j;
        this.$endMs = l;
        this.$exportWidth = num;
        this.$exportHeight = num2;
        this.$useSplitVideoSampling = z;
        this.$depthStaticLayerExportSource = depthStaticLayerExportSource;
        this.$fusedStageHalfBgMode = z2;
        this.$outputSpec = sequence;
        this.$videoUri = uri;
        this.$portraitTopOverlayCompositor = sreVar;
        this.$wasMainPlaying = z3;
        this.$isFusedStage = z4;
        this.$presentationShape = exportPresentationShape;
        this.$textureWindowState = textureWindowState;
        this.$slotMaskExportEnabled = z5;
        this.$cutoutEnabled = z6;
        this.$cutoutColor = str;
        this.$userMaskEffectEnabled = z7;
        this.$maskThreshold = f;
        this.$maskSoftness = f2;
        this.$depthEffectEnabled = z8;
        this.$outlineEffectEnabled = z9;
        this.$outlineParams = outlineMaskParams;
        this.$depthBackgroundExportSource = depthBackgroundExportSource;
        this.$staticBgPortraitVideoHybrid = z10;
        this.$imageFormat = exportImageFormat;
        this.$bgImageFormat = exportImageFormat2;
        this.$segments = list;
        this.$maxImageBytes = i2;
        this.$onProgress = function2;
        this.$mainContentExportTrack = mainContentExportTrack;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object invokeSuspend$awaitExportFrame(qc3 qc3Var, long j, int i, Continuation<? super Boolean> continuation) {
        if (qc3Var.getUseStaticLayerExport()) {
            return Boxing.boxBoolean(true);
        }
        for (int i2 = 0; i2 < i; i2++) {
            if (qc3Var.w(j)) {
                return Boxing.boxBoolean(true);
            }
        }
        return Boxing.boxBoolean(false);
    }

    public static /* synthetic */ Object invokeSuspend$awaitExportFrame$default(qc3 qc3Var, long j, int i, Continuation continuation, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 1;
        }
        return invokeSuspend$awaitExportFrame(qc3Var, j, i, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object invokeSuspend$awaitExportFrameWithBudget(qc3 qc3Var, long j, long j2, Continuation<? super Boolean> continuation) {
        if (qc3Var.getUseStaticLayerExport()) {
            return Boxing.boxBoolean(true);
        }
        long j3 = 0;
        while (j3 < j2) {
            if (qc3Var.w(j)) {
                return Boxing.boxBoolean(true);
            }
            j3 += j;
        }
        return Boxing.boxBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invokeSuspend$lambda$0(SplitDepthPngExporter splitDepthPngExporter) {
        return splitDepthPngExporter.exportRun.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$13(qc3 qc3Var, MediaFormat mediaFormat) {
        qc3Var.n1(mediaFormat);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object invokeSuspend$renderAndWriteExportFrame(boolean z, boolean z2, boolean z3, sre sreVar, ExportSession exportSession, qc3 qc3Var, boolean z4, MainContentExportTrack mainContentExportTrack, ha7 ha7Var, File file, File file2, ExportImageFormat exportImageFormat, ExportImageFormat exportImageFormat2, int i, a.C0408a c0408a, int i2, long j, String str, Continuation<? super Unit> continuation) throws Throwable {
        SplitDepthPngExporter$export$2$renderAndWriteExportFrame$1 splitDepthPngExporter$export$2$renderAndWriteExportFrame$1;
        qc3 qc3Var2;
        MainContentExportTrack mainContentExportTrack2;
        ha7 ha7Var2;
        File file3;
        ExportDepthSplitLayout exportDepthSplitLayout;
        PortraitOverlayFrames portraitOverlayFrames;
        boolean z5;
        File file4;
        ExportImageFormat exportImageFormat3;
        ExportImageFormat exportImageFormat4;
        int i3;
        a.C0408a c0408a2;
        String str2;
        ExportDepthSplitLayout exportDepthSplitLayout2;
        PortraitOverlayFrames portraitOverlayFrames2;
        if (continuation instanceof SplitDepthPngExporter$export$2$renderAndWriteExportFrame$1) {
            splitDepthPngExporter$export$2$renderAndWriteExportFrame$1 = (SplitDepthPngExporter$export$2$renderAndWriteExportFrame$1) continuation;
            int i4 = splitDepthPngExporter$export$2$renderAndWriteExportFrame$1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                splitDepthPngExporter$export$2$renderAndWriteExportFrame$1.label = i4 - Integer.MIN_VALUE;
            } else {
                splitDepthPngExporter$export$2$renderAndWriteExportFrame$1 = new SplitDepthPngExporter$export$2$renderAndWriteExportFrame$1(continuation);
            }
        }
        SplitDepthPngExporter$export$2$renderAndWriteExportFrame$1 splitDepthPngExporter$export$2$renderAndWriteExportFrame$12 = splitDepthPngExporter$export$2$renderAndWriteExportFrame$1;
        Object objB = splitDepthPngExporter$export$2$renderAndWriteExportFrame$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = splitDepthPngExporter$export$2$renderAndWriteExportFrame$12.label;
        if (i5 == 0) {
            ResultKt.throwOnFailure(objB);
            ExportDepthSplitLayout exportDepthSplitLayoutF = p97.f(z, z2, z3, false, 8, null);
            if (sreVar == null) {
                qc3Var2 = qc3Var;
                mainContentExportTrack2 = mainContentExportTrack;
                ha7Var2 = ha7Var;
                file3 = file;
                exportDepthSplitLayout = exportDepthSplitLayoutF;
                portraitOverlayFrames = null;
                z5 = z4;
                file4 = file2;
                exportImageFormat3 = exportImageFormat;
                exportImageFormat4 = exportImageFormat2;
                i3 = i;
                c0408a2 = c0408a;
                str2 = str;
                portraitOverlayFrames2 = portraitOverlayFrames;
                final b.FrameBitmaps frameBitmapsI = b.a.i(qc3Var2, exportDepthSplitLayout, portraitOverlayFrames2, z5, mainContentExportTrack2);
                if (portraitOverlayFrames2 != null) {
                    portraitOverlayFrames2.d();
                }
                final int i6 = i3;
                final String str3 = str2;
                final a.C0408a c0408a3 = c0408a2;
                final ExportImageFormat exportImageFormat5 = exportImageFormat4;
                final ExportImageFormat exportImageFormat6 = exportImageFormat3;
                final File file5 = file4;
                final File file6 = file3;
                ha7Var2.i(new Function0() { // from class: com.heytap.health.video.internal.export.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SplitDepthPngExporter$export$2.invokeSuspend$renderAndWriteExportFrame$lambda$12(frameBitmapsI, file6, file5, str3, exportImageFormat6, exportImageFormat5, i6, c0408a3);
                    }
                });
                return Unit.INSTANCE;
            }
            int outWidth = exportSession.getOutWidth();
            int outHeight = exportSession.getOutHeight();
            splitDepthPngExporter$export$2$renderAndWriteExportFrame$12.L$0 = SpillingKt.nullOutSpilledVariable(sreVar);
            splitDepthPngExporter$export$2$renderAndWriteExportFrame$12.L$1 = SpillingKt.nullOutSpilledVariable(exportSession);
            qc3Var2 = qc3Var;
            splitDepthPngExporter$export$2$renderAndWriteExportFrame$12.L$2 = qc3Var2;
            mainContentExportTrack2 = mainContentExportTrack;
            splitDepthPngExporter$export$2$renderAndWriteExportFrame$12.L$3 = mainContentExportTrack2;
            ha7Var2 = ha7Var;
            splitDepthPngExporter$export$2$renderAndWriteExportFrame$12.L$4 = ha7Var2;
            file3 = file;
            splitDepthPngExporter$export$2$renderAndWriteExportFrame$12.L$5 = file3;
            splitDepthPngExporter$export$2$renderAndWriteExportFrame$12.L$6 = file2;
            splitDepthPngExporter$export$2$renderAndWriteExportFrame$12.L$7 = exportImageFormat;
            splitDepthPngExporter$export$2$renderAndWriteExportFrame$12.L$8 = exportImageFormat2;
            splitDepthPngExporter$export$2$renderAndWriteExportFrame$12.L$9 = c0408a;
            splitDepthPngExporter$export$2$renderAndWriteExportFrame$12.L$10 = str;
            splitDepthPngExporter$export$2$renderAndWriteExportFrame$12.L$11 = exportDepthSplitLayoutF;
            splitDepthPngExporter$export$2$renderAndWriteExportFrame$12.Z$0 = z;
            splitDepthPngExporter$export$2$renderAndWriteExportFrame$12.Z$1 = z2;
            splitDepthPngExporter$export$2$renderAndWriteExportFrame$12.Z$2 = z3;
            splitDepthPngExporter$export$2$renderAndWriteExportFrame$12.Z$3 = z4;
            splitDepthPngExporter$export$2$renderAndWriteExportFrame$12.I$0 = i;
            splitDepthPngExporter$export$2$renderAndWriteExportFrame$12.I$1 = i2;
            splitDepthPngExporter$export$2$renderAndWriteExportFrame$12.J$0 = j;
            splitDepthPngExporter$export$2$renderAndWriteExportFrame$12.label = 1;
            objB = ExportPortraitOverlayFramesKt.b(sreVar, outWidth, outHeight, j, z, false, splitDepthPngExporter$export$2$renderAndWriteExportFrame$12, 16, null);
            if (objB == coroutine_suspended) {
                return coroutine_suspended;
            }
            z5 = z4;
            file4 = file2;
            exportImageFormat3 = exportImageFormat;
            exportImageFormat4 = exportImageFormat2;
            i3 = i;
            c0408a2 = c0408a;
            str2 = str;
            exportDepthSplitLayout2 = exportDepthSplitLayoutF;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i3 = splitDepthPngExporter$export$2$renderAndWriteExportFrame$12.I$0;
            z5 = splitDepthPngExporter$export$2$renderAndWriteExportFrame$12.Z$3;
            exportDepthSplitLayout2 = (ExportDepthSplitLayout) splitDepthPngExporter$export$2$renderAndWriteExportFrame$12.L$11;
            str2 = (String) splitDepthPngExporter$export$2$renderAndWriteExportFrame$12.L$10;
            c0408a2 = (a.C0408a) splitDepthPngExporter$export$2$renderAndWriteExportFrame$12.L$9;
            exportImageFormat4 = (ExportImageFormat) splitDepthPngExporter$export$2$renderAndWriteExportFrame$12.L$8;
            exportImageFormat3 = (ExportImageFormat) splitDepthPngExporter$export$2$renderAndWriteExportFrame$12.L$7;
            file4 = (File) splitDepthPngExporter$export$2$renderAndWriteExportFrame$12.L$6;
            File file7 = (File) splitDepthPngExporter$export$2$renderAndWriteExportFrame$12.L$5;
            ha7 ha7Var3 = (ha7) splitDepthPngExporter$export$2$renderAndWriteExportFrame$12.L$4;
            MainContentExportTrack mainContentExportTrack3 = (MainContentExportTrack) splitDepthPngExporter$export$2$renderAndWriteExportFrame$12.L$3;
            qc3 qc3Var3 = (qc3) splitDepthPngExporter$export$2$renderAndWriteExportFrame$12.L$2;
            ResultKt.throwOnFailure(objB);
            mainContentExportTrack2 = mainContentExportTrack3;
            qc3Var2 = qc3Var3;
            file3 = file7;
            ha7Var2 = ha7Var3;
        }
        portraitOverlayFrames = (PortraitOverlayFrames) objB;
        exportDepthSplitLayout = exportDepthSplitLayout2;
        portraitOverlayFrames2 = portraitOverlayFrames;
        final b.FrameBitmaps frameBitmapsI2 = b.a.i(qc3Var2, exportDepthSplitLayout, portraitOverlayFrames2, z5, mainContentExportTrack2);
        if (portraitOverlayFrames2 != null) {
        }
        final int i62 = i3;
        final String str32 = str2;
        final a.C0408a c0408a32 = c0408a2;
        final ExportImageFormat exportImageFormat52 = exportImageFormat4;
        final ExportImageFormat exportImageFormat62 = exportImageFormat3;
        final File file52 = file4;
        final File file62 = file3;
        ha7Var2.i(new Function0() { // from class: com.heytap.health.video.internal.export.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SplitDepthPngExporter$export$2.invokeSuspend$renderAndWriteExportFrame$lambda$12(frameBitmapsI2, file62, file52, str32, exportImageFormat62, exportImageFormat52, i62, c0408a32);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$renderAndWriteExportFrame$lambda$12(b.FrameBitmaps frameBitmaps, File file, File file2, String str, ExportImageFormat exportImageFormat, ExportImageFormat exportImageFormat2, int i, a.C0408a c0408a) {
        g.a(frameBitmaps, file, file2, str, exportImageFormat, exportImageFormat2, i, c0408a);
        return Unit.INSTANCE;
    }

    private static final boolean invokeSuspend$submitSegmentFrame(SplitDepthPngExporter splitDepthPngExporter, File file, File file2, ExportImageFormat exportImageFormat, ExportImageFormat exportImageFormat2, rb7 rb7Var, ha7 ha7Var, final a.C0408a c0408a, final int i, Bitmap bitmap, SegmentRequest segmentRequest, String str) throws Throwable {
        final Bitmap bitmapA = wuj.a(bitmap, segmentRequest);
        if (splitDepthPngExporter.exportRun.b()) {
            if (!bitmapA.isRecycled()) {
                bitmapA.recycle();
            }
            return false;
        }
        if (ea7.a.a(bitmapA)) {
            if (!bitmapA.isRecycled()) {
                bitmapA.recycle();
            }
            return false;
        }
        boolean z = segmentRequest.getTrack() == ExportFrameTrack.BACKGROUND;
        if (!z) {
            file = file2;
        }
        if (!z) {
            exportImageFormat = exportImageFormat2;
        }
        final File file3 = new File(file, str + "." + ta7.a(exportImageFormat));
        rb7Var.b(segmentRequest);
        final ExportImageFormat exportImageFormat3 = exportImageFormat;
        ha7Var.i(new Function0() { // from class: com.heytap.health.video.internal.export.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SplitDepthPngExporter$export$2.invokeSuspend$submitSegmentFrame$lambda$10(exportImageFormat3, c0408a, bitmapA, file3, i);
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$submitSegmentFrame$lambda$10(ExportImageFormat exportImageFormat, a.C0408a c0408a, Bitmap bitmap, File file, int i) {
        try {
            if (exportImageFormat != ExportImageFormat.PNG || c0408a == null) {
                a.a.e(bitmap, file, exportImageFormat, i);
            } else {
                c0408a.b(bitmap, file);
            }
            if (!bitmap.isRecycled()) {
                bitmap.recycle();
            }
            return Unit.INSTANCE;
        } catch (Throwable th) {
            if (!bitmap.isRecycled()) {
                bitmap.recycle();
            }
            throw th;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SplitDepthPngExporter$export$2 splitDepthPngExporter$export$2 = new SplitDepthPngExporter$export$2(this.this$0, this.$targetFps, this.$startMs, this.$endMs, this.$exportWidth, this.$exportHeight, this.$useSplitVideoSampling, this.$depthStaticLayerExportSource, this.$fusedStageHalfBgMode, this.$outputSpec, this.$videoUri, this.$portraitTopOverlayCompositor, this.$wasMainPlaying, this.$isFusedStage, this.$presentationShape, this.$textureWindowState, this.$slotMaskExportEnabled, this.$cutoutEnabled, this.$cutoutColor, this.$userMaskEffectEnabled, this.$maskThreshold, this.$maskSoftness, this.$depthEffectEnabled, this.$outlineEffectEnabled, this.$outlineParams, this.$depthBackgroundExportSource, this.$staticBgPortraitVideoHybrid, this.$imageFormat, this.$bgImageFormat, this.$segments, this.$maxImageBytes, this.$onProgress, this.$mainContentExportTrack, continuation);
        splitDepthPngExporter$export$2.L$0 = obj;
        return splitDepthPngExporter$export$2;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:377:0x0e47 -> B:378:0x0e72). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r83) {
        /*
            Method dump skipped, instructions count: 5752
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.health.video.internal.export.SplitDepthPngExporter$export$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ExportFramesResult> continuation) {
        return ((SplitDepthPngExporter$export$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
