package com.heytap.health.video.internal.export;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.api.MainContentExportTrack;
import com.heytap.health.video.model.ExportImageFormat;
import com.oplus.aiunit.vision.DepthBackgroundExportSource;
import com.oplus.aiunit.vision.DepthStaticLayerExportSource;
import com.oplus.aiunit.vision.ExportFramesResult;
import com.oplus.aiunit.vision.ExportPresentationShape;
import com.oplus.aiunit.vision.OutlineMaskParams;
import com.oplus.aiunit.vision.SegmentRequest;
import com.oplus.aiunit.vision.TextureWindowState;
import com.oplus.aiunit.vision.jb7;
import com.oplus.aiunit.vision.sa7;
import com.oplus.aiunit.vision.sre;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJØ\u0002\u0010@\u001a\u00020?2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\u001a2\b\b\u0002\u0010\"\u001a\u00020\u001a2\b\b\u0002\u0010$\u001a\u00020#2\b\b\u0002\u0010%\u001a\u00020\u001a2\b\b\u0002\u0010&\u001a\u00020\u001a2\b\b\u0002\u0010'\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020(2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\r2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010+2\n\b\u0002\u00100\u001a\u0004\u0018\u00010/2\n\b\u0002\u00102\u001a\u0004\u0018\u0001012\b\b\u0002\u00103\u001a\u00020\u001a2\u0006\u00105\u001a\u0002042\"\u00109\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020807\u0012\u0006\u0012\u0004\u0018\u00010\u0001062\n\b\u0002\u0010;\u001a\u0004\u0018\u00010:2\u000e\b\u0002\u0010>\u001a\b\u0012\u0004\u0012\u00020=0<H\u0086@¢\u0006\u0004\b@\u0010AJ\u0082\u0001\u0010B\u001a\u00020?2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020=0<2\b\u0010\u0012\u001a\u0004\u0018\u00010\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\r2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010+2\u0006\u00105\u001a\u0002042\"\u00109\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020807\u0012\u0006\u0012\u0004\u0018\u00010\u000106H\u0086@¢\u0006\u0004\bB\u0010CJÆ\u0001\u0010D\u001a\u00020?2\u0006\u00100\u001a\u00020/2\b\u0010\u0012\u001a\u0004\u0018\u00010\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020(2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\r2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010+2\u0006\u00105\u001a\u0002042\"\u00109\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020807\u0012\u0006\u0012\u0004\u0018\u00010\u000106H\u0086@¢\u0006\u0004\bD\u0010ER\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010IR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010O\u001a\u00020\u001e8\u0002X\u0082D¢\u0006\u0006\n\u0004\bM\u0010N¨\u0006P"}, d2 = {"Lcom/heytap/health/video/internal/export/SplitDepthPngExporter;", "", "Landroid/content/Context;", "context", "Landroid/graphics/Bitmap;", "slotForegroundMask", "slotBackgroundMask", "Lcom/oplus/aiunit/vision/jb7;", "exportRun", "<init>", "(Landroid/content/Context;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/jb7;)V", "Landroid/net/Uri;", "videoUri", "", "targetFps", "", "startMs", "endMs", "exportWidth", "exportHeight", "Lcom/oplus/aiunit/vision/i9n;", "textureWindowState", "Lcom/oplus/aiunit/vision/bb7;", "presentationShape", "Lcom/oplus/aiunit/vision/sre;", "portraitTopOverlayCompositor", "", "wasMainPlaying", "slotMaskExportEnabled", "cutoutEnabled", "", "cutoutColor", "userMaskEffectEnabled", "depthEffectEnabled", "outlineEffectEnabled", "Lcom/oplus/aiunit/vision/dxd;", "outlineParams", "useSplitVideoSampling", "fusedStageHalfBgMode", "isFusedStage", "", "maskThreshold", "maskSoftness", "Lcom/heytap/health/video/model/ExportImageFormat;", "imageFormat", "maxImageBytes", "bgImageFormat", "Lcom/oplus/aiunit/vision/sn5;", "depthStaticLayerExportSource", "Lcom/oplus/aiunit/vision/qj5;", "depthBackgroundExportSource", "staticBgPortraitVideoHybrid", "Lcom/oplus/aiunit/vision/sa7$a$a;", "outputSpec", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "onProgress", "Lcom/heytap/health/video/api/MainContentExportTrack;", "mainContentExportTrack", "", "Lcom/oplus/aiunit/vision/wyh;", "segments", "Lcom/oplus/aiunit/vision/ia7;", "f", "(Landroid/net/Uri;IJLjava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/oplus/aiunit/vision/i9n;Lcom/oplus/aiunit/vision/bb7;Lcom/oplus/aiunit/vision/sre;ZZZLjava/lang/String;ZZZLcom/oplus/aiunit/vision/dxd;ZZZFFLcom/heytap/health/video/model/ExportImageFormat;ILcom/heytap/health/video/model/ExportImageFormat;Lcom/oplus/aiunit/vision/sn5;Lcom/oplus/aiunit/vision/qj5;ZLcom/oplus/aiunit/vision/sa7$a$a;Lkotlin/jvm/functions/Function2;Lcom/heytap/health/video/api/MainContentExportTrack;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "(Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/oplus/aiunit/vision/bb7;Lcom/heytap/health/video/model/ExportImageFormat;ILcom/heytap/health/video/model/ExportImageFormat;Lcom/oplus/aiunit/vision/sa7$a$a;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/sn5;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/oplus/aiunit/vision/i9n;Lcom/oplus/aiunit/vision/bb7;Lcom/oplus/aiunit/vision/sre;ZZLjava/lang/String;ZZFFLcom/heytap/health/video/model/ExportImageFormat;ILcom/heytap/health/video/model/ExportImageFormat;Lcom/oplus/aiunit/vision/sa7$a$a;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "b", "Landroid/graphics/Bitmap;", "c", "d", "Lcom/oplus/aiunit/vision/jb7;", "e", "Ljava/lang/String;", "tag", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class SplitDepthPngExporter {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public final Bitmap slotForegroundMask;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public final Bitmap slotBackgroundMask;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final jb7 exportRun;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final String tag;

    public SplitDepthPngExporter(@NotNull Context context, @Nullable Bitmap bitmap, @Nullable Bitmap bitmap2, @NotNull jb7 exportRun) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(exportRun, "exportRun");
        this.context = context;
        this.slotForegroundMask = bitmap;
        this.slotBackgroundMask = bitmap2;
        this.exportRun = exportRun;
        this.tag = "SplitDepthPngExporter";
    }

    @Nullable
    public final Object f(@NotNull Uri uri, int i, long j, @Nullable Long l, @Nullable Integer num, @Nullable Integer num2, @NotNull TextureWindowState textureWindowState, @NotNull ExportPresentationShape exportPresentationShape, @Nullable sre sreVar, boolean z, boolean z2, boolean z3, @NotNull String str, boolean z4, boolean z5, boolean z6, @NotNull OutlineMaskParams outlineMaskParams, boolean z7, boolean z8, boolean z9, float f, float f2, @NotNull ExportImageFormat exportImageFormat, int i2, @Nullable ExportImageFormat exportImageFormat2, @Nullable DepthStaticLayerExportSource depthStaticLayerExportSource, @Nullable DepthBackgroundExportSource depthBackgroundExportSource, boolean z10, @NotNull sa7.a.Sequence sequence, @NotNull Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, @Nullable MainContentExportTrack mainContentExportTrack, @NotNull List<SegmentRequest> list, @NotNull Continuation<? super ExportFramesResult> continuation) {
        return ExportGl.a.i(new SplitDepthPngExporter$export$2(this, i, j, l, num, num2, z7, depthStaticLayerExportSource, z8, sequence, uri, sreVar, z, z9, exportPresentationShape, textureWindowState, z2, z3, str, z4, f, f2, z5, z6, outlineMaskParams, depthBackgroundExportSource, z10, exportImageFormat, exportImageFormat2, list, i2, function2, mainContentExportTrack, null), continuation);
    }

    @Nullable
    public final Object g(@NotNull List<SegmentRequest> list, @Nullable Integer num, @Nullable Integer num2, @NotNull ExportPresentationShape exportPresentationShape, @NotNull ExportImageFormat exportImageFormat, int i, @Nullable ExportImageFormat exportImageFormat2, @NotNull sa7.a.Sequence sequence, @NotNull Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super ExportFramesResult> continuation) {
        return ExportGl.a.i(new SplitDepthPngExporter$exportOverlaySegmentsClockless$2(list, this, num, num2, sequence, exportPresentationShape, exportImageFormat, exportImageFormat2, i, function2, null), continuation);
    }

    @Nullable
    public final Object h(@NotNull DepthStaticLayerExportSource depthStaticLayerExportSource, @Nullable Integer num, @Nullable Integer num2, @NotNull TextureWindowState textureWindowState, @NotNull ExportPresentationShape exportPresentationShape, @Nullable sre sreVar, boolean z, boolean z2, @NotNull String str, boolean z3, boolean z4, float f, float f2, @NotNull ExportImageFormat exportImageFormat, int i, @Nullable ExportImageFormat exportImageFormat2, @NotNull sa7.a.Sequence sequence, @NotNull Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super ExportFramesResult> continuation) {
        return ExportGl.a.i(new SplitDepthPngExporter$exportStaticLayersOnly$2(this, depthStaticLayerExportSource, num, num2, sequence, sreVar, exportPresentationShape, textureWindowState, z, z2, str, z3, f, f2, z4, exportImageFormat, exportImageFormat2, i, function2, null), continuation);
    }
}
