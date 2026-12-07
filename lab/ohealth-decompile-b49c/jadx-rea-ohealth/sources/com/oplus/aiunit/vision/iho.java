package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0012\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u0013\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0016\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\u0014\u0010\b\"\u0004\b\u0015\u0010\nR\"\u0010\u0019\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u000e\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R\"\u0010\u001f\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u001b\u001a\u0004\b\r\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010'\u001a\u00020 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010+\u001a\u00020 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010\"\u001a\u0004\b)\u0010$\"\u0004\b*\u0010&R\"\u0010-\u001a\u00020 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010\"\u001a\u0004\b(\u0010$\"\u0004\b,\u0010&R\"\u0010/\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u000e\u001a\u0004\b!\u0010\u0010\"\u0004\b.\u0010\u0012R\"\u00101\u001a\u00020 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010\"\u001a\u0004\b\u0005\u0010$\"\u0004\b0\u0010&¨\u00062"}, d2 = {"Lcom/oplus/aiunit/vision/iho;", "", "<init>", "()V", "", "b", "J", "d", "()J", "setExportSequenceFrameAwaitMs", "(J)V", "exportSequenceFrameAwaitMs", "", "c", "I", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()I", "setExportBlankFrameRetryMax", "(I)V", "exportBlankFrameRetryMax", "f", "setExportSingleFrameTotalAwaitMs", "exportSingleFrameTotalAwaitMs", "e", "setExportSingleFrameProbeAttempts", "exportSingleFrameProbeAttempts", "", UserInfo.SEX_FEMALE, "()F", "setExportPortraitMinNonTransparentRatio", "(F)V", "exportPortraitMinNonTransparentRatio", "", "g", "Z", "j", "()Z", "setUseWindowSurfaceForExport", "(Z)V", "useWindowSurfaceForExport", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "setUseWindowSurfaceForDepthSplitExport", "useWindowSurfaceForDepthSplitExport", "setUseHandlerThreadForExportGl", "useHandlerThreadForExportGl", "setMaxConcurrentExportGlSessions", "maxConcurrentExportGlSessions", "k", "exportOnEditorPreviewGl", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class iho {

    /* renamed from: i, reason: from kotlin metadata */
    public static volatile boolean useHandlerThreadForExportGl;

    /* renamed from: k, reason: from kotlin metadata */
    public static volatile boolean exportOnEditorPreviewGl;

    @NotNull
    public static final iho a = new iho();

    /* renamed from: b, reason: from kotlin metadata */
    public static volatile long exportSequenceFrameAwaitMs = 500;

    /* renamed from: c, reason: from kotlin metadata */
    public static volatile int exportBlankFrameRetryMax = 2;

    /* renamed from: d, reason: from kotlin metadata */
    public static volatile long exportSingleFrameTotalAwaitMs = ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS;

    /* renamed from: e, reason: from kotlin metadata */
    public static volatile int exportSingleFrameProbeAttempts = 5;

    /* renamed from: f, reason: from kotlin metadata */
    public static volatile float exportPortraitMinNonTransparentRatio = 0.001f;

    /* renamed from: g, reason: from kotlin metadata */
    public static volatile boolean useWindowSurfaceForExport = true;

    /* renamed from: h, reason: from kotlin metadata */
    public static volatile boolean useWindowSurfaceForDepthSplitExport = true;

    /* renamed from: j, reason: from kotlin metadata */
    public static volatile int maxConcurrentExportGlSessions = 4;

    public final int a() {
        return exportBlankFrameRetryMax;
    }

    public final boolean b() {
        return exportOnEditorPreviewGl;
    }

    public final float c() {
        return exportPortraitMinNonTransparentRatio;
    }

    public final long d() {
        return exportSequenceFrameAwaitMs;
    }

    public final int e() {
        return exportSingleFrameProbeAttempts;
    }

    public final long f() {
        return exportSingleFrameTotalAwaitMs;
    }

    public final int g() {
        return maxConcurrentExportGlSessions;
    }

    public final boolean h() {
        return useHandlerThreadForExportGl;
    }

    public final boolean i() {
        return useWindowSurfaceForDepthSplitExport;
    }

    public final boolean j() {
        return useWindowSurfaceForExport;
    }

    public final void k(boolean z) {
        exportOnEditorPreviewGl = z;
    }
}
