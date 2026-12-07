package com.heytap.health.video.internal.export;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.net.Uri;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.health.video.model.ExportImageFormat;
import com.oplus.aiunit.vision.ExportPresentationShape;
import com.oplus.aiunit.vision.ExportSession;
import com.oplus.aiunit.vision.NormalSequenceExportResult;
import com.oplus.aiunit.vision.TextureWindowState;
import com.oplus.aiunit.vision.db7;
import com.oplus.aiunit.vision.ha7;
import com.oplus.aiunit.vision.i97;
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
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/oplus/aiunit/vision/gwc;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/oplus/aiunit/vision/gwc;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.video.internal.export.NormalPngExporter$export$2", f = "NormalPngExporter.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {86, 124, FitnessProto$FitnessCmdId.CMD_MCU_SPO2_ALL_DAY_MONITOR_VALUE}, m = "invokeSuspend", n = {"$this$withSession", "extractor", "codec", "pipeline", "outputRoot", "writePool", "session", "outputRootResolved", "framesDir", "outputRoot", "t0", "trackIndex", "$this$withSession", "extractor", "codec", "pipeline", "outputRoot", "writePool", "session", "outputRootResolved", "framesDir", "outputRoot", "decodeExtractor", "timing", "localPipeline", "localCodec", "t0", "trackIndex", "$this$withSession", "extractor", "codec", "pipeline", "outputRoot", "writePool", "session", "outputRootResolved", "framesDir", "outputRoot", "decodeExtractor", "timing", "localPipeline", "localCodec", "t0", "trackIndex", "frameCount"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "J$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "J$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "J$0", "I$0", "I$1"})
@SourceDebugExtension({"SMAP\nNormalPngExporter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NormalPngExporter.kt\ncom/heytap/health/video/internal/export/NormalPngExporter$export$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ExportPhaseTiming.kt\ncom/heytap/health/video/internal/export/ExportPhaseTiming\n*L\n1#1,204:1\n1#2:205\n20#3,6:206\n*S KotlinDebug\n*F\n+ 1 NormalPngExporter.kt\ncom/heytap/health/video/internal/export/NormalPngExporter$export$2\n*L\n182#1:206,6\n*E\n"})
/* loaded from: classes10.dex */
public final class NormalPngExporter$export$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super NormalSequenceExportResult>, Object> {
    final /* synthetic */ Long $endMs;
    final /* synthetic */ Integer $exportHeight;
    final /* synthetic */ Integer $exportWidth;
    final /* synthetic */ ExportImageFormat $imageFormat;
    final /* synthetic */ int $maxImageBytes;
    final /* synthetic */ Function2<Integer, Continuation<? super Unit>, Object> $onProgress;
    final /* synthetic */ sa7.b.a $outputSpec;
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
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    final /* synthetic */ NormalPngExporter this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.video.internal.export.NormalPngExporter$export$2$3", f = "NormalPngExporter.kt", i = {}, l = {86}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.video.internal.export.NormalPngExporter$export$2$3, reason: invalid class name */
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
    @DebugMetadata(c = "com.heytap.health.video.internal.export.NormalPngExporter$export$2$6", f = "NormalPngExporter.kt", i = {}, l = {FitnessProto$FitnessCmdId.CMD_MCU_SPO2_ALL_DAY_MONITOR_VALUE}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.video.internal.export.NormalPngExporter$export$2$6, reason: invalid class name */
    public static final class AnonymousClass6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<Integer, Continuation<? super Unit>, Object> $onProgress;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass6(Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
            this.$onProgress = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass6(this.$onProgress, continuation);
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
            return ((AnonymousClass6) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public NormalPngExporter$export$2(NormalPngExporter normalPngExporter, int i, long j, Long l, Integer num, Integer num2, sa7.b.a aVar, Uri uri, TextureWindowState textureWindowState, ExportPresentationShape exportPresentationShape, Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, ExportImageFormat exportImageFormat, int i2, Continuation<? super NormalPngExporter$export$2> continuation) {
        super(2, continuation);
        this.this$0 = normalPngExporter;
        this.$targetFps = i;
        this.$startMs = j;
        this.$endMs = l;
        this.$exportWidth = num;
        this.$exportHeight = num2;
        this.$videoUri = uri;
        this.$textureWindowState = textureWindowState;
        this.$presentationShape = exportPresentationShape;
        this.$onProgress = function2;
        this.$imageFormat = exportImageFormat;
        this.$maxImageBytes = i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invokeSuspend$lambda$0(NormalPngExporter normalPngExporter) {
        return normalPngExporter.exportRun.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$4(qc3 qc3Var, NormalPngExporter normalPngExporter, MediaFormat mediaFormat) {
        mb7 mb7Var = mb7.a;
        int iF = mb7Var.f(mediaFormat);
        int iG = mb7Var.g(mediaFormat);
        qc3Var.n1(mediaFormat);
        String str = normalPngExporter.tag;
        j97 j97Var = j97.a;
        tho.a(str, "normal image output color: standard=" + j97Var.a(iF) + "(" + iF + "), rawTransfer=" + j97Var.b(iG) + "(" + iG + "), effectiveTransfer=" + j97Var.b(j97Var.i(iF, iG)) + "(" + j97Var.i(iF, iG) + ")");
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        NormalPngExporter$export$2 normalPngExporter$export$2 = new NormalPngExporter$export$2(this.this$0, this.$targetFps, this.$startMs, this.$endMs, this.$exportWidth, this.$exportHeight, null, this.$videoUri, this.$textureWindowState, this.$presentationShape, this.$onProgress, this.$imageFormat, this.$maxImageBytes, continuation);
        normalPngExporter$export$2.L$0 = obj;
        return normalPngExporter$export$2;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:131:0x05cd  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x060c  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x063c A[Catch: all -> 0x0642, TryCatch #18 {all -> 0x0642, blocks: (B:141:0x0634, B:143:0x063c, B:147:0x0645), top: B:307:0x0634 }] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0644  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0658 A[Catch: all -> 0x065e, TryCatch #36 {all -> 0x065e, blocks: (B:150:0x0652, B:152:0x0658, B:156:0x0661), top: B:343:0x0652 }] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0660  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0674 A[Catch: all -> 0x067a, TryCatch #12 {all -> 0x067a, blocks: (B:159:0x066e, B:161:0x0674, B:165:0x067d), top: B:295:0x066e }] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x067c  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0690 A[Catch: all -> 0x0696, TryCatch #33 {all -> 0x0696, blocks: (B:168:0x068a, B:170:0x0690, B:174:0x0699), top: B:337:0x068a }] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0698  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x07a6  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x07d6 A[Catch: all -> 0x07dc, TryCatch #35 {all -> 0x07dc, blocks: (B:235:0x07ce, B:237:0x07d6, B:241:0x07e0), top: B:341:0x07ce }] */
    /* JADX WARN: Removed duplicated region for block: B:240:0x07de  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x07f3 A[Catch: all -> 0x07f9, TryCatch #11 {all -> 0x07f9, blocks: (B:244:0x07ed, B:246:0x07f3, B:250:0x07fd), top: B:293:0x07ed }] */
    /* JADX WARN: Removed duplicated region for block: B:249:0x07fb  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0810 A[Catch: all -> 0x0816, TryCatch #32 {all -> 0x0816, blocks: (B:253:0x080a, B:255:0x0810, B:259:0x081a), top: B:335:0x080a }] */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0818  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x082d A[Catch: all -> 0x0833, TryCatch #10 {all -> 0x0833, blocks: (B:262:0x0827, B:264:0x082d, B:268:0x0837), top: B:291:0x0827 }] */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0835  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x061a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:305:0x07b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:323:0x02c3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:345:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x02e5 A[Catch: all -> 0x02eb, TryCatch #6 {all -> 0x02eb, blocks: (B:57:0x02dd, B:59:0x02e5, B:63:0x02ee), top: B:284:0x02dd }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0301 A[Catch: all -> 0x0307, TryCatch #20 {all -> 0x0307, blocks: (B:66:0x02fb, B:68:0x0301, B:72:0x030a), top: B:311:0x02fb }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x031d A[Catch: all -> 0x0323, TryCatch #1 {all -> 0x0323, blocks: (B:75:0x0317, B:77:0x031d, B:81:0x0326), top: B:274:0x0317 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0339 A[Catch: all -> 0x033f, TryCatch #16 {all -> 0x033f, blocks: (B:84:0x0333, B:86:0x0339, B:90:0x0342), top: B:303:0x0333 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0341  */
    /* JADX WARN: Type inference failed for: r0v25, types: [T, android.media.MediaExtractor, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v31, types: [T, android.media.MediaCodec] */
    /* JADX WARN: Type inference failed for: r14v0, types: [T, android.media.MediaExtractor] */
    /* JADX WARN: Type inference failed for: r31v2, types: [T, com.oplus.aiunit.vision.qc3] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        NormalPngExporter$export$2 normalPngExporter$export$2;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        Ref.ObjectRef objectRef3;
        ha7 ha7Var;
        File file;
        Throwable th;
        File file2;
        Ref.ObjectRef objectRef4;
        Ref.ObjectRef objectRef5;
        Ref.ObjectRef objectRef6;
        ha7 ha7Var2;
        Ref.ObjectRef objectRef7;
        Ref.ObjectRef objectRef8;
        Ref.ObjectRef objectRef9;
        ha7 ha7Var3;
        File file3;
        File file4;
        ha7 ha7Var4;
        ha7 ha7Var5;
        String str;
        ha7 ha7Var6;
        long j;
        File file5;
        File file6;
        File file7;
        CoroutineScope coroutineScope;
        Object obj2;
        MediaCodec mediaCodec;
        ha7 ha7Var7;
        File file8;
        ExportSession exportSession;
        MediaExtractor mediaExtractor;
        qc3 qc3Var;
        va7 va7Var;
        Ref.ObjectRef objectRef10;
        Ref.ObjectRef objectRef11;
        Ref.ObjectRef objectRef12;
        ha7 ha7Var8;
        int i;
        long j2;
        File file9;
        File file10;
        File file11;
        Object objM4889constructorimpl;
        MediaExtractor mediaExtractor2;
        Unit unit;
        MediaCodec mediaCodec2;
        Unit unit2;
        MediaCodec mediaCodec3;
        Unit unit3;
        qc3 qc3Var2;
        Unit unit4;
        File file12;
        int iIntValue;
        long jNanoTime;
        File file13;
        Object obj3;
        MainCoroutineDispatcher main;
        AnonymousClass6 anonymousClass6;
        int i2;
        va7 va7Var2;
        Object objM4889constructorimpl2;
        MediaExtractor mediaExtractor3;
        Object obj4;
        MediaCodec mediaCodec4;
        Object obj5;
        MediaCodec mediaCodec5;
        Object obj6;
        qc3 qc3Var3;
        Object obj7;
        Object objM4889constructorimpl3;
        MediaExtractor mediaExtractor4;
        Object obj8;
        MediaCodec mediaCodec6;
        Object obj9;
        MediaCodec mediaCodec7;
        Object obj10;
        qc3 qc3Var4;
        Object obj11;
        CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef objectRef13 = new Ref.ObjectRef();
            Ref.ObjectRef objectRef14 = new Ref.ObjectRef();
            Ref.ObjectRef objectRef15 = new Ref.ObjectRef();
            final NormalPngExporter normalPngExporter = this.this$0;
            ha7 ha7Var9 = new ha7(0, 0, new Function0() { // from class: com.heytap.health.video.internal.export.d
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(NormalPngExporter$export$2.invokeSuspend$lambda$0(normalPngExporter));
                }
            }, 3, null);
            try {
                this.this$0.exportRun.a();
                long jCurrentTimeMillis = System.currentTimeMillis();
                ?? mediaExtractor5 = new MediaExtractor();
                try {
                    mediaExtractor5.setDataSource(this.this$0.context, this.$videoUri, null);
                    objectRef13.element = mediaExtractor5;
                    mb7 mb7Var = mb7.a;
                    int iB = mb7Var.B(mediaExtractor5);
                    if (iB >= 0) {
                        ((MediaExtractor) objectRef13.element).selectTrack(iB);
                        ExportSession exportSessionC = mb7.c(mb7Var, (MediaExtractor) objectRef13.element, iB, this.$targetFps, this.$startMs, this.$endMs, this.$exportWidth, this.$exportHeight, ExportMode.NORMAL, 0, false, false, 1792, null);
                        try {
                            Pair<File, File> pairC = ra7.a.c(null);
                            File fileComponent1 = pairC.component1();
                            File fileComponent2 = pairC.component2();
                            ExportSession exportSession2 = exportSessionC;
                            try {
                                String str2 = this.this$0.tag;
                                j97 j97Var = j97.a;
                                str = "exportNormalToPngSequence cost: ";
                                String strA = j97Var.a(exportSession2.getColorStandard());
                                int colorStandard = exportSession2.getColorStandard();
                                String strB = j97Var.b(exportSession2.getRawColorTransfer());
                                int rawColorTransfer = exportSession2.getRawColorTransfer();
                                String strB2 = j97Var.b(exportSession2.getColorTransfer());
                                int colorTransfer = exportSession2.getColorTransfer();
                                StringBuilder sb = new StringBuilder();
                                ha7 ha7Var10 = ha7Var9;
                                try {
                                    sb.append("normal image input color: standard=");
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
                                    tho.a(str2, sb.toString());
                                    if (exportSession2.getEndUs() <= exportSession2.getStartUs()) {
                                        try {
                                            MainCoroutineDispatcher main2 = Dispatchers.getMain();
                                            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$onProgress, null);
                                            this.L$0 = coroutineScope2;
                                            this.L$1 = objectRef13;
                                            this.L$2 = objectRef14;
                                            this.L$3 = objectRef15;
                                            this.L$4 = fileComponent1;
                                            ha7Var6 = ha7Var10;
                                            try {
                                                this.L$5 = ha7Var6;
                                                this.L$6 = SpillingKt.nullOutSpilledVariable(exportSession2);
                                                this.L$7 = SpillingKt.nullOutSpilledVariable(fileComponent1);
                                                this.L$8 = fileComponent2;
                                                this.L$9 = fileComponent1;
                                                this.J$0 = jCurrentTimeMillis;
                                                this.I$0 = iB;
                                                this.label = 1;
                                                if (BuildersKt.withContext(main2, anonymousClass3, this) == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                                objectRef4 = objectRef13;
                                                objectRef5 = objectRef14;
                                                j = jCurrentTimeMillis;
                                                ha7Var2 = ha7Var6;
                                                file5 = fileComponent2;
                                                file6 = fileComponent1;
                                                file7 = file6;
                                                objectRef6 = objectRef15;
                                                tho.a(this.this$0.tag, str + (System.currentTimeMillis() - j) + "ms, frames=0 (empty range)");
                                                NormalSequenceExportResult normalSequenceExportResult = new NormalSequenceExportResult(file6, file5, 0);
                                                if (this.this$0.exportRun.b()) {
                                                }
                                                Result.Companion companion = Result.INSTANCE;
                                                qc3Var2 = (qc3) objectRef6.element;
                                                if (qc3Var2 == null) {
                                                }
                                                Result.m4889constructorimpl(unit4);
                                                mediaCodec3 = (MediaCodec) objectRef5.element;
                                                if (mediaCodec3 == null) {
                                                }
                                                Result.m4889constructorimpl(unit3);
                                                mediaCodec2 = (MediaCodec) objectRef5.element;
                                                if (mediaCodec2 == null) {
                                                }
                                                Result.m4889constructorimpl(unit2);
                                                mediaExtractor2 = (MediaExtractor) objectRef4.element;
                                                if (mediaExtractor2 == null) {
                                                }
                                                Result.m4889constructorimpl(unit);
                                                return normalSequenceExportResult;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                normalPngExporter$export$2 = this;
                                                objectRef4 = objectRef13;
                                                objectRef5 = objectRef14;
                                                ha7Var2 = ha7Var6;
                                                file = null;
                                                th = th;
                                                objectRef6 = objectRef15;
                                                file2 = fileComponent1;
                                                if (normalPngExporter$export$2.this$0.exportRun.b()) {
                                                }
                                                Result.Companion companion2 = Result.INSTANCE;
                                                qc3Var3 = (qc3) objectRef6.element;
                                                if (qc3Var3 != null) {
                                                }
                                                Result.m4889constructorimpl(obj7);
                                                mediaCodec5 = (MediaCodec) objectRef5.element;
                                                if (mediaCodec5 != null) {
                                                }
                                                Result.m4889constructorimpl(obj6);
                                                mediaCodec4 = (MediaCodec) objectRef5.element;
                                                if (mediaCodec4 != null) {
                                                }
                                                Result.m4889constructorimpl(obj5);
                                                mediaExtractor3 = (MediaExtractor) objectRef4.element;
                                                if (mediaExtractor3 != null) {
                                                }
                                                Result.m4889constructorimpl(obj4);
                                                throw th;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            ha7Var6 = ha7Var10;
                                        }
                                    } else {
                                        ha7Var9 = ha7Var10;
                                        MediaExtractor mediaExtractorComponent1 = mb7Var.p(this.this$0.context, this.$videoUri, (MediaExtractor) objectRef13.element).component1();
                                        objectRef13.element = mediaExtractorComponent1;
                                        Context context = this.this$0.context;
                                        int srcWidth = exportSession2.getSrcWidth();
                                        int srcHeight = exportSession2.getSrcHeight();
                                        int outWidth = exportSession2.getOutWidth();
                                        objectRef15.element = new qc3(context, srcWidth, srcHeight, outWidth, exportSession2.getOutHeight(), exportSession2.getRenderWidth(), exportSession2.getRenderHeight(), exportSession2.getRotationDegrees(), exportSession2.getColorTransfer(), this.$textureWindowState, false, this.this$0.slotForegroundMask, this.this$0.slotBackgroundMask, false, null, false, 0.0f, 0.0f, false, false, false, false, false, null, db7.a(this.$presentationShape), null, null, false, 251651072, null);
                                        try {
                                            va7 va7Var3 = new va7(this.this$0.tag, 0, 2, null);
                                            ((qc3) objectRef15.element).p1(va7Var3);
                                            ?? CreateDecoderByType = MediaCodec.createDecoderByType(exportSession2.getMime());
                                            File file14 = null;
                                            try {
                                                CreateDecoderByType.configure(exportSession2.getFormat(), ((qc3) objectRef15.element).getDecoderSurface(), null, 0);
                                                CreateDecoderByType.start();
                                                objectRef14.element = CreateDecoderByType;
                                                normalPngExporter$export$2 = null;
                                                ((MediaExtractor) objectRef13.element).seekTo(exportSession2.getStartUs(), 0);
                                                final qc3 qc3Var5 = (qc3) objectRef15.element;
                                                try {
                                                    if (qc3Var5 == null) {
                                                        throw new IllegalStateException("pipeline init failed");
                                                    }
                                                    MediaCodec mediaCodec8 = (MediaCodec) objectRef14.element;
                                                    if (mediaCodec8 == null) {
                                                        throw new IllegalStateException("codec init failed");
                                                    }
                                                    ExportFrameDecoder exportFrameDecoder = ExportFrameDecoder.a;
                                                    String str3 = this.this$0.tag;
                                                    MediaExtractor mediaExtractor6 = (MediaExtractor) objectRef13.element;
                                                    long startUs = exportSession2.getStartUs();
                                                    long endUs = exportSession2.getEndUs();
                                                    long frameIntervalUs = exportSession2.getFrameIntervalUs();
                                                    int totalFrames = exportSession2.getTotalFrames();
                                                    NormalPngExporter$export$2$frameCount$1 normalPngExporter$export$2$frameCount$1 = new NormalPngExporter$export$2$frameCount$1(exportSession2);
                                                    jb7 jb7Var = this.this$0.exportRun;
                                                    Function2<Integer, Continuation<? super Unit>, Object> function2 = this.$onProgress;
                                                    final NormalPngExporter normalPngExporter2 = this.this$0;
                                                    Function1 function1 = new Function1() { // from class: com.heytap.health.video.internal.export.e
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj12) {
                                                            return NormalPngExporter$export$2.invokeSuspend$lambda$4(qc3Var5, normalPngExporter2, (MediaFormat) obj12);
                                                        }
                                                    };
                                                    file14 = null;
                                                    NormalPngExporter$export$2$frameCount$3 normalPngExporter$export$2$frameCount$3 = new NormalPngExporter$export$2$frameCount$3(qc3Var5, null);
                                                    ha7Var10 = ha7Var9;
                                                    NormalPngExporter$export$2$frameCount$4 normalPngExporter$export$2$frameCount$4 = new NormalPngExporter$export$2$frameCount$4(this.this$0, va7Var3, qc3Var5, null, this.$imageFormat, ha7Var10, fileComponent2, this.$maxImageBytes, null);
                                                    try {
                                                        this.L$0 = coroutineScope2;
                                                        this.L$1 = objectRef13;
                                                        this.L$2 = objectRef14;
                                                        this.L$3 = objectRef15;
                                                        this.L$4 = fileComponent1;
                                                        this.L$5 = ha7Var10;
                                                        this.L$6 = SpillingKt.nullOutSpilledVariable(exportSession2);
                                                        this.L$7 = SpillingKt.nullOutSpilledVariable(fileComponent1);
                                                        this.L$8 = fileComponent2;
                                                        this.L$9 = fileComponent1;
                                                        this.L$10 = SpillingKt.nullOutSpilledVariable(mediaExtractorComponent1);
                                                        this.L$11 = va7Var3;
                                                        this.L$12 = SpillingKt.nullOutSpilledVariable(qc3Var5);
                                                        this.L$13 = SpillingKt.nullOutSpilledVariable(mediaCodec8);
                                                        this.J$0 = jCurrentTimeMillis;
                                                        this.I$0 = iB;
                                                        this.label = 2;
                                                        objectRef7 = objectRef13;
                                                        objectRef8 = objectRef14;
                                                        objectRef9 = objectRef15;
                                                        coroutineScope = coroutineScope2;
                                                        obj2 = coroutine_suspended;
                                                        mediaCodec = mediaCodec8;
                                                        ha7Var7 = ha7Var10;
                                                        file8 = fileComponent1;
                                                        exportSession = exportSession2;
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        normalPngExporter$export$2 = this;
                                                        objectRef7 = objectRef13;
                                                        objectRef8 = objectRef14;
                                                        ha7Var3 = ha7Var10;
                                                        objectRef9 = objectRef15;
                                                        file3 = fileComponent1;
                                                        ha7Var5 = ha7Var3;
                                                        file = null;
                                                        ha7Var4 = ha7Var5;
                                                        file4 = file3;
                                                        th = th;
                                                        objectRef4 = objectRef7;
                                                        objectRef5 = objectRef8;
                                                        objectRef6 = objectRef9;
                                                        ha7Var2 = ha7Var4;
                                                        file2 = file4;
                                                        if (normalPngExporter$export$2.this$0.exportRun.b()) {
                                                        }
                                                        Result.Companion companion22 = Result.INSTANCE;
                                                        qc3Var3 = (qc3) objectRef6.element;
                                                        if (qc3Var3 != null) {
                                                        }
                                                        Result.m4889constructorimpl(obj7);
                                                        mediaCodec5 = (MediaCodec) objectRef5.element;
                                                        if (mediaCodec5 != null) {
                                                        }
                                                        Result.m4889constructorimpl(obj6);
                                                        mediaCodec4 = (MediaCodec) objectRef5.element;
                                                        if (mediaCodec4 != null) {
                                                        }
                                                        Result.m4889constructorimpl(obj5);
                                                        mediaExtractor3 = (MediaExtractor) objectRef4.element;
                                                        if (mediaExtractor3 != null) {
                                                        }
                                                        Result.m4889constructorimpl(obj4);
                                                        throw th;
                                                    }
                                                    try {
                                                        Object objB = exportFrameDecoder.b(str3, mediaExtractor6, mediaCodec, startUs, endUs, frameIntervalUs, totalFrames, normalPngExporter$export$2$frameCount$1, function2, (2048 & 512) != 0 ? null : function1, (2048 & 1024) != 0 ? null : jb7Var, (2048 & 2048) != 0, normalPngExporter$export$2$frameCount$3, normalPngExporter$export$2$frameCount$4, this);
                                                        normalPngExporter$export$2 = this;
                                                        if (objB == obj2) {
                                                            return obj2;
                                                        }
                                                        mediaExtractor = mediaExtractorComponent1;
                                                        obj = objB;
                                                        qc3Var = qc3Var5;
                                                        va7Var = va7Var3;
                                                        objectRef10 = objectRef7;
                                                        objectRef11 = objectRef8;
                                                        objectRef12 = objectRef9;
                                                        ha7Var8 = ha7Var7;
                                                        i = iB;
                                                        j2 = jCurrentTimeMillis;
                                                        file9 = file8;
                                                        file10 = file9;
                                                        file11 = fileComponent2;
                                                        file12 = file8;
                                                        iIntValue = ((Number) obj).intValue();
                                                        MediaCodec mediaCodec9 = mediaCodec;
                                                        i97 i97Var = i97.a;
                                                        qc3 qc3Var6 = qc3Var;
                                                        i97Var.d(normalPngExporter$export$2.this$0.exportRun, file9, ha7Var8);
                                                        jNanoTime = System.nanoTime();
                                                        ha7Var8.f();
                                                        Unit unit5 = Unit.INSTANCE;
                                                        obj3 = obj2;
                                                        va7Var.a("awaitWrites", System.nanoTime() - jNanoTime);
                                                        i97Var.d(normalPngExporter$export$2.this$0.exportRun, file9, ha7Var8);
                                                        main = Dispatchers.getMain();
                                                        file13 = null;
                                                        anonymousClass6 = new AnonymousClass6(normalPngExporter$export$2.$onProgress, null);
                                                        normalPngExporter$export$2.L$0 = coroutineScope;
                                                        normalPngExporter$export$2.L$1 = objectRef10;
                                                        normalPngExporter$export$2.L$2 = objectRef11;
                                                        normalPngExporter$export$2.L$3 = objectRef12;
                                                        normalPngExporter$export$2.L$4 = file10;
                                                        normalPngExporter$export$2.L$5 = ha7Var8;
                                                        normalPngExporter$export$2.L$6 = SpillingKt.nullOutSpilledVariable(exportSession);
                                                        normalPngExporter$export$2.L$7 = SpillingKt.nullOutSpilledVariable(file12);
                                                        normalPngExporter$export$2.L$8 = file11;
                                                        normalPngExporter$export$2.L$9 = file9;
                                                        normalPngExporter$export$2.L$10 = SpillingKt.nullOutSpilledVariable(mediaExtractor);
                                                        normalPngExporter$export$2.L$11 = va7Var;
                                                        normalPngExporter$export$2.L$12 = SpillingKt.nullOutSpilledVariable(qc3Var6);
                                                        normalPngExporter$export$2.L$13 = SpillingKt.nullOutSpilledVariable(mediaCodec9);
                                                        normalPngExporter$export$2.J$0 = j2;
                                                        normalPngExporter$export$2.I$0 = i;
                                                        normalPngExporter$export$2.I$1 = iIntValue;
                                                        normalPngExporter$export$2.label = 3;
                                                        if (BuildersKt.withContext(main, anonymousClass6, normalPngExporter$export$2) != obj3) {
                                                        }
                                                    } catch (Throwable th5) {
                                                        th = th5;
                                                        normalPngExporter$export$2 = this;
                                                        ha7Var5 = ha7Var7;
                                                        file3 = file8;
                                                        file = null;
                                                        ha7Var4 = ha7Var5;
                                                        file4 = file3;
                                                        th = th;
                                                        objectRef4 = objectRef7;
                                                        objectRef5 = objectRef8;
                                                        objectRef6 = objectRef9;
                                                        ha7Var2 = ha7Var4;
                                                        file2 = file4;
                                                        if (normalPngExporter$export$2.this$0.exportRun.b()) {
                                                        }
                                                        Result.Companion companion222 = Result.INSTANCE;
                                                        qc3Var3 = (qc3) objectRef6.element;
                                                        if (qc3Var3 != null) {
                                                        }
                                                        Result.m4889constructorimpl(obj7);
                                                        mediaCodec5 = (MediaCodec) objectRef5.element;
                                                        if (mediaCodec5 != null) {
                                                        }
                                                        Result.m4889constructorimpl(obj6);
                                                        mediaCodec4 = (MediaCodec) objectRef5.element;
                                                        if (mediaCodec4 != null) {
                                                        }
                                                        Result.m4889constructorimpl(obj5);
                                                        mediaExtractor3 = (MediaExtractor) objectRef4.element;
                                                        if (mediaExtractor3 != null) {
                                                        }
                                                        Result.m4889constructorimpl(obj4);
                                                        throw th;
                                                    }
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                    ha7Var4 = exportSession2;
                                                    file4 = outWidth;
                                                    th = th;
                                                    objectRef4 = objectRef7;
                                                    objectRef5 = objectRef8;
                                                    objectRef6 = objectRef9;
                                                    ha7Var2 = ha7Var4;
                                                    file2 = file4;
                                                    if (normalPngExporter$export$2.this$0.exportRun.b()) {
                                                    }
                                                    Result.Companion companion2222 = Result.INSTANCE;
                                                    qc3Var3 = (qc3) objectRef6.element;
                                                    if (qc3Var3 != null) {
                                                    }
                                                    Result.m4889constructorimpl(obj7);
                                                    mediaCodec5 = (MediaCodec) objectRef5.element;
                                                    if (mediaCodec5 != null) {
                                                    }
                                                    Result.m4889constructorimpl(obj6);
                                                    mediaCodec4 = (MediaCodec) objectRef5.element;
                                                    if (mediaCodec4 != null) {
                                                    }
                                                    Result.m4889constructorimpl(obj5);
                                                    mediaExtractor3 = (MediaExtractor) objectRef4.element;
                                                    if (mediaExtractor3 != null) {
                                                    }
                                                    Result.m4889constructorimpl(obj4);
                                                    throw th;
                                                }
                                            } catch (Throwable th7) {
                                                th = th7;
                                                normalPngExporter$export$2 = this;
                                                objectRef7 = objectRef13;
                                                objectRef8 = objectRef14;
                                                file = file14;
                                                objectRef9 = objectRef15;
                                                ha7Var4 = ha7Var9;
                                                file4 = fileComponent1;
                                            }
                                        } catch (Throwable th8) {
                                            th = th8;
                                            file = null;
                                            objectRef7 = objectRef13;
                                            objectRef8 = objectRef14;
                                            objectRef9 = objectRef15;
                                            ha7Var4 = ha7Var9;
                                            file4 = fileComponent1;
                                            normalPngExporter$export$2 = this;
                                        }
                                    }
                                } catch (Throwable th9) {
                                    th = th9;
                                    normalPngExporter$export$2 = this;
                                    objectRef7 = objectRef13;
                                    objectRef8 = objectRef14;
                                    objectRef9 = objectRef15;
                                    file3 = fileComponent1;
                                    ha7Var5 = ha7Var10;
                                }
                            } catch (Throwable th10) {
                                th = th10;
                                normalPngExporter$export$2 = this;
                                objectRef7 = objectRef13;
                                objectRef8 = objectRef14;
                                objectRef9 = objectRef15;
                                ha7Var3 = ha7Var9;
                            }
                        } catch (Throwable th11) {
                            th = th11;
                            normalPngExporter$export$2 = this;
                            objectRef = objectRef13;
                            objectRef2 = objectRef14;
                            objectRef3 = objectRef15;
                            ha7Var = ha7Var9;
                            file = null;
                        }
                    } else {
                        normalPngExporter$export$2 = this;
                        objectRef = objectRef13;
                        objectRef2 = objectRef14;
                        objectRef3 = objectRef15;
                        ha7Var = ha7Var9;
                        file = null;
                        try {
                            throw new IllegalArgumentException("未找到视频轨道");
                        } catch (Throwable th12) {
                            th = th12;
                        }
                    }
                } catch (Throwable th13) {
                    th = th13;
                    normalPngExporter$export$2 = this;
                    objectRef = objectRef13;
                    objectRef2 = objectRef14;
                    file = null;
                    objectRef3 = objectRef15;
                    ha7Var = ha7Var9;
                }
            } catch (Throwable th14) {
                th = th14;
                normalPngExporter$export$2 = this;
                objectRef = objectRef13;
                objectRef2 = objectRef14;
                objectRef3 = objectRef15;
                ha7Var = ha7Var9;
                file = null;
            }
            th = th;
            file2 = file;
            objectRef4 = objectRef;
            objectRef5 = objectRef2;
            objectRef6 = objectRef3;
            ha7Var2 = ha7Var;
        } else if (i3 != 1) {
            if (i3 == 2) {
                int i4 = this.I$0;
                j2 = this.J$0;
                MediaCodec mediaCodec10 = (MediaCodec) this.L$13;
                qc3Var = (qc3) this.L$12;
                va7Var = (va7) this.L$11;
                MediaExtractor mediaExtractor7 = (MediaExtractor) this.L$10;
                File file15 = (File) this.L$9;
                file11 = (File) this.L$8;
                File file16 = (File) this.L$7;
                ExportSession exportSession3 = (ExportSession) this.L$6;
                ha7Var8 = (ha7) this.L$5;
                File file17 = (File) this.L$4;
                Ref.ObjectRef objectRef16 = (Ref.ObjectRef) this.L$3;
                Ref.ObjectRef objectRef17 = (Ref.ObjectRef) this.L$2;
                Ref.ObjectRef objectRef18 = (Ref.ObjectRef) this.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                    normalPngExporter$export$2 = this;
                    obj2 = coroutine_suspended;
                    coroutineScope = coroutineScope2;
                    str = "exportNormalToPngSequence cost: ";
                    exportSession = exportSession3;
                    mediaExtractor = mediaExtractor7;
                    file9 = file15;
                    file12 = file16;
                    file10 = file17;
                    objectRef12 = objectRef16;
                    objectRef11 = objectRef17;
                    objectRef10 = objectRef18;
                    mediaCodec = mediaCodec10;
                    i = i4;
                    try {
                        iIntValue = ((Number) obj).intValue();
                        MediaCodec mediaCodec92 = mediaCodec;
                        i97 i97Var2 = i97.a;
                        qc3 qc3Var62 = qc3Var;
                        i97Var2.d(normalPngExporter$export$2.this$0.exportRun, file9, ha7Var8);
                        jNanoTime = System.nanoTime();
                        try {
                            ha7Var8.f();
                            Unit unit52 = Unit.INSTANCE;
                            try {
                                obj3 = obj2;
                                va7Var.a("awaitWrites", System.nanoTime() - jNanoTime);
                                i97Var2.d(normalPngExporter$export$2.this$0.exportRun, file9, ha7Var8);
                                main = Dispatchers.getMain();
                                file13 = null;
                                try {
                                    anonymousClass6 = new AnonymousClass6(normalPngExporter$export$2.$onProgress, null);
                                    normalPngExporter$export$2.L$0 = coroutineScope;
                                    normalPngExporter$export$2.L$1 = objectRef10;
                                    normalPngExporter$export$2.L$2 = objectRef11;
                                    normalPngExporter$export$2.L$3 = objectRef12;
                                    normalPngExporter$export$2.L$4 = file10;
                                    normalPngExporter$export$2.L$5 = ha7Var8;
                                    normalPngExporter$export$2.L$6 = SpillingKt.nullOutSpilledVariable(exportSession);
                                    normalPngExporter$export$2.L$7 = SpillingKt.nullOutSpilledVariable(file12);
                                    normalPngExporter$export$2.L$8 = file11;
                                    normalPngExporter$export$2.L$9 = file9;
                                    normalPngExporter$export$2.L$10 = SpillingKt.nullOutSpilledVariable(mediaExtractor);
                                    normalPngExporter$export$2.L$11 = va7Var;
                                    normalPngExporter$export$2.L$12 = SpillingKt.nullOutSpilledVariable(qc3Var62);
                                    normalPngExporter$export$2.L$13 = SpillingKt.nullOutSpilledVariable(mediaCodec92);
                                    normalPngExporter$export$2.J$0 = j2;
                                    normalPngExporter$export$2.I$0 = i;
                                    normalPngExporter$export$2.I$1 = iIntValue;
                                    normalPngExporter$export$2.label = 3;
                                    if (BuildersKt.withContext(main, anonymousClass6, normalPngExporter$export$2) != obj3) {
                                        return obj3;
                                    }
                                    i2 = iIntValue;
                                    va7Var2 = va7Var;
                                    objectRef6 = objectRef12;
                                    objectRef4 = objectRef10;
                                    long jCurrentTimeMillis2 = System.currentTimeMillis() - j2;
                                    va7Var2.c(jCurrentTimeMillis2, i2);
                                    tho.a(normalPngExporter$export$2.this$0.tag, str + jCurrentTimeMillis2 + "ms, frames=" + i2);
                                    NormalSequenceExportResult normalSequenceExportResult2 = new NormalSequenceExportResult(file9, file11, i2);
                                    if (normalPngExporter$export$2.this$0.exportRun.b()) {
                                    }
                                    Result.Companion companion3 = Result.INSTANCE;
                                    qc3Var4 = (qc3) objectRef6.element;
                                    if (qc3Var4 == null) {
                                    }
                                    Result.m4889constructorimpl(obj11);
                                    mediaCodec7 = (MediaCodec) objectRef11.element;
                                    if (mediaCodec7 == null) {
                                    }
                                    Result.m4889constructorimpl(obj10);
                                    mediaCodec6 = (MediaCodec) objectRef11.element;
                                    if (mediaCodec6 == null) {
                                    }
                                    Result.m4889constructorimpl(obj9);
                                    mediaExtractor4 = (MediaExtractor) objectRef4.element;
                                    if (mediaExtractor4 == null) {
                                    }
                                    Result.m4889constructorimpl(obj8);
                                    return normalSequenceExportResult2;
                                } catch (Throwable th15) {
                                    th = th15;
                                    th = th;
                                    file = file13;
                                    ha7Var2 = ha7Var8;
                                    file2 = file10;
                                    objectRef6 = objectRef12;
                                    objectRef5 = objectRef11;
                                    objectRef4 = objectRef10;
                                    if (normalPngExporter$export$2.this$0.exportRun.b()) {
                                    }
                                    Result.Companion companion22222 = Result.INSTANCE;
                                    qc3Var3 = (qc3) objectRef6.element;
                                    if (qc3Var3 != null) {
                                    }
                                    Result.m4889constructorimpl(obj7);
                                    mediaCodec5 = (MediaCodec) objectRef5.element;
                                    if (mediaCodec5 != null) {
                                    }
                                    Result.m4889constructorimpl(obj6);
                                    mediaCodec4 = (MediaCodec) objectRef5.element;
                                    if (mediaCodec4 != null) {
                                    }
                                    Result.m4889constructorimpl(obj5);
                                    mediaExtractor3 = (MediaExtractor) objectRef4.element;
                                    if (mediaExtractor3 != null) {
                                    }
                                    Result.m4889constructorimpl(obj4);
                                    throw th;
                                }
                            } catch (Throwable th16) {
                                th = th16;
                                file13 = null;
                            }
                        } catch (Throwable th17) {
                            file = null;
                            try {
                                va7Var.a("awaitWrites", System.nanoTime() - jNanoTime);
                                throw th17;
                            } catch (Throwable th18) {
                                th = th18;
                                th = th;
                                ha7Var2 = ha7Var8;
                                file2 = file10;
                                objectRef6 = objectRef12;
                                objectRef5 = objectRef11;
                                objectRef4 = objectRef10;
                                if (normalPngExporter$export$2.this$0.exportRun.b()) {
                                }
                                Result.Companion companion222222 = Result.INSTANCE;
                                qc3Var3 = (qc3) objectRef6.element;
                                if (qc3Var3 != null) {
                                }
                                Result.m4889constructorimpl(obj7);
                                mediaCodec5 = (MediaCodec) objectRef5.element;
                                if (mediaCodec5 != null) {
                                }
                                Result.m4889constructorimpl(obj6);
                                mediaCodec4 = (MediaCodec) objectRef5.element;
                                if (mediaCodec4 != null) {
                                }
                                Result.m4889constructorimpl(obj5);
                                mediaExtractor3 = (MediaExtractor) objectRef4.element;
                                if (mediaExtractor3 != null) {
                                }
                                Result.m4889constructorimpl(obj4);
                                throw th;
                            }
                        }
                    } catch (Throwable th19) {
                        th = th19;
                        file = null;
                    }
                } catch (Throwable th20) {
                    th = th20;
                    normalPngExporter$export$2 = this;
                    ha7Var2 = ha7Var8;
                    file2 = file17;
                    objectRef6 = objectRef16;
                    objectRef5 = objectRef17;
                    objectRef4 = objectRef18;
                }
            } else {
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i2 = this.I$1;
                long j3 = this.J$0;
                va7Var2 = (va7) this.L$11;
                file9 = (File) this.L$9;
                File file18 = (File) this.L$8;
                ha7Var2 = (ha7) this.L$5;
                File file19 = (File) this.L$4;
                objectRef6 = (Ref.ObjectRef) this.L$3;
                objectRef5 = (Ref.ObjectRef) this.L$2;
                objectRef4 = (Ref.ObjectRef) this.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                    str = "exportNormalToPngSequence cost: ";
                    file11 = file18;
                    ha7Var8 = ha7Var2;
                    objectRef11 = objectRef5;
                    j2 = j3;
                    file10 = file19;
                    file13 = null;
                    normalPngExporter$export$2 = this;
                    try {
                        long jCurrentTimeMillis22 = System.currentTimeMillis() - j2;
                        va7Var2.c(jCurrentTimeMillis22, i2);
                        tho.a(normalPngExporter$export$2.this$0.tag, str + jCurrentTimeMillis22 + "ms, frames=" + i2);
                        NormalSequenceExportResult normalSequenceExportResult22 = new NormalSequenceExportResult(file9, file11, i2);
                        if (normalPngExporter$export$2.this$0.exportRun.b()) {
                            try {
                                Result.Companion companion4 = Result.INSTANCE;
                                ha7Var8.h();
                                objM4889constructorimpl3 = Result.m4889constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th21) {
                                Result.Companion companion5 = Result.INSTANCE;
                                objM4889constructorimpl3 = Result.m4889constructorimpl(ResultKt.createFailure(th21));
                            }
                            Result.m4888boximpl(objM4889constructorimpl3);
                        } else {
                            i97.a.b(normalPngExporter$export$2.this$0.exportRun, file10, ha7Var8);
                            Unit unit6 = Unit.INSTANCE;
                        }
                        try {
                            Result.Companion companion32 = Result.INSTANCE;
                            qc3Var4 = (qc3) objectRef6.element;
                            if (qc3Var4 == null) {
                                qc3Var4.L0();
                                obj11 = Unit.INSTANCE;
                            } else {
                                obj11 = file13;
                            }
                            Result.m4889constructorimpl(obj11);
                        } catch (Throwable th22) {
                            Result.Companion companion6 = Result.INSTANCE;
                            Result.m4889constructorimpl(ResultKt.createFailure(th22));
                        }
                        try {
                            mediaCodec7 = (MediaCodec) objectRef11.element;
                            if (mediaCodec7 == null) {
                                mediaCodec7.stop();
                                obj10 = Unit.INSTANCE;
                            } else {
                                obj10 = file13;
                            }
                            Result.m4889constructorimpl(obj10);
                        } catch (Throwable th23) {
                            Result.Companion companion7 = Result.INSTANCE;
                            Result.m4889constructorimpl(ResultKt.createFailure(th23));
                        }
                        try {
                            mediaCodec6 = (MediaCodec) objectRef11.element;
                            if (mediaCodec6 == null) {
                                mediaCodec6.release();
                                obj9 = Unit.INSTANCE;
                            } else {
                                obj9 = file13;
                            }
                            Result.m4889constructorimpl(obj9);
                        } catch (Throwable th24) {
                            Result.Companion companion8 = Result.INSTANCE;
                            Result.m4889constructorimpl(ResultKt.createFailure(th24));
                        }
                        try {
                            mediaExtractor4 = (MediaExtractor) objectRef4.element;
                            if (mediaExtractor4 == null) {
                                mediaExtractor4.release();
                                obj8 = Unit.INSTANCE;
                            } else {
                                obj8 = file13;
                            }
                            Result.m4889constructorimpl(obj8);
                        } catch (Throwable th25) {
                            Result.Companion companion9 = Result.INSTANCE;
                            Result.m4889constructorimpl(ResultKt.createFailure(th25));
                        }
                        return normalSequenceExportResult22;
                    } catch (Throwable th26) {
                        th = th26;
                        file = file13;
                        ha7Var2 = ha7Var8;
                        file2 = file10;
                        objectRef5 = objectRef11;
                    }
                } catch (Throwable th27) {
                    th = th27;
                    normalPngExporter$export$2 = this;
                    file2 = file19;
                }
            }
            file = null;
            th = th;
        } else {
            j = this.J$0;
            file6 = (File) this.L$9;
            file5 = (File) this.L$8;
            ha7Var2 = (ha7) this.L$5;
            file7 = (File) this.L$4;
            objectRef6 = (Ref.ObjectRef) this.L$3;
            objectRef5 = (Ref.ObjectRef) this.L$2;
            objectRef4 = (Ref.ObjectRef) this.L$1;
            try {
                ResultKt.throwOnFailure(obj);
                str = "exportNormalToPngSequence cost: ";
                tho.a(this.this$0.tag, str + (System.currentTimeMillis() - j) + "ms, frames=0 (empty range)");
                NormalSequenceExportResult normalSequenceExportResult3 = new NormalSequenceExportResult(file6, file5, 0);
                if (this.this$0.exportRun.b()) {
                    try {
                        Result.Companion companion10 = Result.INSTANCE;
                        ha7Var2.h();
                        objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th28) {
                        Result.Companion companion11 = Result.INSTANCE;
                        objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th28));
                    }
                    Result.m4888boximpl(objM4889constructorimpl);
                } else {
                    i97.a.b(this.this$0.exportRun, file7, ha7Var2);
                    Unit unit7 = Unit.INSTANCE;
                }
                try {
                    Result.Companion companion12 = Result.INSTANCE;
                    qc3Var2 = (qc3) objectRef6.element;
                    if (qc3Var2 == null) {
                        qc3Var2.L0();
                        unit4 = Unit.INSTANCE;
                    } else {
                        unit4 = null;
                    }
                    Result.m4889constructorimpl(unit4);
                } catch (Throwable th29) {
                    Result.Companion companion13 = Result.INSTANCE;
                    Result.m4889constructorimpl(ResultKt.createFailure(th29));
                }
                try {
                    mediaCodec3 = (MediaCodec) objectRef5.element;
                    if (mediaCodec3 == null) {
                        mediaCodec3.stop();
                        unit3 = Unit.INSTANCE;
                    } else {
                        unit3 = null;
                    }
                    Result.m4889constructorimpl(unit3);
                } catch (Throwable th30) {
                    Result.Companion companion14 = Result.INSTANCE;
                    Result.m4889constructorimpl(ResultKt.createFailure(th30));
                }
                try {
                    mediaCodec2 = (MediaCodec) objectRef5.element;
                    if (mediaCodec2 == null) {
                        mediaCodec2.release();
                        unit2 = Unit.INSTANCE;
                    } else {
                        unit2 = null;
                    }
                    Result.m4889constructorimpl(unit2);
                } catch (Throwable th31) {
                    Result.Companion companion15 = Result.INSTANCE;
                    Result.m4889constructorimpl(ResultKt.createFailure(th31));
                }
                try {
                    mediaExtractor2 = (MediaExtractor) objectRef4.element;
                    if (mediaExtractor2 == null) {
                        mediaExtractor2.release();
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    Result.m4889constructorimpl(unit);
                } catch (Throwable th32) {
                    Result.Companion companion16 = Result.INSTANCE;
                    Result.m4889constructorimpl(ResultKt.createFailure(th32));
                }
                return normalSequenceExportResult3;
            } catch (Throwable th33) {
                th = th33;
                normalPngExporter$export$2 = this;
                file2 = file7;
            }
        }
        if (normalPngExporter$export$2.this$0.exportRun.b()) {
            i97.a.b(normalPngExporter$export$2.this$0.exportRun, file2, ha7Var2);
            Unit unit8 = Unit.INSTANCE;
        } else {
            try {
                Result.Companion companion17 = Result.INSTANCE;
                ha7Var2.h();
                objM4889constructorimpl2 = Result.m4889constructorimpl(Unit.INSTANCE);
            } catch (Throwable th34) {
                Result.Companion companion18 = Result.INSTANCE;
                objM4889constructorimpl2 = Result.m4889constructorimpl(ResultKt.createFailure(th34));
            }
            Result.m4888boximpl(objM4889constructorimpl2);
        }
        try {
            Result.Companion companion2222222 = Result.INSTANCE;
            qc3Var3 = (qc3) objectRef6.element;
            if (qc3Var3 != null) {
                qc3Var3.L0();
                obj7 = Unit.INSTANCE;
            } else {
                obj7 = file;
            }
            Result.m4889constructorimpl(obj7);
        } catch (Throwable th35) {
            Result.Companion companion19 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th35));
        }
        try {
            mediaCodec5 = (MediaCodec) objectRef5.element;
            if (mediaCodec5 != null) {
                mediaCodec5.stop();
                obj6 = Unit.INSTANCE;
            } else {
                obj6 = file;
            }
            Result.m4889constructorimpl(obj6);
        } catch (Throwable th36) {
            Result.Companion companion20 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th36));
        }
        try {
            mediaCodec4 = (MediaCodec) objectRef5.element;
            if (mediaCodec4 != null) {
                mediaCodec4.release();
                obj5 = Unit.INSTANCE;
            } else {
                obj5 = file;
            }
            Result.m4889constructorimpl(obj5);
        } catch (Throwable th37) {
            Result.Companion companion21 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th37));
        }
        try {
            mediaExtractor3 = (MediaExtractor) objectRef4.element;
            if (mediaExtractor3 != null) {
                mediaExtractor3.release();
                obj4 = Unit.INSTANCE;
            } else {
                obj4 = file;
            }
            Result.m4889constructorimpl(obj4);
            throw th;
        } catch (Throwable th38) {
            Result.Companion companion23 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th38));
            throw th;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super NormalSequenceExportResult> continuation) {
        return ((NormalPngExporter$export$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
