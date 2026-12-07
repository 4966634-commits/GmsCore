package com.heytap.health.video.internal.export;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.api.ExportFrameTrack;
import com.heytap.health.video.depth.DepthCompositePlayerView;
import com.heytap.health.video.internal.export.PreviewGlDepthSequenceExporter;
import com.heytap.health.video.internal.export.a;
import com.heytap.health.video.internal.export.b;
import com.heytap.health.video.model.ExportImageFormat;
import com.oplus.aiunit.vision.ExportSession;
import com.oplus.aiunit.vision.SegmentRequest;
import com.oplus.aiunit.vision.ea7;
import com.oplus.aiunit.vision.ha7;
import com.oplus.aiunit.vision.jb7;
import com.oplus.aiunit.vision.jxe;
import com.oplus.aiunit.vision.rb7;
import com.oplus.aiunit.vision.sa7;
import com.oplus.aiunit.vision.ta7;
import com.oplus.aiunit.vision.wuj;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u009c\u0002\u00104\u001a\u0002032\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010 \u001a\u00020\u00172\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\f2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010!2\u0006\u0010&\u001a\u00020%2\"\u0010*\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0(\u0012\u0006\u0012\u0004\u0018\u00010\u00010'2\b\b\u0002\u0010+\u001a\u00020\u00172\b\b\u0002\u0010,\u001a\u00020\u00172\b\b\u0002\u0010-\u001a\u00020\u00172\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.2\u000e\b\u0002\u00102\u001a\b\u0012\u0004\u0012\u00020100H\u0086@¢\u0006\u0004\b4\u00105J\u008f\u0001\u0010H\u001a\u00020\u00172\f\u00102\u001a\b\u0012\u0004\u0012\u000201002\u0006\u00107\u001a\u0002062\u0006\u00108\u001a\u00020\f2\u0006\u0010&\u001a\u00020%2\u0006\u0010:\u001a\u0002092\u0006\u0010;\u001a\u0002092\u0006\u0010<\u001a\u00020!2\u0006\u0010=\u001a\u00020!2\u0006\u0010#\u001a\u00020\f2\b\u0010?\u001a\u0004\u0018\u00010>2\u0006\u0010A\u001a\u00020@2\u0006\u0010C\u001a\u00020B2\u0006\u0010D\u001a\u00020\u00172\u0006\u0010E\u001a\u00020\u00172\u0006\u0010G\u001a\u00020FH\u0002¢\u0006\u0004\bH\u0010IR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010R\u001a\u00020P8\u0002X\u0082D¢\u0006\u0006\n\u0004\bH\u0010Q¨\u0006S"}, d2 = {"Lcom/heytap/health/video/internal/export/PreviewGlDepthSequenceExporter;", "", "Landroid/content/Context;", "context", "Lcom/heytap/health/video/depth/DepthCompositePlayerView;", "depthView", "Lcom/oplus/aiunit/vision/jb7;", "exportRun", "<init>", "(Landroid/content/Context;Lcom/heytap/health/video/depth/DepthCompositePlayerView;Lcom/oplus/aiunit/vision/jb7;)V", "Landroid/net/Uri;", "videoUri", "", "targetFps", "", "startMs", "endMs", "exportWidth", "exportHeight", "Lcom/oplus/aiunit/vision/bb7;", "presentationShape", "Lcom/oplus/aiunit/vision/sre;", "portraitTopOverlayCompositor", "", "wasMainPlaying", "slotMaskExportEnabled", "cutoutEnabled", "userMaskEffectEnabled", "depthEffectEnabled", "staticBgPortraitVideoHybrid", "Lcom/oplus/aiunit/vision/sn5;", "depthStaticLayerExportSource", "requiresVideoTimelineForExport", "Lcom/heytap/health/video/model/ExportImageFormat;", "imageFormat", "maxImageBytes", "bgImageFormat", "Lcom/oplus/aiunit/vision/sa7$a$a;", "outputSpec", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "onProgress", "preferContainerSamples", "compositeMaskedThumbnail", "flatCompositeExport", "Lcom/heytap/health/video/api/MainContentExportTrack;", "mainContentExportTrack", "", "Lcom/oplus/aiunit/vision/wyh;", "segments", "Lcom/oplus/aiunit/vision/ia7;", "f", "(Landroid/net/Uri;IJLjava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/oplus/aiunit/vision/bb7;Lcom/oplus/aiunit/vision/sre;ZZZZZZLcom/oplus/aiunit/vision/sn5;ZLcom/heytap/health/video/model/ExportImageFormat;ILcom/heytap/health/video/model/ExportImageFormat;Lcom/oplus/aiunit/vision/sa7$a$a;Lkotlin/jvm/functions/Function2;ZZZLcom/heytap/health/video/api/MainContentExportTrack;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/kb7;", "session", "frameIndex", "Ljava/io/File;", "bgDir", "portraitDir", "bgFormat", "portraitFormat", "Lcom/heytap/health/video/internal/export/a$a;", "pngSizeLock", "Lcom/oplus/aiunit/vision/ha7;", "writePool", "Lcom/oplus/aiunit/vision/jxe;", "frameStats", "portraitIncludesDepthBase", "backgroundIsFullComposite", "Lcom/oplus/aiunit/vision/rb7;", "trackTally", "d", "(Ljava/util/List;Lcom/oplus/aiunit/vision/kb7;ILcom/oplus/aiunit/vision/sa7$a$a;Ljava/io/File;Ljava/io/File;Lcom/heytap/health/video/model/ExportImageFormat;Lcom/heytap/health/video/model/ExportImageFormat;ILcom/heytap/health/video/internal/export/a$a;Lcom/oplus/aiunit/vision/ha7;Lcom/oplus/aiunit/vision/jxe;ZZLcom/oplus/aiunit/vision/rb7;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "b", "Lcom/heytap/health/video/depth/DepthCompositePlayerView;", "c", "Lcom/oplus/aiunit/vision/jb7;", "", "Ljava/lang/String;", "tag", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPreviewGlDepthSequenceExporter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreviewGlDepthSequenceExporter.kt\ncom/heytap/health/video/internal/export/PreviewGlDepthSequenceExporter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,546:1\n1#2:547\n1374#3:548\n1460#3,5:549\n1563#3:554\n1634#3,3:555\n1563#3:558\n1634#3,3:559\n1563#3:562\n1634#3,3:563\n*S KotlinDebug\n*F\n+ 1 PreviewGlDepthSequenceExporter.kt\ncom/heytap/health/video/internal/export/PreviewGlDepthSequenceExporter\n*L\n210#1:548\n210#1:549,5\n213#1:554\n213#1:555,3\n214#1:558\n214#1:559,3\n215#1:562\n215#1:563,3\n*E\n"})
/* loaded from: classes10.dex */
public final class PreviewGlDepthSequenceExporter {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final DepthCompositePlayerView depthView;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final jb7 exportRun;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String tag;

