package com.heytap.health.video.internal.export;

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.oplus.aiunit.vision.j97;
import com.oplus.aiunit.vision.jb7;
import com.oplus.aiunit.vision.tho;
import java.nio.ByteBuffer;
import kotlin.Metadata;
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
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.video.internal.export.ExportFrameDecoder$decodeAndExportFrames$2", f = "ExportFrameDecoder.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4}, l = {112, 123, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE, FitnessProto$FitnessCmdId.CMD_MCU_EXERCISE_TIME_GOAL_VALUE, 182}, m = "invokeSuspend", n = {"info", "inputEos", "outputEos", "frameIndex", "decodedOutputCount", "shouldExportCount", "frameNotReadyCount", "outputIndex", "pts", "isEos", "inRange", "needsRender", "surfaceReady", "info", "inputEos", "outputEos", "frameIndex", "decodedOutputCount", "shouldExportCount", "frameNotReadyCount", "outputIndex", "pts", "isEos", "inRange", "needsRender", "surfaceReady", "exportedThisBuffer", "targetUs", "info", "inputEos", "outputEos", "frameIndex", "decodedOutputCount", "shouldExportCount", "frameNotReadyCount", "outputIndex", "pts", "isEos", "inRange", "needsRender", "surfaceReady", "exportedThisBuffer", "targetUs", "exported", "progress", "info", "inputEos", "outputEos", "frameIndex", "decodedOutputCount", "shouldExportCount", "frameNotReadyCount", "missingFrames", "targetUs", "info", "inputEos", "outputEos", "frameIndex", "decodedOutputCount", "shouldExportCount", "frameNotReadyCount", "missingFrames", "targetUs", "progress"}, s = {"L$0", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "J$0", "I$7", "I$8", "I$9", "I$10", "L$0", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "J$0", "I$7", "I$8", "I$9", "I$10", "I$11", "J$1", "L$0", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "J$0", "I$7", "I$8", "I$9", "I$10", "I$11", "J$1", "Z$0", "I$12", "L$0", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "J$0", "L$0", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "J$0", "I$7"})
/* loaded from: classes10.dex */
public final class ExportFrameDecoder$decodeAndExportFrames$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
    final /* synthetic */ MediaCodec $codec;
    final /* synthetic */ long $endUs;
    final /* synthetic */ Function1<Integer, Long> $exportPtsForFrame;
    final /* synthetic */ MediaExtractor $extractor;
    final /* synthetic */ long $frameIntervalUs;
    final /* synthetic */ String $logTag;
    final /* synthetic */ Function1<Continuation<? super Boolean>, Object> $onConsumeSurface;
    final /* synthetic */ Function4<Integer, Long, Boolean, Continuation<? super Boolean>, Object> $onExportFrame;
    final /* synthetic */ Function1<MediaFormat, Unit> $onOutputFormatChanged;
    final /* synthetic */ Function2<Integer, Continuation<? super Unit>, Object> $onProgress;
    final /* synthetic */ boolean $renderOutputBufferToSurface;
    final /* synthetic */ jb7 $runHandle;
    final /* synthetic */ long $startUs;
    final /* synthetic */ int $totalFrames;
    int I$0;
    int I$1;
    int I$10;
    int I$11;
    int I$12;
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
    Object L$0;
    boolean Z$0;
    int label;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.video.internal.export.ExportFrameDecoder$decodeAndExportFrames$2$1", f = "ExportFrameDecoder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.video.internal.export.ExportFrameDecoder$decodeAndExportFrames$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Job>, Object> {
        final /* synthetic */ Function2<Integer, Continuation<? super Unit>, Object> $onProgress;
        final /* synthetic */ int $progress;
        private /* synthetic */ Object L$0;
        int label;

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.heytap.health.video.internal.export.ExportFrameDecoder$decodeAndExportFrames$2$1$1", f = "ExportFrameDecoder.kt", i = {}, l = {134}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.heytap.health.video.internal.export.ExportFrameDecoder$decodeAndExportFrames$2$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C04061 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function2<Integer, Continuation<? super Unit>, Object> $onProgress;
            final /* synthetic */ int $progress;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C04061(Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, int i, Continuation<? super C04061> continuation) {
                super(2, continuation);
                this.$onProgress = function2;
                this.$progress = i;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C04061(this.$onProgress, this.$progress, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Function2<Integer, Continuation<? super Unit>, Object> function2 = this.$onProgress;
                    Integer numBoxInt = Boxing.boxInt(this.$progress);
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
                return ((C04061) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, int i, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$onProgress = function2;
            this.$progress = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$onProgress, this.$progress, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain().getImmediate(), null, new C04061(this.$onProgress, this.$progress, null), 2, null);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Job> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.video.internal.export.ExportFrameDecoder$decodeAndExportFrames$2$2", f = "ExportFrameDecoder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.video.internal.export.ExportFrameDecoder$decodeAndExportFrames$2$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Job>, Object> {
        final /* synthetic */ Function2<Integer, Continuation<? super Unit>, Object> $onProgress;
        final /* synthetic */ int $progress;
        private /* synthetic */ Object L$0;
        int label;

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.heytap.health.video.internal.export.ExportFrameDecoder$decodeAndExportFrames$2$2$1", f = "ExportFrameDecoder.kt", i = {}, l = {183}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.heytap.health.video.internal.export.ExportFrameDecoder$decodeAndExportFrames$2$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function2<Integer, Continuation<? super Unit>, Object> $onProgress;
            final /* synthetic */ int $progress;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, int i, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$onProgress = function2;
                this.$progress = i;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$onProgress, this.$progress, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Function2<Integer, Continuation<? super Unit>, Object> function2 = this.$onProgress;
                    Integer numBoxInt = Boxing.boxInt(this.$progress);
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
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, int i, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$onProgress = function2;
            this.$progress = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$onProgress, this.$progress, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain().getImmediate(), null, new AnonymousClass1(this.$onProgress, this.$progress, null), 2, null);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Job> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ExportFrameDecoder$decodeAndExportFrames$2(jb7 jb7Var, String str, MediaCodec mediaCodec, MediaExtractor mediaExtractor, long j, long j2, boolean z, Function1<? super Continuation<? super Boolean>, ? extends Object> function1, int i, Function1<? super Integer, Long> function12, Function4<? super Integer, ? super Long, ? super Boolean, ? super Continuation<? super Boolean>, ? extends Object> function4, Function1<? super MediaFormat, Unit> function13, long j3, Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super ExportFrameDecoder$decodeAndExportFrames$2> continuation) {
        super(2, continuation);
        this.$runHandle = jb7Var;
        this.$logTag = str;
        this.$codec = mediaCodec;
        this.$extractor = mediaExtractor;
        this.$endUs = j;
        this.$startUs = j2;
        this.$renderOutputBufferToSurface = z;
        this.$onConsumeSurface = function1;
        this.$totalFrames = i;
        this.$exportPtsForFrame = function12;
        this.$onExportFrame = function4;
        this.$onOutputFormatChanged = function13;
        this.$frameIntervalUs = j3;
        this.$onProgress = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ExportFrameDecoder$decodeAndExportFrames$2(this.$runHandle, this.$logTag, this.$codec, this.$extractor, this.$endUs, this.$startUs, this.$renderOutputBufferToSurface, this.$onConsumeSurface, this.$totalFrames, this.$exportPtsForFrame, this.$onExportFrame, this.$onOutputFormatChanged, this.$frameIntervalUs, this.$onProgress, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x03af, code lost:
    
        if (r11 >= r31.$totalFrames) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x03b1, code lost:
    
        r1 = r31.$runHandle;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x03b3, code lost:
    
        if (r1 == null) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x03ba, code lost:
    
        if (r1.b() != true) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x03be, code lost:
    
        r1 = r31.$totalFrames - r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x03cb, code lost:
    
        if (com.heytap.health.video.internal.export.ExportFrameDecoder.a.a(r11, r1) == false) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x03cd, code lost:
    
        if (r1 <= 0) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x03cf, code lost:
    
        com.oplus.aiunit.vision.tho.d(r31.$logTag, "EOS pad with last frame: exported=" + r11 + " missing=" + r1 + " targetTotal=" + r31.$totalFrames);
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x03f3, code lost:
    
        r12 = r9;
        r6 = r14;
        r14 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0494, code lost:
    
        return r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x04a6, code lost:
    
        com.oplus.aiunit.vision.tho.b(r31.$logTag, "EOS pad rejected: decoded=" + r4 + " exported=" + r11 + " missing=" + r1 + " targetTotal=" + r31.$totalFrames + " intervalUs=" + r31.$frameIntervalUs);
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x050a, code lost:
    
        throw new java.lang.IllegalStateException(("export incomplete after EOS: decoded=" + r4 + " exported=" + r11 + " missing=" + r1 + " targetTotal=" + r31.$totalFrames).toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0139, code lost:
    
        r5 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x01a4, code lost:
    
        r10 = r4 + 1;
        r5 = r14.presentationTimeUs;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x01ac, code lost:
    
        if ((r14.flags & 4) == 0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x01ae, code lost:
    
        r4 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x01b0, code lost:
    
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x01b5, code lost:
    
        if (r5 < r31.$startUs) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x01bb, code lost:
    
        if (r5 >= r31.$endUs) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x01bd, code lost:
    
        r12 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x01bf, code lost:
    
        r12 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x01c0, code lost:
    
        if (r12 == 0) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x01c4, code lost:
    
        if (r14.size <= 0) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x01c6, code lost:
    
        r13 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x01c8, code lost:
    
        r13 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x01c9, code lost:
    
        if (r13 == 0) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x01cb, code lost:
    
        r20 = r1;
        r31.$codec.releaseOutputBuffer(r7, r31.$renderOutputBufferToSurface);
        r1 = r31.$renderOutputBufferToSurface;
        r15 = !r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x01d8, code lost:
    
        if (r1 == false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01da, code lost:
    
        r1 = r31.$onConsumeSurface;
        r31.L$0 = r14;
        r31.I$0 = r3;
        r31.I$1 = r2;
        r31.I$2 = r11;
        r31.I$3 = r10;
        r31.I$4 = r9;
        r31.I$5 = r8;
        r31.I$6 = r7;
        r31.J$0 = r5;
        r31.I$7 = r4;
        r31.I$8 = r12;
        r31.I$9 = r13;
        r31.I$10 = r15 ? 1 : 0;
        r31.label = 1;
        r1 = r1.invoke(r31);
        r15 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x01ff, code lost:
    
        if (r1 != r15) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0204, code lost:
    
        r28 = r12;
        r12 = r2;
        r2 = r13;
        r13 = r3;
        r3 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0222, code lost:
    
        r1 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0381, code lost:
    
        r5 = r1;
        r31.$codec.releaseOutputBuffer(r7, false);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x04a2  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0139 A[EDGE_INSN: B:132:0x0139->B:23:0x0139 BREAK  A[LOOP:0: B:17:0x0125->B:99:0x03aa], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0390  */
    /* JADX WARN: Type inference failed for: r22v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v20, types: [int] */
    /* JADX WARN: Type inference failed for: r5v33, types: [int] */
    /* JADX WARN: Type inference failed for: r5v34, types: [int] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:124:0x0495 -> B:125:0x049c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x0226 -> B:65:0x0234). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:85:0x0360 -> B:86:0x036e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:88:0x037d -> B:90:0x0389). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:89:0x0381 -> B:90:0x0389). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws MediaCodec.CryptoException {
        int i;
        float f;
        MediaCodec.BufferInfo bufferInfo;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z;
        int i8;
        int i9;
        int i10;
        int iDequeueOutputBuffer;
        long j;
        int i11;
        Object obj2;
        Object obj3;
        Object obj4;
        int i12;
        int i13;
        Function1<MediaFormat, Unit> function1;
        int iDequeueInputBuffer;
        ByteBuffer inputBuffer;
        int i14;
        int i15;
        Object obj5;
        int i16;
        int i17;
        long jLongValue;
        int i18;
        int i19;
        int i20;
        int i21;
        boolean z2;
        int i22;
        int i23;
        long j2;
        boolean zBooleanValue;
        boolean z3;
        int i24;
        int i25;
        MediaCodec.BufferInfo bufferInfo2;
        Object objInvoke;
        long j3;
        int i26;
        int i27;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i28 = this.label;
        if (i28 == 0) {
            i = 4;
            f = 100.0f;
            ResultKt.throwOnFailure(obj);
            bufferInfo = new MediaCodec.BufferInfo();
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
            while (true) {
                if (i2 == 0) {
                }
                coroutine_suspended = obj;
            }
            if (z) {
            }
        } else if (i28 == 1) {
            i = 4;
            f = 100.0f;
            int i29 = this.I$9;
            int i30 = this.I$8;
            i11 = this.I$7;
            j = this.J$0;
            iDequeueOutputBuffer = this.I$6;
            i5 = this.I$5;
            i6 = this.I$4;
            i10 = this.I$3;
            i7 = this.I$2;
            int i31 = this.I$1;
            int i32 = this.I$0;
            bufferInfo = (MediaCodec.BufferInfo) this.L$0;
            ResultKt.throwOnFailure(obj);
            Object obj6 = coroutine_suspended;
            Object objInvoke2 = obj;
            boolean zBooleanValue2 = ((Boolean) objInvoke2).booleanValue();
            if (!zBooleanValue2) {
                i5++;
            }
            Object obj7 = obj6;
            z = zBooleanValue2;
            obj2 = obj7;
            int i33 = i32;
            i8 = i29;
            i2 = i31;
            i9 = i30;
            i3 = i33;
            if (z) {
            }
        } else if (i28 == 2) {
            i = 4;
            f = 100.0f;
            long j4 = this.J$1;
            int i34 = this.I$11;
            ?? r5 = this.I$10;
            i21 = this.I$9;
            int i35 = this.I$8;
            int i36 = this.I$7;
            long j5 = this.J$0;
            int i37 = this.I$6;
            int i38 = this.I$5;
            int i39 = this.I$4;
            int i40 = this.I$3;
            int i41 = this.I$2;
            int i42 = this.I$1;
            int i43 = this.I$0;
            MediaCodec.BufferInfo bufferInfo3 = (MediaCodec.BufferInfo) this.L$0;
            ResultKt.throwOnFailure(obj);
            obj5 = coroutine_suspended;
            i15 = i41;
            i16 = i39;
            i17 = i36;
            i19 = i43;
            i23 = i42;
            i14 = i34;
            i22 = i37;
            bufferInfo = bufferInfo3;
            j2 = j5;
            i10 = i40;
            i18 = i35;
            i20 = i38;
            jLongValue = j4;
            z2 = r5;
            Boolean bool = (Boolean) obj;
            int i44 = i16;
            zBooleanValue = bool.booleanValue();
            if (zBooleanValue) {
            }
        } else if (i28 == 3) {
            i = 4;
            f = 100.0f;
            int i45 = this.I$11;
            ?? r52 = this.I$10;
            int i46 = this.I$9;
            int i47 = this.I$8;
            int i48 = this.I$7;
            long j6 = this.J$0;
            int i49 = this.I$6;
            int i50 = this.I$5;
            int i51 = this.I$4;
            int i52 = this.I$3;
            int i53 = this.I$2;
            int i54 = this.I$1;
            int i55 = this.I$0;
            MediaCodec.BufferInfo bufferInfo4 = (MediaCodec.BufferInfo) this.L$0;
            ResultKt.throwOnFailure(obj);
            i5 = i50;
            iDequeueOutputBuffer = i49;
            int i56 = i53;
            long j7 = j6;
            int i57 = i45;
            bufferInfo = bufferInfo4;
            int i58 = i51;
            i2 = i54;
            i3 = i55;
            i10 = i52;
            boolean z4 = r52;
            i11 = i48;
            Object obj8 = coroutine_suspended;
            i9 = i47;
            int i59 = i46;
            Object obj9 = obj8;
            j = j7;
            if (i56 < this.$totalFrames) {
                jb7 jb7Var = this.$runHandle;
                if (jb7Var != null) {
                    z3 = z4;
                    if (!jb7Var.b()) {
                    }
                } else {
                    z3 = z4;
                }
                int i60 = i9;
                jLongValue = this.$exportPtsForFrame.invoke(Boxing.boxInt(i56)).longValue();
                if (j >= jLongValue) {
                    Function4<Integer, Long, Boolean, Continuation<? super Boolean>, Object> function4 = this.$onExportFrame;
                    Integer numBoxInt = Boxing.boxInt(i56);
                    Long lBoxLong = Boxing.boxLong(jLongValue);
                    Boolean boolBoxBoolean = Boxing.boxBoolean(true);
                    this.L$0 = bufferInfo;
                    this.I$0 = i3;
                    this.I$1 = i2;
                    this.I$2 = i56;
                    this.I$3 = i10;
                    this.I$4 = i58;
                    this.I$5 = i5;
                    this.I$6 = iDequeueOutputBuffer;
                    this.J$0 = j;
                    this.I$7 = i11;
                    int i61 = i2;
                    this.I$8 = i60;
                    this.I$9 = i59;
                    this.I$10 = z3;
                    this.I$11 = i57;
                    this.J$1 = jLongValue;
                    this.label = 2;
                    int i62 = i11;
                    int i63 = i3;
                    Object objInvoke3 = function4.invoke(numBoxInt, lBoxLong, boolBoxBoolean, this);
                    Object obj10 = obj9;
                    if (objInvoke3 == obj10) {
                        return obj10;
                    }
                    obj = objInvoke3;
                    obj5 = obj10;
                    j2 = j;
                    i22 = iDequeueOutputBuffer;
                    i20 = i5;
                    i21 = i59;
                    z2 = z3;
                    i18 = i60;
                    i19 = i63;
                    i23 = i61;
                    i14 = i57;
                    i15 = i56;
                    i16 = i58;
                    i17 = i62;
                    Boolean bool2 = (Boolean) obj;
                    int i442 = i16;
                    zBooleanValue = bool2.booleanValue();
                    if (zBooleanValue) {
                        i6 = i442;
                        i2 = i23;
                        i3 = i19;
                        i11 = i17;
                        obj3 = obj5;
                        i7 = i15;
                        i5 = i20 + 1;
                        coroutine_suspended = obj3;
                        if (i11 != 0) {
                            i4 = i10;
                            i2 = 1;
                        } else {
                            i4 = i10;
                        }
                        while (true) {
                            if (i2 == 0) {
                                jb7 jb7Var2 = this.$runHandle;
                                if (jb7Var2 != null && jb7Var2.b()) {
                                    tho.a(this.$logTag, "export cancelled");
                                    break;
                                }
                                if (i3 == 0 && (iDequeueInputBuffer = this.$codec.dequeueInputBuffer(10000L)) >= 0 && (inputBuffer = this.$codec.getInputBuffer(iDequeueInputBuffer)) != null) {
                                    int sampleData = this.$extractor.readSampleData(inputBuffer, 0);
                                    long sampleTime = this.$extractor.getSampleTime();
                                    j97 j97Var = j97.a;
                                    if (j97Var.d(sampleData, sampleTime, this.$endUs)) {
                                        this.$codec.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
                                        i3 = 1;
                                    } else {
                                        this.$codec.queueInputBuffer(iDequeueInputBuffer, 0, sampleData, j97Var.f(sampleTime), 0);
                                        Boxing.boxBoolean(this.$extractor.advance());
                                    }
                                }
                                iDequeueOutputBuffer = this.$codec.dequeueOutputBuffer(bufferInfo, 10000L);
                                if (iDequeueOutputBuffer >= 0) {
                                    break;
                                }
                                Object obj11 = coroutine_suspended;
                                if (iDequeueOutputBuffer == -2 && (function1 = this.$onOutputFormatChanged) != null) {
                                    MediaFormat outputFormat = this.$codec.getOutputFormat();
                                    Intrinsics.checkNotNullExpressionValue(outputFormat, "getOutputFormat(...)");
                                    function1.invoke(outputFormat);
                                }
                                coroutine_suspended = obj11;
                            } else {
                                break;
                            }
                        }
                        if (z) {
                            int i64 = i8;
                            i58 = i6;
                            i59 = i64;
                            boolean z5 = z;
                            i56 = i7;
                            z4 = z5;
                            obj9 = obj2;
                            i57 = 0;
                            if (i56 < this.$totalFrames) {
                            }
                        } else {
                            obj3 = obj2;
                            coroutine_suspended = obj3;
                            if (i11 != 0) {
                            }
                            while (true) {
                                if (i2 == 0) {
                                }
                                coroutine_suspended = obj11;
                            }
                            if (z) {
                            }
                        }
                    } else {
                        int i65 = i14 + 1;
                        long j8 = jLongValue;
                        int i66 = i442 + 1;
                        int i67 = i15 + 1;
                        ?? r22 = z2;
                        int i68 = i21;
                        int iCoerceIn = RangesKt.coerceIn((int) ((i67 * f) / RangesKt.coerceAtLeast(this.$totalFrames, 1)), 0, 100);
                        int i69 = i18;
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$onProgress, iCoerceIn, null);
                        this.L$0 = bufferInfo;
                        this.I$0 = i19;
                        this.I$1 = i23;
                        this.I$2 = i67;
                        this.I$3 = i10;
                        this.I$4 = i66;
                        this.I$5 = i20;
                        this.I$6 = i22;
                        this.J$0 = j2;
                        this.I$7 = i17;
                        this.I$8 = i69;
                        this.I$9 = i68;
                        j7 = j2;
                        this.I$10 = r22;
                        this.I$11 = i65;
                        this.J$1 = j8;
                        this.Z$0 = zBooleanValue;
                        this.I$12 = iCoerceIn;
                        this.label = 3;
                        obj8 = obj5;
                        if (CoroutineScopeKt.coroutineScope(anonymousClass1, this) == obj8) {
                            return obj8;
                        }
                        i9 = i69;
                        i59 = i68;
                        i56 = i67;
                        i57 = i65;
                        i2 = i23;
                        i3 = i19;
                        i5 = i20;
                        iDequeueOutputBuffer = i22;
                        i11 = i17;
                        i58 = i66;
                        z4 = r22;
                        Object obj92 = obj8;
                        j = j7;
                        if (i56 < this.$totalFrames) {
                        }
                    }
                }
            }
            obj3 = obj92;
            i6 = i58;
            i7 = i56;
            i3 = i3;
            i11 = i11;
            i2 = i2;
            coroutine_suspended = obj3;
            if (i11 != 0) {
            }
            while (true) {
                if (i2 == 0) {
                }
                coroutine_suspended = obj11;
            }
            if (z) {
            }
        } else if (i28 == 4) {
            f = 100.0f;
            long j9 = this.J$0;
            i26 = this.I$6;
            int i70 = this.I$5;
            i12 = this.I$4;
            i25 = this.I$3;
            i13 = this.I$2;
            i24 = this.I$1;
            int i71 = this.I$0;
            bufferInfo2 = (MediaCodec.BufferInfo) this.L$0;
            ResultKt.throwOnFailure(obj);
            j3 = j9;
            objInvoke = obj;
            i5 = i70;
            obj4 = coroutine_suspended;
            i27 = i71;
            if (((Boolean) objInvoke).booleanValue()) {
            }
        } else {
            if (i28 != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i72 = this.I$6;
            int i73 = this.I$5;
            int i74 = this.I$4;
            int i75 = this.I$3;
            int i76 = this.I$2;
            int i77 = this.I$1;
            int i78 = this.I$0;
            f = 100.0f;
            MediaCodec.BufferInfo bufferInfo5 = (MediaCodec.BufferInfo) this.L$0;
            ResultKt.throwOnFailure(obj);
            i4 = i75;
            int i79 = i76;
            MediaCodec.BufferInfo bufferInfo6 = bufferInfo5;
            i12 = i74;
            obj4 = coroutine_suspended;
            int i80 = i72;
            i5 = i73;
            i2 = i77;
            i13 = i79;
            i3 = i78;
            i = 4;
            if (i13 >= this.$totalFrames) {
                long jLongValue2 = this.$exportPtsForFrame.invoke(Boxing.boxInt(i13)).longValue();
                Function4<Integer, Long, Boolean, Continuation<? super Boolean>, Object> function42 = this.$onExportFrame;
                Integer numBoxInt2 = Boxing.boxInt(i13);
                Long lBoxLong2 = Boxing.boxLong(jLongValue2);
                Boolean boolBoxBoolean2 = Boxing.boxBoolean(true);
                MediaCodec.BufferInfo bufferInfo7 = bufferInfo6;
                this.L$0 = SpillingKt.nullOutSpilledVariable(bufferInfo7);
                this.I$0 = i3;
                this.I$1 = i2;
                this.I$2 = i13;
                this.I$3 = i4;
                this.I$4 = i12;
                this.I$5 = i5;
                this.I$6 = i80;
                this.J$0 = jLongValue2;
                this.label = i;
                objInvoke = function42.invoke(numBoxInt2, lBoxLong2, boolBoxBoolean2, this);
                if (objInvoke == obj4) {
                    return obj4;
                }
                i24 = i2;
                i25 = i4;
                i26 = i80;
                i27 = i3;
                j3 = jLongValue2;
                bufferInfo2 = bufferInfo7;
                if (((Boolean) objInvoke).booleanValue()) {
                    i5++;
                    i6 = i12;
                    i4 = i25;
                    i7 = i13;
                    tho.a(this.$logTag, "decode summary: decoded=" + i4 + ", shouldExport=" + i6 + ", exported=" + i7 + ", frameNotReady=" + i5 + ", targetTotal=" + RangesKt.coerceAtLeast(this.$totalFrames, 0) + ", intervalUs=" + this.$frameIntervalUs);
                    return Boxing.boxInt(i7);
                }
                int i81 = i12 + 1;
                i79 = i13 + 1;
                int iCoerceIn2 = RangesKt.coerceIn((int) ((i79 * f) / RangesKt.coerceAtLeast(this.$totalFrames, 1)), 0, 100);
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$onProgress, iCoerceIn2, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(bufferInfo2);
                this.I$0 = i27;
                this.I$1 = i24;
                this.I$2 = i79;
                this.I$3 = i25;
                this.I$4 = i81;
                this.I$5 = i5;
                this.I$6 = i26;
                this.J$0 = j3;
                this.I$7 = iCoerceIn2;
                this.label = 5;
                if (CoroutineScopeKt.coroutineScope(anonymousClass2, this) == obj4) {
                    return obj4;
                }
                int i82 = i24;
                i78 = i27;
                i80 = i26;
                i2 = i82;
                i12 = i81;
                bufferInfo6 = bufferInfo2;
                i4 = i25;
                i13 = i79;
                i3 = i78;
                i = 4;
                if (i13 >= this.$totalFrames) {
                    i7 = i13;
                    i6 = i12;
                    tho.a(this.$logTag, "decode summary: decoded=" + i4 + ", shouldExport=" + i6 + ", exported=" + i7 + ", frameNotReady=" + i5 + ", targetTotal=" + RangesKt.coerceAtLeast(this.$totalFrames, 0) + ", intervalUs=" + this.$frameIntervalUs);
                    return Boxing.boxInt(i7);
                }
            }
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Integer> continuation) {
        return ((ExportFrameDecoder$decodeAndExportFrames$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
