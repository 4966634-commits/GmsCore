package com.heytap.health.video.internal.export;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.net.Uri;
import android.opengl.EGLSurface;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.health.video.api.ExportFrameTrack;
import com.heytap.health.video.api.MainContentExportTrack;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.vision.DepthBackgroundExportSource;
import com.oplus.aiunit.vision.DepthStaticLayerExportSource;
import com.oplus.aiunit.vision.ExportPresentationShape;
import com.oplus.aiunit.vision.ExportSession;
import com.oplus.aiunit.vision.ExportSplitVideoResult;
import com.oplus.aiunit.vision.OutlineMaskParams;
import com.oplus.aiunit.vision.SegmentRequest;
import com.oplus.aiunit.vision.TextureWindowState;
import com.oplus.aiunit.vision.db7;
import com.oplus.aiunit.vision.i97;
import com.oplus.aiunit.vision.iho;
import com.oplus.aiunit.vision.iyl;
import com.oplus.aiunit.vision.j97;
import com.oplus.aiunit.vision.jb7;
import com.oplus.aiunit.vision.mb7;
import com.oplus.aiunit.vision.mzd;
import com.oplus.aiunit.vision.p97;
import com.oplus.aiunit.vision.qc3;
import com.oplus.aiunit.vision.ra7;
import com.oplus.aiunit.vision.sa7;
import com.oplus.aiunit.vision.sre;
import com.oplus.aiunit.vision.tho;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/oplus/aiunit/vision/pb7;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/oplus/aiunit/vision/pb7;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.video.internal.export.SplitDepthMp4Exporter$export$2", f = "SplitDepthMp4Exporter.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6}, l = {120, 327, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE, ScreenMirrorSportProto.OPPO_SPORT_TYPE.CHEST_TRAINING_VALUE, 322, 327, 327}, m = "invokeSuspend", n = {"$this$withSession", "extractor", "decoder", "pipeline", "bgEncoder", "portraitEncoder", "bgEglSurface", "portraitEglSurface", "outputRoot", "textureSession", "session", "outputRootDir", "bgVideoFile", "portraitVideoFile", "t0", "trackIndex", "$this$withSession", "extractor", "decoder", "pipeline", "bgEncoder", "portraitEncoder", "bgEglSurface", "portraitEglSurface", "outputRoot", "textureSession", "$this$withSession", "extractor", "decoder", "pipeline", "bgEncoder", "portraitEncoder", "bgEglSurface", "portraitEglSurface", "outputRoot", "textureSession", "session", "outputRootDir", "bgVideoFile", "portraitVideoFile", "decodeExtractor", "t0", "trackIndex", "$this$withSession", "extractor", "decoder", "pipeline", "bgEncoder", "portraitEncoder", "bgEglSurface", "portraitEglSurface", "outputRoot", "textureSession", "session", "outputRootDir", "bgVideoFile", "portraitVideoFile", "decodeExtractor", "localPipeline", "exportLayout", "localPortraitEncoder", "localBgEncoder", "localDecoder", "t0", "trackIndex", "useSegments", "exportBackground", "exportPortrait", "$this$withSession", "extractor", "decoder", "pipeline", "bgEncoder", "portraitEncoder", "bgEglSurface", "portraitEglSurface", "outputRoot", "textureSession", "session", "outputRootDir", "bgVideoFile", "portraitVideoFile", "decodeExtractor", "localPipeline", "exportLayout", "localPortraitEncoder", "localBgEncoder", "localDecoder", "t0", "trackIndex", "useSegments", "exportBackground", "exportPortrait", "frameCount", "$this$withSession", "extractor", "decoder", "pipeline", "bgEncoder", "portraitEncoder", "bgEglSurface", "portraitEglSurface", "outputRoot", "textureSession", "$this$withSession", "extractor", "decoder", "pipeline", "bgEncoder", "portraitEncoder", "bgEglSurface", "portraitEglSurface", "outputRoot", "textureSession"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "J$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "J$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "J$0", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "J$0", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9"})
@SourceDebugExtension({"SMAP\nSplitDepthMp4Exporter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SplitDepthMp4Exporter.kt\ncom/heytap/health/video/internal/export/SplitDepthMp4Exporter$export$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,344:1\n1#2:345\n1761#3,3:346\n1761#3,3:349\n1374#3:352\n1460#3,5:353\n1563#3:358\n1634#3,3:359\n1563#3:362\n1634#3,3:363\n*S KotlinDebug\n*F\n+ 1 SplitDepthMp4Exporter.kt\ncom/heytap/health/video/internal/export/SplitDepthMp4Exporter$export$2\n*L\n173#1:346,3\n178#1:349,3\n207#1:352\n207#1:353,5\n210#1:358\n210#1:359,3\n211#1:362\n211#1:363,3\n*E\n"})
/* loaded from: classes10.dex */
public final class SplitDepthMp4Exporter$export$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ExportSplitVideoResult>, Object> {
    final /* synthetic */ String $cutoutColor;
    final /* synthetic */ boolean $cutoutEnabled;
    final /* synthetic */ DepthBackgroundExportSource $depthBackgroundExportSource;
    final /* synthetic */ boolean $depthEffectEnabled;
    final /* synthetic */ DepthStaticLayerExportSource $depthStaticLayerExportSource;
    final /* synthetic */ Long $endMs;
    final /* synthetic */ Integer $exportHeight;
    final /* synthetic */ Integer $exportWidth;
    final /* synthetic */ boolean $fusedStageHalfBgMode;
    final /* synthetic */ boolean $isFusedStage;
    final /* synthetic */ MainContentExportTrack $mainContentExportTrack;
    final /* synthetic */ float $maskSoftness;
    final /* synthetic */ float $maskThreshold;
    final /* synthetic */ Function2<Integer, Continuation<? super Unit>, Object> $onProgress;
    final /* synthetic */ boolean $outlineEffectEnabled;
    final /* synthetic */ OutlineMaskParams $outlineParams;
    final /* synthetic */ sa7.a.b $outputSpec;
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
    long J$0;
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
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    final /* synthetic */ SplitDepthMp4Exporter this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.video.internal.export.SplitDepthMp4Exporter$export$2$3", f = "SplitDepthMp4Exporter.kt", i = {}, l = {120}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.video.internal.export.SplitDepthMp4Exporter$export$2$3, reason: invalid class name */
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
    /* renamed from: com.heytap.health.video.internal.export.SplitDepthMp4Exporter$export$2$4, reason: invalid class name */
    public static final /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function0<Unit> {
        public AnonymousClass4(Object obj) {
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

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.video.internal.export.SplitDepthMp4Exporter$export$2$9", f = "SplitDepthMp4Exporter.kt", i = {}, l = {322}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.video.internal.export.SplitDepthMp4Exporter$export$2$9, reason: invalid class name */
    public static final class AnonymousClass9 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<Integer, Continuation<? super Unit>, Object> $onProgress;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass9(Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super AnonymousClass9> continuation) {
            super(2, continuation);
            this.$onProgress = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass9(this.$onProgress, continuation);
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
            return ((AnonymousClass9) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SplitDepthMp4Exporter$export$2(SplitDepthMp4Exporter splitDepthMp4Exporter, int i, long j, Long l, Integer num, Integer num2, boolean z, DepthStaticLayerExportSource depthStaticLayerExportSource, boolean z2, sa7.a.b bVar, Uri uri, sre sreVar, boolean z3, boolean z4, ExportPresentationShape exportPresentationShape, TextureWindowState textureWindowState, boolean z5, boolean z6, String str, boolean z7, float f, float f2, boolean z8, boolean z9, OutlineMaskParams outlineMaskParams, DepthBackgroundExportSource depthBackgroundExportSource, boolean z10, List<SegmentRequest> list, MainContentExportTrack mainContentExportTrack, Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super SplitDepthMp4Exporter$export$2> continuation) {
        super(2, continuation);
        this.this$0 = splitDepthMp4Exporter;
        this.$targetFps = i;
        this.$startMs = j;
        this.$endMs = l;
        this.$exportWidth = num;
        this.$exportHeight = num2;
        this.$useSplitVideoSampling = z;
        this.$depthStaticLayerExportSource = depthStaticLayerExportSource;
        this.$fusedStageHalfBgMode = z2;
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
        this.$segments = list;
        this.$mainContentExportTrack = mainContentExportTrack;
        this.$onProgress = function2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$9(qc3 qc3Var, SplitDepthMp4Exporter splitDepthMp4Exporter, MediaFormat mediaFormat) {
        mb7 mb7Var = mb7.a;
        int iF = mb7Var.f(mediaFormat);
        int iG = mb7Var.g(mediaFormat);
        qc3Var.n1(mediaFormat);
        String str = splitDepthMp4Exporter.tag;
        j97 j97Var = j97.a;
        tho.a(str, "split video output color: standard=" + j97Var.a(iF) + "(" + iF + "), rawTransfer=" + j97Var.b(iG) + "(" + iG + "), effectiveTransfer=" + j97Var.b(j97Var.i(iF, iG)) + "(" + j97Var.i(iF, iG) + ")");
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SplitDepthMp4Exporter$export$2 splitDepthMp4Exporter$export$2 = new SplitDepthMp4Exporter$export$2(this.this$0, this.$targetFps, this.$startMs, this.$endMs, this.$exportWidth, this.$exportHeight, this.$useSplitVideoSampling, this.$depthStaticLayerExportSource, this.$fusedStageHalfBgMode, null, this.$videoUri, this.$portraitTopOverlayCompositor, this.$wasMainPlaying, this.$isFusedStage, this.$presentationShape, this.$textureWindowState, this.$slotMaskExportEnabled, this.$cutoutEnabled, this.$cutoutColor, this.$userMaskEffectEnabled, this.$maskThreshold, this.$maskSoftness, this.$depthEffectEnabled, this.$outlineEffectEnabled, this.$outlineParams, this.$depthBackgroundExportSource, this.$staticBgPortraitVideoHybrid, this.$segments, this.$mainContentExportTrack, this.$onProgress, continuation);
        splitDepthMp4Exporter$export$2.L$0 = obj;
        return splitDepthMp4Exporter$export$2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(27:(10:510|24|(1:26)(1:29)|30|(1:35)(1:34)|36|(1:41)(1:40)|42|43|(3:45|46|(4:51|(3:54|(2:580|56)(1:57)|52)|579|50)(1:50))(2:58|59))|(8:(34:61|(3:66|(3:69|(1:578)(1:72)|67)|577)|65|(1:75)(1:76)|(1:78)(1:80)|(14:492|82|(3:85|86|83)|574|87|88|522|89|(2:92|90)|575|96|(2:99|97)|576|100)(1:104)|564|105|(1:107)|(1:109)|110|111|556|112|113|540|114|115|520|116|117|504|118|119|488|120|121|570|122|123|550|124|125|(2:127|404)(23:128|18|534|129|130|532|131|(3:133|508|134)(1:137)|(1:139)|140|141|524|142|143|516|144|145|506|146|147|(13:150|500|151|152|496|153|154|477|155|156|(3:512|158|162)|163|(2:165|(32:168|169|171|536|172|(1:174)|177|558|180|(1:182)(1:185)|186|475|189|(1:191)(1:194)|195|498|198|(1:200)(1:203)|204|526|207|(1:209)(1:212)|213|546|216|(1:218)(1:221)|222|568|225|(1:227)(1:230)|231|234))(31:170|171|536|172|(0)|177|558|180|(0)(0)|186|475|189|(0)(0)|195|498|198|(0)(0)|204|526|207|(0)(0)|213|546|216|(0)(0)|222|568|225|(0)(0)|231|234))|149|581))(1:73)|570|122|123|550|124|125|(0)(0))|71|(0)(0)|(0)(0)|(0)(0)|564|105|(0)|(0)|110|111|556|112|113|540|114|115|520|116|117|504|118|119|488|120|121) */
    /* JADX WARN: Can't wrap try/catch for region: R(36:510|24|(1:26)(1:29)|30|(1:35)(1:34)|36|(1:41)(1:40)|42|43|(3:45|46|(4:51|(3:54|(2:580|56)(1:57)|52)|579|50)(1:50))(2:58|59)|(8:(34:61|(3:66|(3:69|(1:578)(1:72)|67)|577)|65|(1:75)(1:76)|(1:78)(1:80)|(14:492|82|(3:85|86|83)|574|87|88|522|89|(2:92|90)|575|96|(2:99|97)|576|100)(1:104)|564|105|(1:107)|(1:109)|110|111|556|112|113|540|114|115|520|116|117|504|118|119|488|120|121|570|122|123|550|124|125|(2:127|404)(23:128|18|534|129|130|532|131|(3:133|508|134)(1:137)|(1:139)|140|141|524|142|143|516|144|145|506|146|147|(13:150|500|151|152|496|153|154|477|155|156|(3:512|158|162)|163|(2:165|(32:168|169|171|536|172|(1:174)|177|558|180|(1:182)(1:185)|186|475|189|(1:191)(1:194)|195|498|198|(1:200)(1:203)|204|526|207|(1:209)(1:212)|213|546|216|(1:218)(1:221)|222|568|225|(1:227)(1:230)|231|234))(31:170|171|536|172|(0)|177|558|180|(0)(0)|186|475|189|(0)(0)|195|498|198|(0)(0)|204|526|207|(0)(0)|213|546|216|(0)(0)|222|568|225|(0)(0)|231|234))|149|581))(1:73)|570|122|123|550|124|125|(0)(0))|71|(0)(0)|(0)(0)|(0)(0)|564|105|(0)|(0)|110|111|556|112|113|540|114|115|520|116|117|504|118|119|488|120|121) */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x09b1, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x09b2, code lost:
    
        r30 = r3;
        r31 = r4;
        r28 = r5;
        r34 = r34;
        r33 = r33;
        r4 = r3;
        r26 = r14;
        r27 = r15;
        r24 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x09c3, code lost:
    
        r8 = r2;
        r3 = r80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x09c7, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:265:0x09c8, code lost:
    
        r24 = r2;
        r30 = r3;
        r31 = r4;
        r28 = r5;
        r34 = r34;
        r33 = r33;
        r4 = r3;
        r26 = r14;
        r27 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x09da, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:267:0x09db, code lost:
    
        r30 = r3;
        r31 = r4;
        r28 = r5;
        r29 = r7;
        r34 = r34;
        r33 = r33;
        r4 = r3;
        r26 = r14;
        r27 = r15;
        r24 = r22;
        r3 = r80;
        r8 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x09f1, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x09f2, code lost:
    
        r8 = r2;
        r30 = r3;
        r31 = r4;
        r28 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x09f9, code lost:
    
        r26 = r14;
        r27 = r15;
        r4 = r3;
        r24 = r22;
        r3 = r80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:271:0x0a03, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:272:0x0a04, code lost:
    
        r8 = r2;
        r30 = r3;
        r31 = r4;
        r28 = r5;
        r33 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:273:0x0a0e, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:274:0x0a0f, code lost:
    
        r8 = r2;
        r30 = r3;
        r31 = r4;
        r33 = r13;
        r3 = r80;
        r1 = r0;
        r2 = r3;
        r7 = r22;
        r5 = r14;
        r6 = r15;
        r13 = r5;
        r11 = r29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:275:0x0a2f, code lost:
    
        r9 = r30;
        r10 = r31;
        r4 = r33;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x04c7  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x04dd A[Catch: all -> 0x045b, TRY_ENTER, TryCatch #25 {all -> 0x045b, blocks: (B:89:0x041e, B:90:0x0429, B:92:0x042f, B:96:0x046c, B:97:0x047f, B:99:0x0485, B:100:0x049b, B:107:0x04dd, B:109:0x04e9), top: B:522:0x041e }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x04e9 A[Catch: all -> 0x045b, TRY_LEAVE, TryCatch #25 {all -> 0x045b, blocks: (B:89:0x041e, B:90:0x0429, B:92:0x042f, B:96:0x046c, B:97:0x047f, B:99:0x0485, B:100:0x049b, B:107:0x04dd, B:109:0x04e9), top: B:522:0x041e }] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x065b  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x065e  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x06c0  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x06d9  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x06dc A[Catch: all -> 0x06c7, TRY_LEAVE, TryCatch #18 {all -> 0x06c7, blocks: (B:134:0x06c1, B:139:0x06dc), top: B:508:0x06c1 }] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0778  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x07df  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0834  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0855 A[Catch: all -> 0x086a, TryCatch #32 {all -> 0x086a, blocks: (B:172:0x084f, B:174:0x0855, B:177:0x086c), top: B:536:0x084f }] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0881 A[Catch: all -> 0x0887, TryCatch #43 {all -> 0x0887, blocks: (B:180:0x087b, B:182:0x0881, B:186:0x088a), top: B:558:0x087b }] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0889  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x089d A[Catch: all -> 0x08a3, TryCatch #1 {all -> 0x08a3, blocks: (B:189:0x0897, B:191:0x089d, B:195:0x08a6), top: B:475:0x0897 }] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x08a5  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x08b9 A[Catch: all -> 0x08bf, TryCatch #13 {all -> 0x08bf, blocks: (B:198:0x08b3, B:200:0x08b9, B:204:0x08c2), top: B:498:0x08b3 }] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x08c1  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x08d5 A[Catch: all -> 0x08db, TryCatch #27 {all -> 0x08db, blocks: (B:207:0x08cf, B:209:0x08d5, B:213:0x08de), top: B:526:0x08cf }] */
    /* JADX WARN: Removed duplicated region for block: B:212:0x08dd  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x08f1 A[Catch: all -> 0x08f7, TryCatch #37 {all -> 0x08f7, blocks: (B:216:0x08eb, B:218:0x08f1, B:222:0x08fa), top: B:546:0x08eb }] */
    /* JADX WARN: Removed duplicated region for block: B:221:0x08f9  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x090d A[Catch: all -> 0x0913, TryCatch #48 {all -> 0x0913, blocks: (B:225:0x0907, B:227:0x090d, B:231:0x0916), top: B:568:0x0907 }] */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0915  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0bbe A[Catch: all -> 0x0bd3, TryCatch #21 {all -> 0x0bd3, blocks: (B:299:0x0bb8, B:301:0x0bbe, B:304:0x0bd5), top: B:514:0x0bb8 }] */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0bea A[Catch: all -> 0x0bf0, TryCatch #33 {all -> 0x0bf0, blocks: (B:307:0x0be4, B:309:0x0bea, B:313:0x0bf3), top: B:538:0x0be4 }] */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0bf2  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0c06 A[Catch: all -> 0x0c0c, TryCatch #44 {all -> 0x0c0c, blocks: (B:316:0x0c00, B:318:0x0c06, B:322:0x0c0f), top: B:560:0x0c00 }] */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0c0e  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0c22 A[Catch: all -> 0x0c28, TryCatch #4 {all -> 0x0c28, blocks: (B:325:0x0c1c, B:327:0x0c22, B:331:0x0c2b), top: B:481:0x0c1c }] */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0c2a  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0c3e A[Catch: all -> 0x0c44, TryCatch #15 {all -> 0x0c44, blocks: (B:334:0x0c38, B:336:0x0c3e, B:340:0x0c47), top: B:502:0x0c38 }] */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0c46  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0c5a A[Catch: all -> 0x0c60, TryCatch #28 {all -> 0x0c60, blocks: (B:343:0x0c54, B:345:0x0c5a, B:349:0x0c63), top: B:528:0x0c54 }] */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0c62  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0c76 A[Catch: all -> 0x0c7c, TryCatch #38 {all -> 0x0c7c, blocks: (B:352:0x0c70, B:354:0x0c76, B:358:0x0c7f), top: B:548:0x0c70 }] */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0c7e  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x0d93  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x0dd5  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x0dec A[Catch: all -> 0x0e01, TryCatch #41 {all -> 0x0e01, blocks: (B:410:0x0de6, B:412:0x0dec, B:415:0x0e03), top: B:554:0x0de6 }] */
    /* JADX WARN: Removed duplicated region for block: B:420:0x0e18 A[Catch: all -> 0x0e1e, TryCatch #50 {all -> 0x0e1e, blocks: (B:418:0x0e12, B:420:0x0e18, B:424:0x0e21), top: B:572:0x0e12 }] */
    /* JADX WARN: Removed duplicated region for block: B:423:0x0e20  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x0e34 A[Catch: all -> 0x0e3a, TryCatch #11 {all -> 0x0e3a, blocks: (B:427:0x0e2e, B:429:0x0e34, B:433:0x0e3d), top: B:494:0x0e2e }] */
    /* JADX WARN: Removed duplicated region for block: B:432:0x0e3c  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x0e50 A[Catch: all -> 0x0e56, TryCatch #23 {all -> 0x0e56, blocks: (B:436:0x0e4a, B:438:0x0e50, B:442:0x0e59), top: B:518:0x0e4a }] */
    /* JADX WARN: Removed duplicated region for block: B:441:0x0e58  */
    /* JADX WARN: Removed duplicated region for block: B:447:0x0e6c A[Catch: all -> 0x0e72, TryCatch #36 {all -> 0x0e72, blocks: (B:445:0x0e66, B:447:0x0e6c, B:451:0x0e75), top: B:544:0x0e66 }] */
    /* JADX WARN: Removed duplicated region for block: B:450:0x0e74  */
    /* JADX WARN: Removed duplicated region for block: B:456:0x0e88 A[Catch: all -> 0x0e8e, TryCatch #47 {all -> 0x0e8e, blocks: (B:454:0x0e82, B:456:0x0e88, B:460:0x0e91), top: B:566:0x0e82 }] */
    /* JADX WARN: Removed duplicated region for block: B:459:0x0e90  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x0ea4 A[Catch: all -> 0x0eaa, TryCatch #6 {all -> 0x0eaa, blocks: (B:463:0x0e9e, B:465:0x0ea4, B:469:0x0ead), top: B:484:0x0e9e }] */
    /* JADX WARN: Removed duplicated region for block: B:468:0x0eac  */
    /* JADX WARN: Removed duplicated region for block: B:492:0x03c5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:512:0x07c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:552:0x0d75 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x035e A[Catch: all -> 0x0249, TryCatch #19 {all -> 0x0249, blocks: (B:24:0x0242, B:32:0x025e, B:38:0x026b, B:46:0x02e3, B:48:0x02ed, B:61:0x0324, B:63:0x032e, B:75:0x035e, B:78:0x0392, B:85:0x03ef, B:66:0x0339, B:67:0x033d, B:69:0x0343, B:51:0x02f8, B:52:0x02fc, B:54:0x0302), top: B:510:0x0242 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0392 A[Catch: all -> 0x0249, TRY_LEAVE, TryCatch #19 {all -> 0x0249, blocks: (B:24:0x0242, B:32:0x025e, B:38:0x026b, B:46:0x02e3, B:48:0x02ed, B:61:0x0324, B:63:0x032e, B:75:0x035e, B:78:0x0392, B:85:0x03ef, B:66:0x0339, B:67:0x033d, B:69:0x0343, B:51:0x02f8, B:52:0x02fc, B:54:0x0302), top: B:510:0x0242 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x03bf  */
    /* JADX WARN: Type inference failed for: r13v3, types: [T, android.media.MediaExtractor] */
    /* JADX WARN: Type inference failed for: r22v12, types: [T, com.oplus.aiunit.vision.iyl] */
    /* JADX WARN: Type inference failed for: r24v16, types: [T, com.oplus.aiunit.vision.iyl] */
    /* JADX WARN: Type inference failed for: r27v2, types: [T, com.oplus.aiunit.vision.qc3, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v39, types: [T, android.media.MediaCodec, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v51, types: [T, android.opengl.EGLSurface] */
    /* JADX WARN: Type inference failed for: r6v53, types: [T, android.opengl.EGLSurface] */
    /* JADX WARN: Type inference failed for: r8v18, types: [T, com.oplus.aiunit.vision.mzd] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineScope coroutineScope;
        Object obj2;
        SplitDepthMp4Exporter$export$2 splitDepthMp4Exporter$export$2;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        Ref.ObjectRef objectRef3;
        Throwable th;
        Ref.ObjectRef objectRef4;
        Ref.ObjectRef objectRef5;
        File file;
        Ref.ObjectRef objectRef6;
        Ref.ObjectRef objectRef7;
        Object obj3;
        Ref.ObjectRef objectRef8;
        Ref.ObjectRef objectRef9;
        Ref.ObjectRef objectRef10;
        Ref.ObjectRef objectRef11;
        Ref.ObjectRef objectRef12;
        File file2;
        Ref.ObjectRef objectRef13;
        ExportSplitVideoResult exportSplitVideoResult;
        Object objM4889constructorimpl;
        File file3;
        Ref.ObjectRef objectRef14;
        Ref.ObjectRef objectRef15;
        Ref.ObjectRef objectRef16;
        Ref.ObjectRef objectRef17;
        Ref.ObjectRef objectRef18;
        Ref.ObjectRef objectRef19;
        ExportSplitVideoResult exportSplitVideoResult2;
        File file4;
        Ref.ObjectRef objectRef20;
        Ref.ObjectRef objectRef21;
        MediaExtractor mediaExtractor;
        Unit unit;
        MediaCodec mediaCodec;
        Unit unit2;
        MediaCodec mediaCodec2;
        Unit unit3;
        qc3 qc3Var;
        Unit unit4;
        iyl iylVar;
        Unit unit5;
        iyl iylVar2;
        Unit unit6;
        T t;
        MediaExtractor mediaExtractor2;
        final ?? qc3Var2;
        ExportDepthSplitLayout exportDepthSplitLayoutF;
        boolean zIsEmpty;
        boolean z;
        File file5;
        boolean zB;
        ExportDepthSplitLayout exportDepthSplitLayout;
        int i;
        int i2;
        File file6;
        boolean z2;
        File file7;
        File file8;
        File file9;
        String str;
        List<SegmentRequest> list;
        Ref.ObjectRef objectRef22;
        File file10;
        iyl iylVar3;
        iyl iylVar4;
        Ref.ObjectRef objectRef23;
        Ref.ObjectRef objectRef24;
        Ref.ObjectRef objectRef25;
        Ref.ObjectRef objectRef26;
        Ref.ObjectRef objectRef27;
        Ref.ObjectRef objectRef28;
        Ref.ObjectRef objectRef29;
        Object obj4;
        File file11;
        ExportSession exportSession;
        Ref.ObjectRef objectRef30;
        File file12;
        iyl iylVar5;
        int i3;
        qc3 qc3Var3;
        iyl iylVar6;
        String str2;
        CoroutineScope coroutineScope2;
        Object obj5;
        Object objB;
        MediaCodec mediaCodec3;
        File file13;
        File file14;
        Ref.ObjectRef objectRef31;
        Ref.ObjectRef objectRef32;
        long j;
        int i4;
        File file15;
        int i5;
        int i6;
        Ref.ObjectRef objectRef33;
        Ref.ObjectRef objectRef34;
        Ref.ObjectRef objectRef35;
        Ref.ObjectRef objectRef36;
        File file16;
        Object obj6;
        Ref.ObjectRef objectRef37;
        Ref.ObjectRef objectRef38;
        Ref.ObjectRef objectRef39;
        Ref.ObjectRef objectRef40;
        Ref.ObjectRef objectRef41;
        Ref.ObjectRef objectRef42;
        Ref.ObjectRef objectRef43;
        File file17;
        File file18;
        long j2;
        Ref.ObjectRef objectRef44;
        iyl iylVar7;
        Object obj7;
        iyl iylVar8;
        boolean z3;
        int i7;
        Object objWithContext;
        Object obj8;
        Ref.ObjectRef objectRef45;
        Object obj9;
        File file19;
        Ref.ObjectRef objectRef46;
        long j3;
        File file20;
        Ref.ObjectRef objectRef47;
        File file21;
        Ref.ObjectRef objectRef48;
        File file22;
        mzd mzdVar;
        Object objM4889constructorimpl2;
        sre sreVar;
        Unit unit7;
        File file23;
        Throwable th2;
        File file24;
        Ref.ObjectRef objectRef49;
        Object obj10;
        Ref.ObjectRef objectRef50;
        File file25;
        ExportSplitVideoResult exportSplitVideoResult3;
        mzd mzdVar2;
        Object objM4889constructorimpl3;
        sre sreVar2;
        Ref.ObjectRef objectRef51;
        Ref.ObjectRef objectRef52;
        Ref.ObjectRef objectRef53;
        Ref.ObjectRef objectRef54;
        File file26;
        ExportSplitVideoResult exportSplitVideoResult4;
        Ref.ObjectRef objectRef55;
        Ref.ObjectRef objectRef56;
        Ref.ObjectRef objectRef57;
        File file27;
        Ref.ObjectRef objectRef58;
        Ref.ObjectRef objectRef59;
        MediaExtractor mediaExtractor3;
        Unit unit8;
        MediaCodec mediaCodec4;
        Unit unit9;
        MediaCodec mediaCodec5;
        Unit unit10;
        qc3 qc3Var4;
        Unit unit11;
        iyl iylVar9;
        Unit unit12;
        iyl iylVar10;
        Unit unit13;
        T t2;
        Ref.ObjectRef objectRef60;
        MediaExtractor mediaExtractor4;
        Unit unit14;
        MediaCodec mediaCodec6;
        Unit unit15;
        MediaCodec mediaCodec7;
        Unit unit16;
        qc3 qc3Var5;
        Unit unit17;
        iyl iylVar11;
        Unit unit18;
        iyl iylVar12;
        Unit unit19;
        T t3;
        CoroutineScope coroutineScope3 = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                coroutineScope = coroutineScope3;
                obj2 = coroutine_suspended;
                splitDepthMp4Exporter$export$2 = this;
                ResultKt.throwOnFailure(obj);
                Ref.ObjectRef objectRef61 = new Ref.ObjectRef();
                Ref.ObjectRef objectRef62 = new Ref.ObjectRef();
                Ref.ObjectRef objectRef63 = new Ref.ObjectRef();
                objectRef = new Ref.ObjectRef();
                Ref.ObjectRef objectRef64 = new Ref.ObjectRef();
                Ref.ObjectRef objectRef65 = new Ref.ObjectRef();
                Ref.ObjectRef objectRef66 = new Ref.ObjectRef();
                Ref.ObjectRef objectRef67 = new Ref.ObjectRef();
                try {
                    splitDepthMp4Exporter$export$2.this$0.exportRun.a();
                    System.currentTimeMillis();
                    ?? mediaExtractor5 = new MediaExtractor();
                    mediaExtractor5.setDataSource(splitDepthMp4Exporter$export$2.this$0.context, splitDepthMp4Exporter$export$2.$videoUri, null);
                    Unit unit20 = Unit.INSTANCE;
                    objectRef61.element = mediaExtractor5;
                    mb7 mb7Var = mb7.a;
                    int iB = mb7Var.B(mediaExtractor5);
                    try {
                        if (iB < 0) {
                            throw new IllegalArgumentException("未找到视频轨道");
                        }
                        ((MediaExtractor) objectRef61.element).selectTrack(iB);
                        mb7.c(mb7Var, (MediaExtractor) objectRef61.element, iB, splitDepthMp4Exporter$export$2.$targetFps, splitDepthMp4Exporter$export$2.$startMs, splitDepthMp4Exporter$export$2.$endMs, splitDepthMp4Exporter$export$2.$exportWidth, splitDepthMp4Exporter$export$2.$exportHeight, mb7Var.k(splitDepthMp4Exporter$export$2.$useSplitVideoSampling && splitDepthMp4Exporter$export$2.$depthStaticLayerExportSource == null, splitDepthMp4Exporter$export$2.$fusedStageHalfBgMode && splitDepthMp4Exporter$export$2.$depthStaticLayerExportSource == null), 0, false, false, 1792, null);
                        ra7 ra7Var = ra7.a;
                        throw null;
                    } catch (Throwable th3) {
                        th = th3;
                        objectRef2 = objectRef66;
                        objectRef3 = objectRef67;
                        th = th;
                        objectRef4 = objectRef63;
                        objectRef5 = objectRef64;
                        file = null;
                        objectRef6 = objectRef62;
                        objectRef7 = objectRef65;
                        obj3 = obj;
                        mzdVar = (mzd) objectRef3.element;
                        if (mzdVar != null) {
                        }
                        sreVar = splitDepthMp4Exporter$export$2.$portraitTopOverlayCompositor;
                        if (sreVar != null) {
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    obj = objectRef61;
                }
                break;
            case 1:
                coroutineScope = coroutineScope3;
                splitDepthMp4Exporter$export$2 = this;
                int i8 = splitDepthMp4Exporter$export$2.I$0;
                long j4 = splitDepthMp4Exporter$export$2.J$0;
                File file28 = (File) splitDepthMp4Exporter$export$2.L$13;
                File file29 = (File) splitDepthMp4Exporter$export$2.L$12;
                File file30 = (File) splitDepthMp4Exporter$export$2.L$11;
                ExportSession exportSession2 = (ExportSession) splitDepthMp4Exporter$export$2.L$10;
                objectRef3 = (Ref.ObjectRef) splitDepthMp4Exporter$export$2.L$9;
                File file31 = (File) splitDepthMp4Exporter$export$2.L$8;
                Ref.ObjectRef objectRef68 = (Ref.ObjectRef) splitDepthMp4Exporter$export$2.L$7;
                Ref.ObjectRef objectRef69 = (Ref.ObjectRef) splitDepthMp4Exporter$export$2.L$6;
                objectRef8 = (Ref.ObjectRef) splitDepthMp4Exporter$export$2.L$5;
                objectRef9 = (Ref.ObjectRef) splitDepthMp4Exporter$export$2.L$4;
                objectRef10 = (Ref.ObjectRef) splitDepthMp4Exporter$export$2.L$3;
                objectRef11 = (Ref.ObjectRef) splitDepthMp4Exporter$export$2.L$2;
                objectRef12 = (Ref.ObjectRef) splitDepthMp4Exporter$export$2.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Throwable th5) {
                    th = th5;
                    file2 = file31;
                    objectRef13 = objectRef69;
                    obj2 = coroutine_suspended;
                }
                try {
                    tho.a(splitDepthMp4Exporter$export$2.this$0.tag, "exportToSdrMp4 cost: " + (System.currentTimeMillis() - j4) + "ms, frames=0 (empty range)");
                    exportSplitVideoResult = new ExportSplitVideoResult(file30, file29, file28, 0);
                    mzd mzdVar3 = (mzd) objectRef3.element;
                    if (mzdVar3 != null) {
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            mzdVar3.u();
                            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th6) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th6));
                        }
                        Result.m4888boximpl(objM4889constructorimpl);
                    }
                    sre sreVar3 = splitDepthMp4Exporter$export$2.$portraitTopOverlayCompositor;
                    if (sreVar3 == null) {
                        file3 = file31;
                        objectRef14 = objectRef69;
                        objectRef15 = objectRef68;
                        i97.c(i97.a, splitDepthMp4Exporter$export$2.this$0.exportRun, file3, null, 4, null);
                        Result.Companion companion3 = Result.INSTANCE;
                        t = objectRef10.element;
                        if (t != 0) {
                        }
                        Result.m4889constructorimpl(Unit.INSTANCE);
                        iylVar2 = (iyl) objectRef9.element;
                        if (iylVar2 != null) {
                        }
                        Result.m4889constructorimpl(unit6);
                        iylVar = (iyl) objectRef8.element;
                        if (iylVar != null) {
                        }
                        Result.m4889constructorimpl(unit5);
                        qc3Var = (qc3) objectRef10.element;
                        if (qc3Var != null) {
                        }
                        Result.m4889constructorimpl(unit4);
                        mediaCodec2 = (MediaCodec) objectRef11.element;
                        if (mediaCodec2 != null) {
                        }
                        Result.m4889constructorimpl(unit3);
                        mediaCodec = (MediaCodec) objectRef11.element;
                        if (mediaCodec != null) {
                        }
                        Result.m4889constructorimpl(unit2);
                        mediaExtractor = (MediaExtractor) objectRef12.element;
                        if (mediaExtractor != null) {
                        }
                        Result.m4889constructorimpl(unit);
                        return exportSplitVideoResult;
                    }
                    splitDepthMp4Exporter$export$2.L$0 = coroutineScope;
                    splitDepthMp4Exporter$export$2.L$1 = objectRef12;
                    splitDepthMp4Exporter$export$2.L$2 = objectRef11;
                    splitDepthMp4Exporter$export$2.L$3 = objectRef10;
                    splitDepthMp4Exporter$export$2.L$4 = objectRef9;
                    splitDepthMp4Exporter$export$2.L$5 = objectRef8;
                    splitDepthMp4Exporter$export$2.L$6 = objectRef69;
                    splitDepthMp4Exporter$export$2.L$7 = objectRef68;
                    splitDepthMp4Exporter$export$2.L$8 = file31;
                    splitDepthMp4Exporter$export$2.L$9 = SpillingKt.nullOutSpilledVariable(objectRef3);
                    splitDepthMp4Exporter$export$2.L$10 = SpillingKt.nullOutSpilledVariable(exportSession2);
                    splitDepthMp4Exporter$export$2.L$11 = SpillingKt.nullOutSpilledVariable(file30);
                    splitDepthMp4Exporter$export$2.L$12 = SpillingKt.nullOutSpilledVariable(file29);
                    splitDepthMp4Exporter$export$2.L$13 = SpillingKt.nullOutSpilledVariable(file28);
                    splitDepthMp4Exporter$export$2.L$14 = exportSplitVideoResult;
                    splitDepthMp4Exporter$export$2.J$0 = j4;
                    splitDepthMp4Exporter$export$2.I$0 = i8;
                    splitDepthMp4Exporter$export$2.label = 2;
                    if (sreVar3.i(splitDepthMp4Exporter$export$2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objectRef16 = objectRef10;
                    objectRef17 = objectRef11;
                    objectRef18 = objectRef12;
                    objectRef19 = objectRef8;
                    exportSplitVideoResult2 = exportSplitVideoResult;
                    objectRef15 = objectRef68;
                    file4 = file31;
                    objectRef20 = objectRef9;
                    objectRef21 = objectRef69;
                    Unit unit21 = Unit.INSTANCE;
                    exportSplitVideoResult = exportSplitVideoResult2;
                    file3 = file4;
                    objectRef14 = objectRef21;
                    objectRef8 = objectRef19;
                    objectRef9 = objectRef20;
                    objectRef10 = objectRef16;
                    objectRef11 = objectRef17;
                    objectRef12 = objectRef18;
                    i97.c(i97.a, splitDepthMp4Exporter$export$2.this$0.exportRun, file3, null, 4, null);
                    try {
                        Result.Companion companion32 = Result.INSTANCE;
                        t = objectRef10.element;
                        if (t != 0) {
                            ((qc3) t).M0((EGLSurface) objectRef14.element);
                            ((qc3) objectRef10.element).M0((EGLSurface) objectRef15.element);
                        }
                        Result.m4889constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th7) {
                        Result.Companion companion4 = Result.INSTANCE;
                        Result.m4889constructorimpl(ResultKt.createFailure(th7));
                    }
                    try {
                        iylVar2 = (iyl) objectRef9.element;
                        if (iylVar2 != null) {
                            iylVar2.d();
                            unit6 = Unit.INSTANCE;
                        } else {
                            unit6 = null;
                        }
                        Result.m4889constructorimpl(unit6);
                    } catch (Throwable th8) {
                        Result.Companion companion5 = Result.INSTANCE;
                        Result.m4889constructorimpl(ResultKt.createFailure(th8));
                    }
                    try {
                        iylVar = (iyl) objectRef8.element;
                        if (iylVar != null) {
                            iylVar.d();
                            unit5 = Unit.INSTANCE;
                        } else {
                            unit5 = null;
                        }
                        Result.m4889constructorimpl(unit5);
                    } catch (Throwable th9) {
                        Result.Companion companion6 = Result.INSTANCE;
                        Result.m4889constructorimpl(ResultKt.createFailure(th9));
                    }
                    try {
                        qc3Var = (qc3) objectRef10.element;
                        if (qc3Var != null) {
                            qc3Var.L0();
                            unit4 = Unit.INSTANCE;
                        } else {
                            unit4 = null;
                        }
                        Result.m4889constructorimpl(unit4);
                    } catch (Throwable th10) {
                        Result.Companion companion7 = Result.INSTANCE;
                        Result.m4889constructorimpl(ResultKt.createFailure(th10));
                    }
                    try {
                        mediaCodec2 = (MediaCodec) objectRef11.element;
                        if (mediaCodec2 != null) {
                            mediaCodec2.stop();
                            unit3 = Unit.INSTANCE;
                        } else {
                            unit3 = null;
                        }
                        Result.m4889constructorimpl(unit3);
                    } catch (Throwable th11) {
                        Result.Companion companion8 = Result.INSTANCE;
                        Result.m4889constructorimpl(ResultKt.createFailure(th11));
                    }
                    try {
                        mediaCodec = (MediaCodec) objectRef11.element;
                        if (mediaCodec != null) {
                            mediaCodec.release();
                            unit2 = Unit.INSTANCE;
                        } else {
                            unit2 = null;
                        }
                        Result.m4889constructorimpl(unit2);
                    } catch (Throwable th12) {
                        Result.Companion companion9 = Result.INSTANCE;
                        Result.m4889constructorimpl(ResultKt.createFailure(th12));
                    }
                    try {
                        mediaExtractor = (MediaExtractor) objectRef12.element;
                        if (mediaExtractor != null) {
                            mediaExtractor.release();
                            unit = Unit.INSTANCE;
                        } else {
                            unit = null;
                        }
                        Result.m4889constructorimpl(unit);
                    } catch (Throwable th13) {
                        Result.Companion companion10 = Result.INSTANCE;
                        Result.m4889constructorimpl(ResultKt.createFailure(th13));
                    }
                    return exportSplitVideoResult;
                } catch (Throwable th14) {
                    th = th14;
                    obj2 = coroutine_suspended;
                    objectRef13 = objectRef69;
                    file2 = file31;
                    objectRef68 = objectRef68;
                    objectRef6 = objectRef11;
                    objectRef5 = objectRef8;
                    objectRef2 = objectRef68;
                    file = file2;
                    obj3 = objectRef12;
                    objectRef = objectRef9;
                    objectRef7 = objectRef13;
                    objectRef4 = objectRef10;
                    th = th;
                    mzdVar = (mzd) objectRef3.element;
                    if (mzdVar != null) {
                    }
                    sreVar = splitDepthMp4Exporter$export$2.$portraitTopOverlayCompositor;
                    if (sreVar != null) {
                    }
                }
                break;
            case 2:
                splitDepthMp4Exporter$export$2 = this;
                exportSplitVideoResult2 = (ExportSplitVideoResult) splitDepthMp4Exporter$export$2.L$14;
                file4 = (File) splitDepthMp4Exporter$export$2.L$8;
                objectRef15 = (Ref.ObjectRef) splitDepthMp4Exporter$export$2.L$7;
                objectRef21 = (Ref.ObjectRef) splitDepthMp4Exporter$export$2.L$6;
                objectRef19 = (Ref.ObjectRef) splitDepthMp4Exporter$export$2.L$5;
                objectRef20 = (Ref.ObjectRef) splitDepthMp4Exporter$export$2.L$4;
                objectRef16 = (Ref.ObjectRef) splitDepthMp4Exporter$export$2.L$3;
                objectRef17 = (Ref.ObjectRef) splitDepthMp4Exporter$export$2.L$2;
                objectRef18 = (Ref.ObjectRef) splitDepthMp4Exporter$export$2.L$1;
                ResultKt.throwOnFailure(obj);
                Unit unit212 = Unit.INSTANCE;
                exportSplitVideoResult = exportSplitVideoResult2;
                file3 = file4;
                objectRef14 = objectRef21;
                objectRef8 = objectRef19;
                objectRef9 = objectRef20;
                objectRef10 = objectRef16;
                objectRef11 = objectRef17;
                objectRef12 = objectRef18;
                i97.c(i97.a, splitDepthMp4Exporter$export$2.this$0.exportRun, file3, null, 4, null);
                Result.Companion companion322 = Result.INSTANCE;
                t = objectRef10.element;
                if (t != 0) {
                }
                Result.m4889constructorimpl(Unit.INSTANCE);
                iylVar2 = (iyl) objectRef9.element;
                if (iylVar2 != null) {
                }
                Result.m4889constructorimpl(unit6);
                iylVar = (iyl) objectRef8.element;
                if (iylVar != null) {
                }
                Result.m4889constructorimpl(unit5);
                qc3Var = (qc3) objectRef10.element;
                if (qc3Var != null) {
                }
                Result.m4889constructorimpl(unit4);
                mediaCodec2 = (MediaCodec) objectRef11.element;
                if (mediaCodec2 != null) {
                }
                Result.m4889constructorimpl(unit3);
                mediaCodec = (MediaCodec) objectRef11.element;
                if (mediaCodec != null) {
                }
                Result.m4889constructorimpl(unit2);
                mediaExtractor = (MediaExtractor) objectRef12.element;
                if (mediaExtractor != null) {
                }
                Result.m4889constructorimpl(unit);
                return exportSplitVideoResult;
            case 3:
                int i9 = this.I$0;
                long j5 = this.J$0;
                mediaExtractor2 = (MediaExtractor) this.L$14;
                File file32 = (File) this.L$13;
                File file33 = (File) this.L$12;
                File file34 = (File) this.L$11;
                ExportSession exportSession3 = (ExportSession) this.L$10;
                objectRef3 = (Ref.ObjectRef) this.L$9;
                File file35 = (File) this.L$8;
                objectRef2 = (Ref.ObjectRef) this.L$7;
                Ref.ObjectRef objectRef70 = (Ref.ObjectRef) this.L$6;
                Ref.ObjectRef objectRef71 = (Ref.ObjectRef) this.L$5;
                Ref.ObjectRef objectRef72 = (Ref.ObjectRef) this.L$4;
                Ref.ObjectRef objectRef73 = (Ref.ObjectRef) this.L$3;
                Ref.ObjectRef objectRef74 = (Ref.ObjectRef) this.L$2;
                Ref.ObjectRef objectRef75 = (Ref.ObjectRef) this.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                    Unit unit22 = Unit.INSTANCE;
                    Context context = this.this$0.context;
                    int srcWidth = exportSession3.getSrcWidth();
                    int srcHeight = exportSession3.getSrcHeight();
                    int outWidth = exportSession3.getOutWidth();
                    int outHeight = exportSession3.getOutHeight();
                    int renderWidth = exportSession3.getRenderWidth();
                    int renderHeight = exportSession3.getRenderHeight();
                    int rotationDegrees = exportSession3.getRotationDegrees();
                    int colorTransfer = exportSession3.getColorTransfer();
                    Bitmap bitmap = this.this$0.slotForegroundMask;
                    Bitmap bitmap2 = this.this$0.slotBackgroundMask;
                    if (this.$useSplitVideoSampling) {
                        try {
                            boolean z4 = this.$depthStaticLayerExportSource == null;
                            qc3Var2 = new qc3(context, srcWidth, srcHeight, outWidth, outHeight, renderWidth, renderHeight, rotationDegrees, colorTransfer, this.$textureWindowState, this.$slotMaskExportEnabled, bitmap, bitmap2, this.$cutoutEnabled, this.$cutoutColor, this.$userMaskEffectEnabled, this.$maskThreshold, this.$maskSoftness, z4, this.$fusedStageHalfBgMode && this.$depthStaticLayerExportSource == null, this.$isFusedStage && this.$depthStaticLayerExportSource == null, this.$depthEffectEnabled, this.$outlineEffectEnabled, this.$outlineParams, db7.a(this.$presentationShape), this.$depthStaticLayerExportSource, this.$depthBackgroundExportSource, iho.a.i());
                            objectRef73.element = qc3Var2;
                            exportDepthSplitLayoutF = p97.f(this.$depthEffectEnabled, this.$slotMaskExportEnabled, this.$staticBgPortraitVideoHybrid, false, 8, null);
                            zIsEmpty = this.$segments.isEmpty();
                            boolean z5 = !zIsEmpty;
                            if (zIsEmpty) {
                                z = z5;
                                file5 = file34;
                                zB = p97.b(exportDepthSplitLayoutF, this.$mainContentExportTrack);
                            } else {
                                z = z5;
                                List<SegmentRequest> list2 = this.$segments;
                                file5 = file34;
                                if ((list2 instanceof Collection) && list2.isEmpty()) {
                                    zB = false;
                                } else {
                                    Iterator it = list2.iterator();
                                    while (it.hasNext()) {
                                        Iterator it2 = it;
                                        if (((SegmentRequest) it.next()).getTrack() == ExportFrameTrack.BACKGROUND) {
                                            zB = true;
                                        } else {
                                            it = it2;
                                        }
                                    }
                                    zB = false;
                                }
                            }
                        } catch (Throwable th15) {
                            coroutineScope = coroutineScope3;
                            objectRef6 = objectRef74;
                            file = file35;
                            objectRef = objectRef72;
                            obj2 = coroutine_suspended;
                            splitDepthMp4Exporter$export$2 = this;
                            obj3 = objectRef75;
                            objectRef7 = objectRef70;
                            th = th15;
                            objectRef4 = objectRef73;
                            objectRef5 = objectRef71;
                            mzdVar = (mzd) objectRef3.element;
                            if (mzdVar != null) {
                            }
                            sreVar = splitDepthMp4Exporter$export$2.$portraitTopOverlayCompositor;
                            if (sreVar != null) {
                            }
                        }
                        try {
                            try {
                                if (zIsEmpty) {
                                    exportDepthSplitLayout = exportDepthSplitLayoutF;
                                } else {
                                    List<SegmentRequest> list3 = this.$segments;
                                    exportDepthSplitLayout = exportDepthSplitLayoutF;
                                    if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                                        Iterator it3 = list3.iterator();
                                        while (it3.hasNext()) {
                                            Iterator it4 = it3;
                                            if (((SegmentRequest) it3.next()).getTrack() != ExportFrameTrack.PORTRAIT) {
                                                it3 = it4;
                                            }
                                        }
                                    }
                                    i = 0;
                                    if (zB) {
                                        i2 = i;
                                        file6 = file33;
                                    } else {
                                        i2 = i;
                                        file6 = file33;
                                        objectRef72.element = new iyl(file33, exportSession3.getOutWidth(), exportSession3.getOutHeight(), RangesKt.coerceAtLeast(this.$targetFps, 1), exportSession3.getFormat(), true, null, false, false, 448, null);
                                    }
                                    if (i2 == 0) {
                                        z2 = zB;
                                        file7 = file32;
                                        objectRef71.element = new iyl(file32, exportSession3.getOutWidth(), exportSession3.getOutHeight(), RangesKt.coerceAtLeast(this.$targetFps, 1), exportSession3.getFormat(), true, null, false, false, 448, null);
                                    } else {
                                        z2 = zB;
                                        file7 = file32;
                                    }
                                    if (zIsEmpty) {
                                        try {
                                            qc3Var2.k0();
                                            file8 = file7;
                                            file9 = file6;
                                            ?? mzdVar4 = new mzd(this.this$0.context, new AnonymousClass4(qc3Var2));
                                            List<SegmentRequest> list4 = this.$segments;
                                            ArrayList arrayList = new ArrayList();
                                            Iterator it5 = list4.iterator();
                                            while (it5.hasNext()) {
                                                Iterator it6 = it5;
                                                CollectionsKt.addAll(arrayList, ((SegmentRequest) it5.next()).d());
                                                it5 = it6;
                                            }
                                            mzdVar4.s(arrayList);
                                            Unit unit23 = Unit.INSTANCE;
                                            objectRef3.element = mzdVar4;
                                            str = this.this$0.tag;
                                            list = this.$segments;
                                            objectRef22 = objectRef3;
                                            file10 = file35;
                                        } catch (Throwable th16) {
                                            th = th16;
                                            coroutineScope = coroutineScope3;
                                            objectRef6 = objectRef74;
                                            obj3 = objectRef75;
                                            objectRef7 = objectRef70;
                                            objectRef = objectRef72;
                                            obj2 = coroutine_suspended;
                                            file = file35;
                                            splitDepthMp4Exporter$export$2 = this;
                                            objectRef4 = objectRef73;
                                            objectRef5 = objectRef71;
                                            th = th;
                                            mzdVar = (mzd) objectRef3.element;
                                            if (mzdVar != null) {
                                            }
                                            sreVar = splitDepthMp4Exporter$export$2.$portraitTopOverlayCompositor;
                                            if (sreVar != null) {
                                            }
                                        }
                                        try {
                                            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                                            for (Iterator it7 = list.iterator(); it7.hasNext(); it7 = it7) {
                                                SegmentRequest segmentRequest = (SegmentRequest) it7.next();
                                                arrayList2.add(segmentRequest.getTrack() + ":" + segmentRequest.getBase());
                                            }
                                            List<SegmentRequest> list5 = this.$segments;
                                            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
                                            Iterator<T> it8 = list5.iterator();
                                            while (it8.hasNext()) {
                                                arrayList3.add(Boxing.boxInt(((SegmentRequest) it8.next()).d().size()));
                                            }
                                            tho.d(str, "export segments=" + arrayList2 + " blits=" + arrayList3);
                                        } catch (Throwable th17) {
                                            th = th17;
                                            coroutineScope = coroutineScope3;
                                            objectRef6 = objectRef74;
                                            obj3 = objectRef75;
                                            objectRef7 = objectRef70;
                                            objectRef = objectRef72;
                                            obj2 = coroutine_suspended;
                                            file = file10;
                                            objectRef3 = objectRef22;
                                            splitDepthMp4Exporter$export$2 = this;
                                            objectRef4 = objectRef73;
                                            objectRef5 = objectRef71;
                                            th = th;
                                            mzdVar = (mzd) objectRef3.element;
                                            if (mzdVar != null) {
                                            }
                                            sreVar = splitDepthMp4Exporter$export$2.$portraitTopOverlayCompositor;
                                            if (sreVar != null) {
                                            }
                                        }
                                    } else {
                                        file9 = file6;
                                        file8 = file7;
                                        file10 = file35;
                                        objectRef22 = objectRef3;
                                    }
                                    iylVar3 = (iyl) objectRef71.element;
                                    iylVar4 = (iyl) objectRef72.element;
                                    if (iylVar4 != null) {
                                        objectRef70.element = qc3Var2.S(iylVar4.getInputSurface());
                                    }
                                    if (iylVar3 != null) {
                                        objectRef2.element = qc3Var2.S(iylVar3.getInputSurface());
                                    }
                                    ?? CreateDecoderByType = MediaCodec.createDecoderByType(exportSession3.getMime());
                                    CreateDecoderByType.configure(exportSession3.getFormat(), qc3Var2.getDecoderSurface(), null, 0);
                                    CreateDecoderByType.start();
                                    Unit unit24 = Unit.INSTANCE;
                                    objectRef74.element = CreateDecoderByType;
                                    ((MediaExtractor) objectRef75.element).seekTo(exportSession3.getStartUs(), 0);
                                    ExportFrameDecoder exportFrameDecoder = ExportFrameDecoder.a;
                                    String str3 = this.this$0.tag;
                                    MediaExtractor mediaExtractor6 = (MediaExtractor) objectRef75.element;
                                    long startUs = exportSession3.getStartUs();
                                    long endUs = exportSession3.getEndUs();
                                    long frameIntervalUs = exportSession3.getFrameIntervalUs();
                                    objectRef23 = objectRef2;
                                    int totalFrames = exportSession3.getTotalFrames();
                                    objectRef27 = objectRef70;
                                    SplitDepthMp4Exporter$export$2$frameCount$1 splitDepthMp4Exporter$export$2$frameCount$1 = new SplitDepthMp4Exporter$export$2$frameCount$1(exportSession3);
                                    jb7 jb7Var = this.this$0.exportRun;
                                    boolean z6 = !qc3Var2.getUseStaticLayerExport();
                                    Function2<Integer, Continuation<? super Unit>, Object> function2 = this.$onProgress;
                                    final SplitDepthMp4Exporter splitDepthMp4Exporter = this.this$0;
                                    Function1 function1 = new Function1() { // from class: com.heytap.health.video.internal.export.h
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj11) {
                                            return SplitDepthMp4Exporter$export$2.invokeSuspend$lambda$9(qc3Var2, splitDepthMp4Exporter, (MediaFormat) obj11);
                                        }
                                    };
                                    SplitDepthMp4Exporter$export$2$frameCount$3 splitDepthMp4Exporter$export$2$frameCount$3 = new SplitDepthMp4Exporter$export$2$frameCount$3(qc3Var2, null);
                                    exportSession = exportSession3;
                                    SplitDepthMp4Exporter$export$2$frameCount$4 splitDepthMp4Exporter$export$2$frameCount$4 = new SplitDepthMp4Exporter$export$2$frameCount$4(qc3Var2, !zIsEmpty, objectRef22, this.$depthEffectEnabled, this.$slotMaskExportEnabled, this.$segments, objectRef27, objectRef23, this.$outlineEffectEnabled, this.$portraitTopOverlayCompositor, exportSession, this.$staticBgPortraitVideoHybrid, this.$mainContentExportTrack, iylVar4, iylVar3, null);
                                    objectRef30 = objectRef22;
                                    this.L$0 = coroutineScope3;
                                    this.L$1 = objectRef75;
                                    this.L$2 = objectRef74;
                                    this.L$3 = objectRef73;
                                    this.L$4 = objectRef72;
                                    this.L$5 = objectRef71;
                                    this.L$6 = objectRef27;
                                    this.L$7 = objectRef23;
                                    file12 = file10;
                                    this.L$8 = file12;
                                    this.L$9 = objectRef30;
                                    this.L$10 = SpillingKt.nullOutSpilledVariable(exportSession);
                                    File file36 = file5;
                                    this.L$11 = file36;
                                    File file37 = file9;
                                    this.L$12 = file37;
                                    File file38 = file8;
                                    this.L$13 = file38;
                                    this.L$14 = SpillingKt.nullOutSpilledVariable(mediaExtractor2);
                                    this.L$15 = qc3Var2;
                                    this.L$16 = SpillingKt.nullOutSpilledVariable(exportDepthSplitLayout);
                                    this.L$17 = iylVar3;
                                    this.L$18 = iylVar4;
                                    this.L$19 = SpillingKt.nullOutSpilledVariable(CreateDecoderByType);
                                    objectRef24 = objectRef74;
                                    this.J$0 = j5;
                                    iylVar5 = iylVar4;
                                    this.I$0 = i9;
                                    i3 = i9;
                                    boolean z7 = z;
                                    this.I$1 = z7 ? 1 : 0;
                                    boolean z8 = z2;
                                    this.I$2 = z8 ? 1 : 0;
                                    int i10 = i2;
                                    this.I$3 = i10;
                                    this.label = 4;
                                    objectRef25 = objectRef75;
                                    qc3Var3 = qc3Var2;
                                    objectRef23 = objectRef23;
                                    iylVar6 = iylVar3;
                                    objectRef27 = objectRef27;
                                    str2 = "exportToSdrMp4 cost: ";
                                    coroutineScope2 = coroutineScope3;
                                    objectRef22 = objectRef30;
                                    obj5 = coroutine_suspended;
                                    objectRef28 = objectRef71;
                                    objectRef26 = objectRef73;
                                    objectRef29 = objectRef72;
                                    file11 = file12;
                                    objB = exportFrameDecoder.b(str3, mediaExtractor6, CreateDecoderByType, startUs, endUs, frameIntervalUs, totalFrames, splitDepthMp4Exporter$export$2$frameCount$1, function2, function1, jb7Var, z6, splitDepthMp4Exporter$export$2$frameCount$3, splitDepthMp4Exporter$export$2$frameCount$4, this);
                                    splitDepthMp4Exporter$export$2 = this;
                                    if (objB != obj5) {
                                        return obj5;
                                    }
                                    mediaCodec3 = CreateDecoderByType;
                                    file13 = file38;
                                    file14 = file37;
                                    objectRef31 = objectRef22;
                                    objectRef32 = objectRef23;
                                    j = j5;
                                    i4 = z7 ? 1 : 0;
                                    file15 = file36;
                                    i5 = i10;
                                    i6 = z8 ? 1 : 0;
                                    objectRef33 = objectRef26;
                                    objectRef34 = objectRef29;
                                    objectRef35 = objectRef28;
                                    objectRef36 = objectRef27;
                                    file16 = file11;
                                    try {
                                        int iIntValue = ((Number) objB).intValue();
                                        i97 i97Var = i97.a;
                                        file17 = file13;
                                        file18 = file14;
                                        objectRef38 = objectRef32;
                                        j2 = j;
                                        objectRef39 = objectRef36;
                                        int i11 = i5;
                                        objectRef44 = objectRef31;
                                        objectRef40 = objectRef35;
                                        objectRef42 = objectRef24;
                                        objectRef43 = objectRef25;
                                        iylVar7 = iylVar5;
                                        int i12 = i3;
                                        obj7 = obj5;
                                        int i13 = i6;
                                        int i14 = i4;
                                        objectRef41 = objectRef34;
                                        objectRef4 = objectRef33;
                                        iylVar8 = iylVar6;
                                        try {
                                            i97.e(i97Var, splitDepthMp4Exporter$export$2.this$0.exportRun, file15, null, 4, null);
                                            if (iylVar7 == null) {
                                                z3 = true;
                                                try {
                                                    iylVar7.a(true);
                                                    Unit unit25 = Unit.INSTANCE;
                                                } catch (Throwable th18) {
                                                    th = th18;
                                                    objectRef6 = objectRef42;
                                                    objectRef5 = objectRef40;
                                                    objectRef7 = objectRef39;
                                                    objectRef2 = objectRef38;
                                                    objectRef = objectRef41;
                                                    file = file16;
                                                    coroutineScope = coroutineScope2;
                                                    objectRef3 = objectRef44;
                                                    obj3 = objectRef43;
                                                    obj2 = obj7;
                                                    mzdVar = (mzd) objectRef3.element;
                                                    if (mzdVar != null) {
                                                    }
                                                    sreVar = splitDepthMp4Exporter$export$2.$portraitTopOverlayCompositor;
                                                    if (sreVar != null) {
                                                    }
                                                }
                                            } else {
                                                z3 = true;
                                            }
                                            if (iylVar8 != null) {
                                                iylVar8.a(z3);
                                                Unit unit26 = Unit.INSTANCE;
                                            }
                                            qc3Var3.T();
                                            i97.e(i97Var, splitDepthMp4Exporter$export$2.this$0.exportRun, file15, null, 4, null);
                                            MainCoroutineDispatcher main = Dispatchers.getMain();
                                            AnonymousClass9 anonymousClass9 = new AnonymousClass9(splitDepthMp4Exporter$export$2.$onProgress, null);
                                            coroutineScope = coroutineScope2;
                                            try {
                                                splitDepthMp4Exporter$export$2.L$0 = coroutineScope;
                                                splitDepthMp4Exporter$export$2.L$1 = objectRef43;
                                                splitDepthMp4Exporter$export$2.L$2 = objectRef42;
                                                splitDepthMp4Exporter$export$2.L$3 = objectRef4;
                                                splitDepthMp4Exporter$export$2.L$4 = objectRef41;
                                                splitDepthMp4Exporter$export$2.L$5 = objectRef40;
                                                splitDepthMp4Exporter$export$2.L$6 = objectRef39;
                                                splitDepthMp4Exporter$export$2.L$7 = objectRef38;
                                                file = file16;
                                                try {
                                                    splitDepthMp4Exporter$export$2.L$8 = file;
                                                    objectRef37 = objectRef44;
                                                    try {
                                                        splitDepthMp4Exporter$export$2.L$9 = objectRef37;
                                                        splitDepthMp4Exporter$export$2.L$10 = SpillingKt.nullOutSpilledVariable(exportSession);
                                                        splitDepthMp4Exporter$export$2.L$11 = file15;
                                                        splitDepthMp4Exporter$export$2.L$12 = file18;
                                                        splitDepthMp4Exporter$export$2.L$13 = file17;
                                                        splitDepthMp4Exporter$export$2.L$14 = SpillingKt.nullOutSpilledVariable(mediaExtractor2);
                                                        splitDepthMp4Exporter$export$2.L$15 = SpillingKt.nullOutSpilledVariable(qc3Var3);
                                                        splitDepthMp4Exporter$export$2.L$16 = SpillingKt.nullOutSpilledVariable(exportDepthSplitLayout);
                                                        splitDepthMp4Exporter$export$2.L$17 = SpillingKt.nullOutSpilledVariable(iylVar8);
                                                        splitDepthMp4Exporter$export$2.L$18 = SpillingKt.nullOutSpilledVariable(iylVar7);
                                                        splitDepthMp4Exporter$export$2.L$19 = SpillingKt.nullOutSpilledVariable(mediaCodec3);
                                                        splitDepthMp4Exporter$export$2.J$0 = j2;
                                                        splitDepthMp4Exporter$export$2.I$0 = i12;
                                                        splitDepthMp4Exporter$export$2.I$1 = i14;
                                                        splitDepthMp4Exporter$export$2.I$2 = i13;
                                                        splitDepthMp4Exporter$export$2.I$3 = i11;
                                                        i7 = iIntValue;
                                                        splitDepthMp4Exporter$export$2.I$4 = i7;
                                                        splitDepthMp4Exporter$export$2.label = 5;
                                                        objWithContext = BuildersKt.withContext(main, anonymousClass9, splitDepthMp4Exporter$export$2);
                                                        obj8 = obj7;
                                                        if (objWithContext != obj8) {
                                                            objectRef45 = objectRef43;
                                                            obj9 = obj8;
                                                            file19 = file;
                                                            objectRef46 = objectRef41;
                                                            j3 = j2;
                                                            file20 = file17;
                                                            objectRef47 = objectRef40;
                                                            file21 = file15;
                                                            objectRef48 = objectRef37;
                                                            file22 = file18;
                                                            try {
                                                                String str4 = splitDepthMp4Exporter$export$2.this$0.tag;
                                                                Ref.ObjectRef objectRef76 = objectRef38;
                                                                Ref.ObjectRef objectRef77 = objectRef47;
                                                                long jCurrentTimeMillis = System.currentTimeMillis() - j3;
                                                                File file39 = file19;
                                                                try {
                                                                    StringBuilder sb = new StringBuilder();
                                                                    Ref.ObjectRef objectRef78 = objectRef39;
                                                                    try {
                                                                        sb.append(str2);
                                                                        sb.append(jCurrentTimeMillis);
                                                                        sb.append("ms, frames=");
                                                                        sb.append(i7);
                                                                        tho.a(str4, sb.toString());
                                                                        exportSplitVideoResult3 = new ExportSplitVideoResult(file21, file22, file20, i7);
                                                                        mzdVar2 = (mzd) objectRef48.element;
                                                                        if (mzdVar2 != null) {
                                                                            try {
                                                                                Result.Companion companion11 = Result.INSTANCE;
                                                                                mzdVar2.u();
                                                                                objM4889constructorimpl3 = Result.m4889constructorimpl(Unit.INSTANCE);
                                                                            } catch (Throwable th19) {
                                                                                Result.Companion companion12 = Result.INSTANCE;
                                                                                objM4889constructorimpl3 = Result.m4889constructorimpl(ResultKt.createFailure(th19));
                                                                            }
                                                                            Result.m4888boximpl(objM4889constructorimpl3);
                                                                        }
                                                                        sreVar2 = splitDepthMp4Exporter$export$2.$portraitTopOverlayCompositor;
                                                                        if (sreVar2 != null) {
                                                                            objectRef51 = objectRef76;
                                                                            objectRef52 = objectRef4;
                                                                            objectRef53 = objectRef78;
                                                                            objectRef54 = objectRef77;
                                                                            file26 = file39;
                                                                            i97.c(i97.a, splitDepthMp4Exporter$export$2.this$0.exportRun, file26, null, 4, null);
                                                                            Result.Companion companion13 = Result.INSTANCE;
                                                                            t2 = objectRef52.element;
                                                                            if (t2 != 0) {
                                                                            }
                                                                            Result.m4889constructorimpl(Unit.INSTANCE);
                                                                            iylVar10 = (iyl) objectRef46.element;
                                                                            if (iylVar10 != null) {
                                                                            }
                                                                            Result.m4889constructorimpl(unit13);
                                                                            iylVar9 = (iyl) objectRef54.element;
                                                                            if (iylVar9 != null) {
                                                                            }
                                                                            Result.m4889constructorimpl(unit12);
                                                                            qc3Var4 = (qc3) objectRef52.element;
                                                                            if (qc3Var4 != null) {
                                                                            }
                                                                            Result.m4889constructorimpl(unit11);
                                                                            mediaCodec5 = (MediaCodec) objectRef42.element;
                                                                            if (mediaCodec5 != null) {
                                                                            }
                                                                            Result.m4889constructorimpl(unit10);
                                                                            mediaCodec4 = (MediaCodec) objectRef42.element;
                                                                            if (mediaCodec4 != null) {
                                                                            }
                                                                            Result.m4889constructorimpl(unit9);
                                                                            mediaExtractor3 = (MediaExtractor) objectRef45.element;
                                                                            if (mediaExtractor3 != null) {
                                                                            }
                                                                            Result.m4889constructorimpl(unit8);
                                                                            return exportSplitVideoResult3;
                                                                        }
                                                                        splitDepthMp4Exporter$export$2.L$0 = coroutineScope;
                                                                        splitDepthMp4Exporter$export$2.L$1 = objectRef45;
                                                                        splitDepthMp4Exporter$export$2.L$2 = objectRef42;
                                                                        splitDepthMp4Exporter$export$2.L$3 = objectRef4;
                                                                        splitDepthMp4Exporter$export$2.L$4 = objectRef46;
                                                                        splitDepthMp4Exporter$export$2.L$5 = objectRef77;
                                                                        splitDepthMp4Exporter$export$2.L$6 = objectRef78;
                                                                        splitDepthMp4Exporter$export$2.L$7 = objectRef76;
                                                                        splitDepthMp4Exporter$export$2.L$8 = file39;
                                                                        splitDepthMp4Exporter$export$2.L$9 = SpillingKt.nullOutSpilledVariable(objectRef48);
                                                                        splitDepthMp4Exporter$export$2.L$10 = exportSplitVideoResult3;
                                                                        splitDepthMp4Exporter$export$2.L$11 = null;
                                                                        splitDepthMp4Exporter$export$2.L$12 = null;
                                                                        splitDepthMp4Exporter$export$2.L$13 = null;
                                                                        splitDepthMp4Exporter$export$2.L$14 = null;
                                                                        splitDepthMp4Exporter$export$2.L$15 = null;
                                                                        splitDepthMp4Exporter$export$2.L$16 = null;
                                                                        splitDepthMp4Exporter$export$2.L$17 = null;
                                                                        splitDepthMp4Exporter$export$2.L$18 = null;
                                                                        splitDepthMp4Exporter$export$2.L$19 = null;
                                                                        splitDepthMp4Exporter$export$2.label = 6;
                                                                        obj8 = obj9;
                                                                        if (sreVar2.i(splitDepthMp4Exporter$export$2) != obj8) {
                                                                            exportSplitVideoResult4 = exportSplitVideoResult3;
                                                                            objectRef55 = objectRef76;
                                                                            objectRef56 = objectRef46;
                                                                            objectRef57 = objectRef42;
                                                                            file27 = file39;
                                                                            objectRef52 = objectRef4;
                                                                            objectRef53 = objectRef78;
                                                                            objectRef58 = objectRef45;
                                                                            objectRef59 = objectRef77;
                                                                            Unit unit27 = Unit.INSTANCE;
                                                                            file26 = file27;
                                                                            objectRef46 = objectRef56;
                                                                            objectRef51 = objectRef55;
                                                                            objectRef54 = objectRef59;
                                                                            objectRef45 = objectRef58;
                                                                            exportSplitVideoResult3 = exportSplitVideoResult4;
                                                                            objectRef42 = objectRef57;
                                                                            i97.c(i97.a, splitDepthMp4Exporter$export$2.this$0.exportRun, file26, null, 4, null);
                                                                            try {
                                                                                Result.Companion companion132 = Result.INSTANCE;
                                                                                t2 = objectRef52.element;
                                                                                if (t2 != 0) {
                                                                                    ((qc3) t2).M0((EGLSurface) objectRef53.element);
                                                                                    ((qc3) objectRef52.element).M0((EGLSurface) objectRef51.element);
                                                                                }
                                                                                Result.m4889constructorimpl(Unit.INSTANCE);
                                                                            } catch (Throwable th20) {
                                                                                Result.Companion companion14 = Result.INSTANCE;
                                                                                Result.m4889constructorimpl(ResultKt.createFailure(th20));
                                                                            }
                                                                            try {
                                                                                iylVar10 = (iyl) objectRef46.element;
                                                                                if (iylVar10 != null) {
                                                                                    iylVar10.d();
                                                                                    unit13 = Unit.INSTANCE;
                                                                                } else {
                                                                                    unit13 = null;
                                                                                }
                                                                                Result.m4889constructorimpl(unit13);
                                                                            } catch (Throwable th21) {
                                                                                Result.Companion companion15 = Result.INSTANCE;
                                                                                Result.m4889constructorimpl(ResultKt.createFailure(th21));
                                                                            }
                                                                            try {
                                                                                iylVar9 = (iyl) objectRef54.element;
                                                                                if (iylVar9 != null) {
                                                                                    iylVar9.d();
                                                                                    unit12 = Unit.INSTANCE;
                                                                                } else {
                                                                                    unit12 = null;
                                                                                }
                                                                                Result.m4889constructorimpl(unit12);
                                                                            } catch (Throwable th22) {
                                                                                Result.Companion companion16 = Result.INSTANCE;
                                                                                Result.m4889constructorimpl(ResultKt.createFailure(th22));
                                                                            }
                                                                            try {
                                                                                qc3Var4 = (qc3) objectRef52.element;
                                                                                if (qc3Var4 != null) {
                                                                                    qc3Var4.L0();
                                                                                    unit11 = Unit.INSTANCE;
                                                                                } else {
                                                                                    unit11 = null;
                                                                                }
                                                                                Result.m4889constructorimpl(unit11);
                                                                            } catch (Throwable th23) {
                                                                                Result.Companion companion17 = Result.INSTANCE;
                                                                                Result.m4889constructorimpl(ResultKt.createFailure(th23));
                                                                            }
                                                                            try {
                                                                                mediaCodec5 = (MediaCodec) objectRef42.element;
                                                                                if (mediaCodec5 != null) {
                                                                                    mediaCodec5.stop();
                                                                                    unit10 = Unit.INSTANCE;
                                                                                } else {
                                                                                    unit10 = null;
                                                                                }
                                                                                Result.m4889constructorimpl(unit10);
                                                                            } catch (Throwable th24) {
                                                                                Result.Companion companion18 = Result.INSTANCE;
                                                                                Result.m4889constructorimpl(ResultKt.createFailure(th24));
                                                                            }
                                                                            try {
                                                                                mediaCodec4 = (MediaCodec) objectRef42.element;
                                                                                if (mediaCodec4 != null) {
                                                                                    mediaCodec4.release();
                                                                                    unit9 = Unit.INSTANCE;
                                                                                } else {
                                                                                    unit9 = null;
                                                                                }
                                                                                Result.m4889constructorimpl(unit9);
                                                                            } catch (Throwable th25) {
                                                                                Result.Companion companion19 = Result.INSTANCE;
                                                                                Result.m4889constructorimpl(ResultKt.createFailure(th25));
                                                                            }
                                                                            try {
                                                                                mediaExtractor3 = (MediaExtractor) objectRef45.element;
                                                                                if (mediaExtractor3 != null) {
                                                                                    mediaExtractor3.release();
                                                                                    unit8 = Unit.INSTANCE;
                                                                                } else {
                                                                                    unit8 = null;
                                                                                }
                                                                                Result.m4889constructorimpl(unit8);
                                                                            } catch (Throwable th26) {
                                                                                Result.Companion companion20 = Result.INSTANCE;
                                                                                Result.m4889constructorimpl(ResultKt.createFailure(th26));
                                                                            }
                                                                            return exportSplitVideoResult3;
                                                                        }
                                                                    } catch (Throwable th27) {
                                                                        th = th27;
                                                                        file25 = file39;
                                                                        objectRef50 = objectRef78;
                                                                        objectRef49 = objectRef76;
                                                                        obj10 = obj9;
                                                                        objectRef47 = objectRef77;
                                                                        th = th;
                                                                        objectRef3 = objectRef48;
                                                                        objectRef = objectRef46;
                                                                        objectRef6 = objectRef42;
                                                                        file = file25;
                                                                        objectRef2 = objectRef49;
                                                                        obj2 = obj10;
                                                                        obj3 = objectRef45;
                                                                        objectRef7 = objectRef50;
                                                                        objectRef5 = objectRef47;
                                                                        mzdVar = (mzd) objectRef3.element;
                                                                        if (mzdVar != null) {
                                                                            try {
                                                                                Result.Companion companion21 = Result.INSTANCE;
                                                                                mzdVar.u();
                                                                                objM4889constructorimpl2 = Result.m4889constructorimpl(Unit.INSTANCE);
                                                                            } catch (Throwable th28) {
                                                                                Result.Companion companion22 = Result.INSTANCE;
                                                                                objM4889constructorimpl2 = Result.m4889constructorimpl(ResultKt.createFailure(th28));
                                                                            }
                                                                            Result.m4888boximpl(objM4889constructorimpl2);
                                                                        }
                                                                        sreVar = splitDepthMp4Exporter$export$2.$portraitTopOverlayCompositor;
                                                                        if (sreVar != null) {
                                                                            unit7 = null;
                                                                            file23 = file;
                                                                            Ref.ObjectRef objectRef79 = objectRef6;
                                                                            Ref.ObjectRef objectRef80 = obj3;
                                                                            Ref.ObjectRef objectRef81 = objectRef2;
                                                                            objectRef60 = objectRef4;
                                                                            i97.c(i97.a, splitDepthMp4Exporter$export$2.this$0.exportRun, file23, null, 4, null);
                                                                            Result.Companion companion23 = Result.INSTANCE;
                                                                            t3 = objectRef60.element;
                                                                            if (t3 != 0) {
                                                                            }
                                                                            Result.m4889constructorimpl(Unit.INSTANCE);
                                                                            iylVar12 = (iyl) objectRef.element;
                                                                            if (iylVar12 == null) {
                                                                            }
                                                                            Result.m4889constructorimpl(unit19);
                                                                            iylVar11 = (iyl) objectRef5.element;
                                                                            if (iylVar11 == null) {
                                                                            }
                                                                            Result.m4889constructorimpl(unit18);
                                                                            qc3Var5 = (qc3) objectRef60.element;
                                                                            if (qc3Var5 == null) {
                                                                            }
                                                                            Result.m4889constructorimpl(unit17);
                                                                            mediaCodec7 = (MediaCodec) objectRef79.element;
                                                                            if (mediaCodec7 == null) {
                                                                            }
                                                                            Result.m4889constructorimpl(unit16);
                                                                            mediaCodec6 = (MediaCodec) objectRef79.element;
                                                                            if (mediaCodec6 == null) {
                                                                            }
                                                                            Result.m4889constructorimpl(unit15);
                                                                            mediaExtractor4 = (MediaExtractor) objectRef80.element;
                                                                            if (mediaExtractor4 == null) {
                                                                            }
                                                                            Result.m4889constructorimpl(unit14);
                                                                            throw th;
                                                                        }
                                                                        splitDepthMp4Exporter$export$2.L$0 = coroutineScope;
                                                                        splitDepthMp4Exporter$export$2.L$1 = obj3;
                                                                        splitDepthMp4Exporter$export$2.L$2 = objectRef6;
                                                                        splitDepthMp4Exporter$export$2.L$3 = objectRef4;
                                                                        splitDepthMp4Exporter$export$2.L$4 = objectRef;
                                                                        splitDepthMp4Exporter$export$2.L$5 = objectRef5;
                                                                        splitDepthMp4Exporter$export$2.L$6 = objectRef7;
                                                                        splitDepthMp4Exporter$export$2.L$7 = objectRef2;
                                                                        splitDepthMp4Exporter$export$2.L$8 = file;
                                                                        splitDepthMp4Exporter$export$2.L$9 = SpillingKt.nullOutSpilledVariable(objectRef3);
                                                                        splitDepthMp4Exporter$export$2.L$10 = th;
                                                                        unit7 = null;
                                                                        splitDepthMp4Exporter$export$2.L$11 = null;
                                                                        splitDepthMp4Exporter$export$2.L$12 = null;
                                                                        splitDepthMp4Exporter$export$2.L$13 = null;
                                                                        splitDepthMp4Exporter$export$2.L$14 = null;
                                                                        splitDepthMp4Exporter$export$2.L$15 = null;
                                                                        splitDepthMp4Exporter$export$2.L$16 = null;
                                                                        splitDepthMp4Exporter$export$2.L$17 = null;
                                                                        splitDepthMp4Exporter$export$2.L$18 = null;
                                                                        splitDepthMp4Exporter$export$2.L$19 = null;
                                                                        splitDepthMp4Exporter$export$2.label = 7;
                                                                        if (sreVar.i(splitDepthMp4Exporter$export$2) == obj2) {
                                                                            return obj2;
                                                                        }
                                                                        th2 = th;
                                                                        file24 = file;
                                                                        Unit unit28 = Unit.INSTANCE;
                                                                        th = th2;
                                                                        file23 = file24;
                                                                        Ref.ObjectRef objectRef792 = objectRef6;
                                                                        Ref.ObjectRef objectRef802 = obj3;
                                                                        Ref.ObjectRef objectRef812 = objectRef2;
                                                                        objectRef60 = objectRef4;
                                                                        i97.c(i97.a, splitDepthMp4Exporter$export$2.this$0.exportRun, file23, null, 4, null);
                                                                        Result.Companion companion232 = Result.INSTANCE;
                                                                        t3 = objectRef60.element;
                                                                        if (t3 != 0) {
                                                                        }
                                                                        Result.m4889constructorimpl(Unit.INSTANCE);
                                                                        iylVar12 = (iyl) objectRef.element;
                                                                        if (iylVar12 == null) {
                                                                        }
                                                                        Result.m4889constructorimpl(unit19);
                                                                        iylVar11 = (iyl) objectRef5.element;
                                                                        if (iylVar11 == null) {
                                                                        }
                                                                        Result.m4889constructorimpl(unit18);
                                                                        qc3Var5 = (qc3) objectRef60.element;
                                                                        if (qc3Var5 == null) {
                                                                        }
                                                                        Result.m4889constructorimpl(unit17);
                                                                        mediaCodec7 = (MediaCodec) objectRef792.element;
                                                                        if (mediaCodec7 == null) {
                                                                        }
                                                                        Result.m4889constructorimpl(unit16);
                                                                        mediaCodec6 = (MediaCodec) objectRef792.element;
                                                                        if (mediaCodec6 == null) {
                                                                        }
                                                                        Result.m4889constructorimpl(unit15);
                                                                        mediaExtractor4 = (MediaExtractor) objectRef802.element;
                                                                        if (mediaExtractor4 == null) {
                                                                        }
                                                                        Result.m4889constructorimpl(unit14);
                                                                        throw th;
                                                                    }
                                                                } catch (Throwable th29) {
                                                                    th = th29;
                                                                    objectRef50 = objectRef39;
                                                                    file25 = file39;
                                                                }
                                                            } catch (Throwable th30) {
                                                                th = th30;
                                                                objectRef49 = objectRef38;
                                                                obj10 = obj9;
                                                                objectRef50 = objectRef39;
                                                                file25 = file19;
                                                            }
                                                        }
                                                        return obj8;
                                                    } catch (Throwable th31) {
                                                        th = th31;
                                                        obj6 = obj7;
                                                        th = th;
                                                        objectRef5 = objectRef40;
                                                        objectRef = objectRef41;
                                                        objectRef3 = objectRef37;
                                                        objectRef6 = objectRef42;
                                                        obj3 = objectRef43;
                                                        obj2 = obj6;
                                                        objectRef7 = objectRef39;
                                                        objectRef2 = objectRef38;
                                                        mzdVar = (mzd) objectRef3.element;
                                                        if (mzdVar != null) {
                                                        }
                                                        sreVar = splitDepthMp4Exporter$export$2.$portraitTopOverlayCompositor;
                                                        if (sreVar != null) {
                                                        }
                                                    }
                                                } catch (Throwable th32) {
                                                    th = th32;
                                                    obj6 = obj7;
                                                    objectRef37 = objectRef44;
                                                    th = th;
                                                    objectRef5 = objectRef40;
                                                    objectRef = objectRef41;
                                                    objectRef3 = objectRef37;
                                                    objectRef6 = objectRef42;
                                                    obj3 = objectRef43;
                                                    obj2 = obj6;
                                                    objectRef7 = objectRef39;
                                                    objectRef2 = objectRef38;
                                                    mzdVar = (mzd) objectRef3.element;
                                                    if (mzdVar != null) {
                                                    }
                                                    sreVar = splitDepthMp4Exporter$export$2.$portraitTopOverlayCompositor;
                                                    if (sreVar != null) {
                                                    }
                                                }
                                            } catch (Throwable th33) {
                                                th = th33;
                                                obj6 = obj7;
                                                file = file16;
                                            }
                                        } catch (Throwable th34) {
                                            th = th34;
                                            obj6 = obj7;
                                            file = file16;
                                            coroutineScope = coroutineScope2;
                                        }
                                    } catch (Throwable th35) {
                                        th = th35;
                                        obj6 = obj5;
                                        file = file16;
                                        objectRef37 = objectRef31;
                                        objectRef38 = objectRef32;
                                        objectRef39 = objectRef36;
                                        objectRef40 = objectRef35;
                                        objectRef41 = objectRef34;
                                        objectRef4 = objectRef33;
                                        objectRef42 = objectRef24;
                                        objectRef43 = objectRef25;
                                        coroutineScope = coroutineScope2;
                                    }
                                }
                                objB = exportFrameDecoder.b(str3, mediaExtractor6, CreateDecoderByType, startUs, endUs, frameIntervalUs, totalFrames, splitDepthMp4Exporter$export$2$frameCount$1, function2, function1, jb7Var, z6, splitDepthMp4Exporter$export$2$frameCount$3, splitDepthMp4Exporter$export$2$frameCount$4, this);
                                splitDepthMp4Exporter$export$2 = this;
                                if (objB != obj5) {
                                }
                            } catch (Throwable th36) {
                                th = th36;
                                obj4 = obj5;
                                splitDepthMp4Exporter$export$2 = this;
                                coroutineScope = coroutineScope2;
                                th = th;
                                obj2 = obj4;
                                file = file11;
                                objectRef5 = objectRef28;
                                objectRef = objectRef29;
                                objectRef4 = objectRef26;
                                objectRef3 = objectRef22;
                                objectRef6 = objectRef24;
                                obj3 = objectRef25;
                                objectRef7 = objectRef27;
                                objectRef2 = objectRef23;
                                mzdVar = (mzd) objectRef3.element;
                                if (mzdVar != null) {
                                }
                                sreVar = splitDepthMp4Exporter$export$2.$portraitTopOverlayCompositor;
                                if (sreVar != null) {
                                }
                            }
                            this.J$0 = j5;
                            iylVar5 = iylVar4;
                            this.I$0 = i9;
                            i3 = i9;
                            boolean z72 = z;
                            this.I$1 = z72 ? 1 : 0;
                            boolean z82 = z2;
                            this.I$2 = z82 ? 1 : 0;
                            int i102 = i2;
                            this.I$3 = i102;
                            this.label = 4;
                            objectRef25 = objectRef75;
                            qc3Var3 = qc3Var2;
                            objectRef23 = objectRef23;
                            iylVar6 = iylVar3;
                            objectRef27 = objectRef27;
                            str2 = "exportToSdrMp4 cost: ";
                            coroutineScope2 = coroutineScope3;
                            objectRef22 = objectRef30;
                            obj5 = coroutine_suspended;
                            objectRef28 = objectRef71;
                            objectRef26 = objectRef73;
                            objectRef29 = objectRef72;
                            file11 = file12;
                        } catch (Throwable th37) {
                            th = th37;
                            splitDepthMp4Exporter$export$2 = this;
                            objectRef25 = objectRef75;
                            objectRef26 = objectRef73;
                            objectRef23 = objectRef23;
                            objectRef27 = objectRef27;
                            obj4 = coroutine_suspended;
                            objectRef28 = objectRef71;
                            objectRef29 = objectRef72;
                            file11 = file12;
                            coroutineScope = coroutineScope3;
                            objectRef22 = objectRef30;
                            th = th;
                            obj2 = obj4;
                            file = file11;
                            objectRef5 = objectRef28;
                            objectRef = objectRef29;
                            objectRef4 = objectRef26;
                            objectRef3 = objectRef22;
                            objectRef6 = objectRef24;
                            obj3 = objectRef25;
                            objectRef7 = objectRef27;
                            objectRef2 = objectRef23;
                            mzdVar = (mzd) objectRef3.element;
                            if (mzdVar != null) {
                            }
                            sreVar = splitDepthMp4Exporter$export$2.$portraitTopOverlayCompositor;
                            if (sreVar != null) {
                            }
                        }
                        i = 1;
                        if (zB) {
                        }
                        if (i2 == 0) {
                        }
                        if (zIsEmpty) {
                        }
                        iylVar3 = (iyl) objectRef71.element;
                        iylVar4 = (iyl) objectRef72.element;
                        if (iylVar4 != null) {
                        }
                        if (iylVar3 != null) {
                        }
                        ?? CreateDecoderByType2 = MediaCodec.createDecoderByType(exportSession3.getMime());
                        CreateDecoderByType2.configure(exportSession3.getFormat(), qc3Var2.getDecoderSurface(), null, 0);
                        CreateDecoderByType2.start();
                        Unit unit242 = Unit.INSTANCE;
                        objectRef74.element = CreateDecoderByType2;
                        ((MediaExtractor) objectRef75.element).seekTo(exportSession3.getStartUs(), 0);
                        ExportFrameDecoder exportFrameDecoder2 = ExportFrameDecoder.a;
                        String str32 = this.this$0.tag;
                        MediaExtractor mediaExtractor62 = (MediaExtractor) objectRef75.element;
                        long startUs2 = exportSession3.getStartUs();
                        long endUs2 = exportSession3.getEndUs();
                        long frameIntervalUs2 = exportSession3.getFrameIntervalUs();
                        objectRef23 = objectRef2;
                        int totalFrames2 = exportSession3.getTotalFrames();
                        objectRef27 = objectRef70;
                        SplitDepthMp4Exporter$export$2$frameCount$1 splitDepthMp4Exporter$export$2$frameCount$12 = new SplitDepthMp4Exporter$export$2$frameCount$1(exportSession3);
                        jb7 jb7Var2 = this.this$0.exportRun;
                        boolean z62 = !qc3Var2.getUseStaticLayerExport();
                        Function2<Integer, Continuation<? super Unit>, Object> function22 = this.$onProgress;
                        final SplitDepthMp4Exporter splitDepthMp4Exporter2 = this.this$0;
                        Function1 function12 = new Function1() { // from class: com.heytap.health.video.internal.export.h
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj11) {
                                return SplitDepthMp4Exporter$export$2.invokeSuspend$lambda$9(qc3Var2, splitDepthMp4Exporter2, (MediaFormat) obj11);
                            }
                        };
                        SplitDepthMp4Exporter$export$2$frameCount$3 splitDepthMp4Exporter$export$2$frameCount$32 = new SplitDepthMp4Exporter$export$2$frameCount$3(qc3Var2, null);
                        exportSession = exportSession3;
                        SplitDepthMp4Exporter$export$2$frameCount$4 splitDepthMp4Exporter$export$2$frameCount$42 = new SplitDepthMp4Exporter$export$2$frameCount$4(qc3Var2, !zIsEmpty, objectRef22, this.$depthEffectEnabled, this.$slotMaskExportEnabled, this.$segments, objectRef27, objectRef23, this.$outlineEffectEnabled, this.$portraitTopOverlayCompositor, exportSession, this.$staticBgPortraitVideoHybrid, this.$mainContentExportTrack, iylVar4, iylVar3, null);
                        objectRef30 = objectRef22;
                        this.L$0 = coroutineScope3;
                        this.L$1 = objectRef75;
                        this.L$2 = objectRef74;
                        this.L$3 = objectRef73;
                        this.L$4 = objectRef72;
                        this.L$5 = objectRef71;
                        this.L$6 = objectRef27;
                        this.L$7 = objectRef23;
                        file12 = file10;
                        this.L$8 = file12;
                        this.L$9 = objectRef30;
                        this.L$10 = SpillingKt.nullOutSpilledVariable(exportSession);
                        File file362 = file5;
                        this.L$11 = file362;
                        File file372 = file9;
                        this.L$12 = file372;
                        File file382 = file8;
                        this.L$13 = file382;
                        this.L$14 = SpillingKt.nullOutSpilledVariable(mediaExtractor2);
                        this.L$15 = qc3Var2;
                        this.L$16 = SpillingKt.nullOutSpilledVariable(exportDepthSplitLayout);
                        this.L$17 = iylVar3;
                        this.L$18 = iylVar4;
                        this.L$19 = SpillingKt.nullOutSpilledVariable(CreateDecoderByType2);
                        objectRef24 = objectRef74;
                    }
                } catch (Throwable th38) {
                    coroutineScope = coroutineScope3;
                    Ref.ObjectRef objectRef82 = objectRef74;
                    Ref.ObjectRef objectRef83 = objectRef75;
                    Ref.ObjectRef objectRef84 = objectRef70;
                    splitDepthMp4Exporter$export$2 = this;
                    th = th38;
                    obj2 = coroutine_suspended;
                    file = file35;
                    objectRef5 = objectRef71;
                    objectRef = objectRef72;
                    objectRef4 = objectRef73;
                    break;
                }
                Ref.ObjectRef objectRef7922 = objectRef6;
                Ref.ObjectRef objectRef8022 = obj3;
                Ref.ObjectRef objectRef8122 = objectRef2;
                objectRef60 = objectRef4;
                i97.c(i97.a, splitDepthMp4Exporter$export$2.this$0.exportRun, file23, null, 4, null);
                try {
                    Result.Companion companion2322 = Result.INSTANCE;
                    t3 = objectRef60.element;
                    if (t3 != 0) {
                        ((qc3) t3).M0((EGLSurface) objectRef7.element);
                        ((qc3) objectRef60.element).M0((EGLSurface) objectRef8122.element);
                    }
                    Result.m4889constructorimpl(Unit.INSTANCE);
                } catch (Throwable th39) {
                    Result.Companion companion24 = Result.INSTANCE;
                    Result.m4889constructorimpl(ResultKt.createFailure(th39));
                }
                try {
                    iylVar12 = (iyl) objectRef.element;
                    if (iylVar12 == null) {
                        iylVar12.d();
                        unit19 = Unit.INSTANCE;
                    } else {
                        unit19 = unit7;
                    }
                    Result.m4889constructorimpl(unit19);
                } catch (Throwable th40) {
                    Result.Companion companion25 = Result.INSTANCE;
                    Result.m4889constructorimpl(ResultKt.createFailure(th40));
                }
                try {
                    iylVar11 = (iyl) objectRef5.element;
                    if (iylVar11 == null) {
                        iylVar11.d();
                        unit18 = Unit.INSTANCE;
                    } else {
                        unit18 = unit7;
                    }
                    Result.m4889constructorimpl(unit18);
                } catch (Throwable th41) {
                    Result.Companion companion26 = Result.INSTANCE;
                    Result.m4889constructorimpl(ResultKt.createFailure(th41));
                }
                try {
                    qc3Var5 = (qc3) objectRef60.element;
                    if (qc3Var5 == null) {
                        qc3Var5.L0();
                        unit17 = Unit.INSTANCE;
                    } else {
                        unit17 = unit7;
                    }
                    Result.m4889constructorimpl(unit17);
                } catch (Throwable th42) {
                    Result.Companion companion27 = Result.INSTANCE;
                    Result.m4889constructorimpl(ResultKt.createFailure(th42));
                }
                try {
                    mediaCodec7 = (MediaCodec) objectRef7922.element;
                    if (mediaCodec7 == null) {
                        mediaCodec7.stop();
                        unit16 = Unit.INSTANCE;
                    } else {
                        unit16 = unit7;
                    }
                    Result.m4889constructorimpl(unit16);
                } catch (Throwable th43) {
                    Result.Companion companion28 = Result.INSTANCE;
                    Result.m4889constructorimpl(ResultKt.createFailure(th43));
                }
                try {
                    mediaCodec6 = (MediaCodec) objectRef7922.element;
                    if (mediaCodec6 == null) {
                        mediaCodec6.release();
                        unit15 = Unit.INSTANCE;
                    } else {
                        unit15 = unit7;
                    }
                    Result.m4889constructorimpl(unit15);
                } catch (Throwable th44) {
                    Result.Companion companion29 = Result.INSTANCE;
                    Result.m4889constructorimpl(ResultKt.createFailure(th44));
                }
                try {
                    mediaExtractor4 = (MediaExtractor) objectRef8022.element;
                    if (mediaExtractor4 == null) {
                        mediaExtractor4.release();
                        unit14 = Unit.INSTANCE;
                    } else {
                        unit14 = unit7;
                    }
                    Result.m4889constructorimpl(unit14);
                    throw th;
                } catch (Throwable th45) {
                    Result.Companion companion30 = Result.INSTANCE;
                    Result.m4889constructorimpl(ResultKt.createFailure(th45));
                    throw th;
                }
            case 4:
                int i15 = this.I$3;
                int i16 = this.I$2;
                int i17 = this.I$1;
                int i18 = this.I$0;
                long j6 = this.J$0;
                MediaCodec mediaCodec8 = (MediaCodec) this.L$19;
                iyl iylVar13 = (iyl) this.L$18;
                iyl iylVar14 = (iyl) this.L$17;
                ExportDepthSplitLayout exportDepthSplitLayout2 = (ExportDepthSplitLayout) this.L$16;
                qc3 qc3Var6 = (qc3) this.L$15;
                MediaExtractor mediaExtractor7 = (MediaExtractor) this.L$14;
                File file40 = (File) this.L$13;
                File file41 = (File) this.L$12;
                File file42 = (File) this.L$11;
                ExportSession exportSession4 = (ExportSession) this.L$10;
                objectRef31 = (Ref.ObjectRef) this.L$9;
                file11 = (File) this.L$8;
                objectRef32 = (Ref.ObjectRef) this.L$7;
                objectRef36 = (Ref.ObjectRef) this.L$6;
                objectRef35 = (Ref.ObjectRef) this.L$5;
                objectRef34 = (Ref.ObjectRef) this.L$4;
                objectRef33 = (Ref.ObjectRef) this.L$3;
                objectRef24 = (Ref.ObjectRef) this.L$2;
                objectRef25 = (Ref.ObjectRef) this.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                    splitDepthMp4Exporter$export$2 = this;
                    obj5 = coroutine_suspended;
                    mediaExtractor2 = mediaExtractor7;
                    file15 = file42;
                    coroutineScope2 = coroutineScope3;
                    str2 = "exportToSdrMp4 cost: ";
                    i3 = i18;
                    mediaCodec3 = mediaCodec8;
                    iylVar5 = iylVar13;
                    iylVar6 = iylVar14;
                    exportDepthSplitLayout = exportDepthSplitLayout2;
                    qc3Var3 = qc3Var6;
                    file13 = file40;
                    exportSession = exportSession4;
                    objB = obj;
                    i6 = i16;
                    i4 = i17;
                    j = j6;
                    i5 = i15;
                    file14 = file41;
                    file16 = file11;
                    int iIntValue2 = ((Number) objB).intValue();
                    i97 i97Var2 = i97.a;
                    file17 = file13;
                    file18 = file14;
                    objectRef38 = objectRef32;
                    j2 = j;
                    objectRef39 = objectRef36;
                    int i112 = i5;
                    objectRef44 = objectRef31;
                    objectRef40 = objectRef35;
                    objectRef42 = objectRef24;
                    objectRef43 = objectRef25;
                    iylVar7 = iylVar5;
                    int i122 = i3;
                    obj7 = obj5;
                    int i132 = i6;
                    int i142 = i4;
                    objectRef41 = objectRef34;
                    objectRef4 = objectRef33;
                    iylVar8 = iylVar6;
                    i97.e(i97Var2, splitDepthMp4Exporter$export$2.this$0.exportRun, file15, null, 4, null);
                    if (iylVar7 == null) {
                    }
                    if (iylVar8 != null) {
                    }
                    qc3Var3.T();
                    i97.e(i97Var2, splitDepthMp4Exporter$export$2.this$0.exportRun, file15, null, 4, null);
                    MainCoroutineDispatcher main2 = Dispatchers.getMain();
                    AnonymousClass9 anonymousClass92 = new AnonymousClass9(splitDepthMp4Exporter$export$2.$onProgress, null);
                    coroutineScope = coroutineScope2;
                    splitDepthMp4Exporter$export$2.L$0 = coroutineScope;
                    splitDepthMp4Exporter$export$2.L$1 = objectRef43;
                    splitDepthMp4Exporter$export$2.L$2 = objectRef42;
                    splitDepthMp4Exporter$export$2.L$3 = objectRef4;
                    splitDepthMp4Exporter$export$2.L$4 = objectRef41;
                    splitDepthMp4Exporter$export$2.L$5 = objectRef40;
                    splitDepthMp4Exporter$export$2.L$6 = objectRef39;
                    splitDepthMp4Exporter$export$2.L$7 = objectRef38;
                    file = file16;
                    splitDepthMp4Exporter$export$2.L$8 = file;
                    objectRef37 = objectRef44;
                    splitDepthMp4Exporter$export$2.L$9 = objectRef37;
                    splitDepthMp4Exporter$export$2.L$10 = SpillingKt.nullOutSpilledVariable(exportSession);
                    splitDepthMp4Exporter$export$2.L$11 = file15;
                    splitDepthMp4Exporter$export$2.L$12 = file18;
                    splitDepthMp4Exporter$export$2.L$13 = file17;
                    splitDepthMp4Exporter$export$2.L$14 = SpillingKt.nullOutSpilledVariable(mediaExtractor2);
                    splitDepthMp4Exporter$export$2.L$15 = SpillingKt.nullOutSpilledVariable(qc3Var3);
                    splitDepthMp4Exporter$export$2.L$16 = SpillingKt.nullOutSpilledVariable(exportDepthSplitLayout);
                    splitDepthMp4Exporter$export$2.L$17 = SpillingKt.nullOutSpilledVariable(iylVar8);
                    splitDepthMp4Exporter$export$2.L$18 = SpillingKt.nullOutSpilledVariable(iylVar7);
                    splitDepthMp4Exporter$export$2.L$19 = SpillingKt.nullOutSpilledVariable(mediaCodec3);
                    splitDepthMp4Exporter$export$2.J$0 = j2;
                    splitDepthMp4Exporter$export$2.I$0 = i122;
                    splitDepthMp4Exporter$export$2.I$1 = i142;
                    splitDepthMp4Exporter$export$2.I$2 = i132;
                    splitDepthMp4Exporter$export$2.I$3 = i112;
                    i7 = iIntValue2;
                    splitDepthMp4Exporter$export$2.I$4 = i7;
                    splitDepthMp4Exporter$export$2.label = 5;
                    objWithContext = BuildersKt.withContext(main2, anonymousClass92, splitDepthMp4Exporter$export$2);
                    obj8 = obj7;
                    if (objWithContext != obj8) {
                    }
                    return obj8;
                } catch (Throwable th46) {
                    th = th46;
                    coroutineScope = coroutineScope3;
                    obj2 = coroutine_suspended;
                    objectRef3 = objectRef31;
                    file = file11;
                    objectRef2 = objectRef32;
                    objectRef7 = objectRef36;
                    objectRef5 = objectRef35;
                    objectRef = objectRef34;
                    objectRef4 = objectRef33;
                    objectRef6 = objectRef24;
                    obj3 = objectRef25;
                    splitDepthMp4Exporter$export$2 = this;
                    th = th;
                    mzdVar = (mzd) objectRef3.element;
                    if (mzdVar != null) {
                    }
                    sreVar = splitDepthMp4Exporter$export$2.$portraitTopOverlayCompositor;
                    if (sreVar != null) {
                    }
                }
                break;
            case 5:
                int i19 = this.I$4;
                long j7 = this.J$0;
                File file43 = (File) this.L$13;
                file22 = (File) this.L$12;
                File file44 = (File) this.L$11;
                objectRef3 = (Ref.ObjectRef) this.L$9;
                File file45 = (File) this.L$8;
                Ref.ObjectRef objectRef85 = (Ref.ObjectRef) this.L$7;
                Ref.ObjectRef objectRef86 = (Ref.ObjectRef) this.L$6;
                objectRef47 = (Ref.ObjectRef) this.L$5;
                objectRef46 = (Ref.ObjectRef) this.L$4;
                Ref.ObjectRef objectRef87 = (Ref.ObjectRef) this.L$3;
                Ref.ObjectRef objectRef88 = (Ref.ObjectRef) this.L$2;
                Ref.ObjectRef objectRef89 = (Ref.ObjectRef) this.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                    coroutineScope = coroutineScope3;
                    file20 = file43;
                    str2 = "exportToSdrMp4 cost: ";
                    i7 = i19;
                    j3 = j7;
                    objectRef48 = objectRef3;
                    objectRef45 = objectRef89;
                    file21 = file44;
                    objectRef42 = objectRef88;
                    obj9 = coroutine_suspended;
                    splitDepthMp4Exporter$export$2 = this;
                    file19 = file45;
                    objectRef39 = objectRef86;
                    objectRef38 = objectRef85;
                    objectRef4 = objectRef87;
                    String str42 = splitDepthMp4Exporter$export$2.this$0.tag;
                    Ref.ObjectRef objectRef762 = objectRef38;
                    Ref.ObjectRef objectRef772 = objectRef47;
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - j3;
                    File file392 = file19;
                    StringBuilder sb2 = new StringBuilder();
                    Ref.ObjectRef objectRef782 = objectRef39;
                    sb2.append(str2);
                    sb2.append(jCurrentTimeMillis2);
                    sb2.append("ms, frames=");
                    sb2.append(i7);
                    tho.a(str42, sb2.toString());
                    exportSplitVideoResult3 = new ExportSplitVideoResult(file21, file22, file20, i7);
                    mzdVar2 = (mzd) objectRef48.element;
                    if (mzdVar2 != null) {
                    }
                    sreVar2 = splitDepthMp4Exporter$export$2.$portraitTopOverlayCompositor;
                    if (sreVar2 != null) {
                    }
                } catch (Throwable th47) {
                    th = th47;
                    coroutineScope = coroutineScope3;
                    obj2 = coroutine_suspended;
                    objectRef = objectRef46;
                    file = file45;
                    objectRef2 = objectRef85;
                    objectRef7 = objectRef86;
                    objectRef5 = objectRef47;
                    objectRef4 = objectRef87;
                    objectRef6 = objectRef88;
                    obj3 = objectRef89;
                    splitDepthMp4Exporter$export$2 = this;
                    th = th;
                    mzdVar = (mzd) objectRef3.element;
                    if (mzdVar != null) {
                    }
                    sreVar = splitDepthMp4Exporter$export$2.$portraitTopOverlayCompositor;
                    if (sreVar != null) {
                    }
                }
                break;
            case 6:
                exportSplitVideoResult4 = (ExportSplitVideoResult) this.L$10;
                file27 = (File) this.L$8;
                Ref.ObjectRef objectRef90 = (Ref.ObjectRef) this.L$7;
                objectRef53 = (Ref.ObjectRef) this.L$6;
                objectRef59 = (Ref.ObjectRef) this.L$5;
                objectRef56 = (Ref.ObjectRef) this.L$4;
                objectRef52 = (Ref.ObjectRef) this.L$3;
                objectRef57 = (Ref.ObjectRef) this.L$2;
                objectRef58 = (Ref.ObjectRef) this.L$1;
                ResultKt.throwOnFailure(obj);
                splitDepthMp4Exporter$export$2 = this;
                objectRef55 = objectRef90;
                Unit unit272 = Unit.INSTANCE;
                file26 = file27;
                objectRef46 = objectRef56;
                objectRef51 = objectRef55;
                objectRef54 = objectRef59;
                objectRef45 = objectRef58;
                exportSplitVideoResult3 = exportSplitVideoResult4;
                objectRef42 = objectRef57;
                i97.c(i97.a, splitDepthMp4Exporter$export$2.this$0.exportRun, file26, null, 4, null);
                Result.Companion companion1322 = Result.INSTANCE;
                t2 = objectRef52.element;
                if (t2 != 0) {
                }
                Result.m4889constructorimpl(Unit.INSTANCE);
                iylVar10 = (iyl) objectRef46.element;
                if (iylVar10 != null) {
                }
                Result.m4889constructorimpl(unit13);
                iylVar9 = (iyl) objectRef54.element;
                if (iylVar9 != null) {
                }
                Result.m4889constructorimpl(unit12);
                qc3Var4 = (qc3) objectRef52.element;
                if (qc3Var4 != null) {
                }
                Result.m4889constructorimpl(unit11);
                mediaCodec5 = (MediaCodec) objectRef42.element;
                if (mediaCodec5 != null) {
                }
                Result.m4889constructorimpl(unit10);
                mediaCodec4 = (MediaCodec) objectRef42.element;
                if (mediaCodec4 != null) {
                }
                Result.m4889constructorimpl(unit9);
                mediaExtractor3 = (MediaExtractor) objectRef45.element;
                if (mediaExtractor3 != null) {
                }
                Result.m4889constructorimpl(unit8);
                return exportSplitVideoResult3;
            case 7:
                th2 = (Throwable) this.L$10;
                file24 = (File) this.L$8;
                Ref.ObjectRef objectRef91 = (Ref.ObjectRef) this.L$7;
                objectRef7 = (Ref.ObjectRef) this.L$6;
                objectRef5 = (Ref.ObjectRef) this.L$5;
                objectRef = (Ref.ObjectRef) this.L$4;
                Ref.ObjectRef objectRef92 = (Ref.ObjectRef) this.L$3;
                objectRef6 = (Ref.ObjectRef) this.L$2;
                obj3 = (Ref.ObjectRef) this.L$1;
                ResultKt.throwOnFailure(obj);
                objectRef2 = objectRef91;
                objectRef4 = objectRef92;
                unit7 = null;
                splitDepthMp4Exporter$export$2 = this;
                Unit unit282 = Unit.INSTANCE;
                th = th2;
                file23 = file24;
                Ref.ObjectRef objectRef79222 = objectRef6;
                Ref.ObjectRef objectRef80222 = obj3;
                Ref.ObjectRef objectRef81222 = objectRef2;
                objectRef60 = objectRef4;
                i97.c(i97.a, splitDepthMp4Exporter$export$2.this$0.exportRun, file23, null, 4, null);
                Result.Companion companion23222 = Result.INSTANCE;
                t3 = objectRef60.element;
                if (t3 != 0) {
                }
                Result.m4889constructorimpl(Unit.INSTANCE);
                iylVar12 = (iyl) objectRef.element;
                if (iylVar12 == null) {
                }
                Result.m4889constructorimpl(unit19);
                iylVar11 = (iyl) objectRef5.element;
                if (iylVar11 == null) {
                }
                Result.m4889constructorimpl(unit18);
                qc3Var5 = (qc3) objectRef60.element;
                if (qc3Var5 == null) {
                }
                Result.m4889constructorimpl(unit17);
                mediaCodec7 = (MediaCodec) objectRef79222.element;
                if (mediaCodec7 == null) {
                }
                Result.m4889constructorimpl(unit16);
                mediaCodec6 = (MediaCodec) objectRef79222.element;
                if (mediaCodec6 == null) {
                }
                Result.m4889constructorimpl(unit15);
                mediaExtractor4 = (MediaExtractor) objectRef80222.element;
                if (mediaExtractor4 == null) {
                }
                Result.m4889constructorimpl(unit14);
                throw th;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ExportSplitVideoResult> continuation) {
        return ((SplitDepthMp4Exporter$export$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