    public PreviewGlDepthSequenceExporter(@NotNull Context context, @NotNull DepthCompositePlayerView depthView, @NotNull jb7 exportRun) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(depthView, "depthView");
        Intrinsics.checkNotNullParameter(exportRun, "exportRun");
        this.context = context;
        this.depthView = depthView;
        this.exportRun = exportRun;
        this.tag = "PreviewGlDepthSeqExporter";
    }

    public static final Unit e(ExportImageFormat exportImageFormat, a.C0408a c0408a, Bitmap bitmap, File file, String str, int i, jxe jxeVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (exportImageFormat != ExportImageFormat.PNG || c0408a == null) {
            a.a.e(bitmap, new File(file, str), exportImageFormat, i);
        } else {
            c0408a.b(bitmap, new File(file, str));
        }
        bitmap.recycle();
        jxeVar.b(System.currentTimeMillis() - jCurrentTimeMillis);
        return Unit.INSTANCE;
    }

    public static final boolean g(PreviewGlDepthSequenceExporter previewGlDepthSequenceExporter) {
        return previewGlDepthSequenceExporter.exportRun.b();
    }

    public static final Unit h(b.FrameBitmaps frameBitmaps, File file, File file2, String str, ExportImageFormat exportImageFormat, ExportImageFormat exportImageFormat2, int i, a.C0408a c0408a, jxe jxeVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        g.a(frameBitmaps, file, file2, str, exportImageFormat, exportImageFormat2, i, c0408a);
        jxeVar.b(System.currentTimeMillis() - jCurrentTimeMillis);
        return Unit.INSTANCE;
    }

    public final boolean d(List<SegmentRequest> segments, ExportSession session, int frameIndex, sa7.a.Sequence outputSpec, File bgDir, File portraitDir, ExportImageFormat bgFormat, ExportImageFormat portraitFormat, final int maxImageBytes, final a.C0408a pngSizeLock, ha7 writePool, final jxe frameStats, boolean portraitIncludesDepthBase, boolean backgroundIsFullComposite, rb7 trackTally) throws Throwable {
        Bitmap bitmapN1;
        boolean z = false;
        for (SegmentRequest segmentRequest : segments) {
            if (!trackTally.a(segmentRequest) && (bitmapN1 = this.depthView.N1(segmentRequest.getTrack(), segmentRequest.getBase(), session.getOutWidth(), session.getOutHeight(), segmentRequest.d(), portraitIncludesDepthBase, backgroundIsFullComposite)) != null) {
                final Bitmap bitmapA = wuj.a(bitmapN1, segmentRequest);
                if (ea7.a.a(bitmapA)) {
                    bitmapA.recycle();
                } else {
                    boolean z2 = segmentRequest.getTrack() == ExportFrameTrack.BACKGROUND;
                    final File file = z2 ? bgDir : portraitDir;
                    final ExportImageFormat exportImageFormat = z2 ? bgFormat : portraitFormat;
                    final String str = outputSpec.a(frameIndex) + "." + ta7.a(exportImageFormat);
                    trackTally.b(segmentRequest);
                    writePool.i(new Function0() { // from class: com.oplus.aiunit.vision.ixe
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PreviewGlDepthSequenceExporter.e(exportImageFormat, pngSizeLock, bitmapA, file, str, maxImageBytes, frameStats);
                        }
                    });
                    z = true;
                }
            }
        }
        return z;
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxOverflowException: Type update terminated with stack overflow, arg: (r14v102 com.oplus.aiunit.vision.kb7), method size: 18648
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:96)
        */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0986: MOVE (r205 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:40:0x0971 */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0e41: MOVE (r205 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:53:0x0e2e */
    /* JADX WARN: Not initialized variable reg: 28, insn: 0x0e47: MOVE (r207 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r28 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:53:0x0e2e */
    /* JADX WARN: Not initialized variable reg: 29, insn: 0x0e49: MOVE (r12 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r29 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:53:0x0e2e */
    /* JADX WARN: Not initialized variable reg: 30, insn: 0x0e4b: MOVE (r209 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r30 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:53:0x0e2e */
    /* JADX WARN: Not initialized variable reg: 31, insn: 0x0e4d: MOVE (r200 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r31 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:53:0x0e2e */
    /* JADX WARN: Not initialized variable reg: 32, insn: 0x0e4f: MOVE (r17 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r32 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:53:0x0e2e */
    /* JADX WARN: Not initialized variable reg: 33, insn: 0x0e51: MOVE (r18 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r33 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:53:0x0e2e */
    /* JADX WARN: Not initialized variable reg: 34, insn: 0x0e53: MOVE (r21 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r34 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:53:0x0e2e */
    /* JADX WARN: Not initialized variable reg: 35, insn: 0x0e55: MOVE (r22 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r35 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:53:0x0e2e */
    /* JADX WARN: Not initialized variable reg: 36, insn: 0x098c: MOVE (r207 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r36 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:40:0x0971 */
    /* JADX WARN: Not initialized variable reg: 36, insn: 0x0e57: MOVE (r8 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r36 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:53:0x0e2e */
    /* JADX WARN: Not initialized variable reg: 37, insn: 0x098e: MOVE (r12 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r37 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:40:0x0971 */
    /* JADX WARN: Not initialized variable reg: 37, insn: 0x0e59: MOVE (r4 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r37 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:53:0x0e2e */
    /* JADX WARN: Not initialized variable reg: 38, insn: 0x0990: MOVE (r209 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r38 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:40:0x0971 */
    /* JADX WARN: Not initialized variable reg: 38, insn: 0x0e5b: MOVE (r15 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r38 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:53:0x0e2e */
    /* JADX WARN: Not initialized variable reg: 39, insn: 0x0992: MOVE (r200 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r39 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:40:0x0971 */
    /* JADX WARN: Not initialized variable reg: 39, insn: 0x0e5d: MOVE (r14 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r39 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:53:0x0e2e */
    /* JADX WARN: Not initialized variable reg: 40, insn: 0x0994: MOVE (r17 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r40 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:40:0x0971 */
    /* JADX WARN: Not initialized variable reg: 40, insn: 0x0e5f: MOVE (r11 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r40 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:53:0x0e2e */
    /* JADX WARN: Not initialized variable reg: 41, insn: 0x0996: MOVE (r18 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r41 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:40:0x0971 */
    /* JADX WARN: Not initialized variable reg: 41, insn: 0x0e61: MOVE (r208 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r41 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:53:0x0e2e */
    /* JADX WARN: Not initialized variable reg: 42, insn: 0x0998: MOVE (r21 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r42 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:40:0x0971 */
    /* JADX WARN: Not initialized variable reg: 42, insn: 0x0e63: MOVE (r10 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r42 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:53:0x0e2e */
    /* JADX WARN: Not initialized variable reg: 43, insn: 0x099a: MOVE (r22 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r43 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:40:0x0971 */
    /* JADX WARN: Not initialized variable reg: 43, insn: 0x0e65: MOVE (r6 I:??[long, double]) = (r43 I:??[long, double]), block:B:53:0x0e2e */
    /* JADX WARN: Not initialized variable reg: 44, insn: 0x099c: MOVE (r8 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r44 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:40:0x0971 */
    /* JADX WARN: Not initialized variable reg: 45, insn: 0x099e: MOVE (r4 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r45 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:40:0x0971 */
    /* JADX WARN: Not initialized variable reg: 45, insn: 0x0e67: MOVE (r5 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r45 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:53:0x0e2e */
    /* JADX WARN: Not initialized variable reg: 46, insn: 0x09a0: MOVE (r15 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r46 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:40:0x0971 */
    /* JADX WARN: Not initialized variable reg: 47, insn: 0x09a2: MOVE (r14 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r47 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:40:0x0971 */
    /* JADX WARN: Not initialized variable reg: 48, insn: 0x09a4: MOVE (r11 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r48 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:40:0x0971 */
    /* JADX WARN: Not initialized variable reg: 49, insn: 0x09a6: MOVE (r208 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r49 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:40:0x0971 */
    /* JADX WARN: Not initialized variable reg: 50, insn: 0x09a8: MOVE (r10 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r50 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:40:0x0971 */
    /* JADX WARN: Not initialized variable reg: 51, insn: 0x09aa: MOVE (r6 I:??[long, double]) = (r51 I:??[long, double]), block:B:40:0x0971 */
    /* JADX WARN: Not initialized variable reg: 53, insn: 0x09ac: MOVE (r5 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r53 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:40:0x0971 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:1086:0x38a5 -> B:1205:0x3e03). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:1116:0x3a64 -> B:1205:0x3e03). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:1203:0x3d92 -> B:1204:0x3db0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:621:0x2876 -> B:1205:0x3e03). Please report as a decompilation issue!!! */
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object f(@org.jetbrains.annotations.NotNull android.net.Uri r205, int r206, long r207, @org.jetbrains.annotations.Nullable java.lang.Long r209, @org.jetbrains.annotations.Nullable java.lang.Integer r210, @org.jetbrains.annotations.Nullable java.lang.Integer r211, @org.jetbrains.annotations.NotNull com.oplus.aiunit.vision.ExportPresentationShape r212, @org.jetbrains.annotations.Nullable com.oplus.aiunit.vision.sre r213, boolean r214, boolean r215, boolean r216, boolean r217, boolean r218, boolean r219, @org.jetbrains.annotations.Nullable com.oplus.aiunit.vision.DepthStaticLayerExportSource r220, boolean r221, @org.jetbrains.annotations.NotNull com.heytap.health.video.model.ExportImageFormat r222, int r223, @org.jetbrains.annotations.Nullable com.heytap.health.video.model.ExportImageFormat r224, @org.jetbrains.annotations.NotNull com.oplus.aiunit.vision.sa7.a.Sequence r225, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r226, boolean r227, boolean r228, boolean r229, @org.jetbrains.annotations.Nullable com.heytap.health.video.api.MainContentExportTrack r230, @org.jetbrains.annotations.NotNull java.util.List<com.oplus.aiunit.vision.SegmentRequest> r231, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.oplus.aiunit.vision.ExportFramesResult> r232) {
        /*
            Method dump skipped, instructions count: 18648
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.health.video.internal.export.PreviewGlDepthSequenceExporter.f(android.net.Uri, int, long, java.lang.Long, java.lang.Integer, java.lang.Integer, com.oplus.aiunit.vision.bb7, com.oplus.aiunit.vision.sre, boolean, boolean, boolean, boolean, boolean, boolean, com.oplus.aiunit.vision.sn5, boolean, com.heytap.health.video.model.ExportImageFormat, int, com.heytap.health.video.model.ExportImageFormat, com.oplus.aiunit.vision.sa7$a$a, kotlin.jvm.functions.Function2, boolean, boolean, boolean, com.heytap.health.video.api.MainContentExportTrack, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
