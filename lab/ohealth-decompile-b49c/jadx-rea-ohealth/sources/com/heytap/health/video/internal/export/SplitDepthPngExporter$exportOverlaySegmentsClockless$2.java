package com.heytap.health.video.internal.export;

import android.graphics.Bitmap;
import com.heytap.health.video.api.ExportFrameTrack;
import com.heytap.health.video.internal.export.a;
import com.heytap.health.video.model.ExportImageFormat;
import com.oplus.aiunit.vision.ExportFramesResult;
import com.oplus.aiunit.vision.ExportPresentationShape;
import com.oplus.aiunit.vision.SegmentRequest;
import com.oplus.aiunit.vision.TextureWindowState;
import com.oplus.aiunit.vision.db7;
import com.oplus.aiunit.vision.ea7;
import com.oplus.aiunit.vision.ha7;
import com.oplus.aiunit.vision.i97;
import com.oplus.aiunit.vision.iho;
import com.oplus.aiunit.vision.mzd;
import com.oplus.aiunit.vision.qc3;
import com.oplus.aiunit.vision.ra7;
import com.oplus.aiunit.vision.rb7;
import com.oplus.aiunit.vision.sa7;
import com.oplus.aiunit.vision.ta7;
import com.oplus.aiunit.vision.tho;
import com.oplus.aiunit.vision.wuj;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/oplus/aiunit/vision/ia7;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/oplus/aiunit/vision/ia7;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.video.internal.export.SplitDepthPngExporter$exportOverlaySegmentsClockless$2", f = "SplitDepthPngExporter.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {717}, m = "invokeSuspend", n = {"$this$withSession", "pipeline", "outputRoot", "textureSession", "writePool", "trackTally", "outputRootResolved", "bgDir", "portraitDir", "localPipeline", "portraitFormat", "bgFormat", "pngSizeLock", "textures", "stem", "t0", "outWidth", "outHeight", "produced"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "J$0", "I$0", "I$1", "I$2"})
@SourceDebugExtension({"SMAP\nSplitDepthPngExporter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SplitDepthPngExporter.kt\ncom/heytap/health/video/internal/export/SplitDepthPngExporter$exportOverlaySegmentsClockless$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,937:1\n1#2:938\n1374#3:939\n1460#3,5:940\n1563#3:945\n1634#3,3:946\n*S KotlinDebug\n*F\n+ 1 SplitDepthPngExporter.kt\ncom/heytap/health/video/internal/export/SplitDepthPngExporter$exportOverlaySegmentsClockless$2\n*L\n666#1:939\n666#1:940,5\n721#1:945\n721#1:946,3\n*E\n"})
/* loaded from: classes10.dex */
public final class SplitDepthPngExporter$exportOverlaySegmentsClockless$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ExportFramesResult>, Object> {
    final /* synthetic */ ExportImageFormat $bgImageFormat;
    final /* synthetic */ Integer $exportHeight;
    final /* synthetic */ Integer $exportWidth;
    final /* synthetic */ ExportImageFormat $imageFormat;
    final /* synthetic */ int $maxImageBytes;
    final /* synthetic */ Function2<Integer, Continuation<? super Unit>, Object> $onProgress;
    final /* synthetic */ sa7.a.Sequence $outputSpec;
    final /* synthetic */ ExportPresentationShape $presentationShape;
    final /* synthetic */ List<SegmentRequest> $segments;
    int I$0;
    int I$1;
    int I$2;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$13;
    Object L$14;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    final /* synthetic */ SplitDepthPngExporter this$0;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.video.internal.export.SplitDepthPngExporter$exportOverlaySegmentsClockless$2$2, reason: invalid class name */
    public static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Unit> {
        public AnonymousClass2(Object obj) {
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
    @DebugMetadata(c = "com.heytap.health.video.internal.export.SplitDepthPngExporter$exportOverlaySegmentsClockless$2$5", f = "SplitDepthPngExporter.kt", i = {}, l = {717}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.video.internal.export.SplitDepthPngExporter$exportOverlaySegmentsClockless$2$5, reason: invalid class name */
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
    public SplitDepthPngExporter$exportOverlaySegmentsClockless$2(List<SegmentRequest> list, SplitDepthPngExporter splitDepthPngExporter, Integer num, Integer num2, sa7.a.Sequence sequence, ExportPresentationShape exportPresentationShape, ExportImageFormat exportImageFormat, ExportImageFormat exportImageFormat2, int i, Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super SplitDepthPngExporter$exportOverlaySegmentsClockless$2> continuation) {
        super(2, continuation);
        this.$segments = list;
        this.this$0 = splitDepthPngExporter;
        this.$exportWidth = num;
        this.$exportHeight = num2;
        this.$outputSpec = sequence;
        this.$presentationShape = exportPresentationShape;
        this.$imageFormat = exportImageFormat;
        this.$bgImageFormat = exportImageFormat2;
        this.$maxImageBytes = i;
        this.$onProgress = function2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invokeSuspend$lambda$1(SplitDepthPngExporter splitDepthPngExporter) {
        return splitDepthPngExporter.exportRun.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$4(ExportImageFormat exportImageFormat, a.C0408a c0408a, Bitmap bitmap, File file, int i) {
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
        SplitDepthPngExporter$exportOverlaySegmentsClockless$2 splitDepthPngExporter$exportOverlaySegmentsClockless$2 = new SplitDepthPngExporter$exportOverlaySegmentsClockless$2(this.$segments, this.this$0, this.$exportWidth, this.$exportHeight, this.$outputSpec, this.$presentationShape, this.$imageFormat, this.$bgImageFormat, this.$maxImageBytes, this.$onProgress, continuation);
        splitDepthPngExporter$exportOverlaySegmentsClockless$2.L$0 = obj;
        return splitDepthPngExporter$exportOverlaySegmentsClockless$2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x02b6, code lost:
    
        r18 = r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0469 A[Catch: all -> 0x046f, TryCatch #6 {all -> 0x046f, blocks: (B:134:0x0461, B:136:0x0469, B:140:0x0472), top: B:158:0x0461 }] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0471  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0447 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0413 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r18v1, types: [T, com.oplus.aiunit.vision.qc3, java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Ref.ObjectRef objectRef;
        rb7 rb7Var;
        Throwable th;
        ha7 ha7Var;
        mzd mzdVar;
        File file;
        File fileComponent3;
        mzd mzdVar2;
        a.C0408a c0408a;
        ExportImageFormat exportImageFormat;
        a.C0408a c0408a2;
        long j;
        int i;
        qc3 qc3Var;
        int i2;
        int i3;
        File file2;
        long j2;
        File file3;
        Object objM4889constructorimpl;
        Object objM4889constructorimpl2;
        qc3 qc3Var2;
        Unit unit;
        Object objM4889constructorimpl3;
        Object objM4889constructorimpl4;
        Unit unit2;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = this.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$segments.isEmpty()) {
                throw new IllegalArgumentException("overlay segments empty");
            }
            objectRef = new Ref.ObjectRef();
            final SplitDepthPngExporter splitDepthPngExporter = this.this$0;
            ha7 ha7Var2 = new ha7(0, 0, new Function0() { // from class: com.heytap.health.video.internal.export.n
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(SplitDepthPngExporter$exportOverlaySegmentsClockless$2.invokeSuspend$lambda$1(splitDepthPngExporter));
                }
            }, 3, null);
            rb7Var = new rb7();
            try {
                this.this$0.exportRun.a();
                long jCurrentTimeMillis = System.currentTimeMillis();
                Integer num = this.$exportWidth;
                int iCoerceAtLeast = num != null ? RangesKt.coerceAtLeast(num.intValue(), 1) : 1;
                Integer num2 = this.$exportHeight;
                int iCoerceAtLeast2 = num2 != null ? RangesKt.coerceAtLeast(num2.intValue(), 1) : 1;
                Triple<File, File, File> tripleD = ra7.a.d(this.$outputSpec);
                File fileComponent1 = tripleD.component1();
                File fileComponent2 = tripleD.component2();
                fileComponent3 = tripleD.component3();
                try {
                    ?? qc3Var3 = new qc3(this.this$0.context, iCoerceAtLeast, iCoerceAtLeast2, iCoerceAtLeast, iCoerceAtLeast2, iCoerceAtLeast, iCoerceAtLeast2, 0, 3, new TextureWindowState(0.0f, 0.0f, 0.0f, 0.0f, 15, null), false, null, null, false, null, false, 0.0f, 0.0f, false, false, false, false, false, null, db7.a(this.$presentationShape), null, null, iho.a.i(), 117177344, null);
                    int i5 = iCoerceAtLeast2;
                    objectRef.element = qc3Var3;
                    Intrinsics.checkNotNull(qc3Var3);
                    qc3Var3.k0();
                    mzd mzdVar3 = new mzd(this.this$0.context, new AnonymousClass2(qc3Var3));
                    List<SegmentRequest> list = this.$segments;
                    ArrayList arrayList = new ArrayList();
                    for (Iterator it = list.iterator(); it.hasNext(); it = it) {
                        CollectionsKt.addAll(arrayList, ((SegmentRequest) it.next()).d());
                    }
                    mzdVar3.s(arrayList);
                    try {
                        ExportImageFormat exportImageFormat2 = this.$imageFormat;
                        ExportImageFormat exportImageFormat3 = this.$bgImageFormat;
                        ExportImageFormat exportImageFormat4 = exportImageFormat3 == null ? exportImageFormat2 : exportImageFormat3;
                        if (exportImageFormat2 == ExportImageFormat.PNG) {
                            try {
                                exportImageFormat = exportImageFormat2;
                                c0408a = new a.C0408a(this.$maxImageBytes);
                            } catch (Throwable th2) {
                                th = th2;
                                mzdVar = mzdVar3;
                                ha7Var = ha7Var2;
                                file = fileComponent1;
                                if (mzdVar != null) {
                                }
                                if (this.this$0.exportRun.b()) {
                                }
                                Result.Companion companion = Result.INSTANCE;
                                qc3Var2 = (qc3) objectRef.element;
                                if (qc3Var2 == null) {
                                }
                                Result.m4889constructorimpl(unit);
                                throw th;
                            }
                        } else {
                            exportImageFormat = exportImageFormat2;
                            c0408a = null;
                        }
                        qc3 qc3Var4 = qc3Var3;
                        mzdVar3.y(0L);
                        String strA = this.$outputSpec.a(0);
                        Iterator<SegmentRequest> it2 = this.$segments.iterator();
                        int i6 = 0;
                        while (true) {
                            if (!it2.hasNext()) {
                                c0408a2 = c0408a;
                                mzdVar2 = mzdVar3;
                                j = jCurrentTimeMillis;
                                i = iCoerceAtLeast;
                                qc3Var = qc3Var4;
                                break;
                            }
                            final a.C0408a c0408a3 = c0408a;
                            SegmentRequest next = it2.next();
                            mzd mzdVar4 = mzdVar3;
                            try {
                                if (this.this$0.exportRun.b()) {
                                    j = jCurrentTimeMillis;
                                    i = iCoerceAtLeast;
                                    qc3Var = qc3Var4;
                                    mzdVar2 = mzdVar4;
                                    c0408a2 = c0408a3;
                                    break;
                                }
                                Iterator<SegmentRequest> it3 = it2;
                                qc3Var = qc3Var4;
                                mzdVar2 = mzdVar4;
                                try {
                                    final Bitmap bitmapA = wuj.a(qc3Var4.h1(next.getTrack(), next.getBase(), next.d(), mzdVar4, false, false), next);
                                    i2 = i6;
                                    if (this.this$0.exportRun.b()) {
                                        if (!bitmapA.isRecycled()) {
                                            bitmapA.recycle();
                                        }
                                        j = jCurrentTimeMillis;
                                        i = iCoerceAtLeast;
                                        c0408a2 = c0408a3;
                                    } else if (ea7.a.a(bitmapA)) {
                                        if (!bitmapA.isRecycled()) {
                                            bitmapA.recycle();
                                        }
                                        mzdVar3 = mzdVar2;
                                        i6 = i2;
                                        it2 = it3;
                                        c0408a = c0408a3;
                                        qc3Var4 = qc3Var;
                                    } else {
                                        boolean z = next.getTrack() == ExportFrameTrack.BACKGROUND;
                                        File file4 = z ? fileComponent2 : fileComponent3;
                                        final ExportImageFormat exportImageFormat5 = z ? exportImageFormat4 : exportImageFormat;
                                        int i7 = iCoerceAtLeast;
                                        final File file5 = new File(file4, strA + "." + ta7.a(exportImageFormat5));
                                        rb7Var.b(next);
                                        final int i8 = this.$maxImageBytes;
                                        ha7Var2.i(new Function0() { // from class: com.heytap.health.video.internal.export.o
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return SplitDepthPngExporter$exportOverlaySegmentsClockless$2.invokeSuspend$lambda$4(exportImageFormat5, c0408a3, bitmapA, file5, i8);
                                            }
                                        });
                                        i6 = i2 + 1;
                                        mzdVar3 = mzdVar2;
                                        c0408a = c0408a3;
                                        it2 = it3;
                                        qc3Var4 = qc3Var;
                                        iCoerceAtLeast = i7;
                                        jCurrentTimeMillis = jCurrentTimeMillis;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    th = th;
                                    ha7Var = ha7Var2;
                                    file = fileComponent1;
                                    mzdVar = mzdVar2;
                                    if (mzdVar != null) {
                                    }
                                    if (this.this$0.exportRun.b()) {
                                    }
                                    Result.Companion companion2 = Result.INSTANCE;
                                    qc3Var2 = (qc3) objectRef.element;
                                    if (qc3Var2 == null) {
                                    }
                                    Result.m4889constructorimpl(unit);
                                    throw th;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                mzdVar2 = mzdVar4;
                                th = th;
                                ha7Var = ha7Var2;
                                file = fileComponent1;
                                mzdVar = mzdVar2;
                                if (mzdVar != null) {
                                    try {
                                        Result.Companion companion3 = Result.INSTANCE;
                                        mzdVar.u();
                                        objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
                                    } catch (Throwable th5) {
                                        Result.Companion companion4 = Result.INSTANCE;
                                        objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th5));
                                    }
                                    Result.m4888boximpl(objM4889constructorimpl);
                                }
                                if (this.this$0.exportRun.b()) {
                                    try {
                                        Result.Companion companion5 = Result.INSTANCE;
                                        ha7Var.h();
                                        objM4889constructorimpl2 = Result.m4889constructorimpl(Unit.INSTANCE);
                                    } catch (Throwable th6) {
                                        Result.Companion companion6 = Result.INSTANCE;
                                        objM4889constructorimpl2 = Result.m4889constructorimpl(ResultKt.createFailure(th6));
                                    }
                                    Result.m4888boximpl(objM4889constructorimpl2);
                                } else {
                                    i97.a.b(this.this$0.exportRun, file, ha7Var);
                                    Unit unit3 = Unit.INSTANCE;
                                }
                                Result.Companion companion22 = Result.INSTANCE;
                                qc3Var2 = (qc3) objectRef.element;
                                if (qc3Var2 == null) {
                                    qc3Var2.L0();
                                    unit = Unit.INSTANCE;
                                } else {
                                    unit = null;
                                }
                                Result.m4889constructorimpl(unit);
                                throw th;
                            }
                        }
                        i97.a.d(this.this$0.exportRun, fileComponent1, ha7Var2);
                        ha7Var2.f();
                        MainCoroutineDispatcher main = Dispatchers.getMain();
                        AnonymousClass5 anonymousClass5 = new AnonymousClass5(this.$onProgress, null);
                        this.L$0 = coroutineScope;
                        this.L$1 = objectRef;
                        this.L$2 = fileComponent1;
                        this.L$3 = mzdVar2;
                        this.L$4 = ha7Var2;
                        this.L$5 = rb7Var;
                        this.L$6 = fileComponent1;
                        this.L$7 = fileComponent2;
                        this.L$8 = fileComponent3;
                        this.L$9 = SpillingKt.nullOutSpilledVariable(qc3Var);
                        this.L$10 = SpillingKt.nullOutSpilledVariable(exportImageFormat);
                        this.L$11 = SpillingKt.nullOutSpilledVariable(exportImageFormat4);
                        this.L$12 = SpillingKt.nullOutSpilledVariable(c0408a2);
                        this.L$13 = SpillingKt.nullOutSpilledVariable(mzdVar2);
                        this.L$14 = SpillingKt.nullOutSpilledVariable(strA);
                        long j3 = j;
                        this.J$0 = j3;
                        this.I$0 = i;
                        this.I$1 = i5;
                        int i9 = i2;
                        this.I$2 = i9;
                        this.label = 1;
                        if (BuildersKt.withContext(main, anonymousClass5, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        i3 = i9;
                        file2 = fileComponent1;
                        j2 = j3;
                        mzdVar = mzdVar2;
                        ha7Var = ha7Var2;
                        file3 = fileComponent2;
                        file = file2;
                    } catch (Throwable th7) {
                        th = th7;
                        mzdVar2 = mzdVar3;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    ha7Var = ha7Var2;
                    file = fileComponent1;
                    mzdVar = null;
                }
            } catch (Throwable th9) {
                th = th9;
                ha7Var = ha7Var2;
                mzdVar = null;
                file = null;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i3 = this.I$2;
            j2 = this.J$0;
            fileComponent3 = (File) this.L$8;
            file3 = (File) this.L$7;
            File file6 = (File) this.L$6;
            rb7Var = (rb7) this.L$5;
            ha7Var = (ha7) this.L$4;
            mzdVar = (mzd) this.L$3;
            file = (File) this.L$2;
            objectRef = (Ref.ObjectRef) this.L$1;
            try {
                ResultKt.throwOnFailure(obj);
                file2 = file6;
            } catch (Throwable th10) {
                th = th10;
                if (mzdVar != null) {
                }
                if (this.this$0.exportRun.b()) {
                }
                try {
                    Result.Companion companion222 = Result.INSTANCE;
                    qc3Var2 = (qc3) objectRef.element;
                    if (qc3Var2 == null) {
                    }
                    Result.m4889constructorimpl(unit);
                    throw th;
                } catch (Throwable th11) {
                    Result.Companion companion7 = Result.INSTANCE;
                    Result.m4889constructorimpl(ResultKt.createFailure(th11));
                    throw th;
                }
            }
        }
        String str = this.this$0.tag;
        long jCurrentTimeMillis2 = System.currentTimeMillis() - j2;
        List<SegmentRequest> list2 = this.$segments;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it4 = list2.iterator();
        while (it4.hasNext()) {
            arrayList2.add(((SegmentRequest) it4.next()).getTrack());
        }
        tho.d(str, "exportOverlaySegmentsClockless cost=" + jCurrentTimeMillis2 + "ms tracks=" + arrayList2 + " produced=" + i3);
        ExportFramesResult exportFramesResult = new ExportFramesResult(file2, file3, fileComponent3, i3, rb7Var.c(file3, fileComponent3));
        if (mzdVar != null) {
            try {
                Result.Companion companion8 = Result.INSTANCE;
                mzdVar.u();
                objM4889constructorimpl3 = Result.m4889constructorimpl(Unit.INSTANCE);
            } catch (Throwable th12) {
                Result.Companion companion9 = Result.INSTANCE;
                objM4889constructorimpl3 = Result.m4889constructorimpl(ResultKt.createFailure(th12));
            }
            Result.m4888boximpl(objM4889constructorimpl3);
        }
        if (this.this$0.exportRun.b()) {
            i97.a.b(this.this$0.exportRun, file, ha7Var);
            Unit unit4 = Unit.INSTANCE;
        } else {
            try {
                Result.Companion companion10 = Result.INSTANCE;
                ha7Var.h();
                objM4889constructorimpl4 = Result.m4889constructorimpl(Unit.INSTANCE);
            } catch (Throwable th13) {
                Result.Companion companion11 = Result.INSTANCE;
                objM4889constructorimpl4 = Result.m4889constructorimpl(ResultKt.createFailure(th13));
            }
            Result.m4888boximpl(objM4889constructorimpl4);
        }
        try {
            Result.Companion companion12 = Result.INSTANCE;
            qc3 qc3Var5 = (qc3) objectRef.element;
            if (qc3Var5 != null) {
                qc3Var5.L0();
                unit2 = Unit.INSTANCE;
            } else {
                unit2 = null;
            }
            Result.m4889constructorimpl(unit2);
        } catch (Throwable th14) {
            Result.Companion companion13 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th14));
        }
        return exportFramesResult;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ExportFramesResult> continuation) {
        return ((SplitDepthPngExporter$exportOverlaySegmentsClockless$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
