package com.heytap.health.video.internal.export;

import android.graphics.Bitmap;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.video.internal.export.a;
import com.heytap.health.video.internal.export.b;
import com.heytap.health.video.model.ExportImageFormat;
import com.oplus.aiunit.vision.DepthStaticLayerExportSource;
import com.oplus.aiunit.vision.ExportFramesResult;
import com.oplus.aiunit.vision.ExportPresentationShape;
import com.oplus.aiunit.vision.PortraitOverlayFrames;
import com.oplus.aiunit.vision.TextureWindowState;
import com.oplus.aiunit.vision.db7;
import com.oplus.aiunit.vision.ha7;
import com.oplus.aiunit.vision.i97;
import com.oplus.aiunit.vision.iho;
import com.oplus.aiunit.vision.mb7;
import com.oplus.aiunit.vision.p97;
import com.oplus.aiunit.vision.qc3;
import com.oplus.aiunit.vision.ra7;
import com.oplus.aiunit.vision.sa7;
import com.oplus.aiunit.vision.sre;
import com.oplus.aiunit.vision.tho;
import java.io.File;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/oplus/aiunit/vision/ia7;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/oplus/aiunit/vision/ia7;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.video.internal.export.SplitDepthPngExporter$exportStaticLayersOnly$2", f = "SplitDepthPngExporter.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 6, 6, 6, 6}, l = {787, 819, 869, 869, 865, 869, 869}, m = "invokeSuspend", n = {"$this$withSession", "pipeline", "outputRoot", "writePool", "fg", "outputRootResolved", "bgDir", "portraitDir", "outputRoot", "t0", "outWidth", "outHeight", "renderWidth", "renderHeight", "$this$withSession", "pipeline", "outputRoot", "writePool", "fg", "outputRootResolved", "bgDir", "portraitDir", "outputRoot", "localPipeline", "portraitFormat", "bgFormat", "fileNameStem", "t0", "outWidth", "outHeight", "renderWidth", "renderHeight", "exportPtsUs", "$this$withSession", "pipeline", "outputRoot", "writePool", "$this$withSession", "pipeline", "outputRoot", "writePool", "$this$withSession", "pipeline", "outputRoot", "writePool", "fg", "outputRootResolved", "bgDir", "portraitDir", "outputRoot", "localPipeline", "portraitFormat", "bgFormat", "fileNameStem", "overlays", TtmlNode.TAG_LAYOUT, TypedValues.AttributesType.S_FRAME, "t0", "outWidth", "outHeight", "renderWidth", "renderHeight", "exportPtsUs", "$this$withSession", "pipeline", "outputRoot", "writePool", "$this$withSession", "pipeline", "outputRoot", "writePool"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "J$0", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "J$0", "I$0", "I$1", "I$2", "I$3", "J$1", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "J$0", "I$0", "I$1", "I$2", "I$3", "J$1", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"})
@SourceDebugExtension({"SMAP\nSplitDepthPngExporter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SplitDepthPngExporter.kt\ncom/heytap/health/video/internal/export/SplitDepthPngExporter$exportStaticLayersOnly$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,937:1\n1#2:938\n*E\n"})
/* loaded from: classes10.dex */
public final class SplitDepthPngExporter$exportStaticLayersOnly$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ExportFramesResult>, Object> {
    final /* synthetic */ ExportImageFormat $bgImageFormat;
    final /* synthetic */ String $cutoutColor;
    final /* synthetic */ boolean $cutoutEnabled;
    final /* synthetic */ boolean $depthEffectEnabled;
    final /* synthetic */ DepthStaticLayerExportSource $depthStaticLayerExportSource;
    final /* synthetic */ Integer $exportHeight;
    final /* synthetic */ Integer $exportWidth;
    final /* synthetic */ ExportImageFormat $imageFormat;
    final /* synthetic */ float $maskSoftness;
    final /* synthetic */ float $maskThreshold;
    final /* synthetic */ int $maxImageBytes;
    final /* synthetic */ Function2<Integer, Continuation<? super Unit>, Object> $onProgress;
    final /* synthetic */ sa7.a.Sequence $outputSpec;
    final /* synthetic */ sre $portraitTopOverlayCompositor;
    final /* synthetic */ ExportPresentationShape $presentationShape;
    final /* synthetic */ boolean $slotMaskExportEnabled;
    final /* synthetic */ TextureWindowState $textureWindowState;
    final /* synthetic */ boolean $userMaskEffectEnabled;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    long J$0;
    long J$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$13;
    Object L$14;
    Object L$15;
    Object L$16;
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

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.video.internal.export.SplitDepthPngExporter$exportStaticLayersOnly$2$2", f = "SplitDepthPngExporter.kt", i = {}, l = {865}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.video.internal.export.SplitDepthPngExporter$exportStaticLayersOnly$2$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<Integer, Continuation<? super Unit>, Object> $onProgress;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$onProgress = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$onProgress, continuation);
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
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SplitDepthPngExporter$exportStaticLayersOnly$2(SplitDepthPngExporter splitDepthPngExporter, DepthStaticLayerExportSource depthStaticLayerExportSource, Integer num, Integer num2, sa7.a.Sequence sequence, sre sreVar, ExportPresentationShape exportPresentationShape, TextureWindowState textureWindowState, boolean z, boolean z2, String str, boolean z3, float f, float f2, boolean z4, ExportImageFormat exportImageFormat, ExportImageFormat exportImageFormat2, int i, Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super SplitDepthPngExporter$exportStaticLayersOnly$2> continuation) {
        super(2, continuation);
        this.this$0 = splitDepthPngExporter;
        this.$depthStaticLayerExportSource = depthStaticLayerExportSource;
        this.$exportWidth = num;
        this.$exportHeight = num2;
        this.$outputSpec = sequence;
        this.$portraitTopOverlayCompositor = sreVar;
        this.$presentationShape = exportPresentationShape;
        this.$textureWindowState = textureWindowState;
        this.$slotMaskExportEnabled = z;
        this.$cutoutEnabled = z2;
        this.$cutoutColor = str;
        this.$userMaskEffectEnabled = z3;
        this.$maskThreshold = f;
        this.$maskSoftness = f2;
        this.$depthEffectEnabled = z4;
        this.$imageFormat = exportImageFormat;
        this.$bgImageFormat = exportImageFormat2;
        this.$maxImageBytes = i;
        this.$onProgress = function2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invokeSuspend$lambda$0(SplitDepthPngExporter splitDepthPngExporter) {
        return splitDepthPngExporter.exportRun.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1(ExportImageFormat exportImageFormat, int i, b.FrameBitmaps frameBitmaps, File file, File file2, String str, ExportImageFormat exportImageFormat2) {
        g.a(frameBitmaps, file, file2, str, exportImageFormat2, exportImageFormat, i, exportImageFormat == ExportImageFormat.PNG ? new a.C0408a(i) : null);
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SplitDepthPngExporter$exportStaticLayersOnly$2 splitDepthPngExporter$exportStaticLayersOnly$2 = new SplitDepthPngExporter$exportStaticLayersOnly$2(this.this$0, this.$depthStaticLayerExportSource, this.$exportWidth, this.$exportHeight, this.$outputSpec, this.$portraitTopOverlayCompositor, this.$presentationShape, this.$textureWindowState, this.$slotMaskExportEnabled, this.$cutoutEnabled, this.$cutoutColor, this.$userMaskEffectEnabled, this.$maskThreshold, this.$maskSoftness, this.$depthEffectEnabled, this.$imageFormat, this.$bgImageFormat, this.$maxImageBytes, this.$onProgress, continuation);
        splitDepthPngExporter$exportStaticLayersOnly$2.L$0 = obj;
        return splitDepthPngExporter$exportStaticLayersOnly$2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x052b  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x060c  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x063c A[Catch: all -> 0x0642, TryCatch #2 {all -> 0x0642, blocks: (B:133:0x0634, B:135:0x063c, B:139:0x0645), top: B:222:0x0634 }] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0644  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x073b  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x077d  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x07ad A[Catch: all -> 0x07b3, TryCatch #14 {all -> 0x07b3, blocks: (B:167:0x07a5, B:169:0x07ad, B:173:0x07b6), top: B:245:0x07a5 }] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x07b5  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x07fc  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x082f  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x083d  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x086d A[Catch: all -> 0x0873, TryCatch #15 {all -> 0x0873, blocks: (B:208:0x0865, B:210:0x086d, B:214:0x0876), top: B:247:0x0865 }] */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0875  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0351 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x061a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:253:0x078b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:255:0x084b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:263:0x04f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0514 A[Catch: all -> 0x051a, TryCatch #21 {all -> 0x051a, blocks: (B:94:0x050c, B:96:0x0514, B:100:0x051d), top: B:259:0x050c }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x051c  */
    /* JADX WARN: Type inference failed for: r17v1, types: [T, com.oplus.aiunit.vision.qc3, java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        ha7 ha7Var;
        Object obj2;
        Ref.ObjectRef objectRef;
        ha7 ha7Var2;
        File file;
        long jCurrentTimeMillis;
        int iIntValue;
        int iIntValue2;
        Bitmap foreground;
        int iIntValue3;
        File fileComponent1;
        File fileComponent3;
        Ref.ObjectRef objectRef2;
        Ref.ObjectRef objectRef3;
        int i;
        File file2;
        File file3;
        File file4;
        int i2;
        int i3;
        int i4;
        long j;
        int i5;
        File file5;
        File file6;
        ha7 ha7Var3;
        Ref.ObjectRef objectRef4;
        File file7;
        ha7 ha7Var4;
        File file8;
        Ref.ObjectRef objectRef5;
        Bitmap bitmap;
        ExportImageFormat exportImageFormat;
        ExportImageFormat exportImageFormat2;
        String strA;
        sre sreVar;
        boolean z;
        ExportImageFormat exportImageFormat3;
        int i6;
        long j2;
        File file9;
        long j3;
        Object objB;
        Object obj3;
        int i7;
        int i8;
        File file10;
        File file11;
        ExportImageFormat exportImageFormat4;
        Ref.ObjectRef objectRef6;
        qc3 qc3Var;
        int i9;
        File file12;
        File file13;
        File file14;
        int i10;
        final ExportImageFormat exportImageFormat5;
        qc3 qc3Var2;
        long j4;
        PortraitOverlayFrames portraitOverlayFrames;
        ExportImageFormat exportImageFormat6;
        File file15;
        int i11;
        File file16;
        long j5;
        File file17;
        final String str;
        Bitmap bitmap2;
        ha7 ha7Var5;
        File file18;
        Ref.ObjectRef objectRef7;
        File file19;
        File file20;
        ExportFramesResult exportFramesResult;
        ha7 ha7Var6;
        File file21;
        Ref.ObjectRef objectRef8;
        ExportFramesResult exportFramesResult2;
        ExportFramesResult exportFramesResult3;
        ha7 ha7Var7;
        File file22;
        ExportFramesResult exportFramesResult4;
        Ref.ObjectRef objectRef9;
        Object objM4889constructorimpl;
        qc3 qc3Var3;
        Unit unit;
        Object objM4889constructorimpl2;
        qc3 qc3Var4;
        Unit unit2;
        sre sreVar2;
        Unit unit3;
        ExportFramesResult exportFramesResult5;
        sre sreVar3;
        ha7 ha7Var8;
        File file23;
        Ref.ObjectRef objectRef10;
        Object objM4889constructorimpl3;
        qc3 qc3Var5;
        Unit unit4;
        Throwable th;
        Object objM4889constructorimpl4;
        qc3 qc3Var6;
        Unit unit5;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                Ref.ObjectRef objectRef11 = new Ref.ObjectRef();
                final SplitDepthPngExporter splitDepthPngExporter = this.this$0;
                ha7Var = new ha7(0, 0, new Function0() { // from class: com.heytap.health.video.internal.export.p
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(SplitDepthPngExporter$exportStaticLayersOnly$2.invokeSuspend$lambda$0(splitDepthPngExporter));
                    }
                }, 3, null);
                try {
                    this.this$0.exportRun.a();
                    jCurrentTimeMillis = System.currentTimeMillis();
                    mb7 mb7Var = mb7.a;
                    Pair<Integer, Integer> pairY = mb7Var.y(this.$depthStaticLayerExportSource.getForeground(), this.$exportWidth, this.$exportHeight);
                    iIntValue = pairY.component1().intValue();
                    iIntValue2 = pairY.component2().intValue();
                    foreground = this.$depthStaticLayerExportSource.getForeground();
                    Pair<Integer, Integer> pairX = mb7Var.x(foreground.getWidth(), foreground.getHeight(), iIntValue, iIntValue2);
                    int iIntValue4 = pairX.component1().intValue();
                    iIntValue3 = pairX.component2().intValue();
                    Triple<File, File, File> tripleD = ra7.a.d(this.$outputSpec);
                    fileComponent1 = tripleD.component1();
                    File fileComponent2 = tripleD.component2();
                    fileComponent3 = tripleD.component3();
                    try {
                        sre sreVar4 = this.$portraitTopOverlayCompositor;
                        if (sreVar4 != null) {
                            try {
                                this.L$0 = coroutineScope;
                                this.L$1 = objectRef11;
                                this.L$2 = fileComponent1;
                                this.L$3 = ha7Var;
                                objectRef2 = objectRef11;
                                try {
                                    this.L$4 = SpillingKt.nullOutSpilledVariable(foreground);
                                    this.L$5 = SpillingKt.nullOutSpilledVariable(fileComponent1);
                                    this.L$6 = fileComponent2;
                                    this.L$7 = fileComponent3;
                                    this.L$8 = fileComponent1;
                                    this.J$0 = jCurrentTimeMillis;
                                    this.I$0 = iIntValue;
                                    this.I$1 = iIntValue2;
                                    this.I$2 = iIntValue4;
                                    this.I$3 = iIntValue3;
                                    this.label = 1;
                                    if (sreVar4.f(false, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    objectRef3 = objectRef2;
                                    i = iIntValue4;
                                    file = fileComponent1;
                                    file2 = file;
                                    file3 = fileComponent2;
                                    file4 = file2;
                                    Unit unit6 = Unit.INSTANCE;
                                    i2 = iIntValue3;
                                    i5 = i;
                                    i4 = iIntValue;
                                    file5 = file2;
                                    objectRef4 = objectRef3;
                                    file6 = file;
                                    i3 = iIntValue2;
                                    j = jCurrentTimeMillis;
                                    ha7Var3 = ha7Var;
                                    file7 = file3;
                                    fileComponent1 = file4;
                                    File file24 = fileComponent3;
                                    try {
                                        int i12 = i4;
                                        int i13 = i3;
                                        ?? qc3Var7 = new qc3(this.this$0.context, i12, i13, i12, i3, i5, i2, 0, 3, this.$textureWindowState, this.$slotMaskExportEnabled, this.this$0.slotForegroundMask, this.this$0.slotBackgroundMask, this.$cutoutEnabled, this.$cutoutColor, this.$userMaskEffectEnabled, this.$maskThreshold, this.$maskSoftness, false, false, false, this.$depthEffectEnabled, false, null, db7.a(this.$presentationShape), this.$depthStaticLayerExportSource, null, iho.a.i(), 81264640, null);
                                        File file25 = fileComponent1;
                                        int i14 = i5;
                                        int i15 = i2;
                                        bitmap = foreground;
                                        objectRef4.element = qc3Var7;
                                        Intrinsics.checkNotNull(qc3Var7);
                                        try {
                                            exportImageFormat = this.$imageFormat;
                                            exportImageFormat2 = this.$bgImageFormat;
                                            if (exportImageFormat2 == null) {
                                                exportImageFormat2 = exportImageFormat;
                                            }
                                            strA = this.$outputSpec.a(0);
                                            sreVar = this.$portraitTopOverlayCompositor;
                                            long j6 = j;
                                            if (sreVar == null) {
                                                Ref.ObjectRef objectRef12 = objectRef4;
                                                File file26 = file5;
                                                ha7Var4 = ha7Var3;
                                                File file27 = file6;
                                                obj3 = coroutine_suspended;
                                                file14 = file7;
                                                i10 = i15;
                                                i7 = i12;
                                                i8 = i13;
                                                exportImageFormat5 = exportImageFormat2;
                                                objectRef6 = objectRef12;
                                                qc3Var2 = qc3Var7;
                                                j4 = j6;
                                                portraitOverlayFrames = null;
                                                file12 = file25;
                                                exportImageFormat6 = exportImageFormat;
                                                file15 = file24;
                                                i11 = i14;
                                                file16 = file26;
                                                j5 = 0;
                                                file17 = file27;
                                                str = strA;
                                                bitmap2 = bitmap;
                                                ha7Var5 = ha7Var4;
                                                if (this.this$0.exportRun.b()) {
                                                }
                                                return obj3;
                                            }
                                            try {
                                                z = this.$depthEffectEnabled;
                                                this.L$0 = coroutineScope;
                                                this.L$1 = objectRef4;
                                                this.L$2 = file6;
                                                this.L$3 = ha7Var3;
                                                this.L$4 = SpillingKt.nullOutSpilledVariable(bitmap);
                                                this.L$5 = SpillingKt.nullOutSpilledVariable(file25);
                                                this.L$6 = file7;
                                                this.L$7 = file24;
                                                this.L$8 = file5;
                                                this.L$9 = qc3Var7;
                                                this.L$10 = exportImageFormat;
                                                this.L$11 = exportImageFormat2;
                                                this.L$12 = strA;
                                                File file28 = file5;
                                                exportImageFormat3 = exportImageFormat2;
                                                this.J$0 = j6;
                                                this.I$0 = i12;
                                                this.I$1 = i13;
                                                this.I$2 = i14;
                                                this.I$3 = i15;
                                                i6 = i14;
                                                this.J$1 = 0L;
                                                this.label = 2;
                                                objectRef5 = objectRef4;
                                                j2 = j6;
                                                ha7Var4 = ha7Var3;
                                                file8 = file6;
                                                file9 = file28;
                                                j3 = 0;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                ha7Var4 = ha7Var3;
                                                file8 = file6;
                                                objectRef5 = objectRef4;
                                            }
                                            try {
                                                objB = ExportPortraitOverlayFramesKt.b(sreVar, i12, i13, 0L, z, false, this, 16, null);
                                                obj3 = coroutine_suspended;
                                                if (objB != obj3) {
                                                    i7 = i12;
                                                    i8 = i13;
                                                    file10 = file24;
                                                    file11 = file7;
                                                    exportImageFormat4 = exportImageFormat3;
                                                    objectRef6 = objectRef5;
                                                    qc3Var = qc3Var7;
                                                    i9 = i15;
                                                    file12 = file25;
                                                    file13 = file8;
                                                    try {
                                                        portraitOverlayFrames = (PortraitOverlayFrames) objB;
                                                        file14 = file11;
                                                        exportImageFormat6 = exportImageFormat;
                                                        exportImageFormat5 = exportImageFormat4;
                                                        qc3Var2 = qc3Var;
                                                        i11 = i6;
                                                        j4 = j2;
                                                        i10 = i9;
                                                        file16 = file9;
                                                        file15 = file10;
                                                        j5 = j3;
                                                        file17 = file13;
                                                        str = strA;
                                                        bitmap2 = bitmap;
                                                        ha7Var5 = ha7Var4;
                                                        try {
                                                        } catch (Throwable th3) {
                                                            th = th3;
                                                            obj2 = obj3;
                                                        }
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        obj2 = obj3;
                                                        objectRef = objectRef6;
                                                        ha7Var2 = ha7Var4;
                                                        file = file13;
                                                        sreVar2 = this.$portraitTopOverlayCompositor;
                                                        if (sreVar2 == null) {
                                                        }
                                                    }
                                                    try {
                                                        if (this.this$0.exportRun.b()) {
                                                            if (portraitOverlayFrames != null) {
                                                                portraitOverlayFrames.d();
                                                                Unit unit7 = Unit.INSTANCE;
                                                            }
                                                            ExportFramesResult exportFramesResult6 = new ExportFramesResult(file16, file14, file15, 0, null, 16, null);
                                                            sre sreVar5 = this.$portraitTopOverlayCompositor;
                                                            if (sreVar5 == null) {
                                                                exportFramesResult3 = exportFramesResult6;
                                                                if (this.this$0.exportRun.b()) {
                                                                }
                                                                Result.Companion companion = Result.INSTANCE;
                                                                qc3Var3 = (qc3) objectRef6.element;
                                                                if (qc3Var3 != null) {
                                                                }
                                                                Result.m4889constructorimpl(unit);
                                                                return exportFramesResult3;
                                                            }
                                                            this.L$0 = coroutineScope;
                                                            this.L$1 = objectRef6;
                                                            this.L$2 = file17;
                                                            this.L$3 = ha7Var5;
                                                            this.L$4 = SpillingKt.nullOutSpilledVariable(bitmap2);
                                                            this.L$5 = SpillingKt.nullOutSpilledVariable(file12);
                                                            this.L$6 = SpillingKt.nullOutSpilledVariable(file14);
                                                            this.L$7 = SpillingKt.nullOutSpilledVariable(file15);
                                                            this.L$8 = SpillingKt.nullOutSpilledVariable(file16);
                                                            this.L$9 = SpillingKt.nullOutSpilledVariable(qc3Var2);
                                                            this.L$10 = SpillingKt.nullOutSpilledVariable(exportImageFormat6);
                                                            this.L$11 = SpillingKt.nullOutSpilledVariable(exportImageFormat5);
                                                            this.L$12 = SpillingKt.nullOutSpilledVariable(str);
                                                            this.L$13 = SpillingKt.nullOutSpilledVariable(portraitOverlayFrames);
                                                            this.L$14 = exportFramesResult6;
                                                            this.J$0 = j4;
                                                            this.I$0 = i7;
                                                            this.I$1 = i8;
                                                            this.I$2 = i11;
                                                            this.I$3 = i10;
                                                            this.J$1 = j5;
                                                            this.label = 3;
                                                            if (sreVar5.i(this) != obj3) {
                                                                ha7Var7 = ha7Var5;
                                                                file22 = file17;
                                                                exportFramesResult4 = exportFramesResult6;
                                                                objectRef9 = objectRef6;
                                                                Unit unit8 = Unit.INSTANCE;
                                                                exportFramesResult3 = exportFramesResult4;
                                                                objectRef6 = objectRef9;
                                                                file17 = file22;
                                                                ha7Var5 = ha7Var7;
                                                                if (this.this$0.exportRun.b()) {
                                                                    i97.a.b(this.this$0.exportRun, file17, ha7Var5);
                                                                    Unit unit9 = Unit.INSTANCE;
                                                                } else {
                                                                    try {
                                                                        Result.Companion companion2 = Result.INSTANCE;
                                                                        ha7Var5.h();
                                                                        objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
                                                                    } catch (Throwable th5) {
                                                                        Result.Companion companion3 = Result.INSTANCE;
                                                                        objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th5));
                                                                    }
                                                                    Result.m4888boximpl(objM4889constructorimpl);
                                                                }
                                                                try {
                                                                    Result.Companion companion4 = Result.INSTANCE;
                                                                    qc3Var3 = (qc3) objectRef6.element;
                                                                    if (qc3Var3 != null) {
                                                                        qc3Var3.L0();
                                                                        unit = Unit.INSTANCE;
                                                                    } else {
                                                                        unit = null;
                                                                    }
                                                                    Result.m4889constructorimpl(unit);
                                                                } catch (Throwable th6) {
                                                                    Result.Companion companion5 = Result.INSTANCE;
                                                                    Result.m4889constructorimpl(ResultKt.createFailure(th6));
                                                                }
                                                                return exportFramesResult3;
                                                            }
                                                        } else {
                                                            ExportDepthSplitLayout exportDepthSplitLayoutF = p97.f(this.$depthEffectEnabled, this.$slotMaskExportEnabled, false, false, 12, null);
                                                            final b.FrameBitmaps frameBitmapsI = b.a.i(qc3Var2, exportDepthSplitLayoutF, portraitOverlayFrames, false, null);
                                                            if (portraitOverlayFrames != null) {
                                                                portraitOverlayFrames.d();
                                                                Unit unit10 = Unit.INSTANCE;
                                                            }
                                                            if (this.this$0.exportRun.b()) {
                                                                Bitmap bg = frameBitmapsI.getBg();
                                                                if (bg != null) {
                                                                    bg.recycle();
                                                                    Unit unit11 = Unit.INSTANCE;
                                                                }
                                                                Bitmap portrait = frameBitmapsI.getPortrait();
                                                                if (portrait != null) {
                                                                    portrait.recycle();
                                                                    Unit unit12 = Unit.INSTANCE;
                                                                }
                                                                ExportFramesResult exportFramesResult7 = new ExportFramesResult(file16, file14, file15, 0, null, 16, null);
                                                                sre sreVar6 = this.$portraitTopOverlayCompositor;
                                                                if (sreVar6 == null) {
                                                                    exportFramesResult = exportFramesResult7;
                                                                    if (this.this$0.exportRun.b()) {
                                                                    }
                                                                    Result.Companion companion6 = Result.INSTANCE;
                                                                    qc3Var4 = (qc3) objectRef6.element;
                                                                    if (qc3Var4 != null) {
                                                                    }
                                                                    Result.m4889constructorimpl(unit2);
                                                                    return exportFramesResult;
                                                                }
                                                                this.L$0 = coroutineScope;
                                                                this.L$1 = objectRef6;
                                                                this.L$2 = file17;
                                                                this.L$3 = ha7Var5;
                                                                this.L$4 = SpillingKt.nullOutSpilledVariable(bitmap2);
                                                                this.L$5 = SpillingKt.nullOutSpilledVariable(file12);
                                                                this.L$6 = SpillingKt.nullOutSpilledVariable(file14);
                                                                this.L$7 = SpillingKt.nullOutSpilledVariable(file15);
                                                                this.L$8 = SpillingKt.nullOutSpilledVariable(file16);
                                                                this.L$9 = SpillingKt.nullOutSpilledVariable(qc3Var2);
                                                                this.L$10 = SpillingKt.nullOutSpilledVariable(exportImageFormat6);
                                                                this.L$11 = SpillingKt.nullOutSpilledVariable(exportImageFormat5);
                                                                this.L$12 = SpillingKt.nullOutSpilledVariable(str);
                                                                this.L$13 = SpillingKt.nullOutSpilledVariable(portraitOverlayFrames);
                                                                this.L$14 = SpillingKt.nullOutSpilledVariable(exportDepthSplitLayoutF);
                                                                this.L$15 = SpillingKt.nullOutSpilledVariable(frameBitmapsI);
                                                                this.L$16 = exportFramesResult7;
                                                                this.J$0 = j4;
                                                                this.I$0 = i7;
                                                                this.I$1 = i8;
                                                                this.I$2 = i11;
                                                                this.I$3 = i10;
                                                                this.J$1 = j5;
                                                                this.label = 4;
                                                                if (sreVar6.i(this) != obj3) {
                                                                    ha7Var6 = ha7Var5;
                                                                    file21 = file17;
                                                                    objectRef8 = objectRef6;
                                                                    exportFramesResult2 = exportFramesResult7;
                                                                    Unit unit13 = Unit.INSTANCE;
                                                                    exportFramesResult = exportFramesResult2;
                                                                    objectRef6 = objectRef8;
                                                                    file17 = file21;
                                                                    ha7Var5 = ha7Var6;
                                                                    if (this.this$0.exportRun.b()) {
                                                                        i97.a.b(this.this$0.exportRun, file17, ha7Var5);
                                                                        Unit unit14 = Unit.INSTANCE;
                                                                    } else {
                                                                        try {
                                                                            Result.Companion companion7 = Result.INSTANCE;
                                                                            ha7Var5.h();
                                                                            objM4889constructorimpl2 = Result.m4889constructorimpl(Unit.INSTANCE);
                                                                        } catch (Throwable th7) {
                                                                            Result.Companion companion8 = Result.INSTANCE;
                                                                            objM4889constructorimpl2 = Result.m4889constructorimpl(ResultKt.createFailure(th7));
                                                                        }
                                                                        Result.m4888boximpl(objM4889constructorimpl2);
                                                                    }
                                                                    try {
                                                                        Result.Companion companion62 = Result.INSTANCE;
                                                                        qc3Var4 = (qc3) objectRef6.element;
                                                                        if (qc3Var4 != null) {
                                                                            qc3Var4.L0();
                                                                            unit2 = Unit.INSTANCE;
                                                                        } else {
                                                                            unit2 = null;
                                                                        }
                                                                        Result.m4889constructorimpl(unit2);
                                                                    } catch (Throwable th8) {
                                                                        Result.Companion companion9 = Result.INSTANCE;
                                                                        Result.m4889constructorimpl(ResultKt.createFailure(th8));
                                                                    }
                                                                    return exportFramesResult;
                                                                }
                                                            } else {
                                                                final int i16 = this.$maxImageBytes;
                                                                final File file29 = file14;
                                                                final File file30 = file15;
                                                                final ExportImageFormat exportImageFormat7 = exportImageFormat6;
                                                                Object obj4 = obj3;
                                                                try {
                                                                    ha7Var5.i(new Function0() { // from class: com.heytap.health.video.internal.export.q
                                                                        @Override // kotlin.jvm.functions.Function0
                                                                        public final Object invoke() {
                                                                            return SplitDepthPngExporter$exportStaticLayersOnly$2.invokeSuspend$lambda$1(exportImageFormat7, i16, frameBitmapsI, file29, file30, str, exportImageFormat5);
                                                                        }
                                                                    });
                                                                    i97 i97Var = i97.a;
                                                                    long j7 = j5;
                                                                    File file31 = file16;
                                                                    i97Var.d(this.this$0.exportRun, file31, ha7Var5);
                                                                    ha7Var5.f();
                                                                    i97Var.d(this.this$0.exportRun, file31, ha7Var5);
                                                                    MainCoroutineDispatcher main = Dispatchers.getMain();
                                                                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$onProgress, null);
                                                                    this.L$0 = coroutineScope;
                                                                    this.L$1 = objectRef6;
                                                                    this.L$2 = file17;
                                                                    this.L$3 = ha7Var5;
                                                                    this.L$4 = SpillingKt.nullOutSpilledVariable(bitmap2);
                                                                    this.L$5 = SpillingKt.nullOutSpilledVariable(file12);
                                                                    this.L$6 = file29;
                                                                    this.L$7 = file30;
                                                                    this.L$8 = file31;
                                                                    this.L$9 = SpillingKt.nullOutSpilledVariable(qc3Var2);
                                                                    this.L$10 = SpillingKt.nullOutSpilledVariable(exportImageFormat7);
                                                                    this.L$11 = SpillingKt.nullOutSpilledVariable(exportImageFormat5);
                                                                    this.L$12 = SpillingKt.nullOutSpilledVariable(str);
                                                                    this.L$13 = SpillingKt.nullOutSpilledVariable(portraitOverlayFrames);
                                                                    this.L$14 = SpillingKt.nullOutSpilledVariable(exportDepthSplitLayoutF);
                                                                    this.L$15 = SpillingKt.nullOutSpilledVariable(frameBitmapsI);
                                                                    this.J$0 = j4;
                                                                    this.I$0 = i7;
                                                                    this.I$1 = i8;
                                                                    this.I$2 = i11;
                                                                    this.I$3 = i10;
                                                                    this.J$1 = j7;
                                                                    this.label = 5;
                                                                    obj2 = obj4;
                                                                    if (BuildersKt.withContext(main, anonymousClass2, this) == obj2) {
                                                                        return obj2;
                                                                    }
                                                                    file18 = file30;
                                                                    objectRef7 = objectRef6;
                                                                    file19 = file31;
                                                                    file20 = file29;
                                                                    try {
                                                                        tho.a(this.this$0.tag, "exportStaticLayersOnly cost: " + (System.currentTimeMillis() - j4) + "ms, frames=1");
                                                                        exportFramesResult5 = new ExportFramesResult(file19, file20, file18, 1, null, 16, null);
                                                                        sreVar3 = this.$portraitTopOverlayCompositor;
                                                                        if (sreVar3 != null) {
                                                                            this.L$0 = coroutineScope;
                                                                            this.L$1 = objectRef7;
                                                                            this.L$2 = file17;
                                                                            this.L$3 = ha7Var5;
                                                                            this.L$4 = exportFramesResult5;
                                                                            this.L$5 = null;
                                                                            this.L$6 = null;
                                                                            this.L$7 = null;
                                                                            this.L$8 = null;
                                                                            this.L$9 = null;
                                                                            this.L$10 = null;
                                                                            this.L$11 = null;
                                                                            this.L$12 = null;
                                                                            this.L$13 = null;
                                                                            this.L$14 = null;
                                                                            this.L$15 = null;
                                                                            this.label = 6;
                                                                            if (sreVar3.i(this) == obj2) {
                                                                                return obj2;
                                                                            }
                                                                            ha7Var8 = ha7Var5;
                                                                            file23 = file17;
                                                                            objectRef10 = objectRef7;
                                                                            Unit unit15 = Unit.INSTANCE;
                                                                            objectRef7 = objectRef10;
                                                                            file17 = file23;
                                                                            ha7Var5 = ha7Var8;
                                                                        }
                                                                        ExportFramesResult exportFramesResult8 = exportFramesResult5;
                                                                        if (this.this$0.exportRun.b()) {
                                                                            i97.a.b(this.this$0.exportRun, file17, ha7Var5);
                                                                            Unit unit16 = Unit.INSTANCE;
                                                                        } else {
                                                                            try {
                                                                                Result.Companion companion10 = Result.INSTANCE;
                                                                                ha7Var5.h();
                                                                                objM4889constructorimpl3 = Result.m4889constructorimpl(Unit.INSTANCE);
                                                                            } catch (Throwable th9) {
                                                                                Result.Companion companion11 = Result.INSTANCE;
                                                                                objM4889constructorimpl3 = Result.m4889constructorimpl(ResultKt.createFailure(th9));
                                                                            }
                                                                            Result.m4888boximpl(objM4889constructorimpl3);
                                                                        }
                                                                        try {
                                                                            Result.Companion companion12 = Result.INSTANCE;
                                                                            qc3Var5 = (qc3) objectRef7.element;
                                                                            if (qc3Var5 != null) {
                                                                                qc3Var5.L0();
                                                                                unit4 = Unit.INSTANCE;
                                                                            } else {
                                                                                unit4 = null;
                                                                            }
                                                                            Result.m4889constructorimpl(unit4);
                                                                        } catch (Throwable th10) {
                                                                            Result.Companion companion13 = Result.INSTANCE;
                                                                            Result.m4889constructorimpl(ResultKt.createFailure(th10));
                                                                        }
                                                                        return exportFramesResult8;
                                                                    } catch (Throwable th11) {
                                                                        th = th11;
                                                                        ha7Var2 = ha7Var5;
                                                                        file = file17;
                                                                        objectRef = objectRef7;
                                                                        sreVar2 = this.$portraitTopOverlayCompositor;
                                                                        if (sreVar2 == null) {
                                                                        }
                                                                    }
                                                                } catch (Throwable th12) {
                                                                    th = th12;
                                                                    obj2 = obj4;
                                                                    ha7Var2 = ha7Var5;
                                                                    file = file17;
                                                                    objectRef = objectRef6;
                                                                    sreVar2 = this.$portraitTopOverlayCompositor;
                                                                    if (sreVar2 == null) {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } catch (Throwable th13) {
                                                        th = th13;
                                                        ha7Var2 = ha7Var5;
                                                        file = file17;
                                                        obj2 = obj3;
                                                        objectRef = objectRef6;
                                                        sreVar2 = this.$portraitTopOverlayCompositor;
                                                        if (sreVar2 == null) {
                                                        }
                                                    }
                                                }
                                                return obj3;
                                            } catch (Throwable th14) {
                                                th = th14;
                                                obj2 = coroutine_suspended;
                                                objectRef = objectRef5;
                                                file = file8;
                                                ha7Var2 = ha7Var4;
                                                sreVar2 = this.$portraitTopOverlayCompositor;
                                                if (sreVar2 == null) {
                                                }
                                            }
                                        } catch (Throwable th15) {
                                            th = th15;
                                            ha7Var4 = ha7Var3;
                                            file8 = file6;
                                            objectRef5 = objectRef4;
                                            obj2 = coroutine_suspended;
                                        }
                                    } catch (Throwable th16) {
                                        th = th16;
                                        ha7Var4 = ha7Var3;
                                        file8 = file6;
                                        objectRef5 = objectRef4;
                                        obj2 = coroutine_suspended;
                                    }
                                } catch (Throwable th17) {
                                    th = th17;
                                    objectRef = objectRef2;
                                    obj2 = coroutine_suspended;
                                    file = fileComponent1;
                                    ha7Var2 = ha7Var;
                                    sreVar2 = this.$portraitTopOverlayCompositor;
                                    if (sreVar2 == null) {
                                        unit3 = null;
                                        ha7 ha7Var9 = ha7Var2;
                                        th = th;
                                        if (this.this$0.exportRun.b()) {
                                        }
                                        Result.Companion companion14 = Result.INSTANCE;
                                        qc3Var6 = (qc3) objectRef.element;
                                        if (qc3Var6 != null) {
                                        }
                                        Result.m4889constructorimpl(unit5);
                                        throw th;
                                    }
                                    this.L$0 = coroutineScope;
                                    this.L$1 = objectRef;
                                    this.L$2 = file;
                                    this.L$3 = ha7Var2;
                                    this.L$4 = th;
                                    unit3 = null;
                                    this.L$5 = null;
                                    this.L$6 = null;
                                    this.L$7 = null;
                                    this.L$8 = null;
                                    this.L$9 = null;
                                    this.L$10 = null;
                                    this.L$11 = null;
                                    this.L$12 = null;
                                    this.L$13 = null;
                                    this.L$14 = null;
                                    this.L$15 = null;
                                    this.label = 7;
                                    if (sreVar2.i(this) == obj2) {
                                        return obj2;
                                    }
                                    Unit unit17 = Unit.INSTANCE;
                                    ha7 ha7Var92 = ha7Var2;
                                    th = th;
                                    if (this.this$0.exportRun.b()) {
                                    }
                                    try {
                                        Result.Companion companion142 = Result.INSTANCE;
                                        qc3Var6 = (qc3) objectRef.element;
                                        if (qc3Var6 != null) {
                                        }
                                        Result.m4889constructorimpl(unit5);
                                        throw th;
                                    } catch (Throwable th18) {
                                        Result.Companion companion15 = Result.INSTANCE;
                                        Result.m4889constructorimpl(ResultKt.createFailure(th18));
                                        throw th;
                                    }
                                }
                            } catch (Throwable th19) {
                                th = th19;
                                objectRef2 = objectRef11;
                            }
                        } else {
                            i2 = iIntValue3;
                            i3 = iIntValue2;
                            i4 = iIntValue;
                            j = jCurrentTimeMillis;
                            i5 = iIntValue4;
                            file5 = fileComponent1;
                            file6 = file5;
                            ha7Var3 = ha7Var;
                            objectRef4 = objectRef11;
                            file7 = fileComponent2;
                            File file242 = fileComponent3;
                            int i122 = i4;
                            int i132 = i3;
                            ?? qc3Var72 = new qc3(this.this$0.context, i122, i132, i122, i3, i5, i2, 0, 3, this.$textureWindowState, this.$slotMaskExportEnabled, this.this$0.slotForegroundMask, this.this$0.slotBackgroundMask, this.$cutoutEnabled, this.$cutoutColor, this.$userMaskEffectEnabled, this.$maskThreshold, this.$maskSoftness, false, false, false, this.$depthEffectEnabled, false, null, db7.a(this.$presentationShape), this.$depthStaticLayerExportSource, null, iho.a.i(), 81264640, null);
                            File file252 = fileComponent1;
                            int i142 = i5;
                            int i152 = i2;
                            bitmap = foreground;
                            objectRef4.element = qc3Var72;
                            Intrinsics.checkNotNull(qc3Var72);
                            exportImageFormat = this.$imageFormat;
                            exportImageFormat2 = this.$bgImageFormat;
                            if (exportImageFormat2 == null) {
                            }
                            strA = this.$outputSpec.a(0);
                            sreVar = this.$portraitTopOverlayCompositor;
                            long j62 = j;
                            if (sreVar == null) {
                            }
                        }
                    } catch (Throwable th20) {
                        th = th20;
                        obj2 = coroutine_suspended;
                        objectRef = objectRef11;
                    }
                } catch (Throwable th21) {
                    th = th21;
                    obj2 = coroutine_suspended;
                    objectRef = objectRef11;
                    ha7Var2 = ha7Var;
                    file = null;
                }
                break;
            case 1:
                int i17 = this.I$3;
                i = this.I$2;
                iIntValue2 = this.I$1;
                iIntValue = this.I$0;
                jCurrentTimeMillis = this.J$0;
                file2 = (File) this.L$8;
                fileComponent3 = (File) this.L$7;
                file3 = (File) this.L$6;
                file4 = (File) this.L$5;
                foreground = (Bitmap) this.L$4;
                ha7Var = (ha7) this.L$3;
                file = (File) this.L$2;
                objectRef3 = (Ref.ObjectRef) this.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                    iIntValue3 = i17;
                    Unit unit62 = Unit.INSTANCE;
                    i2 = iIntValue3;
                    i5 = i;
                    i4 = iIntValue;
                    file5 = file2;
                    objectRef4 = objectRef3;
                    file6 = file;
                    i3 = iIntValue2;
                    j = jCurrentTimeMillis;
                    ha7Var3 = ha7Var;
                    file7 = file3;
                    fileComponent1 = file4;
                    File file2422 = fileComponent3;
                    int i1222 = i4;
                    int i1322 = i3;
                    ?? qc3Var722 = new qc3(this.this$0.context, i1222, i1322, i1222, i3, i5, i2, 0, 3, this.$textureWindowState, this.$slotMaskExportEnabled, this.this$0.slotForegroundMask, this.this$0.slotBackgroundMask, this.$cutoutEnabled, this.$cutoutColor, this.$userMaskEffectEnabled, this.$maskThreshold, this.$maskSoftness, false, false, false, this.$depthEffectEnabled, false, null, db7.a(this.$presentationShape), this.$depthStaticLayerExportSource, null, iho.a.i(), 81264640, null);
                    File file2522 = fileComponent1;
                    int i1422 = i5;
                    int i1522 = i2;
                    bitmap = foreground;
                    objectRef4.element = qc3Var722;
                    Intrinsics.checkNotNull(qc3Var722);
                    exportImageFormat = this.$imageFormat;
                    exportImageFormat2 = this.$bgImageFormat;
                    if (exportImageFormat2 == null) {
                    }
                    strA = this.$outputSpec.a(0);
                    sreVar = this.$portraitTopOverlayCompositor;
                    long j622 = j;
                    if (sreVar == null) {
                    }
                } catch (Throwable th22) {
                    th = th22;
                    obj2 = coroutine_suspended;
                    ha7Var2 = ha7Var;
                    objectRef = objectRef3;
                    sreVar2 = this.$portraitTopOverlayCompositor;
                    if (sreVar2 == null) {
                    }
                }
                break;
            case 2:
                long j8 = this.J$1;
                i9 = this.I$3;
                int i18 = this.I$2;
                int i19 = this.I$1;
                int i20 = this.I$0;
                long j9 = this.J$0;
                String str2 = (String) this.L$12;
                exportImageFormat4 = (ExportImageFormat) this.L$11;
                ExportImageFormat exportImageFormat8 = (ExportImageFormat) this.L$10;
                qc3Var = (qc3) this.L$9;
                file9 = (File) this.L$8;
                File file32 = (File) this.L$7;
                file11 = (File) this.L$6;
                file10 = file32;
                file12 = (File) this.L$5;
                Bitmap bitmap3 = (Bitmap) this.L$4;
                ha7Var4 = (ha7) this.L$3;
                file13 = (File) this.L$2;
                Ref.ObjectRef objectRef13 = (Ref.ObjectRef) this.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                    objB = obj;
                    j2 = j9;
                    objectRef6 = objectRef13;
                    i6 = i18;
                    i7 = i20;
                    obj3 = coroutine_suspended;
                    exportImageFormat = exportImageFormat8;
                    strA = str2;
                    i8 = i19;
                    j3 = j8;
                    bitmap = bitmap3;
                    portraitOverlayFrames = (PortraitOverlayFrames) objB;
                    file14 = file11;
                    exportImageFormat6 = exportImageFormat;
                    exportImageFormat5 = exportImageFormat4;
                    qc3Var2 = qc3Var;
                    i11 = i6;
                    j4 = j2;
                    i10 = i9;
                    file16 = file9;
                    file15 = file10;
                    j5 = j3;
                    file17 = file13;
                    str = strA;
                    bitmap2 = bitmap;
                    ha7Var5 = ha7Var4;
                    if (this.this$0.exportRun.b()) {
                    }
                    return obj3;
                } catch (Throwable th23) {
                    th = th23;
                    obj2 = coroutine_suspended;
                    ha7Var2 = ha7Var4;
                    file = file13;
                    objectRef = objectRef13;
                    sreVar2 = this.$portraitTopOverlayCompositor;
                    if (sreVar2 == null) {
                    }
                }
                break;
            case 3:
                exportFramesResult4 = (ExportFramesResult) this.L$14;
                ha7Var7 = (ha7) this.L$3;
                file22 = (File) this.L$2;
                objectRef9 = (Ref.ObjectRef) this.L$1;
                ResultKt.throwOnFailure(obj);
                Unit unit82 = Unit.INSTANCE;
                exportFramesResult3 = exportFramesResult4;
                objectRef6 = objectRef9;
                file17 = file22;
                ha7Var5 = ha7Var7;
                if (this.this$0.exportRun.b()) {
                }
                Result.Companion companion42 = Result.INSTANCE;
                qc3Var3 = (qc3) objectRef6.element;
                if (qc3Var3 != null) {
                }
                Result.m4889constructorimpl(unit);
                return exportFramesResult3;
            case 4:
                exportFramesResult2 = (ExportFramesResult) this.L$16;
                ha7Var6 = (ha7) this.L$3;
                file21 = (File) this.L$2;
                objectRef8 = (Ref.ObjectRef) this.L$1;
                ResultKt.throwOnFailure(obj);
                Unit unit132 = Unit.INSTANCE;
                exportFramesResult = exportFramesResult2;
                objectRef6 = objectRef8;
                file17 = file21;
                ha7Var5 = ha7Var6;
                if (this.this$0.exportRun.b()) {
                }
                Result.Companion companion622 = Result.INSTANCE;
                qc3Var4 = (qc3) objectRef6.element;
                if (qc3Var4 != null) {
                }
                Result.m4889constructorimpl(unit2);
                return exportFramesResult;
            case 5:
                j4 = this.J$0;
                File file33 = (File) this.L$8;
                File file34 = (File) this.L$7;
                File file35 = (File) this.L$6;
                ha7 ha7Var10 = (ha7) this.L$3;
                File file36 = (File) this.L$2;
                objectRef7 = (Ref.ObjectRef) this.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                    file19 = file33;
                    file18 = file34;
                    file20 = file35;
                    ha7Var5 = ha7Var10;
                    file17 = file36;
                    obj2 = coroutine_suspended;
                    tho.a(this.this$0.tag, "exportStaticLayersOnly cost: " + (System.currentTimeMillis() - j4) + "ms, frames=1");
                    exportFramesResult5 = new ExportFramesResult(file19, file20, file18, 1, null, 16, null);
                    sreVar3 = this.$portraitTopOverlayCompositor;
                    if (sreVar3 != null) {
                    }
                    ExportFramesResult exportFramesResult82 = exportFramesResult5;
                    if (this.this$0.exportRun.b()) {
                    }
                    Result.Companion companion122 = Result.INSTANCE;
                    qc3Var5 = (qc3) objectRef7.element;
                    if (qc3Var5 != null) {
                    }
                    Result.m4889constructorimpl(unit4);
                    return exportFramesResult82;
                } catch (Throwable th24) {
                    th = th24;
                    ha7Var2 = ha7Var10;
                    file = file36;
                    objectRef = objectRef7;
                    obj2 = coroutine_suspended;
                    sreVar2 = this.$portraitTopOverlayCompositor;
                    if (sreVar2 == null) {
                    }
                }
                break;
            case 6:
                exportFramesResult5 = (ExportFramesResult) this.L$4;
                ha7Var8 = (ha7) this.L$3;
                file23 = (File) this.L$2;
                objectRef10 = (Ref.ObjectRef) this.L$1;
                ResultKt.throwOnFailure(obj);
                Unit unit152 = Unit.INSTANCE;
                objectRef7 = objectRef10;
                file17 = file23;
                ha7Var5 = ha7Var8;
                ExportFramesResult exportFramesResult822 = exportFramesResult5;
                if (this.this$0.exportRun.b()) {
                }
                Result.Companion companion1222 = Result.INSTANCE;
                qc3Var5 = (qc3) objectRef7.element;
                if (qc3Var5 != null) {
                }
                Result.m4889constructorimpl(unit4);
                return exportFramesResult822;
            case 7:
                th = (Throwable) this.L$4;
                ha7Var2 = (ha7) this.L$3;
                file = (File) this.L$2;
                objectRef = (Ref.ObjectRef) this.L$1;
                ResultKt.throwOnFailure(obj);
                unit3 = null;
                Unit unit172 = Unit.INSTANCE;
                ha7 ha7Var922 = ha7Var2;
                th = th;
                if (this.this$0.exportRun.b()) {
                    i97.a.b(this.this$0.exportRun, file, ha7Var922);
                    Unit unit18 = Unit.INSTANCE;
                } else {
                    try {
                        Result.Companion companion16 = Result.INSTANCE;
                        ha7Var922.h();
                        objM4889constructorimpl4 = Result.m4889constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th25) {
                        Result.Companion companion17 = Result.INSTANCE;
                        objM4889constructorimpl4 = Result.m4889constructorimpl(ResultKt.createFailure(th25));
                    }
                    Result.m4888boximpl(objM4889constructorimpl4);
                }
                Result.Companion companion1422 = Result.INSTANCE;
                qc3Var6 = (qc3) objectRef.element;
                if (qc3Var6 != null) {
                    qc3Var6.L0();
                    unit5 = Unit.INSTANCE;
                } else {
                    unit5 = unit3;
                }
                Result.m4889constructorimpl(unit5);
                throw th;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ExportFramesResult> continuation) {
        return ((SplitDepthPngExporter$exportStaticLayersOnly$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
