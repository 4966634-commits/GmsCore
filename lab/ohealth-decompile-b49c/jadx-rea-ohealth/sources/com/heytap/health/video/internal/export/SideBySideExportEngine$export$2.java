package com.heytap.health.video.internal.export;

import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.net.Uri;
import android.opengl.EGLSurface;
import com.oplus.aiunit.vision.ExportSession;
import com.oplus.aiunit.vision.SideBySideVideoExportResult;
import com.oplus.aiunit.vision.iyl;
import com.oplus.aiunit.vision.mb7;
import com.oplus.aiunit.vision.sfi;
import com.oplus.aiunit.vision.tfi;
import com.oplus.aiunit.vision.tho;
import com.oplus.aiunit.vision.y6a;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/oplus/aiunit/vision/ufi;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/oplus/aiunit/vision/ufi;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.video.internal.export.SideBySideExportEngine$export$2", f = "SideBySideExportEngine.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {123, 129}, m = "invokeSuspend", n = {"$this$withSession", "leftExtractor", "rightExtractor", "pipeline", "encoder", "encoderSurface", "leftFormat", "rightFormat", "session", "t0", "leftTrack", "rightTrack", "leftDurationUs", "rightDurationUs", "spanUs", "endMs", "leftRotation", "rightRotation", "singleOutW", "singleOutH", "outWidth", "outHeight", "frameCount", "frameIndex", "exportPtsUs", "progress", "$this$withSession", "leftExtractor", "rightExtractor", "pipeline", "encoder", "encoderSurface", "leftFormat", "rightFormat", "session", "t0", "leftTrack", "rightTrack", "leftDurationUs", "rightDurationUs", "spanUs", "endMs", "leftRotation", "rightRotation", "singleOutW", "singleOutH", "outWidth", "outHeight", "frameCount"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "J$0", "I$0", "I$1", "J$1", "J$2", "J$3", "J$4", "I$2", "I$3", "I$4", "I$5", "I$6", "I$7", "I$8", "I$9", "J$5", "I$11", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "J$0", "I$0", "I$1", "J$1", "J$2", "J$3", "J$4", "I$2", "I$3", "I$4", "I$5", "I$6", "I$7", "I$8"})
@SourceDebugExtension({"SMAP\nSideBySideExportEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SideBySideExportEngine.kt\ncom/heytap/health/video/internal/export/SideBySideExportEngine$export$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,409:1\n1#2:410\n*E\n"})
/* loaded from: classes10.dex */
final class SideBySideExportEngine$export$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SideBySideVideoExportResult>, Object> {
    final /* synthetic */ Uri $leftUri;
    final /* synthetic */ Function2<Integer, Continuation<? super Unit>, Object> $onProgress;
    final /* synthetic */ File $outputFile;
    final /* synthetic */ Uri $rightUri;
    final /* synthetic */ int $targetFps;
    int I$0;
    int I$1;
    int I$10;
    int I$11;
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
    long J$3;
    long J$4;
    long J$5;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    int label;
    final /* synthetic */ sfi this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.video.internal.export.SideBySideExportEngine$export$2$6", f = "SideBySideExportEngine.kt", i = {}, l = {123}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.video.internal.export.SideBySideExportEngine$export$2$6, reason: invalid class name */
    public static final class AnonymousClass6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<Integer, Continuation<? super Unit>, Object> $onProgress;
        final /* synthetic */ int $progress;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass6(Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, int i, Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
            this.$onProgress = function2;
            this.$progress = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass6(this.$onProgress, this.$progress, continuation);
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
            return ((AnonymousClass6) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.video.internal.export.SideBySideExportEngine$export$2$8", f = "SideBySideExportEngine.kt", i = {}, l = {129}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.video.internal.export.SideBySideExportEngine$export$2$8, reason: invalid class name */
    public static final class AnonymousClass8 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<Integer, Continuation<? super Unit>, Object> $onProgress;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass8(Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super AnonymousClass8> continuation) {
            super(2, continuation);
            this.$onProgress = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass8(this.$onProgress, continuation);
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
            return ((AnonymousClass8) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SideBySideExportEngine$export$2(sfi sfiVar, int i, Uri uri, Uri uri2, File file, Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super SideBySideExportEngine$export$2> continuation) {
        super(2, continuation);
        this.$targetFps = i;
        this.$leftUri = uri;
        this.$rightUri = uri2;
        this.$outputFile = file;
        this.$onProgress = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SideBySideExportEngine$export$2 sideBySideExportEngine$export$2 = new SideBySideExportEngine$export$2(null, this.$targetFps, this.$leftUri, this.$rightUri, this.$outputFile, this.$onProgress, continuation);
        sideBySideExportEngine$export$2.L$0 = obj;
        return sideBySideExportEngine$export$2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x053c A[Catch: all -> 0x0542, TryCatch #14 {all -> 0x0542, blocks: (B:102:0x0536, B:104:0x053c, B:108:0x0546), top: B:237:0x0536 }] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0544  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0559 A[Catch: all -> 0x055f, TryCatch #27 {all -> 0x055f, blocks: (B:111:0x0553, B:113:0x0559, B:117:0x0563), top: B:263:0x0553 }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0561  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x05e8 A[Catch: all -> 0x05f2, TryCatch #7 {all -> 0x05f2, blocks: (B:164:0x05e0, B:166:0x05e8, B:170:0x05f6), top: B:223:0x05e0 }] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x05f4  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0609 A[Catch: all -> 0x060f, TryCatch #21 {all -> 0x060f, blocks: (B:173:0x0603, B:175:0x0609, B:179:0x0613), top: B:251:0x0603 }] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0611  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0626 A[Catch: all -> 0x062c, TryCatch #4 {all -> 0x062c, blocks: (B:182:0x0620, B:184:0x0626, B:188:0x0630), top: B:218:0x0620 }] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x062e  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0643 A[Catch: all -> 0x0649, TryCatch #18 {all -> 0x0649, blocks: (B:191:0x063d, B:193:0x0643, B:197:0x064d), top: B:245:0x063d }] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x064b  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0660 A[Catch: all -> 0x0666, TryCatch #2 {all -> 0x0666, blocks: (B:200:0x065a, B:202:0x0660, B:206:0x066a), top: B:214:0x065a }] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0668  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x04e1 A[Catch: all -> 0x04eb, TryCatch #3 {all -> 0x04eb, blocks: (B:75:0x04d9, B:77:0x04e1, B:81:0x04ef), top: B:216:0x04d9 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x04ed  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0502 A[Catch: all -> 0x0508, TryCatch #17 {all -> 0x0508, blocks: (B:84:0x04fc, B:86:0x0502, B:90:0x050c), top: B:243:0x04fc }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x050a  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x051f A[Catch: all -> 0x0525, TryCatch #1 {all -> 0x0525, blocks: (B:93:0x0519, B:95:0x051f, B:99:0x0529), top: B:212:0x0519 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0527  */
    /* JADX WARN: Type inference failed for: r20v2, types: [T, com.oplus.aiunit.vision.iyl] */
    /* JADX WARN: Type inference failed for: r21v3, types: [T, com.oplus.aiunit.vision.tfi] */
    /* JADX WARN: Type inference failed for: r4v14, types: [T, android.opengl.EGLSurface] */
    /* JADX WARN: Type inference failed for: r8v0, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v21, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [T, android.media.MediaExtractor] */
    /* JADX WARN: Type inference failed for: r9v1, types: [T, android.media.MediaExtractor] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x028c -> B:49:0x02c6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x03a3 -> B:58:0x03c6). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i;
        Unit unit;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        Ref.ObjectRef objectRef3;
        ?? objectRef4;
        Ref.ObjectRef objectRef5;
        int iB;
        int iB2;
        Object obj2;
        Throwable th;
        CoroutineScope coroutineScope;
        Object obj3;
        Ref.ObjectRef objectRef6;
        MediaFormat mediaFormat;
        ?? iylVar;
        MediaFormat mediaFormat2;
        int i2;
        Ref.ObjectRef objectRef7;
        String str;
        Ref.ObjectRef objectRef8;
        Ref.ObjectRef objectRef9;
        Ref.ObjectRef objectRef10;
        int i3;
        long j;
        long j2;
        long j3;
        ExportSession exportSession;
        long j4;
        int i4;
        int i5;
        int totalFrames;
        Ref.ObjectRef objectRef11;
        int i6;
        int i7;
        long j5;
        int i8;
        int i9;
        Ref.ObjectRef objectRef12;
        long j6;
        int i10;
        int i11;
        int i12;
        long jA;
        int i13;
        MediaExtractor mediaExtractor;
        Unit unit2;
        MediaExtractor mediaExtractor2;
        Unit unit3;
        tfi tfiVar;
        Unit unit4;
        iyl iylVar2;
        Unit unit5;
        tfi tfiVar2;
        Unit unit6;
        MediaExtractor mediaExtractor3;
        Unit unit7;
        MediaExtractor mediaExtractor4;
        Unit unit8;
        tfi tfiVar3;
        Unit unit9;
        iyl iylVar3;
        Unit unit10;
        tfi tfiVar4;
        Unit unit11;
        CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i14 = this.label;
        if (i14 == 0) {
            i = 2;
            unit = null;
            ResultKt.throwOnFailure(obj);
            long jCurrentTimeMillis = System.currentTimeMillis();
            objectRef = new Ref.ObjectRef();
            objectRef2 = new Ref.ObjectRef();
            objectRef3 = new Ref.ObjectRef();
            objectRef4 = new Ref.ObjectRef();
            objectRef5 = new Ref.ObjectRef();
            try {
                ?? mediaExtractor5 = new MediaExtractor();
                try {
                    mediaExtractor5.setDataSource(sfi.b(null), this.$leftUri, null);
                    objectRef.element = mediaExtractor5;
                    ?? mediaExtractor6 = new MediaExtractor();
                    mediaExtractor6.setDataSource(sfi.b(null), this.$rightUri, null);
                    try {
                        objectRef2.element = mediaExtractor6;
                        mb7 mb7Var = mb7.a;
                        iB = mb7Var.B((MediaExtractor) objectRef.element);
                        iB2 = mb7Var.B((MediaExtractor) objectRef2.element);
                        try {
                            if (iB < 0) {
                                throw new IllegalArgumentException("左侧视频未找到视频轨");
                            }
                            if (iB2 < 0) {
                                throw new IllegalArgumentException("右侧视频未找到视频轨");
                            }
                            MediaFormat trackFormat = ((MediaExtractor) objectRef.element).getTrackFormat(iB);
                            Intrinsics.checkNotNullExpressionValue(trackFormat, "getTrackFormat(...)");
                            MediaFormat trackFormat2 = ((MediaExtractor) objectRef2.element).getTrackFormat(iB2);
                            Intrinsics.checkNotNullExpressionValue(trackFormat2, "getTrackFormat(...)");
                            coroutineScope = coroutineScope2;
                            obj3 = coroutine_suspended;
                            try {
                                long jA2 = sfi.a(null, trackFormat, (MediaExtractor) objectRef.element, iB);
                                try {
                                    long jA3 = sfi.a(null, trackFormat2, (MediaExtractor) objectRef2.element, iB2);
                                    try {
                                        long jCoerceAtLeast = RangesKt.coerceAtLeast(Math.min(jA2, jA3), 1L);
                                        long jCoerceAtLeast2 = RangesKt.coerceAtLeast(jCoerceAtLeast / 1000, 1L);
                                        ((MediaExtractor) objectRef.element).selectTrack(iB);
                                        ExportSession exportSessionC = mb7.c(mb7Var, (MediaExtractor) objectRef.element, iB, RangesKt.coerceAtLeast(this.$targetFps, 1), 0L, Boxing.boxLong(jCoerceAtLeast2), null, null, ExportMode.NORMAL, 0, false, false, 1792, null);
                                        if (exportSessionC.getTotalFrames() <= 0) {
                                            throw new IllegalArgumentException("导出帧数为 0");
                                        }
                                        int iZ = mb7Var.z(trackFormat);
                                        int iZ2 = mb7Var.z(trackFormat2);
                                        int outWidth = exportSessionC.getOutWidth();
                                        int outHeight = exportSessionC.getOutHeight();
                                        mediaFormat = trackFormat2;
                                        int i15 = outWidth * 2;
                                        unit = null;
                                        try {
                                            String strC = sfi.c(null);
                                            tho.d(strC, "export side-by-side " + i15 + "x" + outHeight + " frames=" + exportSessionC.getTotalFrames());
                                            unit = null;
                                            ?? tfiVar5 = new tfi(sfi.b(null), i15, outHeight, outWidth, outHeight, iZ, iZ2);
                                            objectRef3.element = tfiVar5;
                                            tfiVar5.f(this.$leftUri, this.$rightUri);
                                            mediaFormat2 = trackFormat;
                                            iylVar = new iyl(this.$outputFile, i15, outHeight, RangesKt.coerceAtLeast(this.$targetFps, 1), mediaFormat2, true, null, true, false, y6a.PRIORITY_HIGH_20, null);
                                            objectRef6 = objectRef4;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            obj2 = objectRef4;
                                            th = th;
                                            objectRef4 = obj2;
                                            Result.Companion companion = Result.INSTANCE;
                                            tfiVar2 = (tfi) objectRef3.element;
                                            if (tfiVar2 == null) {
                                            }
                                            Result.m4889constructorimpl(unit6);
                                            iylVar2 = (iyl) objectRef4.element;
                                            if (iylVar2 == null) {
                                            }
                                            Result.m4889constructorimpl(unit5);
                                            tfiVar = (tfi) objectRef3.element;
                                            if (tfiVar == null) {
                                            }
                                            Result.m4889constructorimpl(unit4);
                                            mediaExtractor2 = (MediaExtractor) objectRef.element;
                                            if (mediaExtractor2 == null) {
                                            }
                                            Result.m4889constructorimpl(unit3);
                                            mediaExtractor = (MediaExtractor) objectRef2.element;
                                            if (mediaExtractor == null) {
                                            }
                                            Result.m4889constructorimpl(unit2);
                                            throw th;
                                        }
                                        try {
                                            objectRef6.element = iylVar;
                                            objectRef5.element = ((tfi) objectRef3.element).b(iylVar.getInputSurface());
                                            i2 = iZ;
                                            objectRef7 = objectRef6;
                                            str = "x";
                                            objectRef8 = objectRef3;
                                            objectRef9 = objectRef2;
                                            objectRef10 = objectRef;
                                            i3 = outHeight;
                                            j = jCoerceAtLeast2;
                                            j2 = jCurrentTimeMillis;
                                            j3 = jCoerceAtLeast;
                                            exportSession = exportSessionC;
                                            j4 = jA3;
                                            i4 = 0;
                                            i5 = outWidth;
                                            totalFrames = exportSessionC.getTotalFrames();
                                            objectRef11 = objectRef5;
                                            i6 = i15;
                                            i7 = i3;
                                            j5 = jA2;
                                            i8 = iZ2;
                                            i9 = 0;
                                            if (i9 >= totalFrames) {
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            unit = null;
                                            obj2 = objectRef6;
                                            th = th;
                                            objectRef4 = obj2;
                                            Result.Companion companion2 = Result.INSTANCE;
                                            tfiVar2 = (tfi) objectRef3.element;
                                            if (tfiVar2 == null) {
                                            }
                                            Result.m4889constructorimpl(unit6);
                                            iylVar2 = (iyl) objectRef4.element;
                                            if (iylVar2 == null) {
                                            }
                                            Result.m4889constructorimpl(unit5);
                                            tfiVar = (tfi) objectRef3.element;
                                            if (tfiVar == null) {
                                            }
                                            Result.m4889constructorimpl(unit4);
                                            mediaExtractor2 = (MediaExtractor) objectRef.element;
                                            if (mediaExtractor2 == null) {
                                            }
                                            Result.m4889constructorimpl(unit3);
                                            mediaExtractor = (MediaExtractor) objectRef2.element;
                                            if (mediaExtractor == null) {
                                            }
                                            Result.m4889constructorimpl(unit2);
                                            throw th;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        objectRef6 = objectRef4;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    obj2 = objectRef4;
                                    unit = null;
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                unit = null;
                                th = th;
                                Result.Companion companion22 = Result.INSTANCE;
                                tfiVar2 = (tfi) objectRef3.element;
                                if (tfiVar2 == null) {
                                }
                                Result.m4889constructorimpl(unit6);
                                iylVar2 = (iyl) objectRef4.element;
                                if (iylVar2 == null) {
                                }
                                Result.m4889constructorimpl(unit5);
                                tfiVar = (tfi) objectRef3.element;
                                if (tfiVar == null) {
                                }
                                Result.m4889constructorimpl(unit4);
                                mediaExtractor2 = (MediaExtractor) objectRef.element;
                                if (mediaExtractor2 == null) {
                                }
                                Result.m4889constructorimpl(unit3);
                                mediaExtractor = (MediaExtractor) objectRef2.element;
                                if (mediaExtractor == null) {
                                }
                                Result.m4889constructorimpl(unit2);
                                throw th;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            obj2 = coroutine_suspended;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        unit = null;
                        th = th;
                        Result.Companion companion222 = Result.INSTANCE;
                        tfiVar2 = (tfi) objectRef3.element;
                        if (tfiVar2 == null) {
                        }
                        Result.m4889constructorimpl(unit6);
                        iylVar2 = (iyl) objectRef4.element;
                        if (iylVar2 == null) {
                        }
                        Result.m4889constructorimpl(unit5);
                        tfiVar = (tfi) objectRef3.element;
                        if (tfiVar == null) {
                        }
                        Result.m4889constructorimpl(unit4);
                        mediaExtractor2 = (MediaExtractor) objectRef.element;
                        if (mediaExtractor2 == null) {
                        }
                        Result.m4889constructorimpl(unit3);
                        mediaExtractor = (MediaExtractor) objectRef2.element;
                        if (mediaExtractor == null) {
                        }
                        Result.m4889constructorimpl(unit2);
                        throw th;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    unit = null;
                    th = th;
                    Result.Companion companion2222 = Result.INSTANCE;
                    tfiVar2 = (tfi) objectRef3.element;
                    if (tfiVar2 == null) {
                    }
                    Result.m4889constructorimpl(unit6);
                    iylVar2 = (iyl) objectRef4.element;
                    if (iylVar2 == null) {
                    }
                    Result.m4889constructorimpl(unit5);
                    tfiVar = (tfi) objectRef3.element;
                    if (tfiVar == null) {
                    }
                    Result.m4889constructorimpl(unit4);
                    mediaExtractor2 = (MediaExtractor) objectRef.element;
                    if (mediaExtractor2 == null) {
                    }
                    Result.m4889constructorimpl(unit3);
                    mediaExtractor = (MediaExtractor) objectRef2.element;
                    if (mediaExtractor == null) {
                    }
                    Result.m4889constructorimpl(unit2);
                    throw th;
                }
            } catch (Throwable th10) {
                th = th10;
            }
        } else if (i14 == 1) {
            int i16 = this.I$10;
            int i17 = this.I$9;
            int i18 = this.I$8;
            int i19 = this.I$7;
            int i20 = this.I$6;
            int i21 = this.I$5;
            int i22 = this.I$4;
            int i23 = this.I$3;
            i = 2;
            int i24 = this.I$2;
            int i25 = i16;
            long j7 = this.J$4;
            unit = null;
            long j8 = this.J$3;
            long j9 = this.J$2;
            long j10 = this.J$1;
            int i26 = this.I$1;
            long j11 = j10;
            int i27 = this.I$0;
            long j12 = this.J$0;
            ExportSession exportSession2 = (ExportSession) this.L$8;
            MediaFormat mediaFormat3 = (MediaFormat) this.L$7;
            ExportSession exportSession3 = exportSession2;
            MediaFormat mediaFormat4 = (MediaFormat) this.L$6;
            Ref.ObjectRef objectRef13 = (Ref.ObjectRef) this.L$5;
            Ref.ObjectRef objectRef14 = (Ref.ObjectRef) this.L$4;
            Ref.ObjectRef objectRef15 = (Ref.ObjectRef) this.L$3;
            Ref.ObjectRef objectRef16 = (Ref.ObjectRef) this.L$2;
            Ref.ObjectRef objectRef17 = (Ref.ObjectRef) this.L$1;
            try {
                ResultKt.throwOnFailure(obj);
                int i28 = i23;
                long j13 = j12;
                objectRef7 = objectRef14;
                j3 = j8;
                int i29 = i20;
                Object obj4 = coroutine_suspended;
                objectRef10 = objectRef17;
                int i30 = 1;
                str = "x";
                long j14 = j7;
                i2 = i24;
                MediaFormat mediaFormat5 = mediaFormat3;
                i9 = i17;
                i7 = i19;
                int i31 = i22;
                objectRef11 = objectRef13;
                iB2 = i26;
                Ref.ObjectRef objectRef18 = objectRef16;
                long j15 = j9;
                i6 = i29;
                i3 = i21;
                iB = i27;
                objectRef8 = objectRef15;
                long j16 = j11;
                mediaFormat2 = mediaFormat4;
                j = j14;
                long j17 = j15;
                j2 = j13;
                i8 = i28;
                i9 += i30;
                i4 = i18;
                obj3 = obj4;
                totalFrames = i25;
                exportSession = exportSession3;
                j4 = j17;
                mediaFormat = mediaFormat5;
                i5 = i31;
                objectRef9 = objectRef18;
                coroutineScope = coroutineScope2;
                j5 = j16;
                if (i9 >= totalFrames) {
                    j16 = j5;
                    try {
                        jA = exportSession.a(i9);
                        i13 = totalFrames;
                    } catch (Throwable th11) {
                        th = th11;
                        objectRef = objectRef10;
                        objectRef5 = objectRef11;
                        objectRef4 = objectRef7;
                        unit = null;
                    }
                    if (((tfi) objectRef8.element).c(jA)) {
                        int i32 = i8;
                        int i33 = iB2;
                        int i34 = iB;
                        ((iyl) objectRef7.element).b(exportSession.s(i9));
                        ((tfi) objectRef8.element).i((EGLSurface) objectRef11.element, jA);
                        ((iyl) objectRef7.element).a(false);
                        int i35 = i4 + 1;
                        int iCoerceIn = RangesKt.coerceIn(((i9 + 1) * 100) / exportSession.getTotalFrames(), 0, 100);
                        MainCoroutineDispatcher main = Dispatchers.getMain();
                        AnonymousClass6 anonymousClass6 = new AnonymousClass6(this.$onProgress, iCoerceIn, null);
                        coroutineScope2 = coroutineScope;
                        this.L$0 = coroutineScope2;
                        this.L$1 = objectRef10;
                        this.L$2 = objectRef9;
                        this.L$3 = objectRef8;
                        this.L$4 = objectRef7;
                        this.L$5 = objectRef11;
                        this.L$6 = SpillingKt.nullOutSpilledVariable(mediaFormat2);
                        this.L$7 = SpillingKt.nullOutSpilledVariable(mediaFormat);
                        this.L$8 = exportSession;
                        this.J$0 = j2;
                        this.I$0 = i34;
                        i26 = i33;
                        this.I$1 = i26;
                        j13 = j2;
                        this.J$1 = j16;
                        long j18 = j4;
                        this.J$2 = j18;
                        long j19 = j3;
                        this.J$3 = j19;
                        j3 = j19;
                        j14 = j;
                        this.J$4 = j14;
                        ExportSession exportSession4 = exportSession;
                        int i36 = i2;
                        this.I$2 = i36;
                        i2 = i36;
                        this.I$3 = i32;
                        i28 = i32;
                        int i37 = i5;
                        this.I$4 = i37;
                        int i38 = i3;
                        this.I$5 = i38;
                        int i39 = i6;
                        this.I$6 = i39;
                        int i40 = i7;
                        this.I$7 = i40;
                        this.I$8 = i35;
                        this.I$9 = i9;
                        int i41 = i9;
                        this.I$10 = i13;
                        this.J$5 = jA;
                        this.I$11 = iCoerceIn;
                        i30 = 1;
                        this.label = 1;
                        obj4 = obj3;
                        if (BuildersKt.withContext(main, anonymousClass6, this) != obj4) {
                            i22 = i37;
                            mediaFormat3 = mediaFormat;
                            objectRef13 = objectRef11;
                            i19 = i40;
                            i27 = i34;
                            i21 = i38;
                            Ref.ObjectRef objectRef19 = objectRef9;
                            i18 = i35;
                            i17 = i41;
                            objectRef15 = objectRef8;
                            objectRef16 = objectRef19;
                            i29 = i39;
                            j9 = j18;
                            exportSession3 = exportSession4;
                            mediaFormat4 = mediaFormat2;
                            j11 = j16;
                            i25 = i13;
                            MediaFormat mediaFormat52 = mediaFormat3;
                            i9 = i17;
                            i7 = i19;
                            int i312 = i22;
                            objectRef11 = objectRef13;
                            iB2 = i26;
                            Ref.ObjectRef objectRef182 = objectRef16;
                            long j152 = j9;
                            i6 = i29;
                            i3 = i21;
                            iB = i27;
                            objectRef8 = objectRef15;
                            long j162 = j11;
                            mediaFormat2 = mediaFormat4;
                            j = j14;
                            long j172 = j152;
                            j2 = j13;
                            i8 = i28;
                            i9 += i30;
                            i4 = i18;
                            obj3 = obj4;
                            totalFrames = i25;
                            exportSession = exportSession3;
                            j4 = j172;
                            mediaFormat = mediaFormat52;
                            i5 = i312;
                            objectRef9 = objectRef182;
                            coroutineScope = coroutineScope2;
                            j5 = j162;
                            if (i9 >= totalFrames) {
                            }
                        }
                        return obj4;
                    }
                    i28 = i8;
                    tho.e(sfi.c(null), "frame not ready index=" + i9 + " ptsUs=" + jA);
                    objectRef182 = objectRef9;
                    coroutineScope2 = coroutineScope;
                    i25 = i13;
                    obj4 = obj3;
                    iB2 = iB2;
                    i18 = i4;
                    i312 = i5;
                    mediaFormat52 = mediaFormat;
                    j172 = j4;
                    exportSession3 = exportSession;
                    i30 = 1;
                    i8 = i28;
                    i9 += i30;
                    i4 = i18;
                    obj3 = obj4;
                    totalFrames = i25;
                    exportSession = exportSession3;
                    j4 = j172;
                    mediaFormat = mediaFormat52;
                    i5 = i312;
                    objectRef9 = objectRef182;
                    coroutineScope = coroutineScope2;
                    j5 = j162;
                    if (i9 >= totalFrames) {
                        long j20 = j5;
                        int i42 = i8;
                        long j21 = j2;
                        int i43 = iB2;
                        CoroutineScope coroutineScope3 = coroutineScope;
                        long j22 = j;
                        int i44 = i5;
                        obj4 = obj3;
                        ExportSession exportSession5 = exportSession;
                        int i45 = i7;
                        try {
                            ((iyl) objectRef7.element).a(true);
                            ((tfi) objectRef8.element).d();
                            if (i4 > 0) {
                                MainCoroutineDispatcher main2 = Dispatchers.getMain();
                                try {
                                    AnonymousClass8 anonymousClass8 = new AnonymousClass8(this.$onProgress, null);
                                    this.L$0 = coroutineScope3;
                                    this.L$1 = objectRef10;
                                    this.L$2 = objectRef9;
                                    this.L$3 = objectRef8;
                                    this.L$4 = objectRef7;
                                    this.L$5 = objectRef11;
                                    this.L$6 = SpillingKt.nullOutSpilledVariable(mediaFormat2);
                                    this.L$7 = SpillingKt.nullOutSpilledVariable(mediaFormat);
                                    this.L$8 = SpillingKt.nullOutSpilledVariable(exportSession5);
                                    objectRef12 = objectRef10;
                                    j6 = j21;
                                    try {
                                        this.J$0 = j6;
                                        this.I$0 = iB;
                                        this.I$1 = i43;
                                        this.J$1 = j20;
                                        this.J$2 = j4;
                                        this.J$3 = j3;
                                        this.J$4 = j22;
                                        this.I$2 = i2;
                                        this.I$3 = i42;
                                        this.I$4 = i44;
                                        this.I$5 = i3;
                                        i10 = i6;
                                        this.I$6 = i10;
                                        this.I$7 = i45;
                                        int i46 = i4;
                                        this.I$8 = i46;
                                        this.label = i;
                                        if (BuildersKt.withContext(main2, anonymousClass8, this) != obj4) {
                                            objectRef = objectRef12;
                                            i11 = i45;
                                            i12 = i46;
                                            objectRef5 = objectRef11;
                                            objectRef4 = objectRef7;
                                            objectRef2 = objectRef9;
                                            objectRef3 = objectRef8;
                                            long jCurrentTimeMillis2 = System.currentTimeMillis() - j6;
                                            unit = null;
                                            tho.a(sfi.c(null), "export cost=" + jCurrentTimeMillis2 + "ms frames=" + i12 + " " + i10 + str + i11);
                                            SideBySideVideoExportResult sideBySideVideoExportResult = new SideBySideVideoExportResult(this.$outputFile, i12, i10, i11, jCurrentTimeMillis2);
                                            Result.Companion companion3 = Result.INSTANCE;
                                            tfiVar4 = (tfi) objectRef3.element;
                                            if (tfiVar4 == null) {
                                            }
                                            Result.m4889constructorimpl(unit11);
                                            iylVar3 = (iyl) objectRef4.element;
                                            if (iylVar3 == null) {
                                            }
                                            Result.m4889constructorimpl(unit10);
                                            tfiVar3 = (tfi) objectRef3.element;
                                            if (tfiVar3 == null) {
                                            }
                                            Result.m4889constructorimpl(unit9);
                                            mediaExtractor4 = (MediaExtractor) objectRef.element;
                                            if (mediaExtractor4 == null) {
                                            }
                                            Result.m4889constructorimpl(unit8);
                                            mediaExtractor3 = (MediaExtractor) objectRef2.element;
                                            if (mediaExtractor3 == null) {
                                            }
                                            Result.m4889constructorimpl(unit7);
                                            return sideBySideVideoExportResult;
                                        }
                                        return obj4;
                                    } catch (Throwable th12) {
                                        th = th12;
                                        unit = null;
                                        th = th;
                                        objectRef = objectRef12;
                                        objectRef5 = objectRef11;
                                        objectRef4 = objectRef7;
                                        objectRef2 = objectRef9;
                                        objectRef3 = objectRef8;
                                        Result.Companion companion22222 = Result.INSTANCE;
                                        tfiVar2 = (tfi) objectRef3.element;
                                        if (tfiVar2 == null) {
                                        }
                                        Result.m4889constructorimpl(unit6);
                                        iylVar2 = (iyl) objectRef4.element;
                                        if (iylVar2 == null) {
                                        }
                                        Result.m4889constructorimpl(unit5);
                                        tfiVar = (tfi) objectRef3.element;
                                        if (tfiVar == null) {
                                        }
                                        Result.m4889constructorimpl(unit4);
                                        mediaExtractor2 = (MediaExtractor) objectRef.element;
                                        if (mediaExtractor2 == null) {
                                        }
                                        Result.m4889constructorimpl(unit3);
                                        mediaExtractor = (MediaExtractor) objectRef2.element;
                                        if (mediaExtractor == null) {
                                        }
                                        Result.m4889constructorimpl(unit2);
                                        throw th;
                                    }
                                } catch (Throwable th13) {
                                    th = th13;
                                    objectRef12 = objectRef10;
                                    unit = null;
                                }
                            } else {
                                objectRef12 = objectRef10;
                                unit = null;
                                try {
                                    throw new IllegalArgumentException("未成功编码任何帧，请检查解码/GL 同步");
                                } catch (Throwable th14) {
                                    th = th14;
                                }
                            }
                        } catch (Throwable th15) {
                            th = th15;
                            objectRef12 = objectRef10;
                        }
                        th = th;
                        objectRef = objectRef12;
                        objectRef5 = objectRef11;
                        objectRef4 = objectRef7;
                        objectRef2 = objectRef9;
                        objectRef3 = objectRef8;
                    }
                }
            } catch (Throwable th16) {
                th = th16;
                objectRef = objectRef17;
                objectRef5 = objectRef13;
                objectRef4 = objectRef14;
                objectRef3 = objectRef15;
                objectRef2 = objectRef16;
                th = th;
                Result.Companion companion222222 = Result.INSTANCE;
                tfiVar2 = (tfi) objectRef3.element;
                if (tfiVar2 == null) {
                }
                Result.m4889constructorimpl(unit6);
                iylVar2 = (iyl) objectRef4.element;
                if (iylVar2 == null) {
                }
                Result.m4889constructorimpl(unit5);
                tfiVar = (tfi) objectRef3.element;
                if (tfiVar == null) {
                }
                Result.m4889constructorimpl(unit4);
                mediaExtractor2 = (MediaExtractor) objectRef.element;
                if (mediaExtractor2 == null) {
                }
                Result.m4889constructorimpl(unit3);
                mediaExtractor = (MediaExtractor) objectRef2.element;
                if (mediaExtractor == null) {
                }
                Result.m4889constructorimpl(unit2);
                throw th;
            }
        } else {
            if (i14 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i12 = this.I$8;
            i11 = this.I$7;
            i10 = this.I$6;
            j6 = this.J$0;
            objectRef5 = (Ref.ObjectRef) this.L$5;
            objectRef4 = (Ref.ObjectRef) this.L$4;
            objectRef3 = (Ref.ObjectRef) this.L$3;
            objectRef2 = (Ref.ObjectRef) this.L$2;
            objectRef = (Ref.ObjectRef) this.L$1;
            try {
                ResultKt.throwOnFailure(obj);
                str = "x";
                try {
                    long jCurrentTimeMillis22 = System.currentTimeMillis() - j6;
                    unit = null;
                    try {
                        tho.a(sfi.c(null), "export cost=" + jCurrentTimeMillis22 + "ms frames=" + i12 + " " + i10 + str + i11);
                        SideBySideVideoExportResult sideBySideVideoExportResult2 = new SideBySideVideoExportResult(this.$outputFile, i12, i10, i11, jCurrentTimeMillis22);
                        try {
                            Result.Companion companion32 = Result.INSTANCE;
                            tfiVar4 = (tfi) objectRef3.element;
                            if (tfiVar4 == null) {
                                tfiVar4.h((EGLSurface) objectRef5.element);
                                unit11 = Unit.INSTANCE;
                            } else {
                                unit11 = null;
                            }
                            Result.m4889constructorimpl(unit11);
                        } catch (Throwable th17) {
                            Result.Companion companion4 = Result.INSTANCE;
                            Result.m4889constructorimpl(ResultKt.createFailure(th17));
                        }
                        try {
                            iylVar3 = (iyl) objectRef4.element;
                            if (iylVar3 == null) {
                                iylVar3.d();
                                unit10 = Unit.INSTANCE;
                            } else {
                                unit10 = null;
                            }
                            Result.m4889constructorimpl(unit10);
                        } catch (Throwable th18) {
                            Result.Companion companion5 = Result.INSTANCE;
                            Result.m4889constructorimpl(ResultKt.createFailure(th18));
                        }
                        try {
                            tfiVar3 = (tfi) objectRef3.element;
                            if (tfiVar3 == null) {
                                tfiVar3.g();
                                unit9 = Unit.INSTANCE;
                            } else {
                                unit9 = null;
                            }
                            Result.m4889constructorimpl(unit9);
                        } catch (Throwable th19) {
                            Result.Companion companion6 = Result.INSTANCE;
                            Result.m4889constructorimpl(ResultKt.createFailure(th19));
                        }
                        try {
                            mediaExtractor4 = (MediaExtractor) objectRef.element;
                            if (mediaExtractor4 == null) {
                                mediaExtractor4.release();
                                unit8 = Unit.INSTANCE;
                            } else {
                                unit8 = null;
                            }
                            Result.m4889constructorimpl(unit8);
                        } catch (Throwable th20) {
                            Result.Companion companion7 = Result.INSTANCE;
                            Result.m4889constructorimpl(ResultKt.createFailure(th20));
                        }
                        try {
                            mediaExtractor3 = (MediaExtractor) objectRef2.element;
                            if (mediaExtractor3 == null) {
                                mediaExtractor3.release();
                                unit7 = Unit.INSTANCE;
                            } else {
                                unit7 = null;
                            }
                            Result.m4889constructorimpl(unit7);
                        } catch (Throwable th21) {
                            Result.Companion companion8 = Result.INSTANCE;
                            Result.m4889constructorimpl(ResultKt.createFailure(th21));
                        }
                        return sideBySideVideoExportResult2;
                    } catch (Throwable th22) {
                        th = th22;
                        th = th;
                        Result.Companion companion2222222 = Result.INSTANCE;
                        tfiVar2 = (tfi) objectRef3.element;
                        if (tfiVar2 == null) {
                        }
                        Result.m4889constructorimpl(unit6);
                        iylVar2 = (iyl) objectRef4.element;
                        if (iylVar2 == null) {
                        }
                        Result.m4889constructorimpl(unit5);
                        tfiVar = (tfi) objectRef3.element;
                        if (tfiVar == null) {
                        }
                        Result.m4889constructorimpl(unit4);
                        mediaExtractor2 = (MediaExtractor) objectRef.element;
                        if (mediaExtractor2 == null) {
                        }
                        Result.m4889constructorimpl(unit3);
                        mediaExtractor = (MediaExtractor) objectRef2.element;
                        if (mediaExtractor == null) {
                        }
                        Result.m4889constructorimpl(unit2);
                        throw th;
                    }
                } catch (Throwable th23) {
                    th = th23;
                    unit = null;
                    th = th;
                    Result.Companion companion22222222 = Result.INSTANCE;
                    tfiVar2 = (tfi) objectRef3.element;
                    if (tfiVar2 == null) {
                    }
                    Result.m4889constructorimpl(unit6);
                    iylVar2 = (iyl) objectRef4.element;
                    if (iylVar2 == null) {
                    }
                    Result.m4889constructorimpl(unit5);
                    tfiVar = (tfi) objectRef3.element;
                    if (tfiVar == null) {
                    }
                    Result.m4889constructorimpl(unit4);
                    mediaExtractor2 = (MediaExtractor) objectRef.element;
                    if (mediaExtractor2 == null) {
                    }
                    Result.m4889constructorimpl(unit3);
                    mediaExtractor = (MediaExtractor) objectRef2.element;
                    if (mediaExtractor == null) {
                    }
                    Result.m4889constructorimpl(unit2);
                    throw th;
                }
            } catch (Throwable th24) {
                th = th24;
                unit = null;
            }
        }
        try {
            Result.Companion companion222222222 = Result.INSTANCE;
            tfiVar2 = (tfi) objectRef3.element;
            if (tfiVar2 == null) {
                tfiVar2.h((EGLSurface) objectRef5.element);
                unit6 = Unit.INSTANCE;
            } else {
                unit6 = unit;
            }
            Result.m4889constructorimpl(unit6);
        } catch (Throwable th25) {
            Result.Companion companion9 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th25));
        }
        try {
            iylVar2 = (iyl) objectRef4.element;
            if (iylVar2 == null) {
                iylVar2.d();
                unit5 = Unit.INSTANCE;
            } else {
                unit5 = unit;
            }
            Result.m4889constructorimpl(unit5);
        } catch (Throwable th26) {
            Result.Companion companion10 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th26));
        }
        try {
            tfiVar = (tfi) objectRef3.element;
            if (tfiVar == null) {
                tfiVar.g();
                unit4 = Unit.INSTANCE;
            } else {
                unit4 = unit;
            }
            Result.m4889constructorimpl(unit4);
        } catch (Throwable th27) {
            Result.Companion companion11 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th27));
        }
        try {
            mediaExtractor2 = (MediaExtractor) objectRef.element;
            if (mediaExtractor2 == null) {
                mediaExtractor2.release();
                unit3 = Unit.INSTANCE;
            } else {
                unit3 = unit;
            }
            Result.m4889constructorimpl(unit3);
        } catch (Throwable th28) {
            Result.Companion companion12 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th28));
        }
        try {
            mediaExtractor = (MediaExtractor) objectRef2.element;
            if (mediaExtractor == null) {
                mediaExtractor.release();
                unit2 = Unit.INSTANCE;
            } else {
                unit2 = unit;
            }
            Result.m4889constructorimpl(unit2);
            throw th;
        } catch (Throwable th29) {
            Result.Companion companion13 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th29));
            throw th;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SideBySideVideoExportResult> continuation) {
        return ((SideBySideExportEngine$export$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
