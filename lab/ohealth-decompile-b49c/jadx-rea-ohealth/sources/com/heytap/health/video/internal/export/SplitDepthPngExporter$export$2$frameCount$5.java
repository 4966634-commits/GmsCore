package com.heytap.health.video.internal.export;

import android.graphics.Bitmap;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.video.api.MainContentExportTrack;
import com.heytap.health.video.internal.export.a;
import com.heytap.health.video.internal.export.b;
import com.heytap.health.video.model.ExportImageFormat;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.vision.ExportSession;
import com.oplus.aiunit.vision.PortraitOverlayFrames;
import com.oplus.aiunit.vision.ea7;
import com.oplus.aiunit.vision.ha7;
import com.oplus.aiunit.vision.iho;
import com.oplus.aiunit.vision.p97;
import com.oplus.aiunit.vision.qc3;
import com.oplus.aiunit.vision.sa7;
import com.oplus.aiunit.vision.sre;
import com.oplus.aiunit.vision.tho;
import java.io.File;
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
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "frameIndex", "", "exportPtsUs", "", "skipAwait"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.video.internal.export.SplitDepthPngExporter$export$2$frameCount$5", f = "SplitDepthPngExporter.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5}, l = {417, 431, 433, ScreenMirrorSportProto.DataType.DETAIL_AVG_VERTICAL_OSCILLATION_VALUE, 524, 579}, m = "invokeSuspend", n = {"fileNameStem", "frameIndex", "exportPtsUs", "skipAwait", "fileNameStem", TtmlNode.TAG_LAYOUT, "bestFrame", "bestRatio", "lastFrame", "frameIndex", "exportPtsUs", "skipAwait", "probeAttempts", "attempt", "$i$a$-repeat-SplitDepthPngExporter$export$2$frameCount$5$1", "fileNameStem", TtmlNode.TAG_LAYOUT, "bestFrame", "bestRatio", "lastFrame", "frameIndex", "exportPtsUs", "skipAwait", "probeAttempts", "attempt", "$i$a$-repeat-SplitDepthPngExporter$export$2$frameCount$5$1", "fileNameStem", "frameIndex", "exportPtsUs", "skipAwait", "fileNameStem", TtmlNode.TAG_LAYOUT, "frameIndex", "exportPtsUs", "skipAwait", "blankAttempts", "fileNameStem", TtmlNode.TAG_LAYOUT, "overlays", TypedValues.AttributesType.S_FRAME, "contentForBlank", "frameIndex", "exportPtsUs", "skipAwait", "blankAttempts", "contentBlank"}, s = {"L$0", "I$0", "J$0", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "J$0", "Z$0", "I$1", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "J$0", "Z$0", "I$1", "I$3", "I$4", "L$0", "I$0", "J$0", "Z$0", "L$0", "L$1", "I$0", "J$0", "Z$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "J$0", "Z$0", "I$1", "I$2"})
/* loaded from: classes10.dex */
public final class SplitDepthPngExporter$export$2$frameCount$5 extends SuspendLambda implements Function4<Integer, Long, Boolean, Continuation<? super Boolean>, Object> {
    final /* synthetic */ File $bgDir;
    final /* synthetic */ ExportImageFormat $bgFormat;
    final /* synthetic */ boolean $depthEffectEnabled;
    final /* synthetic */ long $frameAwaitMs;
    final /* synthetic */ Ref.IntRef $frameBlankCount;
    final /* synthetic */ boolean $isSingleFrameExport;
    final /* synthetic */ qc3 $localPipeline;
    final /* synthetic */ MainContentExportTrack $mainContentExportTrack;
    final /* synthetic */ int $maxImageBytes;
    final /* synthetic */ boolean $outlineEffectEnabled;
    final /* synthetic */ sa7.a.Sequence $outputSpec;
    final /* synthetic */ a.C0408a $pngSizeLock;
    final /* synthetic */ File $portraitDir;
    final /* synthetic */ ExportImageFormat $portraitFormat;
    final /* synthetic */ sre $portraitTopOverlayCompositor;
    final /* synthetic */ ExportSession $session;
    final /* synthetic */ boolean $slotMaskExportEnabled;
    final /* synthetic */ boolean $staticBgPortraitVideoHybrid;
    final /* synthetic */ ha7 $writePool;
    /* synthetic */ int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    /* synthetic */ long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    /* synthetic */ boolean Z$0;
    boolean Z$1;
    boolean Z$2;
    int label;
    final /* synthetic */ SplitDepthPngExporter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplitDepthPngExporter$export$2$frameCount$5(SplitDepthPngExporter splitDepthPngExporter, sa7.a.Sequence sequence, boolean z, qc3 qc3Var, boolean z2, boolean z3, boolean z4, File file, File file2, ExportImageFormat exportImageFormat, ExportImageFormat exportImageFormat2, int i, a.C0408a c0408a, sre sreVar, ExportSession exportSession, boolean z5, MainContentExportTrack mainContentExportTrack, ha7 ha7Var, Ref.IntRef intRef, long j, Continuation<? super SplitDepthPngExporter$export$2$frameCount$5> continuation) {
        super(4, continuation);
        this.this$0 = splitDepthPngExporter;
        this.$outputSpec = sequence;
        this.$isSingleFrameExport = z;
        this.$localPipeline = qc3Var;
        this.$depthEffectEnabled = z2;
        this.$slotMaskExportEnabled = z3;
        this.$staticBgPortraitVideoHybrid = z4;
        this.$bgDir = file;
        this.$portraitDir = file2;
        this.$bgFormat = exportImageFormat;
        this.$portraitFormat = exportImageFormat2;
        this.$maxImageBytes = i;
        this.$pngSizeLock = c0408a;
        this.$portraitTopOverlayCompositor = sreVar;
        this.$session = exportSession;
        this.$outlineEffectEnabled = z5;
        this.$mainContentExportTrack = mainContentExportTrack;
        this.$writePool = ha7Var;
        this.$frameBlankCount = intRef;
        this.$frameAwaitMs = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$4(b.FrameBitmaps frameBitmaps, File file, File file2, String str, ExportImageFormat exportImageFormat, ExportImageFormat exportImageFormat2, int i, a.C0408a c0408a) {
        g.a(frameBitmaps, file, file2, str, exportImageFormat, exportImageFormat2, i, c0408a);
        return Unit.INSTANCE;
    }

    public final Object invoke(int i, long j, boolean z, Continuation<? super Boolean> continuation) {
        SplitDepthPngExporter$export$2$frameCount$5 splitDepthPngExporter$export$2$frameCount$5 = new SplitDepthPngExporter$export$2$frameCount$5(this.this$0, this.$outputSpec, this.$isSingleFrameExport, this.$localPipeline, this.$depthEffectEnabled, this.$slotMaskExportEnabled, this.$staticBgPortraitVideoHybrid, this.$bgDir, this.$portraitDir, this.$bgFormat, this.$portraitFormat, this.$maxImageBytes, this.$pngSizeLock, this.$portraitTopOverlayCompositor, this.$session, this.$outlineEffectEnabled, this.$mainContentExportTrack, this.$writePool, this.$frameBlankCount, this.$frameAwaitMs, continuation);
        splitDepthPngExporter$export$2$frameCount$5.I$0 = i;
        splitDepthPngExporter$export$2$frameCount$5.J$0 = j;
        splitDepthPngExporter$export$2$frameCount$5.Z$0 = z;
        return splitDepthPngExporter$export$2$frameCount$5.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:134:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x04f9  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0537  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0556  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0567  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0582  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0691  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0696  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x03ea  */
    /* JADX WARN: Type inference failed for: r0v122, types: [int] */
    /* JADX WARN: Type inference failed for: r0v92, types: [int] */
    /* JADX WARN: Type inference failed for: r15v20, types: [int] */
    /* JADX WARN: Type inference failed for: r15v21, types: [int] */
    /* JADX WARN: Type inference failed for: r15v30 */
    /* JADX WARN: Type inference failed for: r15v31 */
    /* JADX WARN: Type inference failed for: r1v33, types: [T, com.heytap.health.video.internal.export.b$a] */
    /* JADX WARN: Type inference failed for: r3v14, types: [int] */
    /* JADX WARN: Type inference failed for: r3v43, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v51 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23, types: [int] */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:192:0x0686 -> B:7:0x003d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x02f8 -> B:46:0x0306). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x031e -> B:47:0x0319). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        boolean z;
        String strA;
        Object objInvokeSuspend$awaitExportFrame;
        String str;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        sre sreVar;
        ExportSession exportSession;
        boolean z2;
        qc3 qc3Var;
        boolean z3;
        int i;
        Object obj2;
        MainContentExportTrack mainContentExportTrack;
        long j;
        Ref.FloatRef floatRef;
        ?? r3;
        ExportDepthSplitLayout exportDepthSplitLayout;
        int i2;
        ExportSession exportSession2;
        sre sreVar2;
        Ref.FloatRef floatRef2;
        String str2;
        int i3;
        Object obj3;
        MainContentExportTrack mainContentExportTrack2;
        boolean z4;
        boolean z5;
        int i4;
        ExportDepthSplitLayout exportDepthSplitLayout2;
        qc3 qc3Var2;
        long j2;
        ExportSession exportSession3;
        int i5;
        long j3;
        int i6;
        int i7;
        Ref.FloatRef floatRef3;
        Ref.ObjectRef objectRef3;
        String str3;
        int i8;
        boolean z6;
        MainContentExportTrack mainContentExportTrack3;
        boolean z7;
        qc3 qc3Var3;
        sre sreVar3;
        Ref.ObjectRef objectRef4;
        qc3 qc3Var4;
        int i9;
        long j4;
        MainContentExportTrack mainContentExportTrack4;
        sre sreVar4;
        boolean z8;
        String str4;
        Ref.ObjectRef objectRef5;
        ExportSession exportSession4;
        int i10;
        ExportDepthSplitLayout exportDepthSplitLayout3;
        PortraitOverlayFrames portraitOverlayFrames;
        Object objB;
        sre sreVar5;
        boolean z9;
        ExportSession exportSession5;
        boolean z10;
        Ref.ObjectRef objectRef6;
        int i11;
        ExportDepthSplitLayout exportDepthSplitLayout4;
        Object obj4;
        b.FrameBitmaps frameBitmaps;
        float fC;
        ExportDepthSplitLayout exportDepthSplitLayout5;
        Bitmap bg;
        Bitmap portrait;
        ExportDepthSplitLayout exportDepthSplitLayoutF;
        String str5;
        ExportDepthSplitLayout exportDepthSplitLayout6;
        String str6;
        boolean z11;
        long j5;
        Object objB2;
        PortraitOverlayFrames portraitOverlayFrames2;
        ExportDepthSplitLayout exportDepthSplitLayout7;
        String str7;
        Object objInvokeSuspend$awaitExportFrame2;
        sre sreVar6;
        boolean z12;
        int i12 = this.I$0;
        long j6 = this.J$0;
        boolean z13 = this.Z$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                z = false;
                ResultKt.throwOnFailure(obj);
                if (this.this$0.exportRun.b()) {
                    return Boxing.boxBoolean(false);
                }
                strA = this.$outputSpec.a(i12);
                if (!this.$isSingleFrameExport || this.$localPipeline.getUseStaticLayerExport()) {
                    if (!this.$localPipeline.getUseStaticLayerExport() && !z13) {
                        qc3 qc3Var5 = this.$localPipeline;
                        long j7 = this.$frameAwaitMs;
                        this.L$0 = strA;
                        this.I$0 = i12;
                        this.J$0 = j6;
                        this.Z$0 = z13;
                        this.label = 4;
                        objInvokeSuspend$awaitExportFrame = SplitDepthPngExporter$export$2.invokeSuspend$awaitExportFrame(qc3Var5, j7, 2, this);
                        if (objInvokeSuspend$awaitExportFrame == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (!((Boolean) objInvokeSuspend$awaitExportFrame).booleanValue()) {
                            return Boxing.boxBoolean(z);
                        }
                    }
                    exportDepthSplitLayoutF = p97.f(this.$depthEffectEnabled, this.$slotMaskExportEnabled, this.$staticBgPortraitVideoHybrid, false, 8, null);
                    str5 = strA;
                    boolean z14 = z;
                    sreVar6 = this.$portraitTopOverlayCompositor;
                    if (sreVar6 != null) {
                        int outWidth = this.$session.getOutWidth();
                        int outHeight = this.$session.getOutHeight();
                        boolean z15 = this.$depthEffectEnabled;
                        this.L$0 = str5;
                        this.L$1 = exportDepthSplitLayoutF;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.I$0 = i12;
                        this.J$0 = j6;
                        this.Z$0 = z13;
                        this.I$1 = z14 ? 1 : 0;
                        this.label = 5;
                        j5 = j6;
                        objB2 = ExportPortraitOverlayFramesKt.b(sreVar6, outWidth, outHeight, j5, z15, false, this, 16, null);
                        if (objB2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        exportDepthSplitLayout6 = exportDepthSplitLayoutF;
                        str6 = str5;
                        z11 = z14;
                        portraitOverlayFrames2 = (PortraitOverlayFrames) objB2;
                        ExportDepthSplitLayout exportDepthSplitLayout8 = exportDepthSplitLayout6;
                        final String str8 = str6;
                        ?? r15 = z11;
                        final b.FrameBitmaps frameBitmapsI = b.a.i(this.$localPipeline, exportDepthSplitLayout8, portraitOverlayFrames2, this.$outlineEffectEnabled, this.$mainContentExportTrack);
                        exportDepthSplitLayout7 = exportDepthSplitLayout8;
                        if (portraitOverlayFrames2 != null) {
                            portraitOverlayFrames2.d();
                            Unit unit = Unit.INSTANCE;
                        }
                        if (this.this$0.exportRun.b()) {
                            Bitmap bg2 = frameBitmapsI.getBg();
                            if (bg2 != null) {
                                bg2.recycle();
                                Unit unit2 = Unit.INSTANCE;
                            }
                            Bitmap portrait2 = frameBitmapsI.getPortrait();
                            if (portrait2 != null) {
                                portrait2.recycle();
                                Unit unit3 = Unit.INSTANCE;
                            }
                            return Boxing.boxBoolean(z);
                        }
                        Bitmap bitmapC = p97.c(exportDepthSplitLayout7, frameBitmapsI.getBg(), frameBitmapsI.getPortrait());
                        ?? r6 = (this.$localPipeline.getUseStaticLayerExport() || !(bitmapC == null || ea7.a.a(bitmapC))) ? z : 1;
                        if (r6 == 0) {
                            ha7 ha7Var = this.$writePool;
                            final File file = this.$bgDir;
                            final File file2 = this.$portraitDir;
                            final ExportImageFormat exportImageFormat = this.$bgFormat;
                            final ExportImageFormat exportImageFormat2 = this.$portraitFormat;
                            final int i13 = this.$maxImageBytes;
                            final a.C0408a c0408a = this.$pngSizeLock;
                            ha7Var.i(new Function0() { // from class: com.heytap.health.video.internal.export.m
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SplitDepthPngExporter$export$2$frameCount$5.invokeSuspend$lambda$4(frameBitmapsI, file, file2, str8, exportImageFormat, exportImageFormat2, i13, c0408a);
                                }
                            });
                            return Boxing.boxBoolean(true);
                        }
                        str7 = str8;
                        ?? r152 = r15 + 1;
                        this.$frameBlankCount.element++;
                        if (r152 >= iho.a.a()) {
                            Bitmap bg3 = frameBitmapsI.getBg();
                            if (bg3 != null) {
                                bg3.recycle();
                                Unit unit4 = Unit.INSTANCE;
                            }
                            Bitmap portrait3 = frameBitmapsI.getPortrait();
                            if (portrait3 != null) {
                                portrait3.recycle();
                                Unit unit5 = Unit.INSTANCE;
                            }
                            tho.e(this.this$0.tag, "export blank mainContent frameIndex=" + i12 + " attempts=" + r152 + " layout=" + exportDepthSplitLayout7 + " probe=" + (bitmapC == null ? "none" : bitmapC == frameBitmapsI.getBg() ? "bg" : "portrait"));
                            return Boxing.boxBoolean(z);
                        }
                        Bitmap bg4 = frameBitmapsI.getBg();
                        if (bg4 != null) {
                            bg4.recycle();
                            Unit unit6 = Unit.INSTANCE;
                        }
                        Bitmap portrait4 = frameBitmapsI.getPortrait();
                        if (portrait4 != null) {
                            portrait4.recycle();
                            Unit unit7 = Unit.INSTANCE;
                        }
                        qc3 qc3Var6 = this.$localPipeline;
                        long j8 = this.$frameAwaitMs;
                        this.L$0 = str7;
                        this.L$1 = exportDepthSplitLayout7;
                        this.L$2 = SpillingKt.nullOutSpilledVariable(portraitOverlayFrames2);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(frameBitmapsI);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(bitmapC);
                        this.I$0 = i12;
                        this.J$0 = j5;
                        this.Z$0 = z13;
                        this.I$1 = r152;
                        this.I$2 = r6;
                        this.label = 6;
                        objInvokeSuspend$awaitExportFrame2 = SplitDepthPngExporter$export$2.invokeSuspend$awaitExportFrame(qc3Var6, j8, 2, this);
                        z12 = r152;
                        if (objInvokeSuspend$awaitExportFrame2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        exportDepthSplitLayoutF = exportDepthSplitLayout7;
                        str5 = str7;
                        if (((Boolean) objInvokeSuspend$awaitExportFrame2).booleanValue()) {
                            return Boxing.boxBoolean(z);
                        }
                        j6 = j5;
                        z14 = z12;
                        sreVar6 = this.$portraitTopOverlayCompositor;
                        if (sreVar6 != null) {
                            j5 = j6;
                            exportDepthSplitLayout8 = exportDepthSplitLayoutF;
                            str8 = str5;
                            portraitOverlayFrames2 = null;
                            r15 = z14;
                            final b.FrameBitmaps frameBitmapsI2 = b.a.i(this.$localPipeline, exportDepthSplitLayout8, portraitOverlayFrames2, this.$outlineEffectEnabled, this.$mainContentExportTrack);
                            exportDepthSplitLayout7 = exportDepthSplitLayout8;
                            if (portraitOverlayFrames2 != null) {
                            }
                            if (this.this$0.exportRun.b()) {
                            }
                        }
                    }
                } else {
                    if (!z13) {
                        qc3 qc3Var7 = this.$localPipeline;
                        long j9 = this.$frameAwaitMs;
                        long jF = iho.a.f();
                        this.L$0 = strA;
                        this.I$0 = i12;
                        this.J$0 = j6;
                        this.Z$0 = z13;
                        this.label = 1;
                        if (SplitDepthPngExporter$export$2.invokeSuspend$awaitExportFrameWithBudget(qc3Var7, j9, jF, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str = strA;
                        strA = str;
                    }
                    if (!this.this$0.exportRun.b()) {
                        return Boxing.boxBoolean(z);
                    }
                    ExportDepthSplitLayout exportDepthSplitLayoutF2 = p97.f(this.$depthEffectEnabled, this.$slotMaskExportEnabled, this.$staticBgPortraitVideoHybrid, false, 8, null);
                    int iCoerceAtLeast = RangesKt.coerceAtLeast(iho.a.e(), 1);
                    objectRef = new Ref.ObjectRef();
                    Ref.FloatRef floatRef4 = new Ref.FloatRef();
                    floatRef4.element = -1.0f;
                    objectRef2 = new Ref.ObjectRef();
                    sreVar = this.$portraitTopOverlayCompositor;
                    exportSession = this.$session;
                    z2 = this.$depthEffectEnabled;
                    qc3Var = this.$localPipeline;
                    z3 = this.$outlineEffectEnabled;
                    i = iCoerceAtLeast;
                    obj2 = coroutine_suspended;
                    mainContentExportTrack = this.$mainContentExportTrack;
                    j = this.$frameAwaitMs;
                    floatRef = floatRef4;
                    r3 = z;
                    exportDepthSplitLayout = exportDepthSplitLayoutF2;
                    if (r3 >= i) {
                        String str9 = strA;
                        float fC2 = iho.a.c();
                        if (floatRef.element >= fC2 && (obj4 = objectRef.element) != null) {
                            if (obj4 == null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            b.FrameBitmaps frameBitmaps2 = (b.FrameBitmaps) obj4;
                            b.FrameBitmaps frameBitmaps3 = (b.FrameBitmaps) objectRef2.element;
                            if (frameBitmaps3 != null) {
                                if (frameBitmaps3 != frameBitmaps2) {
                                    Bitmap bg5 = frameBitmaps3.getBg();
                                    if (bg5 != null) {
                                        bg5.recycle();
                                        Unit unit8 = Unit.INSTANCE;
                                    }
                                    Bitmap portrait5 = frameBitmaps3.getPortrait();
                                    if (portrait5 != null) {
                                        portrait5.recycle();
                                        Unit unit9 = Unit.INSTANCE;
                                    }
                                }
                                Unit unit10 = Unit.INSTANCE;
                            }
                            g.a(frameBitmaps2, this.$bgDir, this.$portraitDir, str9, this.$bgFormat, this.$portraitFormat, this.$maxImageBytes, this.$pngSizeLock);
                            return Boxing.boxBoolean(true);
                        }
                        b.FrameBitmaps frameBitmaps4 = (b.FrameBitmaps) objectRef.element;
                        if (frameBitmaps4 != null) {
                            Bitmap bg6 = frameBitmaps4.getBg();
                            if (bg6 != null) {
                                bg6.recycle();
                                Unit unit11 = Unit.INSTANCE;
                            }
                            Bitmap portrait6 = frameBitmaps4.getPortrait();
                            if (portrait6 != null) {
                                portrait6.recycle();
                                Unit unit12 = Unit.INSTANCE;
                            }
                        }
                        b.FrameBitmaps frameBitmaps5 = (b.FrameBitmaps) objectRef2.element;
                        if (frameBitmaps5 != null) {
                            if (frameBitmaps5 != objectRef.element) {
                                Bitmap bg7 = frameBitmaps5.getBg();
                                if (bg7 != null) {
                                    bg7.recycle();
                                    Unit unit13 = Unit.INSTANCE;
                                }
                                Bitmap portrait7 = frameBitmaps5.getPortrait();
                                if (portrait7 != null) {
                                    portrait7.recycle();
                                    Unit unit14 = Unit.INSTANCE;
                                }
                            }
                            Unit unit15 = Unit.INSTANCE;
                        }
                        tho.e(this.this$0.tag, "export single frame blank mainContent bestRatio=" + floatRef.element + " min=" + fC2);
                        return Boxing.boxBoolean(z);
                    }
                    if (r3 > 0) {
                        this.L$0 = strA;
                        this.L$1 = exportDepthSplitLayout;
                        this.L$2 = objectRef;
                        this.L$3 = floatRef;
                        this.L$4 = objectRef2;
                        this.L$5 = sreVar;
                        this.L$6 = exportSession;
                        this.L$7 = qc3Var;
                        this.L$8 = mainContentExportTrack;
                        this.I$0 = i12;
                        this.J$0 = j6;
                        this.Z$0 = z13;
                        this.I$1 = i;
                        exportDepthSplitLayout2 = exportDepthSplitLayout;
                        this.Z$1 = z2;
                        boolean z16 = z3;
                        this.Z$2 = z16;
                        sre sreVar7 = sreVar;
                        String str10 = strA;
                        long j10 = j;
                        this.J$1 = j10;
                        this.I$2 = r3;
                        this.I$3 = r3;
                        this.I$4 = z ? 1 : 0;
                        this.label = 2;
                        int i14 = r3;
                        obj3 = obj2;
                        if (SplitDepthPngExporter$export$2.invokeSuspend$awaitExportFrame(qc3Var, j10, 1, this) == obj3) {
                            return obj3;
                        }
                        i3 = i14;
                        i2 = 0;
                        sreVar2 = sreVar7;
                        qc3Var2 = qc3Var;
                        z4 = z2;
                        floatRef2 = floatRef;
                        str2 = str10;
                        mainContentExportTrack2 = mainContentExportTrack;
                        exportSession2 = exportSession;
                        j2 = j10;
                        z5 = z16;
                        i4 = i3;
                        i5 = i2;
                        exportSession3 = exportSession2;
                        obj2 = obj3;
                        i7 = i3;
                        z7 = z4;
                        sreVar3 = sreVar2;
                        objectRef3 = objectRef;
                        i6 = i4;
                        z6 = z5;
                        i8 = i;
                        floatRef3 = floatRef2;
                        qc3Var3 = qc3Var2;
                        str3 = str2;
                        objectRef4 = objectRef2;
                        mainContentExportTrack3 = mainContentExportTrack2;
                        j3 = j2;
                        ExportDepthSplitLayout exportDepthSplitLayout9 = exportDepthSplitLayout2;
                        if (sreVar3 != null) {
                            int outWidth2 = exportSession3.getOutWidth();
                            int outHeight2 = exportSession3.getOutHeight();
                            this.L$0 = str3;
                            this.L$1 = exportDepthSplitLayout9;
                            this.L$2 = objectRef3;
                            this.L$3 = floatRef3;
                            this.L$4 = objectRef4;
                            this.L$5 = sreVar3;
                            ExportSession exportSession6 = exportSession3;
                            this.L$6 = exportSession6;
                            this.L$7 = qc3Var3;
                            this.L$8 = mainContentExportTrack3;
                            this.I$0 = i12;
                            this.J$0 = j6;
                            this.Z$0 = z13;
                            this.I$1 = i8;
                            this.Z$1 = z7;
                            this.Z$2 = z6;
                            Ref.ObjectRef objectRef7 = objectRef4;
                            sre sreVar8 = sreVar3;
                            this.J$1 = j3;
                            int i15 = i6;
                            this.I$2 = i15;
                            this.I$3 = i7;
                            this.I$4 = i5;
                            this.label = 3;
                            int i16 = i8;
                            boolean z17 = z6;
                            boolean z18 = z7;
                            long j11 = j6;
                            j4 = j3;
                            mainContentExportTrack4 = mainContentExportTrack3;
                            qc3Var4 = qc3Var3;
                            coroutine_suspended = obj2;
                            z = false;
                            objB = ExportPortraitOverlayFramesKt.b(sreVar8, outWidth2, outHeight2, j11, z18, false, this, 16, null);
                            j6 = j11;
                            if (objB == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            sreVar5 = sreVar8;
                            z9 = z18;
                            exportSession5 = exportSession6;
                            z10 = z17;
                            i10 = i15;
                            objectRef6 = objectRef7;
                            i11 = i16;
                            exportDepthSplitLayout4 = exportDepthSplitLayout9;
                            Ref.ObjectRef objectRef8 = objectRef6;
                            str4 = str3;
                            objectRef5 = objectRef8;
                            z2 = z9;
                            i9 = i11;
                            exportSession4 = exportSession5;
                            portraitOverlayFrames = (PortraitOverlayFrames) objB;
                            z8 = z10;
                            exportDepthSplitLayout3 = exportDepthSplitLayout4;
                            floatRef = floatRef3;
                            sreVar4 = sreVar5;
                            MainContentExportTrack mainContentExportTrack5 = mainContentExportTrack4;
                            qc3 qc3Var8 = qc3Var4;
                            ?? I = b.a.i(qc3Var8, exportDepthSplitLayout3, portraitOverlayFrames, z8, mainContentExportTrack5);
                            if (portraitOverlayFrames != null) {
                                portraitOverlayFrames.d();
                                Unit unit16 = Unit.INSTANCE;
                            }
                            frameBitmaps = (b.FrameBitmaps) objectRef5.element;
                            objectRef5.element = I;
                            if (frameBitmaps != null && frameBitmaps != objectRef3.element && frameBitmaps != I) {
                                bg = frameBitmaps.getBg();
                                if (bg != null) {
                                    bg.recycle();
                                    Unit unit17 = Unit.INSTANCE;
                                }
                                portrait = frameBitmaps.getPortrait();
                                if (portrait != null) {
                                    portrait.recycle();
                                    Unit unit18 = Unit.INSTANCE;
                                }
                            }
                            Bitmap bitmapC2 = p97.c(exportDepthSplitLayout3, I.getBg(), I.getPortrait());
                            fC = bitmapC2 != null ? ea7.c(ea7.a, bitmapC2, 0, 0, 6, null) : 0.0f;
                            if (fC <= floatRef.element) {
                                exportDepthSplitLayout5 = exportDepthSplitLayout3;
                            } else {
                                b.FrameBitmaps frameBitmaps6 = (b.FrameBitmaps) objectRef3.element;
                                if (frameBitmaps6 == null || frameBitmaps6 == I) {
                                    exportDepthSplitLayout5 = exportDepthSplitLayout3;
                                } else {
                                    exportDepthSplitLayout5 = exportDepthSplitLayout3;
                                    if (frameBitmaps6 != objectRef5.element) {
                                        Bitmap bg8 = frameBitmaps6.getBg();
                                        if (bg8 != null) {
                                            bg8.recycle();
                                            Unit unit19 = Unit.INSTANCE;
                                        }
                                        Bitmap portrait8 = frameBitmaps6.getPortrait();
                                        if (portrait8 != null) {
                                            portrait8.recycle();
                                            Unit unit20 = Unit.INSTANCE;
                                        }
                                    }
                                }
                                objectRef3.element = I;
                                floatRef.element = fC;
                            }
                            int i17 = i10 + 1;
                            obj2 = coroutine_suspended;
                            objectRef2 = objectRef5;
                            objectRef = objectRef3;
                            exportSession = exportSession4;
                            exportDepthSplitLayout = exportDepthSplitLayout5;
                            qc3Var = qc3Var8;
                            z3 = z8;
                            mainContentExportTrack = mainContentExportTrack5;
                            sreVar = sreVar4;
                            strA = str4;
                            i = i9;
                            j = j4;
                            r3 = i17;
                            if (r3 >= i) {
                            }
                        } else {
                            qc3Var4 = qc3Var3;
                            i9 = i8;
                            coroutine_suspended = obj2;
                            j4 = j3;
                            z = false;
                            Ref.ObjectRef objectRef9 = objectRef4;
                            mainContentExportTrack4 = mainContentExportTrack3;
                            Ref.FloatRef floatRef5 = floatRef3;
                            sreVar4 = sreVar3;
                            floatRef = floatRef5;
                            z2 = z7;
                            z8 = z6;
                            str4 = str3;
                            objectRef5 = objectRef9;
                            int i18 = i6;
                            exportSession4 = exportSession3;
                            i10 = i18;
                            exportDepthSplitLayout3 = exportDepthSplitLayout9;
                            portraitOverlayFrames = null;
                            MainContentExportTrack mainContentExportTrack52 = mainContentExportTrack4;
                            qc3 qc3Var82 = qc3Var4;
                            ?? I2 = b.a.i(qc3Var82, exportDepthSplitLayout3, portraitOverlayFrames, z8, mainContentExportTrack52);
                            if (portraitOverlayFrames != null) {
                            }
                            frameBitmaps = (b.FrameBitmaps) objectRef5.element;
                            objectRef5.element = I2;
                            if (frameBitmaps != null) {
                                bg = frameBitmaps.getBg();
                                if (bg != null) {
                                }
                                portrait = frameBitmaps.getPortrait();
                                if (portrait != null) {
                                }
                            }
                            Bitmap bitmapC22 = p97.c(exportDepthSplitLayout3, I2.getBg(), I2.getPortrait());
                            if (bitmapC22 != null) {
                            }
                            if (fC <= floatRef.element) {
                            }
                            int i172 = i10 + 1;
                            obj2 = coroutine_suspended;
                            objectRef2 = objectRef5;
                            objectRef = objectRef3;
                            exportSession = exportSession4;
                            exportDepthSplitLayout = exportDepthSplitLayout5;
                            qc3Var = qc3Var82;
                            z3 = z8;
                            mainContentExportTrack = mainContentExportTrack52;
                            sreVar = sreVar4;
                            strA = str4;
                            i = i9;
                            j = j4;
                            r3 = i172;
                            if (r3 >= i) {
                            }
                        }
                    } else {
                        exportDepthSplitLayout2 = exportDepthSplitLayout;
                        long j12 = j;
                        i6 = r3;
                        boolean z19 = z3;
                        qc3 qc3Var9 = qc3Var;
                        objectRef3 = objectRef;
                        qc3Var3 = qc3Var9;
                        exportSession3 = exportSession;
                        str3 = strA;
                        z7 = z2;
                        sreVar3 = sreVar;
                        i5 = 0;
                        j3 = j12;
                        i8 = i;
                        z6 = z19;
                        i7 = i6;
                        floatRef3 = floatRef;
                        objectRef4 = objectRef2;
                        mainContentExportTrack3 = mainContentExportTrack;
                        ExportDepthSplitLayout exportDepthSplitLayout92 = exportDepthSplitLayout2;
                        if (sreVar3 != null) {
                        }
                    }
                }
                break;
            case 1:
                z = false;
                str = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                strA = str;
                if (!this.this$0.exportRun.b()) {
                }
                break;
            case 2:
                int i19 = this.I$4;
                int i20 = this.I$3;
                int i21 = this.I$2;
                long j13 = this.J$1;
                boolean z20 = this.Z$2;
                boolean z21 = this.Z$1;
                int i22 = this.I$1;
                MainContentExportTrack mainContentExportTrack6 = (MainContentExportTrack) this.L$8;
                qc3 qc3Var10 = (qc3) this.L$7;
                i2 = i19;
                exportSession2 = (ExportSession) this.L$6;
                sreVar2 = (sre) this.L$5;
                Ref.ObjectRef objectRef10 = (Ref.ObjectRef) this.L$4;
                floatRef2 = (Ref.FloatRef) this.L$3;
                Ref.ObjectRef objectRef11 = (Ref.ObjectRef) this.L$2;
                ExportDepthSplitLayout exportDepthSplitLayout10 = (ExportDepthSplitLayout) this.L$1;
                str2 = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                i3 = i20;
                obj3 = coroutine_suspended;
                objectRef2 = objectRef10;
                mainContentExportTrack2 = mainContentExportTrack6;
                z4 = z21;
                z5 = z20;
                i4 = i21;
                objectRef = objectRef11;
                exportDepthSplitLayout2 = exportDepthSplitLayout10;
                qc3Var2 = qc3Var10;
                i = i22;
                j2 = j13;
                i5 = i2;
                exportSession3 = exportSession2;
                obj2 = obj3;
                i7 = i3;
                z7 = z4;
                sreVar3 = sreVar2;
                objectRef3 = objectRef;
                i6 = i4;
                z6 = z5;
                i8 = i;
                floatRef3 = floatRef2;
                qc3Var3 = qc3Var2;
                str3 = str2;
                objectRef4 = objectRef2;
                mainContentExportTrack3 = mainContentExportTrack2;
                j3 = j2;
                ExportDepthSplitLayout exportDepthSplitLayout922 = exportDepthSplitLayout2;
                if (sreVar3 != null) {
                }
                break;
            case 3:
                int i23 = this.I$2;
                long j14 = this.J$1;
                z10 = this.Z$2;
                z9 = this.Z$1;
                i11 = this.I$1;
                MainContentExportTrack mainContentExportTrack7 = (MainContentExportTrack) this.L$8;
                qc3 qc3Var11 = (qc3) this.L$7;
                z = false;
                exportSession5 = (ExportSession) this.L$6;
                sre sreVar9 = (sre) this.L$5;
                i10 = i23;
                objectRef6 = (Ref.ObjectRef) this.L$4;
                Ref.FloatRef floatRef6 = (Ref.FloatRef) this.L$3;
                Ref.ObjectRef objectRef12 = (Ref.ObjectRef) this.L$2;
                ExportDepthSplitLayout exportDepthSplitLayout11 = (ExportDepthSplitLayout) this.L$1;
                String str11 = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                mainContentExportTrack4 = mainContentExportTrack7;
                objectRef3 = objectRef12;
                j4 = j14;
                qc3Var4 = qc3Var11;
                sreVar5 = sreVar9;
                floatRef3 = floatRef6;
                objB = obj;
                str3 = str11;
                exportDepthSplitLayout4 = exportDepthSplitLayout11;
                Ref.ObjectRef objectRef82 = objectRef6;
                str4 = str3;
                objectRef5 = objectRef82;
                z2 = z9;
                i9 = i11;
                exportSession4 = exportSession5;
                portraitOverlayFrames = (PortraitOverlayFrames) objB;
                z8 = z10;
                exportDepthSplitLayout3 = exportDepthSplitLayout4;
                floatRef = floatRef3;
                sreVar4 = sreVar5;
                MainContentExportTrack mainContentExportTrack522 = mainContentExportTrack4;
                qc3 qc3Var822 = qc3Var4;
                ?? I22 = b.a.i(qc3Var822, exportDepthSplitLayout3, portraitOverlayFrames, z8, mainContentExportTrack522);
                if (portraitOverlayFrames != null) {
                }
                frameBitmaps = (b.FrameBitmaps) objectRef5.element;
                objectRef5.element = I22;
                if (frameBitmaps != null) {
                }
                Bitmap bitmapC222 = p97.c(exportDepthSplitLayout3, I22.getBg(), I22.getPortrait());
                if (bitmapC222 != null) {
                }
                if (fC <= floatRef.element) {
                }
                int i1722 = i10 + 1;
                obj2 = coroutine_suspended;
                objectRef2 = objectRef5;
                objectRef = objectRef3;
                exportSession = exportSession4;
                exportDepthSplitLayout = exportDepthSplitLayout5;
                qc3Var = qc3Var822;
                z3 = z8;
                mainContentExportTrack = mainContentExportTrack522;
                sreVar = sreVar4;
                strA = str4;
                i = i9;
                j = j4;
                r3 = i1722;
                if (r3 >= i) {
                }
                break;
            case 4:
                String str12 = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                strA = str12;
                z = false;
                objInvokeSuspend$awaitExportFrame = obj;
                if (!((Boolean) objInvokeSuspend$awaitExportFrame).booleanValue()) {
                }
                exportDepthSplitLayoutF = p97.f(this.$depthEffectEnabled, this.$slotMaskExportEnabled, this.$staticBgPortraitVideoHybrid, false, 8, null);
                str5 = strA;
                boolean z142 = z;
                sreVar6 = this.$portraitTopOverlayCompositor;
                if (sreVar6 != null) {
                }
                break;
            case 5:
                ?? r02 = this.I$1;
                exportDepthSplitLayout6 = (ExportDepthSplitLayout) this.L$1;
                str6 = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                z11 = r02;
                j5 = j6;
                z = false;
                objB2 = obj;
                portraitOverlayFrames2 = (PortraitOverlayFrames) objB2;
                ExportDepthSplitLayout exportDepthSplitLayout82 = exportDepthSplitLayout6;
                final String str82 = str6;
                ?? r153 = z11;
                final b.FrameBitmaps frameBitmapsI22 = b.a.i(this.$localPipeline, exportDepthSplitLayout82, portraitOverlayFrames2, this.$outlineEffectEnabled, this.$mainContentExportTrack);
                exportDepthSplitLayout7 = exportDepthSplitLayout82;
                if (portraitOverlayFrames2 != null) {
                }
                if (this.this$0.exportRun.b()) {
                }
                break;
            case 6:
                ?? r03 = this.I$1;
                exportDepthSplitLayout7 = (ExportDepthSplitLayout) this.L$1;
                str7 = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                objInvokeSuspend$awaitExportFrame2 = obj;
                z12 = r03;
                j5 = j6;
                z = false;
                exportDepthSplitLayoutF = exportDepthSplitLayout7;
                str5 = str7;
                if (((Boolean) objInvokeSuspend$awaitExportFrame2).booleanValue()) {
                }
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Object invoke(Integer num, Long l, Boolean bool, Continuation<? super Boolean> continuation) {
        return invoke(num.intValue(), l.longValue(), bool.booleanValue(), continuation);
    }
}
