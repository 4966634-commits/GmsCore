package com.heytap.health.video.internal.export;

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.net.Uri;
import android.opengl.EGLSurface;
import com.oplus.aiunit.vision.ExportPresentationShape;
import com.oplus.aiunit.vision.ExportSession;
import com.oplus.aiunit.vision.NormalVideoExportResult;
import com.oplus.aiunit.vision.TextureWindowState;
import com.oplus.aiunit.vision.db7;
import com.oplus.aiunit.vision.i97;
import com.oplus.aiunit.vision.iyl;
import com.oplus.aiunit.vision.j97;
import com.oplus.aiunit.vision.jb7;
import com.oplus.aiunit.vision.mb7;
import com.oplus.aiunit.vision.qc3;
import com.oplus.aiunit.vision.ra7;
import com.oplus.aiunit.vision.sa7;
import com.oplus.aiunit.vision.tho;
import com.oplus.aiunit.vision.va7;
import java.io.File;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/oplus/aiunit/vision/iwc;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/oplus/aiunit/vision/iwc;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.video.internal.export.NormalMp4Exporter$export$2", f = "NormalMp4Exporter.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {86, 135, 184}, m = "invokeSuspend", n = {"$this$withSession", "extractor", "decoder", "pipeline", "encoder", "eglSurface", "outputRoot", "session", "outputRootDir", "outputFile", "t0", "trackIndex", "$this$withSession", "extractor", "decoder", "pipeline", "encoder", "eglSurface", "outputRoot", "session", "outputRootDir", "outputFile", "decodeExtractor", "timing", "localPipeline", "localEncoder", "createdDecoder", "localDecoder", "t0", "trackIndex", "$this$withSession", "extractor", "decoder", "pipeline", "encoder", "eglSurface", "outputRoot", "session", "outputRootDir", "outputFile", "decodeExtractor", "timing", "localPipeline", "localEncoder", "createdDecoder", "localDecoder", "t0", "trackIndex", "frameCount"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "J$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "J$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "J$0", "I$0", "I$1"})
@SourceDebugExtension({"SMAP\nNormalMp4Exporter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NormalMp4Exporter.kt\ncom/heytap/health/video/internal/export/NormalMp4Exporter$export$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ExportPhaseTiming.kt\ncom/heytap/health/video/internal/export/ExportPhaseTiming\n*L\n1#1,204:1\n1#2:205\n20#3,6:206\n*S KotlinDebug\n*F\n+ 1 NormalMp4Exporter.kt\ncom/heytap/health/video/internal/export/NormalMp4Exporter$export$2\n*L\n179#1:206,6\n*E\n"})
/* loaded from: classes10.dex */
public final class NormalMp4Exporter$export$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super NormalVideoExportResult>, Object> {
    final /* synthetic */ Long $endMs;
    final /* synthetic */ Integer $exportHeight;
    final /* synthetic */ Integer $exportWidth;
    final /* synthetic */ Function2<Integer, Continuation<? super Unit>, Object> $onProgress;
    final /* synthetic */ sa7.b.Video $outputSpec;
    final /* synthetic */ boolean $packSourceProfile;
    final /* synthetic */ ExportPresentationShape $presentationShape;
    final /* synthetic */ long $startMs;
    final /* synthetic */ int $targetFps;
    final /* synthetic */ TextureWindowState $textureWindowState;
    final /* synthetic */ Uri $videoUri;
    int I$0;
    int I$1;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$13;
    Object L$14;
    Object L$15;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    final /* synthetic */ NormalMp4Exporter this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.video.internal.export.NormalMp4Exporter$export$2$3", f = "NormalMp4Exporter.kt", i = {}, l = {86}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.video.internal.export.NormalMp4Exporter$export$2$3, reason: invalid class name */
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

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.video.internal.export.NormalMp4Exporter$export$2$5", f = "NormalMp4Exporter.kt", i = {}, l = {184}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.video.internal.export.NormalMp4Exporter$export$2$5, reason: invalid class name */
    public static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<Integer, Continuation<? super Unit>, Object> $onProgress;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass5(Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
            this.$onProgress = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass5(this.$onProgress, continuation);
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
            return ((AnonymousClass5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public NormalMp4Exporter$export$2(NormalMp4Exporter normalMp4Exporter, int i, long j, Long l, Integer num, Integer num2, sa7.b.Video video, Uri uri, TextureWindowState textureWindowState, ExportPresentationShape exportPresentationShape, boolean z, Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super NormalMp4Exporter$export$2> continuation) {
        super(2, continuation);
        this.this$0 = normalMp4Exporter;
        this.$targetFps = i;
        this.$startMs = j;
        this.$endMs = l;
        this.$exportWidth = num;
        this.$exportHeight = num2;
        this.$outputSpec = video;
        this.$videoUri = uri;
        this.$textureWindowState = textureWindowState;
        this.$presentationShape = exportPresentationShape;
        this.$packSourceProfile = z;
        this.$onProgress = function2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$2(qc3 qc3Var, NormalMp4Exporter normalMp4Exporter, MediaFormat mediaFormat) {
        mb7 mb7Var = mb7.a;
        int iF = mb7Var.f(mediaFormat);
        int iG = mb7Var.g(mediaFormat);
        qc3Var.n1(mediaFormat);
        String str = normalMp4Exporter.tag;
        j97 j97Var = j97.a;
        tho.a(str, "normal video output color: standard=" + j97Var.a(iF) + "(" + iF + "), rawTransfer=" + j97Var.b(iG) + "(" + iG + "), effectiveTransfer=" + j97Var.b(j97Var.i(iF, iG)) + "(" + j97Var.i(iF, iG) + ")");
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        NormalMp4Exporter$export$2 normalMp4Exporter$export$2 = new NormalMp4Exporter$export$2(this.this$0, this.$targetFps, this.$startMs, this.$endMs, this.$exportWidth, this.$exportHeight, this.$outputSpec, this.$videoUri, this.$textureWindowState, this.$presentationShape, this.$packSourceProfile, this.$onProgress, continuation);
        normalMp4Exporter$export$2.L$0 = obj;
        return normalMp4Exporter$export$2;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x067a  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x06cc A[Catch: all -> 0x06d6, TryCatch #38 {all -> 0x06d6, blocks: (B:147:0x06c6, B:149:0x06cc, B:152:0x06d8), top: B:381:0x06c6 }] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x06ed A[Catch: all -> 0x06f3, TryCatch #15 {all -> 0x06f3, blocks: (B:155:0x06e7, B:157:0x06ed, B:161:0x06f6), top: B:337:0x06e7 }] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x06f5  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0709 A[Catch: all -> 0x070f, TryCatch #33 {all -> 0x070f, blocks: (B:164:0x0703, B:166:0x0709, B:170:0x0712), top: B:371:0x0703 }] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0711  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0725 A[Catch: all -> 0x072b, TryCatch #9 {all -> 0x072b, blocks: (B:173:0x071f, B:175:0x0725, B:179:0x072e), top: B:325:0x071f }] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x072d  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0741 A[Catch: all -> 0x0747, TryCatch #30 {all -> 0x0747, blocks: (B:182:0x073b, B:184:0x0741, B:188:0x074a), top: B:365:0x073b }] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0749  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x075d A[Catch: all -> 0x0763, TryCatch #4 {all -> 0x0763, blocks: (B:191:0x0757, B:193:0x075d, B:197:0x0766), top: B:315:0x0757 }] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0765  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x088f A[Catch: all -> 0x0899, TryCatch #40 {all -> 0x0899, blocks: (B:253:0x0889, B:255:0x088f, B:258:0x089b), top: B:385:0x0889 }] */
    /* JADX WARN: Removed duplicated region for block: B:263:0x08b0 A[Catch: all -> 0x08b6, TryCatch #19 {all -> 0x08b6, blocks: (B:261:0x08aa, B:263:0x08b0, B:267:0x08b9), top: B:345:0x08aa }] */
    /* JADX WARN: Removed duplicated region for block: B:266:0x08b8  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x08cc A[Catch: all -> 0x08d2, TryCatch #35 {all -> 0x08d2, blocks: (B:270:0x08c6, B:272:0x08cc, B:276:0x08d5), top: B:375:0x08c6 }] */
    /* JADX WARN: Removed duplicated region for block: B:275:0x08d4  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x08e8 A[Catch: all -> 0x08ee, TryCatch #12 {all -> 0x08ee, blocks: (B:279:0x08e2, B:281:0x08e8, B:285:0x08f1), top: B:331:0x08e2 }] */
    /* JADX WARN: Removed duplicated region for block: B:284:0x08f0  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0904 A[Catch: all -> 0x090a, TryCatch #32 {all -> 0x090a, blocks: (B:288:0x08fe, B:290:0x0904, B:294:0x090d), top: B:369:0x08fe }] */
    /* JADX WARN: Removed duplicated region for block: B:293:0x090c  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0920 A[Catch: all -> 0x0926, TryCatch #6 {all -> 0x0926, blocks: (B:297:0x091a, B:299:0x0920, B:303:0x0929), top: B:319:0x091a }] */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0928  */
    /* JADX WARN: Removed duplicated region for block: B:392:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x02dd A[Catch: all -> 0x02e7, TryCatch #7 {all -> 0x02e7, blocks: (B:51:0x02d7, B:53:0x02dd, B:56:0x02e9), top: B:321:0x02d7 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02fe A[Catch: all -> 0x0304, TryCatch #24 {all -> 0x0304, blocks: (B:59:0x02f8, B:61:0x02fe, B:65:0x0307), top: B:354:0x02f8 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x031a A[Catch: all -> 0x0320, TryCatch #1 {all -> 0x0320, blocks: (B:68:0x0314, B:70:0x031a, B:74:0x0323), top: B:309:0x0314 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0336 A[Catch: all -> 0x033c, TryCatch #22 {all -> 0x033c, blocks: (B:77:0x0330, B:79:0x0336, B:83:0x033f), top: B:351:0x0330 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0352 A[Catch: all -> 0x0358, TryCatch #39 {all -> 0x0358, blocks: (B:86:0x034c, B:88:0x0352, B:92:0x035b), top: B:383:0x034c }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x036e A[Catch: all -> 0x0374, TryCatch #16 {all -> 0x0374, blocks: (B:95:0x0368, B:97:0x036e, B:101:0x0377), top: B:339:0x0368 }] */
    /* JADX WARN: Type inference failed for: r0v28, types: [T, android.media.MediaExtractor, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v1, types: [T, android.media.MediaExtractor] */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28, types: [kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r21v0, types: [T, com.oplus.aiunit.vision.iyl, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r41v2, types: [T, com.oplus.aiunit.vision.qc3] */
    /* JADX WARN: Type inference failed for: r7v2, types: [com.oplus.aiunit.vision.mb7] */
    /* JADX WARN: Type inference failed for: r8v11, types: [T, android.opengl.EGLSurface] */
    /* JADX WARN: Type inference failed for: r8v13, types: [T, android.media.MediaCodec, java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        NormalMp4Exporter$export$2 normalMp4Exporter$export$2;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        Ref.ObjectRef objectRef3;
        Ref.ObjectRef objectRef4;
        Ref.ObjectRef objectRef5;
        File file;
        Throwable th;
        File file2;
        Ref.ObjectRef objectRef6;
        Ref.ObjectRef objectRef7;
        Ref.ObjectRef objectRef8;
        Ref.ObjectRef objectRef9;
        Ref.ObjectRef objectRef10;
        Ref.ObjectRef objectRef11;
        Ref.ObjectRef objectRef12;
        File file3;
        Ref.ObjectRef objectRef13;
        Ref.ObjectRef objectRef14;
        Ref.ObjectRef objectRef15;
        File file4;
        File file5;
        String str;
        Ref.ObjectRef objectRef16;
        File file6;
        Ref.ObjectRef objectRef17;
        File file7;
        Ref.ObjectRef objectRef18;
        Ref.ObjectRef objectRef19;
        File file8;
        File file9;
        Ref.ObjectRef objectRef20;
        long j;
        Ref.ObjectRef objectRef21;
        Ref.ObjectRef objectRef22;
        NormalMp4Exporter$export$2$frameCount$3 normalMp4Exporter$export$2$frameCount$3;
        NormalMp4Exporter$export$2$frameCount$4 normalMp4Exporter$export$2$frameCount$4;
        ExportSession exportSession;
        CoroutineScope coroutineScope;
        String str2;
        Object obj2;
        qc3 qc3Var;
        MediaCodec mediaCodec;
        MediaExtractor mediaExtractor;
        MediaCodec mediaCodec2;
        File file10;
        Ref.ObjectRef objectRef23;
        Ref.ObjectRef objectRef24;
        Ref.ObjectRef objectRef25;
        File file11;
        File file12;
        va7 va7Var;
        iyl iylVar;
        int i;
        long j2;
        MediaExtractor mediaExtractor2;
        Unit unit;
        MediaCodec mediaCodec3;
        Unit unit2;
        MediaCodec mediaCodec4;
        Unit unit3;
        qc3 qc3Var2;
        Unit unit4;
        iyl iylVar2;
        Unit unit5;
        Object obj3;
        ?? r1;
        int iIntValue;
        long jNanoTime;
        Object obj4;
        MainCoroutineDispatcher main;
        AnonymousClass5 anonymousClass5;
        File file13;
        File file14;
        int i2;
        va7 va7Var2;
        Ref.ObjectRef objectRef26;
        File file15;
        MediaExtractor mediaExtractor3;
        Object obj5;
        MediaCodec mediaCodec5;
        Object obj6;
        MediaCodec mediaCodec6;
        Object obj7;
        qc3 qc3Var3;
        Object obj8;
        iyl iylVar3;
        Object obj9;
        Object obj10;
        File file16;
        Ref.ObjectRef objectRef27;
        MediaExtractor mediaExtractor4;
        Object obj11;
        MediaCodec mediaCodec7;
        Object obj12;
        MediaCodec mediaCodec8;
        Object obj13;
        qc3 qc3Var4;
        Object obj14;
        iyl iylVar4;
        Object obj15;
        Object obj16;
        CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        if (i3 != 0) {
            if (i3 == 1) {
                j = this.J$0;
                file9 = (File) this.L$9;
                file8 = (File) this.L$8;
                File file17 = (File) this.L$6;
                objectRef10 = (Ref.ObjectRef) this.L$5;
                objectRef9 = (Ref.ObjectRef) this.L$4;
                objectRef8 = (Ref.ObjectRef) this.L$3;
                objectRef7 = (Ref.ObjectRef) this.L$2;
                objectRef6 = (Ref.ObjectRef) this.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                    str = "exportNormalToSdrMp4 cost: ";
                    file6 = file17;
                    objectRef18 = objectRef6;
                    objectRef19 = objectRef7;
                    objectRef20 = objectRef8;
                    objectRef22 = objectRef9;
                    objectRef21 = objectRef10;
                    try {
                        tho.a(this.this$0.tag, str + (System.currentTimeMillis() - j) + "ms, frames=0 (empty range)");
                        NormalVideoExportResult normalVideoExportResult = new NormalVideoExportResult(file8, file9, 0);
                        i97.c(i97.a, this.this$0.exportRun, file6, null, 4, null);
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            obj3 = objectRef20.element;
                            if (obj3 != null) {
                                ((qc3) obj3).M0((EGLSurface) objectRef21.element);
                            }
                            Result.m4889constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th2) {
                            Result.Companion companion2 = Result.INSTANCE;
                            Result.m4889constructorimpl(ResultKt.createFailure(th2));
                        }
                        try {
                            iylVar2 = (iyl) objectRef22.element;
                            if (iylVar2 == null) {
                                iylVar2.d();
                                unit5 = Unit.INSTANCE;
                            } else {
                                unit5 = null;
                            }
                            Result.m4889constructorimpl(unit5);
                        } catch (Throwable th3) {
                            Result.Companion companion3 = Result.INSTANCE;
                            Result.m4889constructorimpl(ResultKt.createFailure(th3));
                        }
                        try {
                            qc3Var2 = (qc3) objectRef20.element;
                            if (qc3Var2 == null) {
                                qc3Var2.L0();
                                unit4 = Unit.INSTANCE;
                            } else {
                                unit4 = null;
                            }
                            Result.m4889constructorimpl(unit4);
                        } catch (Throwable th4) {
                            Result.Companion companion4 = Result.INSTANCE;
                            Result.m4889constructorimpl(ResultKt.createFailure(th4));
                        }
                        try {
                            mediaCodec4 = (MediaCodec) objectRef19.element;
                            if (mediaCodec4 == null) {
                                mediaCodec4.stop();
                                unit3 = Unit.INSTANCE;
                            } else {
                                unit3 = null;
                            }
                            Result.m4889constructorimpl(unit3);
                        } catch (Throwable th5) {
                            Result.Companion companion5 = Result.INSTANCE;
                            Result.m4889constructorimpl(ResultKt.createFailure(th5));
                        }
                        try {
                            mediaCodec3 = (MediaCodec) objectRef19.element;
                            if (mediaCodec3 == null) {
                                mediaCodec3.release();
                                unit2 = Unit.INSTANCE;
                            } else {
                                unit2 = null;
                            }
                            Result.m4889constructorimpl(unit2);
                        } catch (Throwable th6) {
                            Result.Companion companion6 = Result.INSTANCE;
                            Result.m4889constructorimpl(ResultKt.createFailure(th6));
                        }
                        try {
                            mediaExtractor2 = (MediaExtractor) objectRef18.element;
                            if (mediaExtractor2 == null) {
                                mediaExtractor2.release();
                                unit = Unit.INSTANCE;
                            } else {
                                unit = null;
                            }
                            Result.m4889constructorimpl(unit);
                        } catch (Throwable th7) {
                            Result.Companion companion7 = Result.INSTANCE;
                            Result.m4889constructorimpl(ResultKt.createFailure(th7));
                        }
                        return normalVideoExportResult;
                    } catch (Throwable th8) {
                        th = th8;
                        normalMp4Exporter$export$2 = this;
                        file2 = file6;
                        objectRef10 = objectRef21;
                        objectRef9 = objectRef22;
                        objectRef8 = objectRef20;
                        objectRef7 = objectRef19;
                        objectRef6 = objectRef18;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    normalMp4Exporter$export$2 = this;
                    file2 = file17;
                }
            } else {
                if (i3 != 2) {
                    if (i3 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i2 = this.I$1;
                    long j3 = this.J$0;
                    va7Var2 = (va7) this.L$11;
                    file10 = (File) this.L$9;
                    File file18 = (File) this.L$8;
                    File file19 = (File) this.L$6;
                    objectRef10 = (Ref.ObjectRef) this.L$5;
                    objectRef9 = (Ref.ObjectRef) this.L$4;
                    objectRef8 = (Ref.ObjectRef) this.L$3;
                    objectRef7 = (Ref.ObjectRef) this.L$2;
                    objectRef6 = (Ref.ObjectRef) this.L$1;
                    try {
                        ResultKt.throwOnFailure(obj);
                        str2 = "exportNormalToSdrMp4 cost: ";
                        objectRef26 = objectRef9;
                        file15 = file19;
                        normalMp4Exporter$export$2 = this;
                        file14 = file18;
                        file13 = null;
                        j2 = j3;
                        objectRef27 = objectRef10;
                    } catch (Throwable th10) {
                        th = th10;
                        normalMp4Exporter$export$2 = this;
                        file2 = file19;
                    }
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis() - j2;
                        va7Var2.c(jCurrentTimeMillis, i2);
                        tho.a(normalMp4Exporter$export$2.this$0.tag, str2 + jCurrentTimeMillis + "ms, frames=" + i2);
                        NormalVideoExportResult normalVideoExportResult2 = new NormalVideoExportResult(file14, file10, i2);
                        i97 i97Var = i97.a;
                        jb7 jb7Var = normalMp4Exporter$export$2.this$0.exportRun;
                        Ref.ObjectRef objectRef28 = objectRef7;
                        Ref.ObjectRef objectRef29 = objectRef6;
                        Ref.ObjectRef objectRef30 = objectRef8;
                        i97.c(i97Var, jb7Var, file15, null, 4, null);
                        try {
                            Result.Companion companion8 = Result.INSTANCE;
                            obj16 = objectRef30.element;
                            if (obj16 != null) {
                                ((qc3) obj16).M0((EGLSurface) objectRef27.element);
                            }
                            Result.m4889constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th11) {
                            Result.Companion companion9 = Result.INSTANCE;
                            Result.m4889constructorimpl(ResultKt.createFailure(th11));
                        }
                        try {
                            iylVar4 = (iyl) objectRef26.element;
                            if (iylVar4 == null) {
                                iylVar4.d();
                                obj15 = Unit.INSTANCE;
                            } else {
                                obj15 = file13;
                            }
                            Result.m4889constructorimpl(obj15);
                        } catch (Throwable th12) {
                            Result.Companion companion10 = Result.INSTANCE;
                            Result.m4889constructorimpl(ResultKt.createFailure(th12));
                        }
                        try {
                            qc3Var4 = (qc3) objectRef30.element;
                            if (qc3Var4 == null) {
                                qc3Var4.L0();
                                obj14 = Unit.INSTANCE;
                            } else {
                                obj14 = file13;
                            }
                            Result.m4889constructorimpl(obj14);
                        } catch (Throwable th13) {
                            Result.Companion companion11 = Result.INSTANCE;
                            Result.m4889constructorimpl(ResultKt.createFailure(th13));
                        }
                        try {
                            mediaCodec8 = (MediaCodec) objectRef28.element;
                            if (mediaCodec8 == null) {
                                mediaCodec8.stop();
                                obj13 = Unit.INSTANCE;
                            } else {
                                obj13 = file13;
                            }
                            Result.m4889constructorimpl(obj13);
                        } catch (Throwable th14) {
                            Result.Companion companion12 = Result.INSTANCE;
                            Result.m4889constructorimpl(ResultKt.createFailure(th14));
                        }
                        try {
                            mediaCodec7 = (MediaCodec) objectRef28.element;
                            if (mediaCodec7 == null) {
                                mediaCodec7.release();
                                obj12 = Unit.INSTANCE;
                            } else {
                                obj12 = file13;
                            }
                            Result.m4889constructorimpl(obj12);
                        } catch (Throwable th15) {
                            Result.Companion companion13 = Result.INSTANCE;
                            Result.m4889constructorimpl(ResultKt.createFailure(th15));
                        }
                        try {
                            mediaExtractor4 = (MediaExtractor) objectRef29.element;
                            if (mediaExtractor4 == null) {
                                mediaExtractor4.release();
                                obj11 = Unit.INSTANCE;
                            } else {
                                obj11 = file13;
                            }
                            Result.m4889constructorimpl(obj11);
                        } catch (Throwable th16) {
                            Result.Companion companion14 = Result.INSTANCE;
                            Result.m4889constructorimpl(ResultKt.createFailure(th16));
                        }
                        return normalVideoExportResult2;
                    } catch (Throwable th17) {
                        th = th17;
                        objectRef10 = objectRef27;
                        file2 = file15;
                        objectRef9 = objectRef26;
                        file16 = file13;
                        th = th;
                        file7 = file16;
                        i97.c(i97.a, normalMp4Exporter$export$2.this$0.exportRun, file2, null, 4, null);
                        Result.Companion companion15 = Result.INSTANCE;
                        obj10 = objectRef8.element;
                        if (obj10 != null) {
                        }
                        Result.m4889constructorimpl(Unit.INSTANCE);
                        iylVar3 = (iyl) objectRef9.element;
                        if (iylVar3 != null) {
                        }
                        Result.m4889constructorimpl(obj9);
                        qc3Var3 = (qc3) objectRef8.element;
                        if (qc3Var3 != null) {
                        }
                        Result.m4889constructorimpl(obj8);
                        mediaCodec6 = (MediaCodec) objectRef7.element;
                        if (mediaCodec6 != null) {
                        }
                        Result.m4889constructorimpl(obj7);
                        mediaCodec5 = (MediaCodec) objectRef7.element;
                        if (mediaCodec5 != null) {
                        }
                        Result.m4889constructorimpl(obj6);
                        mediaExtractor3 = (MediaExtractor) objectRef6.element;
                        if (mediaExtractor3 != null) {
                        }
                        Result.m4889constructorimpl(obj5);
                        throw th;
                    }
                }
                int i4 = this.I$0;
                j2 = this.J$0;
                MediaCodec mediaCodec9 = (MediaCodec) this.L$15;
                MediaCodec mediaCodec10 = (MediaCodec) this.L$14;
                iylVar = (iyl) this.L$13;
                qc3 qc3Var5 = (qc3) this.L$12;
                va7Var = (va7) this.L$11;
                MediaExtractor mediaExtractor5 = (MediaExtractor) this.L$10;
                file10 = (File) this.L$9;
                File file20 = (File) this.L$8;
                ExportSession exportSession2 = (ExportSession) this.L$7;
                File file21 = (File) this.L$6;
                Ref.ObjectRef objectRef31 = (Ref.ObjectRef) this.L$5;
                Ref.ObjectRef objectRef32 = (Ref.ObjectRef) this.L$4;
                Ref.ObjectRef objectRef33 = (Ref.ObjectRef) this.L$3;
                Ref.ObjectRef objectRef34 = (Ref.ObjectRef) this.L$2;
                Ref.ObjectRef objectRef35 = (Ref.ObjectRef) this.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                    normalMp4Exporter$export$2 = this;
                    obj2 = coroutine_suspended;
                    coroutineScope = coroutineScope2;
                    str2 = "exportNormalToSdrMp4 cost: ";
                    file12 = file20;
                    mediaCodec2 = mediaCodec10;
                    qc3Var = qc3Var5;
                    mediaExtractor = mediaExtractor5;
                    objectRef10 = objectRef31;
                    objectRef9 = objectRef32;
                    objectRef25 = objectRef33;
                    objectRef24 = objectRef34;
                    objectRef23 = objectRef35;
                    exportSession = exportSession2;
                    file11 = file21;
                    mediaCodec = mediaCodec9;
                    i = i4;
                    try {
                        iIntValue = ((Number) obj).intValue();
                        i97 i97Var2 = i97.a;
                        MediaCodec mediaCodec11 = mediaCodec2;
                        i97.e(i97Var2, normalMp4Exporter$export$2.this$0.exportRun, file12, null, 4, null);
                        jNanoTime = System.nanoTime();
                        obj4 = obj2;
                        r1 = 1;
                        try {
                            try {
                                iylVar.a(true);
                                r1 = Unit.INSTANCE;
                                va7Var.a("encoderDrain", System.nanoTime() - jNanoTime);
                                qc3Var.T();
                                i97.e(i97Var2, normalMp4Exporter$export$2.this$0.exportRun, file12, null, 4, null);
                                File file22 = file12;
                                main = Dispatchers.getMain();
                                iyl iylVar5 = iylVar;
                                file13 = null;
                                anonymousClass5 = new AnonymousClass5(normalMp4Exporter$export$2.$onProgress, null);
                                normalMp4Exporter$export$2.L$0 = coroutineScope;
                                normalMp4Exporter$export$2.L$1 = objectRef23;
                                normalMp4Exporter$export$2.L$2 = objectRef24;
                                normalMp4Exporter$export$2.L$3 = objectRef25;
                                normalMp4Exporter$export$2.L$4 = objectRef9;
                                normalMp4Exporter$export$2.L$5 = objectRef10;
                                normalMp4Exporter$export$2.L$6 = file11;
                                normalMp4Exporter$export$2.L$7 = SpillingKt.nullOutSpilledVariable(exportSession);
                                normalMp4Exporter$export$2.L$8 = file22;
                                normalMp4Exporter$export$2.L$9 = file10;
                                normalMp4Exporter$export$2.L$10 = SpillingKt.nullOutSpilledVariable(mediaExtractor);
                                normalMp4Exporter$export$2.L$11 = va7Var;
                                normalMp4Exporter$export$2.L$12 = SpillingKt.nullOutSpilledVariable(qc3Var);
                                normalMp4Exporter$export$2.L$13 = SpillingKt.nullOutSpilledVariable(iylVar5);
                                normalMp4Exporter$export$2.L$14 = SpillingKt.nullOutSpilledVariable(mediaCodec11);
                                normalMp4Exporter$export$2.L$15 = SpillingKt.nullOutSpilledVariable(mediaCodec);
                                normalMp4Exporter$export$2.J$0 = j2;
                                normalMp4Exporter$export$2.I$0 = i;
                                normalMp4Exporter$export$2.I$1 = iIntValue;
                                normalMp4Exporter$export$2.label = 3;
                                if (BuildersKt.withContext(main, anonymousClass5, normalMp4Exporter$export$2) != obj4) {
                                    return obj4;
                                }
                                Ref.ObjectRef objectRef36 = objectRef23;
                                file14 = file22;
                                i2 = iIntValue;
                                va7Var2 = va7Var;
                                objectRef6 = objectRef36;
                                objectRef8 = objectRef25;
                                objectRef7 = objectRef24;
                                objectRef26 = objectRef9;
                                file15 = file11;
                                objectRef27 = objectRef10;
                                long jCurrentTimeMillis2 = System.currentTimeMillis() - j2;
                                va7Var2.c(jCurrentTimeMillis2, i2);
                                tho.a(normalMp4Exporter$export$2.this$0.tag, str2 + jCurrentTimeMillis2 + "ms, frames=" + i2);
                                NormalVideoExportResult normalVideoExportResult22 = new NormalVideoExportResult(file14, file10, i2);
                                i97 i97Var3 = i97.a;
                                jb7 jb7Var2 = normalMp4Exporter$export$2.this$0.exportRun;
                                Ref.ObjectRef objectRef282 = objectRef7;
                                Ref.ObjectRef objectRef292 = objectRef6;
                                Ref.ObjectRef objectRef302 = objectRef8;
                                i97.c(i97Var3, jb7Var2, file15, null, 4, null);
                                Result.Companion companion82 = Result.INSTANCE;
                                obj16 = objectRef302.element;
                                if (obj16 != null) {
                                }
                                Result.m4889constructorimpl(Unit.INSTANCE);
                                iylVar4 = (iyl) objectRef26.element;
                                if (iylVar4 == null) {
                                }
                                Result.m4889constructorimpl(obj15);
                                qc3Var4 = (qc3) objectRef302.element;
                                if (qc3Var4 == null) {
                                }
                                Result.m4889constructorimpl(obj14);
                                mediaCodec8 = (MediaCodec) objectRef282.element;
                                if (mediaCodec8 == null) {
                                }
                                Result.m4889constructorimpl(obj13);
                                mediaCodec7 = (MediaCodec) objectRef282.element;
                                if (mediaCodec7 == null) {
                                }
                                Result.m4889constructorimpl(obj12);
                                mediaExtractor4 = (MediaExtractor) objectRef292.element;
                                if (mediaExtractor4 == null) {
                                }
                                Result.m4889constructorimpl(obj11);
                                return normalVideoExportResult22;
                            } catch (Throwable th18) {
                                th = th18;
                                objectRef6 = objectRef23;
                                file2 = file11;
                                objectRef8 = objectRef25;
                                objectRef7 = objectRef24;
                                file16 = r1;
                                th = th;
                                file7 = file16;
                                i97.c(i97.a, normalMp4Exporter$export$2.this$0.exportRun, file2, null, 4, null);
                                Result.Companion companion152 = Result.INSTANCE;
                                obj10 = objectRef8.element;
                                if (obj10 != null) {
                                }
                                Result.m4889constructorimpl(Unit.INSTANCE);
                                iylVar3 = (iyl) objectRef9.element;
                                if (iylVar3 != null) {
                                }
                                Result.m4889constructorimpl(obj9);
                                qc3Var3 = (qc3) objectRef8.element;
                                if (qc3Var3 != null) {
                                }
                                Result.m4889constructorimpl(obj8);
                                mediaCodec6 = (MediaCodec) objectRef7.element;
                                if (mediaCodec6 != null) {
                                }
                                Result.m4889constructorimpl(obj7);
                                mediaCodec5 = (MediaCodec) objectRef7.element;
                                if (mediaCodec5 != null) {
                                }
                                Result.m4889constructorimpl(obj6);
                                mediaExtractor3 = (MediaExtractor) objectRef6.element;
                                if (mediaExtractor3 != null) {
                                }
                                Result.m4889constructorimpl(obj5);
                                throw th;
                            }
                        } catch (Throwable th19) {
                            va7Var.a("encoderDrain", System.nanoTime() - jNanoTime);
                            throw th19;
                        }
                    } catch (Throwable th20) {
                        th = th20;
                        r1 = 0;
                    }
                } catch (Throwable th21) {
                    th = th21;
                    normalMp4Exporter$export$2 = this;
                    file2 = file21;
                    objectRef10 = objectRef31;
                    objectRef9 = objectRef32;
                    objectRef8 = objectRef33;
                    objectRef7 = objectRef34;
                    objectRef6 = objectRef35;
                }
            }
            file7 = null;
        } else {
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef objectRef37 = new Ref.ObjectRef();
            Ref.ObjectRef objectRef38 = new Ref.ObjectRef();
            Ref.ObjectRef objectRef39 = new Ref.ObjectRef();
            Ref.ObjectRef objectRef40 = new Ref.ObjectRef();
            Ref.ObjectRef objectRef41 = new Ref.ObjectRef();
            try {
                this.this$0.exportRun.a();
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                ?? mediaExtractor6 = new MediaExtractor();
                try {
                    mediaExtractor6.setDataSource(this.this$0.context, this.$videoUri, null);
                    objectRef37.element = mediaExtractor6;
                    ?? r7 = mb7.a;
                    int iB = r7.B(mediaExtractor6);
                    if (iB < 0) {
                        normalMp4Exporter$export$2 = this;
                        objectRef = objectRef37;
                        objectRef2 = objectRef38;
                        objectRef3 = objectRef39;
                        objectRef4 = objectRef40;
                        objectRef5 = objectRef41;
                        file = null;
                        try {
                            throw new IllegalArgumentException("未找到视频轨道");
                        } catch (Throwable th22) {
                            th = th22;
                            th = th;
                            file2 = file;
                            objectRef6 = objectRef;
                            objectRef7 = objectRef2;
                            objectRef8 = objectRef3;
                            objectRef9 = objectRef4;
                            objectRef10 = objectRef5;
                            file7 = file;
                            i97.c(i97.a, normalMp4Exporter$export$2.this$0.exportRun, file2, null, 4, null);
                            Result.Companion companion1522 = Result.INSTANCE;
                            obj10 = objectRef8.element;
                            if (obj10 != null) {
                            }
                            Result.m4889constructorimpl(Unit.INSTANCE);
                            iylVar3 = (iyl) objectRef9.element;
                            if (iylVar3 != null) {
                            }
                            Result.m4889constructorimpl(obj9);
                            qc3Var3 = (qc3) objectRef8.element;
                            if (qc3Var3 != null) {
                            }
                            Result.m4889constructorimpl(obj8);
                            mediaCodec6 = (MediaCodec) objectRef7.element;
                            if (mediaCodec6 != null) {
                            }
                            Result.m4889constructorimpl(obj7);
                            mediaCodec5 = (MediaCodec) objectRef7.element;
                            if (mediaCodec5 != null) {
                            }
                            Result.m4889constructorimpl(obj6);
                            mediaExtractor3 = (MediaExtractor) objectRef6.element;
                            if (mediaExtractor3 != null) {
                            }
                            Result.m4889constructorimpl(obj5);
                            throw th;
                        }
                    }
                    ((MediaExtractor) objectRef37.element).selectTrack(iB);
                    ExportSession exportSessionC = mb7.c(r7, (MediaExtractor) objectRef37.element, iB, this.$targetFps, this.$startMs, this.$endMs, this.$exportWidth, this.$exportHeight, ExportMode.NORMAL, 0, false, false, 1792, null);
                    File fileB = ra7.a.b(this.$outputSpec.getOutputRootDir());
                    try {
                        file5 = new File(fileB, this.$outputSpec.getVideoFileName());
                        String str3 = this.this$0.tag;
                        str = "exportNormalToSdrMp4 cost: ";
                        j97 j97Var = j97.a;
                        String strA = j97Var.a(exportSessionC.getColorStandard());
                        int colorStandard = exportSessionC.getColorStandard();
                        String strB = j97Var.b(exportSessionC.getRawColorTransfer());
                        int rawColorTransfer = exportSessionC.getRawColorTransfer();
                        String strB2 = j97Var.b(exportSessionC.getColorTransfer());
                        int colorTransfer = exportSessionC.getColorTransfer();
                        try {
                            StringBuilder sb = new StringBuilder();
                            objectRef16 = objectRef41;
                            try {
                                sb.append("normal video input color: standard=");
                                sb.append(strA);
                                sb.append("(");
                                sb.append(colorStandard);
                                sb.append("), rawTransfer=");
                                sb.append(strB);
                                sb.append("(");
                                sb.append(rawColorTransfer);
                                sb.append("), effectiveTransfer=");
                                sb.append(strB2);
                                sb.append("(");
                                sb.append(colorTransfer);
                                sb.append(")");
                                tho.a(str3, sb.toString());
                            } catch (Throwable th23) {
                                th = th23;
                                file3 = fileB;
                                normalMp4Exporter$export$2 = this;
                                objectRef11 = objectRef37;
                                objectRef12 = objectRef38;
                            }
                        } catch (Throwable th24) {
                            th = th24;
                            file3 = fileB;
                            normalMp4Exporter$export$2 = this;
                            objectRef11 = objectRef37;
                            objectRef12 = objectRef38;
                            objectRef13 = objectRef39;
                            objectRef14 = objectRef40;
                            objectRef15 = objectRef41;
                            file4 = null;
                            th = th;
                            objectRef6 = objectRef11;
                            objectRef7 = objectRef12;
                            objectRef8 = objectRef13;
                            objectRef9 = objectRef14;
                            objectRef10 = objectRef15;
                            file2 = file3;
                            file7 = file4;
                            i97.c(i97.a, normalMp4Exporter$export$2.this$0.exportRun, file2, null, 4, null);
                            Result.Companion companion15222 = Result.INSTANCE;
                            obj10 = objectRef8.element;
                            if (obj10 != null) {
                            }
                            Result.m4889constructorimpl(Unit.INSTANCE);
                            iylVar3 = (iyl) objectRef9.element;
                            if (iylVar3 != null) {
                            }
                            Result.m4889constructorimpl(obj9);
                            qc3Var3 = (qc3) objectRef8.element;
                            if (qc3Var3 != null) {
                            }
                            Result.m4889constructorimpl(obj8);
                            mediaCodec6 = (MediaCodec) objectRef7.element;
                            if (mediaCodec6 != null) {
                            }
                            Result.m4889constructorimpl(obj7);
                            mediaCodec5 = (MediaCodec) objectRef7.element;
                            if (mediaCodec5 != null) {
                            }
                            Result.m4889constructorimpl(obj6);
                            mediaExtractor3 = (MediaExtractor) objectRef6.element;
                            if (mediaExtractor3 != null) {
                            }
                            Result.m4889constructorimpl(obj5);
                            throw th;
                        }
                    } catch (Throwable th25) {
                        th = th25;
                        normalMp4Exporter$export$2 = this;
                        objectRef11 = objectRef37;
                        objectRef12 = objectRef38;
                        file3 = fileB;
                    }
                    if (exportSessionC.getEndUs() <= exportSessionC.getStartUs()) {
                        try {
                            MainCoroutineDispatcher main2 = Dispatchers.getMain();
                            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$onProgress, null);
                            this.L$0 = coroutineScope2;
                            this.L$1 = objectRef37;
                            this.L$2 = objectRef38;
                            this.L$3 = objectRef39;
                            this.L$4 = objectRef40;
                            objectRef17 = objectRef16;
                            try {
                                this.L$5 = objectRef17;
                                file6 = fileB;
                                try {
                                    this.L$6 = file6;
                                    this.L$7 = SpillingKt.nullOutSpilledVariable(exportSessionC);
                                    this.L$8 = file6;
                                    this.L$9 = file5;
                                    this.J$0 = jCurrentTimeMillis3;
                                    this.I$0 = iB;
                                    this.label = 1;
                                    if (BuildersKt.withContext(main2, anonymousClass3, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    objectRef18 = objectRef37;
                                    objectRef19 = objectRef38;
                                    file8 = file6;
                                    file9 = file5;
                                    objectRef20 = objectRef39;
                                    j = jCurrentTimeMillis3;
                                    objectRef21 = objectRef17;
                                    objectRef22 = objectRef40;
                                    tho.a(this.this$0.tag, str + (System.currentTimeMillis() - j) + "ms, frames=0 (empty range)");
                                    NormalVideoExportResult normalVideoExportResult3 = new NormalVideoExportResult(file8, file9, 0);
                                    i97.c(i97.a, this.this$0.exportRun, file6, null, 4, null);
                                    Result.Companion companion16 = Result.INSTANCE;
                                    obj3 = objectRef20.element;
                                    if (obj3 != null) {
                                    }
                                    Result.m4889constructorimpl(Unit.INSTANCE);
                                    iylVar2 = (iyl) objectRef22.element;
                                    if (iylVar2 == null) {
                                    }
                                    Result.m4889constructorimpl(unit5);
                                    qc3Var2 = (qc3) objectRef20.element;
                                    if (qc3Var2 == null) {
                                    }
                                    Result.m4889constructorimpl(unit4);
                                    mediaCodec4 = (MediaCodec) objectRef19.element;
                                    if (mediaCodec4 == null) {
                                    }
                                    Result.m4889constructorimpl(unit3);
                                    mediaCodec3 = (MediaCodec) objectRef19.element;
                                    if (mediaCodec3 == null) {
                                    }
                                    Result.m4889constructorimpl(unit2);
                                    mediaExtractor2 = (MediaExtractor) objectRef18.element;
                                    if (mediaExtractor2 == null) {
                                    }
                                    Result.m4889constructorimpl(unit);
                                    return normalVideoExportResult3;
                                } catch (Throwable th26) {
                                    th = th26;
                                    th = th;
                                    normalMp4Exporter$export$2 = this;
                                    objectRef6 = objectRef37;
                                    objectRef7 = objectRef38;
                                    objectRef8 = objectRef39;
                                    objectRef9 = objectRef40;
                                    file7 = null;
                                    objectRef10 = objectRef17;
                                    file2 = file6;
                                    i97.c(i97.a, normalMp4Exporter$export$2.this$0.exportRun, file2, null, 4, null);
                                    Result.Companion companion152222 = Result.INSTANCE;
                                    obj10 = objectRef8.element;
                                    if (obj10 != null) {
                                    }
                                    Result.m4889constructorimpl(Unit.INSTANCE);
                                    iylVar3 = (iyl) objectRef9.element;
                                    if (iylVar3 != null) {
                                    }
                                    Result.m4889constructorimpl(obj9);
                                    qc3Var3 = (qc3) objectRef8.element;
                                    if (qc3Var3 != null) {
                                    }
                                    Result.m4889constructorimpl(obj8);
                                    mediaCodec6 = (MediaCodec) objectRef7.element;
                                    if (mediaCodec6 != null) {
                                    }
                                    Result.m4889constructorimpl(obj7);
                                    mediaCodec5 = (MediaCodec) objectRef7.element;
                                    if (mediaCodec5 != null) {
                                    }
                                    Result.m4889constructorimpl(obj6);
                                    mediaExtractor3 = (MediaExtractor) objectRef6.element;
                                    if (mediaExtractor3 != null) {
                                    }
                                    Result.m4889constructorimpl(obj5);
                                    throw th;
                                }
                            } catch (Throwable th27) {
                                th = th27;
                                file6 = fileB;
                            }
                        } catch (Throwable th28) {
                            th = th28;
                            file6 = fileB;
                            objectRef17 = objectRef16;
                        }
                    } else {
                        try {
                            MediaExtractor mediaExtractorComponent1 = r7.p(this.this$0.context, this.$videoUri, (MediaExtractor) objectRef37.element).component1();
                            objectRef37.element = mediaExtractorComponent1;
                            objectRef39.element = new qc3(this.this$0.context, exportSessionC.getSrcWidth(), exportSessionC.getSrcHeight(), exportSessionC.getOutWidth(), exportSessionC.getOutHeight(), exportSessionC.getRenderWidth(), exportSessionC.getRenderHeight(), exportSessionC.getRotationDegrees(), exportSessionC.getColorTransfer(), this.$textureWindowState, false, this.this$0.slotForegroundMask, this.this$0.slotBackgroundMask, false, null, false, 0.0f, 0.0f, false, false, false, false, false, null, db7.a(this.$presentationShape), null, null, false, 251651072, null);
                            try {
                                va7 va7Var3 = new va7(this.this$0.tag, 0, 2, null);
                                ((qc3) objectRef39.element).p1(va7Var3);
                                ?? iylVar6 = new iyl(file5, exportSessionC.getOutWidth(), exportSessionC.getOutHeight(), RangesKt.coerceAtLeast(this.$targetFps, 1), exportSessionC.getFormat(), true, null, false, this.$packSourceProfile, 192, null);
                                objectRef40.element = iylVar6;
                                final qc3 qc3Var6 = (qc3) objectRef39.element;
                                if (qc3Var6 != null) {
                                    objectRef16.element = qc3Var6.S(iylVar6.getInputSurface());
                                    ?? CreateDecoderByType = MediaCodec.createDecoderByType(exportSessionC.getMime());
                                    Intrinsics.checkNotNullExpressionValue(CreateDecoderByType, "createDecoderByType(...)");
                                    objectRef38.element = CreateDecoderByType;
                                    objectRef16 = objectRef16;
                                    try {
                                        try {
                                            CreateDecoderByType.configure(exportSessionC.getFormat(), qc3Var6.getDecoderSurface(), null, 0);
                                            CreateDecoderByType.start();
                                            ((MediaExtractor) objectRef37.element).seekTo(exportSessionC.getStartUs(), 0);
                                            ExportFrameDecoder exportFrameDecoder = ExportFrameDecoder.a;
                                            String str4 = this.this$0.tag;
                                            MediaExtractor mediaExtractor7 = (MediaExtractor) objectRef37.element;
                                            long startUs = exportSessionC.getStartUs();
                                            long endUs = exportSessionC.getEndUs();
                                            long frameIntervalUs = exportSessionC.getFrameIntervalUs();
                                            int totalFrames = exportSessionC.getTotalFrames();
                                            NormalMp4Exporter$export$2$frameCount$1 normalMp4Exporter$export$2$frameCount$1 = new NormalMp4Exporter$export$2$frameCount$1(exportSessionC);
                                            jb7 jb7Var3 = this.this$0.exportRun;
                                            Function2<Integer, Continuation<? super Unit>, Object> function2 = this.$onProgress;
                                            final NormalMp4Exporter normalMp4Exporter = this.this$0;
                                            Function1 function1 = new Function1() { // from class: com.heytap.health.video.internal.export.c
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj17) {
                                                    return NormalMp4Exporter$export$2.invokeSuspend$lambda$2(qc3Var6, normalMp4Exporter, (MediaFormat) obj17);
                                                }
                                            };
                                            try {
                                                normalMp4Exporter$export$2$frameCount$3 = new NormalMp4Exporter$export$2$frameCount$3(qc3Var6, null);
                                                normalMp4Exporter$export$2$frameCount$4 = new NormalMp4Exporter$export$2$frameCount$4(va7Var3, iylVar6, exportSessionC, qc3Var6, objectRef16, null);
                                                exportSession = exportSessionC;
                                                try {
                                                    this.L$0 = coroutineScope2;
                                                    this.L$1 = objectRef37;
                                                    this.L$2 = objectRef38;
                                                    this.L$3 = objectRef39;
                                                    this.L$4 = objectRef40;
                                                    this.L$5 = objectRef16;
                                                    this.L$6 = fileB;
                                                    this.L$7 = SpillingKt.nullOutSpilledVariable(exportSession);
                                                    this.L$8 = fileB;
                                                    this.L$9 = file5;
                                                    this.L$10 = SpillingKt.nullOutSpilledVariable(mediaExtractorComponent1);
                                                    this.L$11 = va7Var3;
                                                    this.L$12 = qc3Var6;
                                                    this.L$13 = iylVar6;
                                                    this.L$14 = SpillingKt.nullOutSpilledVariable(CreateDecoderByType);
                                                    this.L$15 = SpillingKt.nullOutSpilledVariable(CreateDecoderByType);
                                                    this.J$0 = jCurrentTimeMillis3;
                                                    this.I$0 = iB;
                                                    this.label = 2;
                                                    coroutineScope = coroutineScope2;
                                                    str2 = str;
                                                    objectRef12 = objectRef38;
                                                    objectRef13 = objectRef39;
                                                    obj2 = coroutine_suspended;
                                                    objectRef11 = objectRef37;
                                                    qc3Var = qc3Var6;
                                                    file3 = fileB;
                                                    objectRef14 = objectRef40;
                                                    objectRef15 = objectRef16;
                                                } catch (Throwable th29) {
                                                    th = th29;
                                                    normalMp4Exporter$export$2 = this;
                                                    objectRef11 = objectRef37;
                                                    objectRef12 = objectRef38;
                                                    file3 = fileB;
                                                    objectRef13 = objectRef39;
                                                    objectRef14 = objectRef40;
                                                    objectRef15 = objectRef16;
                                                }
                                            } catch (Throwable th30) {
                                                th = th30;
                                                normalMp4Exporter$export$2 = this;
                                                objectRef11 = objectRef37;
                                                file4 = null;
                                                objectRef12 = objectRef38;
                                                file3 = fileB;
                                                objectRef13 = objectRef39;
                                                objectRef14 = objectRef40;
                                                objectRef15 = objectRef16;
                                                th = th;
                                                objectRef6 = objectRef11;
                                                objectRef7 = objectRef12;
                                                objectRef8 = objectRef13;
                                                objectRef9 = objectRef14;
                                                objectRef10 = objectRef15;
                                                file2 = file3;
                                                file7 = file4;
                                                i97.c(i97.a, normalMp4Exporter$export$2.this$0.exportRun, file2, null, 4, null);
                                                Result.Companion companion1522222 = Result.INSTANCE;
                                                obj10 = objectRef8.element;
                                                if (obj10 != null) {
                                                }
                                                Result.m4889constructorimpl(Unit.INSTANCE);
                                                iylVar3 = (iyl) objectRef9.element;
                                                if (iylVar3 != null) {
                                                }
                                                Result.m4889constructorimpl(obj9);
                                                qc3Var3 = (qc3) objectRef8.element;
                                                if (qc3Var3 != null) {
                                                }
                                                Result.m4889constructorimpl(obj8);
                                                mediaCodec6 = (MediaCodec) objectRef7.element;
                                                if (mediaCodec6 != null) {
                                                }
                                                Result.m4889constructorimpl(obj7);
                                                mediaCodec5 = (MediaCodec) objectRef7.element;
                                                if (mediaCodec5 != null) {
                                                }
                                                Result.m4889constructorimpl(obj6);
                                                mediaExtractor3 = (MediaExtractor) objectRef6.element;
                                                if (mediaExtractor3 != null) {
                                                }
                                                Result.m4889constructorimpl(obj5);
                                                throw th;
                                            }
                                            try {
                                                Object objB = exportFrameDecoder.b(str4, mediaExtractor7, CreateDecoderByType, startUs, endUs, frameIntervalUs, totalFrames, normalMp4Exporter$export$2$frameCount$1, function2, (2048 & 512) != 0 ? null : function1, (2048 & 1024) != 0 ? null : jb7Var3, (2048 & 2048) != 0, normalMp4Exporter$export$2$frameCount$3, normalMp4Exporter$export$2$frameCount$4, this);
                                                normalMp4Exporter$export$2 = this;
                                                mediaCodec = CreateDecoderByType;
                                                if (objB == obj2) {
                                                    return obj2;
                                                }
                                                mediaExtractor = mediaExtractorComponent1;
                                                obj = objB;
                                                mediaCodec2 = mediaCodec;
                                                file10 = file5;
                                                objectRef23 = objectRef11;
                                                objectRef24 = objectRef12;
                                                objectRef25 = objectRef13;
                                                objectRef9 = objectRef14;
                                                objectRef10 = objectRef15;
                                                file11 = file3;
                                                file12 = file11;
                                                va7Var = va7Var3;
                                                iylVar = iylVar6;
                                                i = iB;
                                                j2 = jCurrentTimeMillis3;
                                                iIntValue = ((Number) obj).intValue();
                                                i97 i97Var22 = i97.a;
                                                MediaCodec mediaCodec112 = mediaCodec2;
                                                i97.e(i97Var22, normalMp4Exporter$export$2.this$0.exportRun, file12, null, 4, null);
                                                jNanoTime = System.nanoTime();
                                                obj4 = obj2;
                                                r1 = 1;
                                                iylVar.a(true);
                                                r1 = Unit.INSTANCE;
                                                va7Var.a("encoderDrain", System.nanoTime() - jNanoTime);
                                                qc3Var.T();
                                                i97.e(i97Var22, normalMp4Exporter$export$2.this$0.exportRun, file12, null, 4, null);
                                                File file222 = file12;
                                                main = Dispatchers.getMain();
                                                iyl iylVar52 = iylVar;
                                                file13 = null;
                                                anonymousClass5 = new AnonymousClass5(normalMp4Exporter$export$2.$onProgress, null);
                                                normalMp4Exporter$export$2.L$0 = coroutineScope;
                                                normalMp4Exporter$export$2.L$1 = objectRef23;
                                                normalMp4Exporter$export$2.L$2 = objectRef24;
                                                normalMp4Exporter$export$2.L$3 = objectRef25;
                                                normalMp4Exporter$export$2.L$4 = objectRef9;
                                                normalMp4Exporter$export$2.L$5 = objectRef10;
                                                normalMp4Exporter$export$2.L$6 = file11;
                                                normalMp4Exporter$export$2.L$7 = SpillingKt.nullOutSpilledVariable(exportSession);
                                                normalMp4Exporter$export$2.L$8 = file222;
                                                normalMp4Exporter$export$2.L$9 = file10;
                                                normalMp4Exporter$export$2.L$10 = SpillingKt.nullOutSpilledVariable(mediaExtractor);
                                                normalMp4Exporter$export$2.L$11 = va7Var;
                                                normalMp4Exporter$export$2.L$12 = SpillingKt.nullOutSpilledVariable(qc3Var);
                                                normalMp4Exporter$export$2.L$13 = SpillingKt.nullOutSpilledVariable(iylVar52);
                                                normalMp4Exporter$export$2.L$14 = SpillingKt.nullOutSpilledVariable(mediaCodec112);
                                                normalMp4Exporter$export$2.L$15 = SpillingKt.nullOutSpilledVariable(mediaCodec);
                                                normalMp4Exporter$export$2.J$0 = j2;
                                                normalMp4Exporter$export$2.I$0 = i;
                                                normalMp4Exporter$export$2.I$1 = iIntValue;
                                                normalMp4Exporter$export$2.label = 3;
                                                if (BuildersKt.withContext(main, anonymousClass5, normalMp4Exporter$export$2) != obj4) {
                                                }
                                            } catch (Throwable th31) {
                                                th = th31;
                                                normalMp4Exporter$export$2 = this;
                                                file4 = null;
                                                th = th;
                                                objectRef6 = objectRef11;
                                                objectRef7 = objectRef12;
                                                objectRef8 = objectRef13;
                                                objectRef9 = objectRef14;
                                                objectRef10 = objectRef15;
                                                file2 = file3;
                                                file7 = file4;
                                                i97.c(i97.a, normalMp4Exporter$export$2.this$0.exportRun, file2, null, 4, null);
                                                Result.Companion companion15222222 = Result.INSTANCE;
                                                obj10 = objectRef8.element;
                                                if (obj10 != null) {
                                                }
                                                Result.m4889constructorimpl(Unit.INSTANCE);
                                                iylVar3 = (iyl) objectRef9.element;
                                                if (iylVar3 != null) {
                                                }
                                                Result.m4889constructorimpl(obj9);
                                                qc3Var3 = (qc3) objectRef8.element;
                                                if (qc3Var3 != null) {
                                                }
                                                Result.m4889constructorimpl(obj8);
                                                mediaCodec6 = (MediaCodec) objectRef7.element;
                                                if (mediaCodec6 != null) {
                                                }
                                                Result.m4889constructorimpl(obj7);
                                                mediaCodec5 = (MediaCodec) objectRef7.element;
                                                if (mediaCodec5 != null) {
                                                }
                                                Result.m4889constructorimpl(obj6);
                                                mediaExtractor3 = (MediaExtractor) objectRef6.element;
                                                if (mediaExtractor3 != null) {
                                                }
                                                Result.m4889constructorimpl(obj5);
                                                throw th;
                                            }
                                        } catch (Throwable th32) {
                                            th = th32;
                                            normalMp4Exporter$export$2 = this;
                                            objectRef11 = objectRef37;
                                            objectRef12 = objectRef38;
                                            file3 = fileB;
                                            objectRef13 = objectRef39;
                                            objectRef14 = objectRef40;
                                            file4 = null;
                                        }
                                    } catch (Throwable th33) {
                                        th = th33;
                                        normalMp4Exporter$export$2 = this;
                                        objectRef11 = objectRef37;
                                        objectRef12 = objectRef38;
                                        file3 = fileB;
                                        objectRef13 = objectRef39;
                                        objectRef14 = objectRef40;
                                        objectRef15 = objectRef16;
                                        file4 = null;
                                        th = th;
                                        objectRef6 = objectRef11;
                                        objectRef7 = objectRef12;
                                        objectRef8 = objectRef13;
                                        objectRef9 = objectRef14;
                                        objectRef10 = objectRef15;
                                        file2 = file3;
                                        file7 = file4;
                                        i97.c(i97.a, normalMp4Exporter$export$2.this$0.exportRun, file2, null, 4, null);
                                        Result.Companion companion152222222 = Result.INSTANCE;
                                        obj10 = objectRef8.element;
                                        if (obj10 != null) {
                                        }
                                        Result.m4889constructorimpl(Unit.INSTANCE);
                                        iylVar3 = (iyl) objectRef9.element;
                                        if (iylVar3 != null) {
                                        }
                                        Result.m4889constructorimpl(obj9);
                                        qc3Var3 = (qc3) objectRef8.element;
                                        if (qc3Var3 != null) {
                                        }
                                        Result.m4889constructorimpl(obj8);
                                        mediaCodec6 = (MediaCodec) objectRef7.element;
                                        if (mediaCodec6 != null) {
                                        }
                                        Result.m4889constructorimpl(obj7);
                                        mediaCodec5 = (MediaCodec) objectRef7.element;
                                        if (mediaCodec5 != null) {
                                        }
                                        Result.m4889constructorimpl(obj6);
                                        mediaExtractor3 = (MediaExtractor) objectRef6.element;
                                        if (mediaExtractor3 != null) {
                                        }
                                        Result.m4889constructorimpl(obj5);
                                        throw th;
                                    }
                                } else {
                                    normalMp4Exporter$export$2 = this;
                                    objectRef11 = objectRef37;
                                    objectRef15 = objectRef16;
                                    objectRef12 = objectRef38;
                                    file3 = fileB;
                                    objectRef13 = objectRef39;
                                    objectRef14 = objectRef40;
                                    file4 = null;
                                    try {
                                        throw new IllegalStateException("pipeline init failed");
                                    } catch (Throwable th34) {
                                        th = th34;
                                    }
                                }
                            } catch (Throwable th35) {
                                th = th35;
                                normalMp4Exporter$export$2 = this;
                                objectRef11 = objectRef37;
                                objectRef15 = objectRef16;
                                objectRef12 = objectRef38;
                                file3 = fileB;
                                file4 = null;
                                objectRef13 = objectRef39;
                                objectRef14 = objectRef40;
                            }
                        } catch (Throwable th36) {
                            th = th36;
                            normalMp4Exporter$export$2 = this;
                            objectRef11 = objectRef37;
                            objectRef15 = objectRef16;
                            objectRef12 = objectRef38;
                            file3 = fileB;
                            objectRef13 = objectRef39;
                            objectRef14 = objectRef40;
                        }
                        th = th;
                        objectRef6 = objectRef11;
                        objectRef7 = objectRef12;
                        objectRef8 = objectRef13;
                        objectRef9 = objectRef14;
                        objectRef10 = objectRef15;
                        file2 = file3;
                        file7 = file4;
                    }
                } catch (Throwable th37) {
                    th = th37;
                    normalMp4Exporter$export$2 = this;
                    objectRef = objectRef37;
                    objectRef2 = objectRef38;
                    file = null;
                    objectRef3 = objectRef39;
                    objectRef4 = objectRef40;
                    objectRef5 = objectRef41;
                }
            } catch (Throwable th38) {
                th = th38;
                normalMp4Exporter$export$2 = this;
                objectRef = objectRef37;
                objectRef2 = objectRef38;
                objectRef3 = objectRef39;
                objectRef4 = objectRef40;
                objectRef5 = objectRef41;
                file = null;
            }
        }
        i97.c(i97.a, normalMp4Exporter$export$2.this$0.exportRun, file2, null, 4, null);
        try {
            Result.Companion companion1522222222 = Result.INSTANCE;
            obj10 = objectRef8.element;
            if (obj10 != null) {
                ((qc3) obj10).M0((EGLSurface) objectRef10.element);
            }
            Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th39) {
            Result.Companion companion17 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th39));
        }
        try {
            iylVar3 = (iyl) objectRef9.element;
            if (iylVar3 != null) {
                iylVar3.d();
                obj9 = Unit.INSTANCE;
            } else {
                obj9 = file7;
            }
            Result.m4889constructorimpl(obj9);
        } catch (Throwable th40) {
            Result.Companion companion18 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th40));
        }
        try {
            qc3Var3 = (qc3) objectRef8.element;
            if (qc3Var3 != null) {
                qc3Var3.L0();
                obj8 = Unit.INSTANCE;
            } else {
                obj8 = file7;
            }
            Result.m4889constructorimpl(obj8);
        } catch (Throwable th41) {
            Result.Companion companion19 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th41));
        }
        try {
            mediaCodec6 = (MediaCodec) objectRef7.element;
            if (mediaCodec6 != null) {
                mediaCodec6.stop();
                obj7 = Unit.INSTANCE;
            } else {
                obj7 = file7;
            }
            Result.m4889constructorimpl(obj7);
        } catch (Throwable th42) {
            Result.Companion companion20 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th42));
        }
        try {
            mediaCodec5 = (MediaCodec) objectRef7.element;
            if (mediaCodec5 != null) {
                mediaCodec5.release();
                obj6 = Unit.INSTANCE;
            } else {
                obj6 = file7;
            }
            Result.m4889constructorimpl(obj6);
        } catch (Throwable th43) {
            Result.Companion companion21 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th43));
        }
        try {
            mediaExtractor3 = (MediaExtractor) objectRef6.element;
            if (mediaExtractor3 != null) {
                mediaExtractor3.release();
                obj5 = Unit.INSTANCE;
            } else {
                obj5 = file7;
            }
            Result.m4889constructorimpl(obj5);
            throw th;
        } catch (Throwable th44) {
            Result.Companion companion22 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th44));
            throw th;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super NormalVideoExportResult> continuation) {
        return ((NormalMp4Exporter$export$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
