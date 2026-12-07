package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.api.MainContentExportTrack;
import com.heytap.health.video.internal.export.NormalMp4Exporter;
import com.heytap.health.video.internal.export.NormalPngExporter;
import com.heytap.health.video.internal.export.SplitDepthMp4Exporter;
import com.heytap.health.video.internal.export.SplitDepthPngExporter;
import com.heytap.health.video.model.ExportImageFormat;
import com.oplus.aiunit.vision.sa7;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000ì\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0010\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJÞ\u0002\u0010?\u001a\u00020>2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u00182\b\b\u0002\u0010 \u001a\u00020\u00182\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010#\u001a\u00020\u00182\b\b\u0002\u0010$\u001a\u00020\u00182\b\b\u0002\u0010%\u001a\u00020\u00182\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020&2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u000b2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010)2\b\u0010.\u001a\u0004\u0018\u00010-2\n\b\u0002\u00100\u001a\u0004\u0018\u00010/2\b\b\u0002\u00101\u001a\u00020\u00182\u0006\u00102\u001a\u00020\u00182\u0006\u00104\u001a\u0002032\"\u00108\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020706\u0012\u0006\u0012\u0004\u0018\u00010\u0001052\n\b\u0002\u0010:\u001a\u0004\u0018\u0001092\u000e\b\u0002\u0010=\u001a\b\u0012\u0004\u0012\u00020<0;H\u0086@¢\u0006\u0004\b?\u0010@JÚ\u0001\u0010A\u001a\u00020>2\u0006\u0010.\u001a\u00020-2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u00182\b\b\u0002\u0010 \u001a\u00020\u00182\b\b\u0002\u0010#\u001a\u00020\u00182\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020&2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u000b2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010)2\u0006\u00104\u001a\u0002032\"\u00108\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020706\u0012\u0006\u0012\u0004\u0018\u00010\u000105H\u0086@¢\u0006\u0004\bA\u0010BJ®\u0002\u0010E\u001a\u00020D2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u00182\b\b\u0002\u0010 \u001a\u00020\u00182\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010#\u001a\u00020\u00182\b\b\u0002\u0010$\u001a\u00020\u00182\b\b\u0002\u0010%\u001a\u00020\u00182\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020&2\b\u0010.\u001a\u0004\u0018\u00010-2\n\b\u0002\u00100\u001a\u0004\u0018\u00010/2\b\b\u0002\u00101\u001a\u00020\u00182\u0006\u00104\u001a\u00020C2\"\u00108\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020706\u0012\u0006\u0012\u0004\u0018\u00010\u0001052\u000e\b\u0002\u0010=\u001a\b\u0012\u0004\u0012\u00020<0;H\u0086@¢\u0006\u0004\bE\u0010FJ\u0092\u0001\u0010I\u001a\u00020H2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u000b2\u0006\u00104\u001a\u00020G2\"\u00108\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020706\u0012\u0006\u0012\u0004\u0018\u00010\u000105H\u0086@¢\u0006\u0004\bI\u0010JJ\u008c\u0001\u0010N\u001a\u00020M2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u00104\u001a\u00020K2\"\u00108\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020706\u0012\u0006\u0012\u0004\u0018\u00010\u0001052\b\b\u0002\u0010L\u001a\u00020\u0018H\u0086@¢\u0006\u0004\bN\u0010OR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010PR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010RR\u0014\u0010U\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010TR\u0014\u0010X\u001a\u00020V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010WR\u0014\u0010[\u001a\u00020Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010ZR\u0014\u0010_\u001a\u00020\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010c\u001a\u00020`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010b¨\u0006d"}, d2 = {"Lcom/oplus/aiunit/vision/cvj;", "", "Landroid/content/Context;", "context", "Landroid/graphics/Bitmap;", "slotForegroundMask", "slotBackgroundMask", "<init>", "(Landroid/content/Context;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)V", "Landroid/net/Uri;", "videoUri", "", "targetFps", "", "startMs", "endMs", "exportWidth", "exportHeight", "Lcom/oplus/aiunit/vision/i9n;", "textureWindowState", "Lcom/oplus/aiunit/vision/bb7;", "presentationShape", "Lcom/oplus/aiunit/vision/sre;", "portraitTopOverlayCompositor", "", "wasMainPlaying", "slotMaskExportEnabled", "cutoutEnabled", "", "cutoutColor", "userMaskEffectEnabled", "depthEffectEnabled", "outlineEffectEnabled", "Lcom/oplus/aiunit/vision/dxd;", "outlineParams", "useSplitVideoSampling", "fusedStageHalfBgMode", "isFusedStage", "", "maskThreshold", "maskSoftness", "Lcom/heytap/health/video/model/ExportImageFormat;", "imageFormat", "maxImageBytes", "bgImageFormat", "Lcom/oplus/aiunit/vision/sn5;", "depthStaticLayerExportSource", "Lcom/oplus/aiunit/vision/qj5;", "depthBackgroundExportSource", "staticBgPortraitVideoHybrid", "requiresVideoTimelineForExport", "Lcom/oplus/aiunit/vision/sa7$a$a;", "outputSpec", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "onProgress", "Lcom/heytap/health/video/api/MainContentExportTrack;", "mainContentExportTrack", "", "Lcom/oplus/aiunit/vision/wyh;", "segments", "Lcom/oplus/aiunit/vision/ia7;", "d", "(Landroid/net/Uri;IJLjava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/oplus/aiunit/vision/i9n;Lcom/oplus/aiunit/vision/bb7;Lcom/oplus/aiunit/vision/sre;ZZZLjava/lang/String;ZZZLcom/oplus/aiunit/vision/dxd;ZZZFFLcom/heytap/health/video/model/ExportImageFormat;ILcom/heytap/health/video/model/ExportImageFormat;Lcom/oplus/aiunit/vision/sn5;Lcom/oplus/aiunit/vision/qj5;ZZLcom/oplus/aiunit/vision/sa7$a$a;Lkotlin/jvm/functions/Function2;Lcom/heytap/health/video/api/MainContentExportTrack;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "(Lcom/oplus/aiunit/vision/sn5;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/oplus/aiunit/vision/i9n;Lcom/oplus/aiunit/vision/bb7;Lcom/oplus/aiunit/vision/sre;ZZLjava/lang/String;ZZZZFFLcom/heytap/health/video/model/ExportImageFormat;ILcom/heytap/health/video/model/ExportImageFormat;Lcom/oplus/aiunit/vision/sa7$a$a;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/sa7$a$b;", "Lcom/oplus/aiunit/vision/pb7;", "e", "(Landroid/net/Uri;IJLjava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/oplus/aiunit/vision/i9n;Lcom/oplus/aiunit/vision/bb7;Lcom/oplus/aiunit/vision/sre;ZZZLjava/lang/String;ZZZLcom/oplus/aiunit/vision/dxd;ZZZFFLcom/oplus/aiunit/vision/sn5;Lcom/oplus/aiunit/vision/qj5;ZLcom/oplus/aiunit/vision/sa7$a$b;Lkotlin/jvm/functions/Function2;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/sa7$b$a;", "Lcom/oplus/aiunit/vision/gwc;", "c", "(Landroid/net/Uri;IJLjava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/oplus/aiunit/vision/i9n;Lcom/oplus/aiunit/vision/bb7;Lcom/heytap/health/video/model/ExportImageFormat;ILcom/oplus/aiunit/vision/sa7$b$a;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/sa7$b$b;", "packSourceProfile", "Lcom/oplus/aiunit/vision/iwc;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/net/Uri;IJLjava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/oplus/aiunit/vision/i9n;Lcom/oplus/aiunit/vision/bb7;Lcom/oplus/aiunit/vision/sa7$b$b;Lkotlin/jvm/functions/Function2;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "b", "Landroid/graphics/Bitmap;", "Lcom/oplus/aiunit/vision/jb7;", "Lcom/oplus/aiunit/vision/jb7;", "exportRun", "Lcom/heytap/health/video/internal/export/SplitDepthPngExporter;", "Lcom/heytap/health/video/internal/export/SplitDepthPngExporter;", "splitPng", "Lcom/heytap/health/video/internal/export/SplitDepthMp4Exporter;", "Lcom/heytap/health/video/internal/export/SplitDepthMp4Exporter;", "splitMp4", "Lcom/heytap/health/video/internal/export/NormalPngExporter;", "g", "Lcom/heytap/health/video/internal/export/NormalPngExporter;", "normalPng", "Lcom/heytap/health/video/internal/export/NormalMp4Exporter;", CmcdData.STREAMING_FORMAT_HLS, "Lcom/heytap/health/video/internal/export/NormalMp4Exporter;", "normalMp4", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public class cvj {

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
    public final SplitDepthPngExporter splitPng;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final SplitDepthMp4Exporter splitMp4;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final NormalPngExporter normalPng;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final NormalMp4Exporter normalMp4;

    public cvj(@NotNull Context context, @Nullable Bitmap bitmap, @Nullable Bitmap bitmap2) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.slotForegroundMask = bitmap;
        this.slotBackgroundMask = bitmap2;
        jb7 jb7Var = new jb7();
        this.exportRun = jb7Var;
        this.splitPng = new SplitDepthPngExporter(context, bitmap, bitmap2, jb7Var);
        this.splitMp4 = new SplitDepthMp4Exporter(context, bitmap, bitmap2, jb7Var);
        this.normalPng = new NormalPngExporter(context, bitmap, bitmap2, jb7Var);
        this.normalMp4 = new NormalMp4Exporter(context, bitmap, bitmap2, jb7Var);
    }

    public static /* synthetic */ Object b(cvj cvjVar, Uri uri, int i, long j, Long l, Integer num, Integer num2, TextureWindowState textureWindowState, ExportPresentationShape exportPresentationShape, sa7.b.Video video, Function2 function2, boolean z, Continuation continuation, int i2, Object obj) {
        if (obj == null) {
            return cvjVar.a(uri, i, j, l, num, num2, textureWindowState, exportPresentationShape, video, function2, (i2 & 1024) != 0 ? false : z, continuation);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: exportNormalToMp4");
    }

    public static /* synthetic */ Object g(cvj cvjVar, DepthStaticLayerExportSource depthStaticLayerExportSource, Integer num, Integer num2, TextureWindowState textureWindowState, ExportPresentationShape exportPresentationShape, sre sreVar, boolean z, boolean z2, String str, boolean z3, boolean z4, boolean z5, boolean z6, float f, float f2, ExportImageFormat exportImageFormat, int i, ExportImageFormat exportImageFormat2, sa7.a.Sequence sequence, Function2 function2, Continuation continuation, int i2, Object obj) {
        if (obj == null) {
            return cvjVar.f(depthStaticLayerExportSource, num, num2, textureWindowState, exportPresentationShape, sreVar, z, z2, str, z3, z4, (i2 & 2048) != 0 ? false : z5, (i2 & 4096) != 0 ? z4 : z6, f, f2, exportImageFormat, i, (i2 & 131072) != 0 ? null : exportImageFormat2, sequence, function2, continuation);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: exportStaticDepthLayersToPngSequence");
    }

    @Nullable
    public final Object a(@NotNull Uri uri, int i, long j, @Nullable Long l, @Nullable Integer num, @Nullable Integer num2, @NotNull TextureWindowState textureWindowState, @NotNull ExportPresentationShape exportPresentationShape, @NotNull sa7.b.Video video, @NotNull Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, boolean z, @NotNull Continuation<? super NormalVideoExportResult> continuation) {
        return this.normalMp4.f(uri, i, j, l, num, num2, textureWindowState, exportPresentationShape, video, function2, z, continuation);
    }

    @Nullable
    public final Object c(@NotNull Uri uri, int i, long j, @Nullable Long l, @Nullable Integer num, @Nullable Integer num2, @NotNull TextureWindowState textureWindowState, @NotNull ExportPresentationShape exportPresentationShape, @NotNull ExportImageFormat exportImageFormat, int i2, @NotNull sa7.b.a aVar, @NotNull Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super NormalSequenceExportResult> continuation) {
        return this.normalPng.f(uri, i, j, l, num, num2, textureWindowState, exportPresentationShape, exportImageFormat, i2, aVar, function2, continuation);
    }

    @Nullable
    public final Object d(@NotNull Uri uri, int i, long j, @Nullable Long l, @Nullable Integer num, @Nullable Integer num2, @NotNull TextureWindowState textureWindowState, @NotNull ExportPresentationShape exportPresentationShape, @Nullable sre sreVar, boolean z, boolean z2, boolean z3, @NotNull String str, boolean z4, boolean z5, boolean z6, @NotNull OutlineMaskParams outlineMaskParams, boolean z7, boolean z8, boolean z9, float f, float f2, @NotNull ExportImageFormat exportImageFormat, int i2, @Nullable ExportImageFormat exportImageFormat2, @Nullable DepthStaticLayerExportSource depthStaticLayerExportSource, @Nullable DepthBackgroundExportSource depthBackgroundExportSource, boolean z10, boolean z11, @NotNull sa7.a.Sequence sequence, @NotNull Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, @Nullable MainContentExportTrack mainContentExportTrack, @NotNull List<SegmentRequest> list, @NotNull Continuation<? super ExportFramesResult> continuation) {
        return (list.isEmpty() || z11) ? (depthStaticLayerExportSource == null || z11) ? this.splitPng.f(uri, i, j, l, num, num2, textureWindowState, exportPresentationShape, sreVar, z, z2, z3, str, z4, z5, z6, outlineMaskParams, z7, z8, z9, f, f2, exportImageFormat, i2, exportImageFormat2, depthStaticLayerExportSource, depthBackgroundExportSource, z10, sequence, function2, mainContentExportTrack, list, continuation) : g(this, depthStaticLayerExportSource, num, num2, textureWindowState, exportPresentationShape, sreVar, z2, z3, str, z4, z5, false, false, f, f2, exportImageFormat, i2, exportImageFormat2, sequence, function2, continuation, 6144, null) : this.splitPng.g(list, num, num2, exportPresentationShape, exportImageFormat, i2, exportImageFormat2, sequence, function2, continuation);
    }

    @Nullable
    public final Object e(@NotNull Uri uri, int i, long j, @Nullable Long l, @Nullable Integer num, @Nullable Integer num2, @NotNull TextureWindowState textureWindowState, @NotNull ExportPresentationShape exportPresentationShape, @Nullable sre sreVar, boolean z, boolean z2, boolean z3, @NotNull String str, boolean z4, boolean z5, boolean z6, @NotNull OutlineMaskParams outlineMaskParams, boolean z7, boolean z8, boolean z9, float f, float f2, @Nullable DepthStaticLayerExportSource depthStaticLayerExportSource, @Nullable DepthBackgroundExportSource depthBackgroundExportSource, boolean z10, @NotNull sa7.a.b bVar, @NotNull Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull List<SegmentRequest> list, @NotNull Continuation<? super ExportSplitVideoResult> continuation) {
        return this.splitMp4.f(uri, i, j, l, num, num2, textureWindowState, exportPresentationShape, sreVar, z, z2, z3, str, z4, z5, z6, outlineMaskParams, z7, z8, z9, f, f2, depthStaticLayerExportSource, depthBackgroundExportSource, z10, bVar, function2, null, list, continuation);
    }

    @Nullable
    public final Object f(@NotNull DepthStaticLayerExportSource depthStaticLayerExportSource, @Nullable Integer num, @Nullable Integer num2, @NotNull TextureWindowState textureWindowState, @NotNull ExportPresentationShape exportPresentationShape, @Nullable sre sreVar, boolean z, boolean z2, @NotNull String str, boolean z3, boolean z4, boolean z5, boolean z6, float f, float f2, @NotNull ExportImageFormat exportImageFormat, int i, @Nullable ExportImageFormat exportImageFormat2, @NotNull sa7.a.Sequence sequence, @NotNull Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super ExportFramesResult> continuation) {
        return this.splitPng.h(depthStaticLayerExportSource, num, num2, textureWindowState, exportPresentationShape, sreVar, z, z2, str, z3, z4, f, f2, exportImageFormat, i, exportImageFormat2, sequence, function2, continuation);
    }

    public /* synthetic */ cvj(Context context, Bitmap bitmap, Bitmap bitmap2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : bitmap, (i & 4) != 0 ? null : bitmap2);
    }
}
