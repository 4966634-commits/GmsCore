package com.heytap.health.video.internal.export;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.api.MainContentExportTrack;
import com.oplus.aiunit.vision.DepthBackgroundExportSource;
import com.oplus.aiunit.vision.DepthStaticLayerExportSource;
import com.oplus.aiunit.vision.ExportPresentationShape;
import com.oplus.aiunit.vision.ExportSplitVideoResult;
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

@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ¼\u0002\u0010<\u001a\u00020;2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\u001a2\b\b\u0002\u0010\"\u001a\u00020\u001a2\b\b\u0002\u0010$\u001a\u00020#2\b\b\u0002\u0010%\u001a\u00020\u001a2\b\b\u0002\u0010&\u001a\u00020\u001a2\b\b\u0002\u0010'\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020(2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-2\b\b\u0002\u0010/\u001a\u00020\u001a2\u0006\u00101\u001a\u0002002\"\u00105\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020403\u0012\u0006\u0012\u0004\u0018\u00010\u0001022\n\b\u0002\u00107\u001a\u0004\u0018\u0001062\u000e\b\u0002\u0010:\u001a\b\u0012\u0004\u0012\u00020908H\u0086@¢\u0006\u0004\b<\u0010=R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010AR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010G\u001a\u00020\u001e8\u0002X\u0082D¢\u0006\u0006\n\u0004\bE\u0010F¨\u0006H"}, d2 = {"Lcom/heytap/health/video/internal/export/SplitDepthMp4Exporter;", "", "Landroid/content/Context;", "context", "Landroid/graphics/Bitmap;", "slotForegroundMask", "slotBackgroundMask", "Lcom/oplus/aiunit/vision/jb7;", "exportRun", "<init>", "(Landroid/content/Context;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/jb7;)V", "Landroid/net/Uri;", "videoUri", "", "targetFps", "", "startMs", "endMs", "exportWidth", "exportHeight", "Lcom/oplus/aiunit/vision/i9n;", "textureWindowState", "Lcom/oplus/aiunit/vision/bb7;", "presentationShape", "Lcom/oplus/aiunit/vision/sre;", "portraitTopOverlayCompositor", "", "wasMainPlaying", "slotMaskExportEnabled", "cutoutEnabled", "", "cutoutColor", "userMaskEffectEnabled", "depthEffectEnabled", "outlineEffectEnabled", "Lcom/oplus/aiunit/vision/dxd;", "outlineParams", "useSplitVideoSampling", "fusedStageHalfBgMode", "isFusedStage", "", "maskThreshold", "maskSoftness", "Lcom/oplus/aiunit/vision/sn5;", "depthStaticLayerExportSource", "Lcom/oplus/aiunit/vision/qj5;", "depthBackgroundExportSource", "staticBgPortraitVideoHybrid", "Lcom/oplus/aiunit/vision/sa7$a$b;", "outputSpec", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "onProgress", "Lcom/heytap/health/video/api/MainContentExportTrack;", "mainContentExportTrack", "", "Lcom/oplus/aiunit/vision/wyh;", "segments", "Lcom/oplus/aiunit/vision/pb7;", "f", "(Landroid/net/Uri;IJLjava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/oplus/aiunit/vision/i9n;Lcom/oplus/aiunit/vision/bb7;Lcom/oplus/aiunit/vision/sre;ZZZLjava/lang/String;ZZZLcom/oplus/aiunit/vision/dxd;ZZZFFLcom/oplus/aiunit/vision/sn5;Lcom/oplus/aiunit/vision/qj5;ZLcom/oplus/aiunit/vision/sa7$a$b;Lkotlin/jvm/functions/Function2;Lcom/heytap/health/video/api/MainContentExportTrack;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "b", "Landroid/graphics/Bitmap;", "c", "d", "Lcom/oplus/aiunit/vision/jb7;", "e", "Ljava/lang/String;", "tag", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class SplitDepthMp4Exporter {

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

    public SplitDepthMp4Exporter(@NotNull Context context, @Nullable Bitmap bitmap, @Nullable Bitmap bitmap2, @NotNull jb7 exportRun) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(exportRun, "exportRun");
        this.context = context;
        this.slotForegroundMask = bitmap;
        this.slotBackgroundMask = bitmap2;
        this.exportRun = exportRun;
        this.tag = "SplitDepthMp4Exporter";
    }

    @Nullable
    public final Object f(@NotNull Uri uri, int i, long j, @Nullable Long l, @Nullable Integer num, @Nullable Integer num2, @NotNull TextureWindowState textureWindowState, @NotNull ExportPresentationShape exportPresentationShape, @Nullable sre sreVar, boolean z, boolean z2, boolean z3, @NotNull String str, boolean z4, boolean z5, boolean z6, @NotNull OutlineMaskParams outlineMaskParams, boolean z7, boolean z8, boolean z9, float f, float f2, @Nullable DepthStaticLayerExportSource depthStaticLayerExportSource, @Nullable DepthBackgroundExportSource depthBackgroundExportSource, boolean z10, @NotNull sa7.a.b bVar, @NotNull Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, @Nullable MainContentExportTrack mainContentExportTrack, @NotNull List<SegmentRequest> list, @NotNull Continuation<? super ExportSplitVideoResult> continuation) {
        return ExportGl.a.i(new SplitDepthMp4Exporter$export$2(this, i, j, l, num, num2, z7, depthStaticLayerExportSource, z8, bVar, uri, sreVar, z, z9, exportPresentationShape, textureWindowState, z2, z3, str, z4, f, f2, z5, z6, outlineMaskParams, depthBackgroundExportSource, z10, list, mainContentExportTrack, function2, null), continuation);
    }
}
