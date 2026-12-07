package com.heytap.health.video.internal.export;

import android.content.Context;
import android.net.Uri;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.video.api.ExportException;
import com.heytap.health.video.api.MainContentExportTrack;
import com.heytap.health.video.api.VideoExporter;
import com.heytap.health.video.depth.DepthCompositePlayerView;
import com.heytap.health.video.internal.editor.DefaultVideoEditor;
import com.heytap.health.video.model.VideoEditorMode;
import com.oplus.aiunit.vision.ExportCropSpec;
import com.oplus.aiunit.vision.ExportEditorSnapshot;
import com.oplus.aiunit.vision.ExportEncodingSpec;
import com.oplus.aiunit.vision.ExportFramesResult;
import com.oplus.aiunit.vision.ExportPresentationShape;
import com.oplus.aiunit.vision.ExportResolution;
import com.oplus.aiunit.vision.ExportSplitVideoResult;
import com.oplus.aiunit.vision.ExportTimeRange;
import com.oplus.aiunit.vision.NormalSequenceExportResult;
import com.oplus.aiunit.vision.NormalVideoExportResult;
import com.oplus.aiunit.vision.PlayerPresentationShapeSpec;
import com.oplus.aiunit.vision.SegmentRequest;
import com.oplus.aiunit.vision.TextureWindowState;
import com.oplus.aiunit.vision.cvj;
import com.oplus.aiunit.vision.eb7;
import com.oplus.aiunit.vision.fb7;
import com.oplus.aiunit.vision.gb7;
import com.oplus.aiunit.vision.ib7;
import com.oplus.aiunit.vision.iho;
import com.oplus.aiunit.vision.jb7;
import com.oplus.aiunit.vision.sa7;
import com.oplus.aiunit.vision.xgo;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u008a\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ<\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\"\u0010\u0012\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u000eH\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J<\u0010\u0018\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\u00162\"\u0010\u0012\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u000eH\u0082@¢\u0006\u0004\b\u0018\u0010\u0019J<\u0010\u001b\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u001a2\"\u0010\u0012\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u000eH\u0082@¢\u0006\u0004\b\u001b\u0010\u001cJ<\u0010\u001e\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\u001d2\"\u0010\u0012\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u000eH\u0082@¢\u0006\u0004\b\u001e\u0010\u001fJ<\u0010\"\u001a\u00020!2\u0006\u0010\r\u001a\u00020 2\"\u0010\u0012\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u000eH\u0082@¢\u0006\u0004\b\"\u0010#J<\u0010&\u001a\u00020%2\u0006\u0010\r\u001a\u00020$2\"\u0010\u0012\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u000eH\u0082@¢\u0006\u0004\b&\u0010'J<\u0010)\u001a\u00020!2\u0006\u0010\r\u001a\u00020(2\"\u0010\u0012\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u000eH\u0082@¢\u0006\u0004\b)\u0010*J<\u0010,\u001a\u00020%2\u0006\u0010\r\u001a\u00020+2\"\u0010\u0012\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u000eH\u0082@¢\u0006\u0004\b,\u0010-J \u0001\u0010D\u001a\u00020C2\u0006\u0010/\u001a\u00020.2\n\b\u0002\u00101\u001a\u0004\u0018\u0001002\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u0002042\u0006\u00107\u001a\u0002062\u0006\u00109\u001a\u0002082\u0006\u0010;\u001a\u00020:2\"\u0010\u0012\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u000e2\b\b\u0002\u0010<\u001a\u0002042\b\b\u0002\u0010=\u001a\u0002042\n\b\u0002\u0010?\u001a\u0004\u0018\u00010>2\u000e\b\u0002\u0010B\u001a\b\u0012\u0004\u0012\u00020A0@H\u0082@¢\u0006\u0004\bD\u0010EJl\u0010J\u001a\u00020I2\u0006\u0010/\u001a\u00020.2\u0006\u00103\u001a\u0002022\u0006\u00107\u001a\u0002062\u0006\u0010;\u001a\u00020F2\"\u0010\u0012\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u000e2\u0006\u0010H\u001a\u00020G2\u000e\b\u0002\u0010B\u001a\b\u0012\u0004\u0012\u00020A0@H\u0082@¢\u0006\u0004\bJ\u0010KJ'\u0010N\u001a\u0002022\u0006\u0010L\u001a\u0002042\u0006\u0010M\u001a\u0002022\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\bN\u0010OJ\u0017\u0010P\u001a\u0002022\u0006\u0010M\u001a\u000202H\u0002¢\u0006\u0004\bP\u0010QJ:\u0010U\u001a\u00028\u0000\"\u0004\b\u0000\u0010R2\"\u0010T\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020S\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u000eH\u0082@¢\u0006\u0004\bU\u0010VJB\u0010W\u001a\u00028\u0000\"\u0004\b\u0000\u0010R2\u0006\u0010/\u001a\u00020.2\"\u0010T\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020S\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u000eH\u0082@¢\u0006\u0004\bW\u0010XJ\u0013\u0010[\u001a\u00020Z*\u00020YH\u0002¢\u0006\u0004\b[\u0010\\J'\u0010a\u001a\u00020`*\u00020]2\b\b\u0002\u0010^\u001a\u00020\u000f2\b\b\u0002\u0010_\u001a\u00020\u000fH\u0002¢\u0006\u0004\ba\u0010bJL\u0010f\u001a\u00028\u0000\"\b\b\u0000\u0010d*\u00020c2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000e2\"\u0010\u0012\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u000eH\u0096@¢\u0006\u0004\bf\u0010gR\u001c\u0010k\u001a\n h*\u0004\u0018\u00010\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u0014\u0010m\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010lR\u0016\u0010o\u001a\u00020S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010l¨\u0006p"}, d2 = {"Lcom/heytap/health/video/internal/export/VideoExporterImpl;", "Lcom/heytap/health/video/api/VideoExporter;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/oplus/aiunit/vision/xgo;", "editor", "", "C", "(Lcom/oplus/aiunit/vision/xgo;)V", "B", "Lcom/oplus/aiunit/vision/fb7$a;", "request", "Lkotlin/Function2;", "", "Lkotlin/coroutines/Continuation;", "", "onProgress", "Lcom/oplus/aiunit/vision/ib7$c;", "w", "(Lcom/oplus/aiunit/vision/fb7$a;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/fb7$b;", "Lcom/oplus/aiunit/vision/ib7$d;", "x", "(Lcom/oplus/aiunit/vision/fb7$b;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/gb7$a;", "y", "(Lcom/oplus/aiunit/vision/gb7$a;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/gb7$b;", "z", "(Lcom/oplus/aiunit/vision/gb7$b;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/eb7$a$a;", "Lcom/oplus/aiunit/vision/ib7$a;", "o", "(Lcom/oplus/aiunit/vision/eb7$a$a;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/eb7$a$c;", "Lcom/oplus/aiunit/vision/ib7$b;", "t", "(Lcom/oplus/aiunit/vision/eb7$a$c;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/eb7$a$b$a;", "r", "(Lcom/oplus/aiunit/vision/eb7$a$b$a;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/eb7$a$b$b;", CmcdData.STREAMING_FORMAT_SS, "(Lcom/oplus/aiunit/vision/eb7$a$b$b;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/w97;", "snapshot", "Lcom/heytap/health/video/depth/DepthCompositePlayerView;", "depthPlayer", "Lcom/oplus/aiunit/vision/qb7;", "requestTimeRange", "", "timelineSingleFrame", "Lcom/oplus/aiunit/vision/hb7;", "resolution", "Lcom/oplus/aiunit/vision/ca7;", "encoding", "Lcom/oplus/aiunit/vision/sa7$a$a;", "output", "compositeMaskedThumbnail", "flatCompositeExport", "Lcom/heytap/health/video/api/MainContentExportTrack;", "mainContentExportTrack", "", "Lcom/oplus/aiunit/vision/wyh;", "segments", "Lcom/oplus/aiunit/vision/ia7;", TtmlNode.TAG_P, "(Lcom/oplus/aiunit/vision/w97;Lcom/heytap/health/video/depth/DepthCompositePlayerView;Lcom/oplus/aiunit/vision/qb7;ZLcom/oplus/aiunit/vision/hb7;Lcom/oplus/aiunit/vision/ca7;Lcom/oplus/aiunit/vision/sa7$a$a;Lkotlin/jvm/functions/Function2;ZZLcom/heytap/health/video/api/MainContentExportTrack;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/sa7$a$b;", "Landroid/net/Uri;", "videoUri", "Lcom/oplus/aiunit/vision/pb7;", "u", "(Lcom/oplus/aiunit/vision/w97;Lcom/oplus/aiunit/vision/qb7;Lcom/oplus/aiunit/vision/hb7;Lcom/oplus/aiunit/vision/sa7$a$b;Lkotlin/jvm/functions/Function2;Landroid/net/Uri;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requiresVideoTimeline", "requested", "n", "(ZLcom/oplus/aiunit/vision/qb7;Z)Lcom/oplus/aiunit/vision/qb7;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Lcom/oplus/aiunit/vision/qb7;)Lcom/oplus/aiunit/vision/qb7;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/oplus/aiunit/vision/cvj;", "block", UserInfo.SEX_FEMALE, "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "G", "(Lcom/oplus/aiunit/vision/w97;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/n97;", "Lcom/oplus/aiunit/vision/i9n;", ExifInterface.LONGITUDE_EAST, "(Lcom/oplus/aiunit/vision/n97;)Lcom/oplus/aiunit/vision/i9n;", "Lcom/oplus/aiunit/vision/hpe;", "referenceLayoutWidthPx", "referenceLayoutHeightPx", "Lcom/oplus/aiunit/vision/bb7;", "D", "(Lcom/oplus/aiunit/vision/hpe;II)Lcom/oplus/aiunit/vision/bb7;", "Lcom/oplus/aiunit/vision/ib7;", "R", "Lcom/oplus/aiunit/vision/eb7;", "b", "(Lcom/oplus/aiunit/vision/eb7;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlin.jvm.PlatformType", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "appContext", "Lcom/oplus/aiunit/vision/cvj;", "defaultCore", "c", "activeCore", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class VideoExporterImpl implements VideoExporter {

    /* renamed from: a, reason: from kotlin metadata */
    public final Context appContext;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final cvj defaultCore;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public volatile cvj activeCore;

    public VideoExporterImpl(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context appContext = context.getApplicationContext();
        this.appContext = appContext;
        Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
        cvj cvjVar = new cvj(appContext, null, null, 6, null);
        this.defaultCore = cvjVar;
        this.activeCore = cvjVar;
    }

    public static /* synthetic */ Object q(VideoExporterImpl videoExporterImpl, ExportEditorSnapshot exportEditorSnapshot, DepthCompositePlayerView depthCompositePlayerView, ExportTimeRange exportTimeRange, boolean z, ExportResolution exportResolution, ExportEncodingSpec exportEncodingSpec, sa7.a.Sequence sequence, Function2 function2, boolean z2, boolean z3, MainContentExportTrack mainContentExportTrack, List list, Continuation continuation, int i, Object obj) {
        return videoExporterImpl.p(exportEditorSnapshot, (i & 2) != 0 ? null : depthCompositePlayerView, exportTimeRange, z, exportResolution, exportEncodingSpec, sequence, function2, (i & 256) != 0 ? false : z2, (i & 512) != 0 ? false : z3, (i & 1024) != 0 ? null : mainContentExportTrack, (i & 2048) != 0 ? CollectionsKt.emptyList() : list, continuation);
    }

    public static /* synthetic */ Object v(VideoExporterImpl videoExporterImpl, ExportEditorSnapshot exportEditorSnapshot, ExportTimeRange exportTimeRange, ExportResolution exportResolution, sa7.a.b bVar, Function2 function2, Uri uri, List list, Continuation continuation, int i, Object obj) {
        return videoExporterImpl.u(exportEditorSnapshot, exportTimeRange, exportResolution, bVar, function2, uri, (i & 64) != 0 ? CollectionsKt.emptyList() : list, continuation);
    }

    public final ExportTimeRange A(ExportTimeRange requested) {
        Long endMs = requested.getEndMs();
        return (endMs == null || endMs.longValue() > requested.getStartMs()) ? requested : ExportTimeRange.b(requested, 0L, Long.valueOf(requested.getStartMs() + 1), RangesKt.coerceAtLeast(requested.getFps(), 1), 1, null);
    }

    public final void B(xgo editor) throws ExportException.ModeMismatch {
        VideoEditorMode mode = editor.getMode();
        VideoEditorMode videoEditorMode = VideoEditorMode.DEPTH_SPLIT;
        if (mode != videoEditorMode) {
            throw new ExportException.ModeMismatch(videoEditorMode, editor.getMode());
        }
    }

    public final void C(xgo editor) throws ExportException.ModeMismatch {
        VideoEditorMode mode = editor.getMode();
        VideoEditorMode videoEditorMode = VideoEditorMode.STANDARD;
        if (mode != videoEditorMode) {
            throw new ExportException.ModeMismatch(videoEditorMode, editor.getMode());
        }
    }

    public final ExportPresentationShape D(PlayerPresentationShapeSpec playerPresentationShapeSpec, int i, int i2) {
        return new ExportPresentationShape(playerPresentationShapeSpec, i, i2);
    }

    public final TextureWindowState E(ExportCropSpec exportCropSpec) {
        return new TextureWindowState(exportCropSpec.getVisibleWidth(), exportCropSpec.getVisibleHeight(), exportCropSpec.getPanX(), exportCropSpec.getPanY());
    }

    public final <T> Object F(Function2<? super cvj, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super T> continuation) {
        this.activeCore = this.defaultCore;
        return function2.invoke(this.defaultCore, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final <T> Object G(ExportEditorSnapshot exportEditorSnapshot, Function2<? super cvj, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super T> continuation) {
        VideoExporterImpl$withDepthCore$1 videoExporterImpl$withDepthCore$1;
        if (continuation instanceof VideoExporterImpl$withDepthCore$1) {
            videoExporterImpl$withDepthCore$1 = (VideoExporterImpl$withDepthCore$1) continuation;
            int i = videoExporterImpl$withDepthCore$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                videoExporterImpl$withDepthCore$1.label = i - Integer.MIN_VALUE;
            } else {
                videoExporterImpl$withDepthCore$1 = new VideoExporterImpl$withDepthCore$1(this, continuation);
            }
        }
        Object objInvoke = videoExporterImpl$withDepthCore$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = videoExporterImpl$withDepthCore$1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objInvoke);
                Context appContext = this.appContext;
                Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
                cvj cvjVar = new cvj(appContext, exportEditorSnapshot.getSlotForegroundMask(), exportEditorSnapshot.getSlotBackgroundMask());
                this.activeCore = cvjVar;
                videoExporterImpl$withDepthCore$1.L$0 = SpillingKt.nullOutSpilledVariable(exportEditorSnapshot);
                videoExporterImpl$withDepthCore$1.L$1 = SpillingKt.nullOutSpilledVariable(function2);
                videoExporterImpl$withDepthCore$1.L$2 = SpillingKt.nullOutSpilledVariable(cvjVar);
                videoExporterImpl$withDepthCore$1.label = 1;
                objInvoke = function2.invoke(cvjVar, videoExporterImpl$withDepthCore$1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objInvoke);
            }
            return objInvoke;
        } finally {
            this.activeCore = this.defaultCore;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00b0, code lost:
    
        if (r7 == r1) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00d4, code lost:
    
        if (r7 == r1) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00f8, code lost:
    
        if (r7 == r1) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x011c, code lost:
    
        if (r7 == r1) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0140, code lost:
    
        if (r7 == r1) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0163, code lost:
    
        if (r7 == r1) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0186, code lost:
    
        if (r7 == r1) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01aa, code lost:
    
        if (r7 == r1) goto L73;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.heytap.health.video.api.VideoExporter
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <R extends ib7> Object b(@NotNull eb7<? extends R> eb7Var, @NotNull Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super R> continuation) throws ExportException.StaticLayerNotReady, ExportException.ModeMismatch, ExportException.StaticLayerMp4NotSupported, ExportException.NoVideoSource, ExportException.NoDepthExportSource {
        VideoExporterImpl$export$1 videoExporterImpl$export$1;
        if (continuation instanceof VideoExporterImpl$export$1) {
            videoExporterImpl$export$1 = (VideoExporterImpl$export$1) continuation;
            int i = videoExporterImpl$export$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                videoExporterImpl$export$1.label = i - Integer.MIN_VALUE;
            } else {
                videoExporterImpl$export$1 = new VideoExporterImpl$export$1(this, continuation);
            }
        }
        Object objS = videoExporterImpl$export$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (videoExporterImpl$export$1.label) {
            case 0:
                ResultKt.throwOnFailure(objS);
                if (eb7Var instanceof fb7.Sequence) {
                    videoExporterImpl$export$1.L$0 = SpillingKt.nullOutSpilledVariable(eb7Var);
                    videoExporterImpl$export$1.L$1 = SpillingKt.nullOutSpilledVariable(function2);
                    videoExporterImpl$export$1.label = 1;
                    objS = w((fb7.Sequence) eb7Var, function2, videoExporterImpl$export$1);
                    break;
                } else if (eb7Var instanceof fb7.Video) {
                    videoExporterImpl$export$1.L$0 = SpillingKt.nullOutSpilledVariable(eb7Var);
                    videoExporterImpl$export$1.L$1 = SpillingKt.nullOutSpilledVariable(function2);
                    videoExporterImpl$export$1.label = 2;
                    objS = x((fb7.Video) eb7Var, function2, videoExporterImpl$export$1);
                    break;
                } else if (eb7Var instanceof gb7.Sequence) {
                    videoExporterImpl$export$1.L$0 = SpillingKt.nullOutSpilledVariable(eb7Var);
                    videoExporterImpl$export$1.L$1 = SpillingKt.nullOutSpilledVariable(function2);
                    videoExporterImpl$export$1.label = 3;
                    objS = y((gb7.Sequence) eb7Var, function2, videoExporterImpl$export$1);
                    break;
                } else if (eb7Var instanceof gb7.Video) {
                    videoExporterImpl$export$1.L$0 = SpillingKt.nullOutSpilledVariable(eb7Var);
                    videoExporterImpl$export$1.L$1 = SpillingKt.nullOutSpilledVariable(function2);
                    videoExporterImpl$export$1.label = 4;
                    objS = z((gb7.Video) eb7Var, function2, videoExporterImpl$export$1);
                    break;
                } else if (eb7Var instanceof eb7.a.Sequence) {
                    videoExporterImpl$export$1.L$0 = SpillingKt.nullOutSpilledVariable(eb7Var);
                    videoExporterImpl$export$1.L$1 = SpillingKt.nullOutSpilledVariable(function2);
                    videoExporterImpl$export$1.label = 5;
                    objS = o((eb7.a.Sequence) eb7Var, function2, videoExporterImpl$export$1);
                    break;
                } else if (eb7Var instanceof eb7.a.Video) {
                    videoExporterImpl$export$1.L$0 = SpillingKt.nullOutSpilledVariable(eb7Var);
                    videoExporterImpl$export$1.L$1 = SpillingKt.nullOutSpilledVariable(function2);
                    videoExporterImpl$export$1.label = 6;
                    objS = t((eb7.a.Video) eb7Var, function2, videoExporterImpl$export$1);
                    break;
                } else if (eb7Var instanceof eb7.a.b.Sequence) {
                    videoExporterImpl$export$1.L$0 = SpillingKt.nullOutSpilledVariable(eb7Var);
                    videoExporterImpl$export$1.L$1 = SpillingKt.nullOutSpilledVariable(function2);
                    videoExporterImpl$export$1.label = 7;
                    objS = r((eb7.a.b.Sequence) eb7Var, function2, videoExporterImpl$export$1);
                    break;
                } else {
                    if (!(eb7Var instanceof eb7.a.b.Video)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    videoExporterImpl$export$1.L$0 = SpillingKt.nullOutSpilledVariable(eb7Var);
                    videoExporterImpl$export$1.L$1 = SpillingKt.nullOutSpilledVariable(function2);
                    videoExporterImpl$export$1.label = 8;
                    objS = s((eb7.a.b.Video) eb7Var, function2, videoExporterImpl$export$1);
                    break;
                }
                return coroutine_suspended;
            case 1:
                ResultKt.throwOnFailure(objS);
                Intrinsics.checkNotNull(objS, "null cannot be cast to non-null type R of com.heytap.health.video.internal.export.VideoExporterImpl.export");
                return (ib7) objS;
            case 2:
                ResultKt.throwOnFailure(objS);
                Intrinsics.checkNotNull(objS, "null cannot be cast to non-null type R of com.heytap.health.video.internal.export.VideoExporterImpl.export");
                return (ib7) objS;
            case 3:
                ResultKt.throwOnFailure(objS);
                Intrinsics.checkNotNull(objS, "null cannot be cast to non-null type R of com.heytap.health.video.internal.export.VideoExporterImpl.export");
                return (ib7) objS;
            case 4:
                ResultKt.throwOnFailure(objS);
                Intrinsics.checkNotNull(objS, "null cannot be cast to non-null type R of com.heytap.health.video.internal.export.VideoExporterImpl.export");
                return (ib7) objS;
            case 5:
                ResultKt.throwOnFailure(objS);
                Intrinsics.checkNotNull(objS, "null cannot be cast to non-null type R of com.heytap.health.video.internal.export.VideoExporterImpl.export");
                return (ib7) objS;
            case 6:
                ResultKt.throwOnFailure(objS);
                Intrinsics.checkNotNull(objS, "null cannot be cast to non-null type R of com.heytap.health.video.internal.export.VideoExporterImpl.export");
                return (ib7) objS;
            case 7:
                ResultKt.throwOnFailure(objS);
                Intrinsics.checkNotNull(objS, "null cannot be cast to non-null type R of com.heytap.health.video.internal.export.VideoExporterImpl.export");
                return (ib7) objS;
            case 8:
                ResultKt.throwOnFailure(objS);
                Intrinsics.checkNotNull(objS, "null cannot be cast to non-null type R of com.heytap.health.video.internal.export.VideoExporterImpl.export");
                return (ib7) objS;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final ExportTimeRange n(boolean requiresVideoTimeline, ExportTimeRange requested, boolean timelineSingleFrame) {
        return !requiresVideoTimeline ? new ExportTimeRange(0L, 1L, 1) : timelineSingleFrame ? new ExportTimeRange(requested.getStartMs(), Long.valueOf(requested.getStartMs() + 50), 1) : A(requested);
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x010d, code lost:
    
        if (r1 == r14) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(eb7.a.Sequence c0521a, Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super ib7.DepthSequence> continuation) throws ExportException.StaticLayerNotReady, ExportException.ModeMismatch, ExportException.NoDepthExportSource {
        VideoExporterImpl$exportDepthSequence$1 videoExporterImpl$exportDepthSequence$1;
        eb7.a.Sequence c0521a2;
        Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function22;
        if (continuation instanceof VideoExporterImpl$exportDepthSequence$1) {
            videoExporterImpl$exportDepthSequence$1 = (VideoExporterImpl$exportDepthSequence$1) continuation;
            int i = videoExporterImpl$exportDepthSequence$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                videoExporterImpl$exportDepthSequence$1.label = i - Integer.MIN_VALUE;
            } else {
                videoExporterImpl$exportDepthSequence$1 = new VideoExporterImpl$exportDepthSequence$1(this, continuation);
            }
        }
        VideoExporterImpl$exportDepthSequence$1 videoExporterImpl$exportDepthSequence$12 = videoExporterImpl$exportDepthSequence$1;
        Object objD = videoExporterImpl$exportDepthSequence$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = videoExporterImpl$exportDepthSequence$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objD);
            B(c0521a.getEditor());
            ExportSnapshotBuilder exportSnapshotBuilder = ExportSnapshotBuilder.a;
            xgo xgoVarB = c0521a.getEditor();
            boolean zE = c0521a.getForceStaticSingleFrame();
            c0521a2 = c0521a;
            videoExporterImpl$exportDepthSequence$12.L$0 = c0521a2;
            videoExporterImpl$exportDepthSequence$12.L$1 = function2;
            videoExporterImpl$exportDepthSequence$12.label = 1;
            objD = ExportSnapshotBuilder.d(exportSnapshotBuilder, xgoVarB, zE, 0L, videoExporterImpl$exportDepthSequence$12, 4, null);
            if (objD != coroutine_suspended) {
                function22 = function2;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objD);
            return new ib7.DepthSequence((ExportFramesResult) objD);
        }
        Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function23 = (Function2) videoExporterImpl$exportDepthSequence$12.L$1;
        eb7.a.Sequence c0521a3 = (eb7.a.Sequence) videoExporterImpl$exportDepthSequence$12.L$0;
        ResultKt.throwOnFailure(objD);
        function22 = function23;
        c0521a2 = c0521a3;
        ExportEditorSnapshot exportEditorSnapshot = (ExportEditorSnapshot) objD;
        if (exportEditorSnapshot.getDepthStaticLayerExportSource() == null && exportEditorSnapshot.getVideoUri() == null) {
            throw new ExportException.NoDepthExportSource();
        }
        if (c0521a2.getForceStaticSingleFrame() && exportEditorSnapshot.getDepthStaticLayerExportSource() == null) {
            throw new ExportException.StaticLayerNotReady();
        }
        xgo xgoVarB2 = c0521a2.getEditor();
        DefaultVideoEditor defaultVideoEditor = xgoVarB2 instanceof DefaultVideoEditor ? (DefaultVideoEditor) xgoVarB2 : null;
        DepthCompositePlayerView depthCompositePlayerViewO0 = defaultVideoEditor != null ? defaultVideoEditor.getDepthPlayer() : null;
        ExportTimeRange exportTimeRangeJ = c0521a2.getTimeRange();
        boolean zK = c0521a2.getTimelineSingleFrame();
        eb7.a.Sequence c0521a4 = c0521a2;
        DepthCompositePlayerView depthCompositePlayerView = depthCompositePlayerViewO0;
        ExportResolution exportResolutionH = c0521a4.getResolution();
        ExportEncodingSpec exportEncodingSpecC = c0521a4.getEncoding();
        sa7.a.Sequence sequenceG = c0521a4.getOutput();
        boolean zA = c0521a4.getCompositeMaskedThumbnail();
        boolean zD = c0521a4.getFlatCompositeExport();
        MainContentExportTrack mainContentExportTrackF = c0521a4.getMainContentExportTrack();
        List<SegmentRequest> listI = c0521a4.i();
        videoExporterImpl$exportDepthSequence$12.L$0 = SpillingKt.nullOutSpilledVariable(c0521a4);
        videoExporterImpl$exportDepthSequence$12.L$1 = SpillingKt.nullOutSpilledVariable(function22);
        videoExporterImpl$exportDepthSequence$12.L$2 = SpillingKt.nullOutSpilledVariable(exportEditorSnapshot);
        videoExporterImpl$exportDepthSequence$12.L$3 = SpillingKt.nullOutSpilledVariable(depthCompositePlayerView);
        videoExporterImpl$exportDepthSequence$12.label = 2;
        objD = p(exportEditorSnapshot, depthCompositePlayerView, exportTimeRangeJ, zK, exportResolutionH, exportEncodingSpecC, sequenceG, function22, zA, zD, mainContentExportTrackF, listI, videoExporterImpl$exportDepthSequence$12);
    }

    public final Object p(ExportEditorSnapshot exportEditorSnapshot, DepthCompositePlayerView depthCompositePlayerView, ExportTimeRange exportTimeRange, boolean z, ExportResolution exportResolution, ExportEncodingSpec exportEncodingSpec, sa7.a.Sequence sequence, Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, boolean z2, boolean z3, MainContentExportTrack mainContentExportTrack, List<SegmentRequest> list, Continuation<? super ExportFramesResult> continuation) {
        ExportTimeRange exportTimeRangeN = n(exportEditorSnapshot.getRequiresVideoTimelineForExport(), exportTimeRange, z);
        Uri videoUri = exportEditorSnapshot.getVideoUri();
        if (videoUri == null) {
            videoUri = Uri.EMPTY;
        }
        Uri uri = videoUri;
        boolean z4 = exportEditorSnapshot.getDepthStaticLayerExportSource() == null || (depthCompositePlayerView != null && depthCompositePlayerView.n2());
        if (!iho.a.b() || depthCompositePlayerView == null || !exportEditorSnapshot.getRequiresVideoTimelineForExport() || !z4) {
            return G(exportEditorSnapshot, new VideoExporterImpl$exportDepthSequenceWithSnapshot$2(uri, exportTimeRangeN, exportResolution, exportEditorSnapshot, exportEncodingSpec, sequence, function2, mainContentExportTrack, list, null), continuation);
        }
        Context appContext = this.appContext;
        Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
        PreviewGlDepthSequenceExporter previewGlDepthSequenceExporter = new PreviewGlDepthSequenceExporter(appContext, depthCompositePlayerView, new jb7());
        Intrinsics.checkNotNull(uri);
        return previewGlDepthSequenceExporter.f(uri, exportTimeRangeN.getFps(), exportTimeRangeN.getStartMs(), exportTimeRangeN.getEndMs(), exportResolution.getWidth(), exportResolution.getHeight(), exportEditorSnapshot.getPresentationShape(), exportEditorSnapshot.getPortraitTopOverlayCompositor(), exportEditorSnapshot.getWasMainPlaying(), exportEditorSnapshot.getSlotMaskExportEnabled(), exportEditorSnapshot.getCutoutEnabled(), exportEditorSnapshot.getUserMaskEffectEnabled(), exportEditorSnapshot.getDepthEffectEnabled(), exportEditorSnapshot.getStaticBgPortraitVideoHybrid(), exportEditorSnapshot.getDepthStaticLayerExportSource(), exportEditorSnapshot.getRequiresVideoTimelineForExport(), exportEncodingSpec.getImageFormat(), exportEncodingSpec.getMaxImageBytes(), exportEncodingSpec.getBgImageFormat(), sequence, function2, !z, z2, z3, mainContentExportTrack, list, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object r(eb7.a.b.Sequence c0522a, Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super ib7.DepthSequence> continuation) throws ExportException.StaticLayerNotReady, ExportException.NoDepthExportSource {
        VideoExporterImpl$exportDepthStandaloneSequence$1 videoExporterImpl$exportDepthStandaloneSequence$1;
        VideoExporterImpl videoExporterImpl;
        if (continuation instanceof VideoExporterImpl$exportDepthStandaloneSequence$1) {
            videoExporterImpl$exportDepthStandaloneSequence$1 = (VideoExporterImpl$exportDepthStandaloneSequence$1) continuation;
            int i = videoExporterImpl$exportDepthStandaloneSequence$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                videoExporterImpl$exportDepthStandaloneSequence$1.label = i - Integer.MIN_VALUE;
                videoExporterImpl = this;
            } else {
                videoExporterImpl = this;
                videoExporterImpl$exportDepthStandaloneSequence$1 = new VideoExporterImpl$exportDepthStandaloneSequence$1(videoExporterImpl, continuation);
            }
        }
        VideoExporterImpl$exportDepthStandaloneSequence$1 videoExporterImpl$exportDepthStandaloneSequence$12 = videoExporterImpl$exportDepthStandaloneSequence$1;
        Object objQ = videoExporterImpl$exportDepthStandaloneSequence$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = videoExporterImpl$exportDepthStandaloneSequence$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objQ);
            ExportEditorSnapshot exportEditorSnapshotE = ExportSnapshotBuilder.a.e(c0522a);
            if (exportEditorSnapshotE.getDepthStaticLayerExportSource() == null && exportEditorSnapshotE.getVideoUri() == null && c0522a.B().isEmpty()) {
                throw new ExportException.NoDepthExportSource();
            }
            if (c0522a.getForceStaticSingleFrame() && exportEditorSnapshotE.getDepthStaticLayerExportSource() == null && c0522a.B().isEmpty()) {
                throw new ExportException.StaticLayerNotReady();
            }
            ExportTimeRange exportTimeRangeC = c0522a.getTimeRange();
            boolean zD = c0522a.getTimelineSingleFrame();
            ExportResolution exportResolutionA = c0522a.getResolution();
            ExportEncodingSpec exportEncodingSpecX = c0522a.getEncoding();
            sa7.a.Sequence sequenceZ = c0522a.getOutput();
            List<SegmentRequest> listB = c0522a.B();
            videoExporterImpl$exportDepthStandaloneSequence$12.L$0 = SpillingKt.nullOutSpilledVariable(c0522a);
            videoExporterImpl$exportDepthStandaloneSequence$12.L$1 = SpillingKt.nullOutSpilledVariable(function2);
            videoExporterImpl$exportDepthStandaloneSequence$12.L$2 = SpillingKt.nullOutSpilledVariable(exportEditorSnapshotE);
            videoExporterImpl$exportDepthStandaloneSequence$12.label = 1;
            objQ = q(videoExporterImpl, exportEditorSnapshotE, null, exportTimeRangeC, zD, exportResolutionA, exportEncodingSpecX, sequenceZ, function2, false, false, null, listB, videoExporterImpl$exportDepthStandaloneSequence$12, 1794, null);
            if (objQ == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objQ);
        }
        return new ib7.DepthSequence((ExportFramesResult) objQ);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(eb7.a.b.Video c0523b, Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super ib7.DepthVideo> continuation) throws ExportException.StaticLayerMp4NotSupported, ExportException.NoVideoSource {
        VideoExporterImpl$exportDepthStandaloneVideo$1 videoExporterImpl$exportDepthStandaloneVideo$1;
        if (continuation instanceof VideoExporterImpl$exportDepthStandaloneVideo$1) {
            videoExporterImpl$exportDepthStandaloneVideo$1 = (VideoExporterImpl$exportDepthStandaloneVideo$1) continuation;
            int i = videoExporterImpl$exportDepthStandaloneVideo$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                videoExporterImpl$exportDepthStandaloneVideo$1.label = i - Integer.MIN_VALUE;
            } else {
                videoExporterImpl$exportDepthStandaloneVideo$1 = new VideoExporterImpl$exportDepthStandaloneVideo$1(this, continuation);
            }
        }
        VideoExporterImpl$exportDepthStandaloneVideo$1 videoExporterImpl$exportDepthStandaloneVideo$12 = videoExporterImpl$exportDepthStandaloneVideo$1;
        Object objU = videoExporterImpl$exportDepthStandaloneVideo$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = videoExporterImpl$exportDepthStandaloneVideo$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objU);
            ExportEditorSnapshot exportEditorSnapshotE = ExportSnapshotBuilder.a.e(c0523b);
            if (!exportEditorSnapshotE.getRequiresVideoTimelineForExport()) {
                throw new ExportException.StaticLayerMp4NotSupported();
            }
            Uri videoUri = exportEditorSnapshotE.getVideoUri();
            if (videoUri == null) {
                throw new ExportException.NoVideoSource();
            }
            ExportTimeRange exportTimeRangeA = c0523b.getTimeRange();
            ExportResolution exportResolutionY = c0523b.getResolution();
            c0523b.x();
            List<SegmentRequest> listZ = c0523b.z();
            videoExporterImpl$exportDepthStandaloneVideo$12.L$0 = SpillingKt.nullOutSpilledVariable(c0523b);
            videoExporterImpl$exportDepthStandaloneVideo$12.L$1 = SpillingKt.nullOutSpilledVariable(function2);
            videoExporterImpl$exportDepthStandaloneVideo$12.L$2 = SpillingKt.nullOutSpilledVariable(exportEditorSnapshotE);
            videoExporterImpl$exportDepthStandaloneVideo$12.L$3 = SpillingKt.nullOutSpilledVariable(videoUri);
            videoExporterImpl$exportDepthStandaloneVideo$12.label = 1;
            objU = u(exportEditorSnapshotE, exportTimeRangeA, exportResolutionY, null, function2, videoUri, listZ, videoExporterImpl$exportDepthStandaloneVideo$12);
            if (objU == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objU);
        }
        return new ib7.DepthVideo((ExportSplitVideoResult) objU);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00bb, code lost:
    
        if (r15 == r0) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object t(eb7.a.Video cVar, Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super ib7.DepthVideo> continuation) throws ExportException.ModeMismatch, ExportException.StaticLayerMp4NotSupported, ExportException.NoVideoSource {
        VideoExporterImpl$exportDepthVideo$1 videoExporterImpl$exportDepthVideo$1;
        if (continuation instanceof VideoExporterImpl$exportDepthVideo$1) {
            videoExporterImpl$exportDepthVideo$1 = (VideoExporterImpl$exportDepthVideo$1) continuation;
            int i = videoExporterImpl$exportDepthVideo$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                videoExporterImpl$exportDepthVideo$1.label = i - Integer.MIN_VALUE;
            } else {
                videoExporterImpl$exportDepthVideo$1 = new VideoExporterImpl$exportDepthVideo$1(this, continuation);
            }
        }
        VideoExporterImpl$exportDepthVideo$1 videoExporterImpl$exportDepthVideo$12 = videoExporterImpl$exportDepthVideo$1;
        Object objD = videoExporterImpl$exportDepthVideo$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = videoExporterImpl$exportDepthVideo$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objD);
            B(cVar.getEditor());
            if (cVar.getEditor().C()) {
                throw new ExportException.StaticLayerMp4NotSupported();
            }
            ExportSnapshotBuilder exportSnapshotBuilder = ExportSnapshotBuilder.a;
            xgo xgoVarA = cVar.getEditor();
            videoExporterImpl$exportDepthVideo$12.L$0 = cVar;
            videoExporterImpl$exportDepthVideo$12.L$1 = function2;
            videoExporterImpl$exportDepthVideo$12.label = 1;
            objD = ExportSnapshotBuilder.d(exportSnapshotBuilder, xgoVarA, false, 0L, videoExporterImpl$exportDepthVideo$12, 6, null);
            if (objD != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objD);
            return new ib7.DepthVideo((ExportSplitVideoResult) objD);
        }
        function2 = (Function2) videoExporterImpl$exportDepthVideo$12.L$1;
        cVar = (eb7.a.Video) videoExporterImpl$exportDepthVideo$12.L$0;
        ResultKt.throwOnFailure(objD);
        ExportEditorSnapshot exportEditorSnapshot = (ExportEditorSnapshot) objD;
        Uri videoUri = exportEditorSnapshot.getVideoUri();
        if (videoUri == null) {
            throw new ExportException.NoVideoSource();
        }
        ExportTimeRange exportTimeRangeD = cVar.getTimeRange();
        ExportResolution exportResolutionC = cVar.getResolution();
        cVar.b();
        videoExporterImpl$exportDepthVideo$12.L$0 = SpillingKt.nullOutSpilledVariable(cVar);
        videoExporterImpl$exportDepthVideo$12.L$1 = SpillingKt.nullOutSpilledVariable(function2);
        videoExporterImpl$exportDepthVideo$12.L$2 = SpillingKt.nullOutSpilledVariable(exportEditorSnapshot);
        videoExporterImpl$exportDepthVideo$12.L$3 = SpillingKt.nullOutSpilledVariable(videoUri);
        videoExporterImpl$exportDepthVideo$12.label = 2;
        objD = v(this, exportEditorSnapshot, exportTimeRangeD, exportResolutionC, null, function2, videoUri, null, videoExporterImpl$exportDepthVideo$12, 64, null);
    }

    public final Object u(ExportEditorSnapshot exportEditorSnapshot, ExportTimeRange exportTimeRange, ExportResolution exportResolution, sa7.a.b bVar, Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, Uri uri, List<SegmentRequest> list, Continuation<? super ExportSplitVideoResult> continuation) {
        return G(exportEditorSnapshot, new VideoExporterImpl$exportDepthVideoWithSnapshot$2(uri, exportTimeRange, exportResolution, exportEditorSnapshot, bVar, function2, list, null), continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00b2, code lost:
    
        if (r1 == r2) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object w(fb7.Sequence aVar, Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super ib7.NormalSequence> continuation) throws ExportException.ModeMismatch, ExportException.NoVideoSource {
        VideoExporterImpl$exportNormalFromEditorSequence$1 videoExporterImpl$exportNormalFromEditorSequence$1;
        fb7.Sequence aVar2;
        Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function22;
        if (continuation instanceof VideoExporterImpl$exportNormalFromEditorSequence$1) {
            videoExporterImpl$exportNormalFromEditorSequence$1 = (VideoExporterImpl$exportNormalFromEditorSequence$1) continuation;
            int i = videoExporterImpl$exportNormalFromEditorSequence$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                videoExporterImpl$exportNormalFromEditorSequence$1.label = i - Integer.MIN_VALUE;
            } else {
                videoExporterImpl$exportNormalFromEditorSequence$1 = new VideoExporterImpl$exportNormalFromEditorSequence$1(this, continuation);
            }
        }
        VideoExporterImpl$exportNormalFromEditorSequence$1 videoExporterImpl$exportNormalFromEditorSequence$12 = videoExporterImpl$exportNormalFromEditorSequence$1;
        Object objD = videoExporterImpl$exportNormalFromEditorSequence$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = videoExporterImpl$exportNormalFromEditorSequence$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objD);
            C(aVar.getEditor());
            ExportSnapshotBuilder exportSnapshotBuilder = ExportSnapshotBuilder.a;
            xgo xgoVarA = aVar.getEditor();
            videoExporterImpl$exportNormalFromEditorSequence$12.L$0 = aVar;
            videoExporterImpl$exportNormalFromEditorSequence$12.L$1 = function2;
            videoExporterImpl$exportNormalFromEditorSequence$12.label = 1;
            objD = ExportSnapshotBuilder.d(exportSnapshotBuilder, xgoVarA, false, 0L, videoExporterImpl$exportNormalFromEditorSequence$12, 6, null);
            if (objD != coroutine_suspended) {
                aVar2 = aVar;
                function22 = function2;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objD);
            return new ib7.NormalSequence((NormalSequenceExportResult) objD);
        }
        Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function23 = (Function2) videoExporterImpl$exportNormalFromEditorSequence$12.L$1;
        fb7.Sequence aVar3 = (fb7.Sequence) videoExporterImpl$exportNormalFromEditorSequence$12.L$0;
        ResultKt.throwOnFailure(objD);
        function22 = function23;
        aVar2 = aVar3;
        ExportEditorSnapshot exportEditorSnapshot = (ExportEditorSnapshot) objD;
        Uri videoUri = exportEditorSnapshot.getVideoUri();
        if (videoUri == null) {
            throw new ExportException.NoVideoSource();
        }
        VideoExporterImpl$exportNormalFromEditorSequence$result$1 videoExporterImpl$exportNormalFromEditorSequence$result$1 = new VideoExporterImpl$exportNormalFromEditorSequence$result$1(videoUri, aVar2, exportEditorSnapshot, function22, null);
        videoExporterImpl$exportNormalFromEditorSequence$12.L$0 = SpillingKt.nullOutSpilledVariable(aVar2);
        videoExporterImpl$exportNormalFromEditorSequence$12.L$1 = SpillingKt.nullOutSpilledVariable(function22);
        videoExporterImpl$exportNormalFromEditorSequence$12.L$2 = SpillingKt.nullOutSpilledVariable(exportEditorSnapshot);
        videoExporterImpl$exportNormalFromEditorSequence$12.L$3 = SpillingKt.nullOutSpilledVariable(videoUri);
        videoExporterImpl$exportNormalFromEditorSequence$12.label = 2;
        objD = F(videoExporterImpl$exportNormalFromEditorSequence$result$1, videoExporterImpl$exportNormalFromEditorSequence$12);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00b2, code lost:
    
        if (r1 == r2) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object x(fb7.Video bVar, Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super ib7.NormalVideo> continuation) throws ExportException.ModeMismatch, ExportException.NoVideoSource {
        VideoExporterImpl$exportNormalFromEditorVideo$1 videoExporterImpl$exportNormalFromEditorVideo$1;
        fb7.Video bVar2;
        Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function22;
        if (continuation instanceof VideoExporterImpl$exportNormalFromEditorVideo$1) {
            videoExporterImpl$exportNormalFromEditorVideo$1 = (VideoExporterImpl$exportNormalFromEditorVideo$1) continuation;
            int i = videoExporterImpl$exportNormalFromEditorVideo$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                videoExporterImpl$exportNormalFromEditorVideo$1.label = i - Integer.MIN_VALUE;
            } else {
                videoExporterImpl$exportNormalFromEditorVideo$1 = new VideoExporterImpl$exportNormalFromEditorVideo$1(this, continuation);
            }
        }
        VideoExporterImpl$exportNormalFromEditorVideo$1 videoExporterImpl$exportNormalFromEditorVideo$12 = videoExporterImpl$exportNormalFromEditorVideo$1;
        Object objD = videoExporterImpl$exportNormalFromEditorVideo$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = videoExporterImpl$exportNormalFromEditorVideo$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objD);
            C(bVar.getEditor());
            ExportSnapshotBuilder exportSnapshotBuilder = ExportSnapshotBuilder.a;
            xgo xgoVarA = bVar.getEditor();
            videoExporterImpl$exportNormalFromEditorVideo$12.L$0 = bVar;
            videoExporterImpl$exportNormalFromEditorVideo$12.L$1 = function2;
            videoExporterImpl$exportNormalFromEditorVideo$12.label = 1;
            objD = ExportSnapshotBuilder.d(exportSnapshotBuilder, xgoVarA, false, 0L, videoExporterImpl$exportNormalFromEditorVideo$12, 6, null);
            if (objD != coroutine_suspended) {
                bVar2 = bVar;
                function22 = function2;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objD);
            return new ib7.NormalVideo((NormalVideoExportResult) objD);
        }
        Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function23 = (Function2) videoExporterImpl$exportNormalFromEditorVideo$12.L$1;
        fb7.Video bVar3 = (fb7.Video) videoExporterImpl$exportNormalFromEditorVideo$12.L$0;
        ResultKt.throwOnFailure(objD);
        function22 = function23;
        bVar2 = bVar3;
        ExportEditorSnapshot exportEditorSnapshot = (ExportEditorSnapshot) objD;
        Uri videoUri = exportEditorSnapshot.getVideoUri();
        if (videoUri == null) {
            throw new ExportException.NoVideoSource();
        }
        VideoExporterImpl$exportNormalFromEditorVideo$result$1 videoExporterImpl$exportNormalFromEditorVideo$result$1 = new VideoExporterImpl$exportNormalFromEditorVideo$result$1(videoUri, bVar2, exportEditorSnapshot, function22, null);
        videoExporterImpl$exportNormalFromEditorVideo$12.L$0 = SpillingKt.nullOutSpilledVariable(bVar2);
        videoExporterImpl$exportNormalFromEditorVideo$12.L$1 = SpillingKt.nullOutSpilledVariable(function22);
        videoExporterImpl$exportNormalFromEditorVideo$12.L$2 = SpillingKt.nullOutSpilledVariable(exportEditorSnapshot);
        videoExporterImpl$exportNormalFromEditorVideo$12.L$3 = SpillingKt.nullOutSpilledVariable(videoUri);
        videoExporterImpl$exportNormalFromEditorVideo$12.label = 2;
        objD = F(videoExporterImpl$exportNormalFromEditorVideo$result$1, videoExporterImpl$exportNormalFromEditorVideo$12);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object y(gb7.Sequence aVar, Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super ib7.NormalSequence> continuation) {
        VideoExporterImpl$exportNormalStandaloneSequence$1 videoExporterImpl$exportNormalStandaloneSequence$1;
        if (continuation instanceof VideoExporterImpl$exportNormalStandaloneSequence$1) {
            videoExporterImpl$exportNormalStandaloneSequence$1 = (VideoExporterImpl$exportNormalStandaloneSequence$1) continuation;
            int i = videoExporterImpl$exportNormalStandaloneSequence$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                videoExporterImpl$exportNormalStandaloneSequence$1.label = i - Integer.MIN_VALUE;
            } else {
                videoExporterImpl$exportNormalStandaloneSequence$1 = new VideoExporterImpl$exportNormalStandaloneSequence$1(this, continuation);
            }
        }
        Object objF = videoExporterImpl$exportNormalStandaloneSequence$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = videoExporterImpl$exportNormalStandaloneSequence$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objF);
            VideoExporterImpl$exportNormalStandaloneSequence$result$1 videoExporterImpl$exportNormalStandaloneSequence$result$1 = new VideoExporterImpl$exportNormalStandaloneSequence$result$1(aVar, this, function2, null);
            videoExporterImpl$exportNormalStandaloneSequence$1.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
            videoExporterImpl$exportNormalStandaloneSequence$1.L$1 = SpillingKt.nullOutSpilledVariable(function2);
            videoExporterImpl$exportNormalStandaloneSequence$1.label = 1;
            objF = F(videoExporterImpl$exportNormalStandaloneSequence$result$1, videoExporterImpl$exportNormalStandaloneSequence$1);
            if (objF == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objF);
        }
        return new ib7.NormalSequence((NormalSequenceExportResult) objF);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object z(gb7.Video bVar, Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super ib7.NormalVideo> continuation) {
        VideoExporterImpl$exportNormalStandaloneVideo$1 videoExporterImpl$exportNormalStandaloneVideo$1;
        if (continuation instanceof VideoExporterImpl$exportNormalStandaloneVideo$1) {
            videoExporterImpl$exportNormalStandaloneVideo$1 = (VideoExporterImpl$exportNormalStandaloneVideo$1) continuation;
            int i = videoExporterImpl$exportNormalStandaloneVideo$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                videoExporterImpl$exportNormalStandaloneVideo$1.label = i - Integer.MIN_VALUE;
            } else {
                videoExporterImpl$exportNormalStandaloneVideo$1 = new VideoExporterImpl$exportNormalStandaloneVideo$1(this, continuation);
            }
        }
        Object objF = videoExporterImpl$exportNormalStandaloneVideo$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = videoExporterImpl$exportNormalStandaloneVideo$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objF);
            VideoExporterImpl$exportNormalStandaloneVideo$result$1 videoExporterImpl$exportNormalStandaloneVideo$result$1 = new VideoExporterImpl$exportNormalStandaloneVideo$result$1(bVar, this, function2, null);
            videoExporterImpl$exportNormalStandaloneVideo$1.L$0 = SpillingKt.nullOutSpilledVariable(bVar);
            videoExporterImpl$exportNormalStandaloneVideo$1.L$1 = SpillingKt.nullOutSpilledVariable(function2);
            videoExporterImpl$exportNormalStandaloneVideo$1.label = 1;
            objF = F(videoExporterImpl$exportNormalStandaloneVideo$result$1, videoExporterImpl$exportNormalStandaloneVideo$1);
            if (objF == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objF);
        }
        return new ib7.NormalVideo((NormalVideoExportResult) objF);
    }
}
