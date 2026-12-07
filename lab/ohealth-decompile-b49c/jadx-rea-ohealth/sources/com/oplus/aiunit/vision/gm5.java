package com.oplus.aiunit.vision;

import android.view.View;
import android.widget.FrameLayout;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.depth.ExoOverlayVideoView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0000\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001a\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001bR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001bR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001cR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001cR \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001cR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001cR\u0016\u0010!\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010#\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010 R$\u0010'\u001a\u00020\n2\u0006\u0010$\u001a\u00020\n8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b\u001d\u0010&¨\u0006("}, d2 = {"Lcom/oplus/aiunit/vision/gm5;", "", "Landroid/widget/FrameLayout;", "betweenHost", "topHost", "Lkotlin/Function0;", "", "pauseMainDecoder", "resumeMainDecoder", "Lkotlin/Function1;", "", "setAutoSyncMiddleLayer", "getAutoSyncMiddleLayer", "requestMiddleLayerSync", "<init>", "(Landroid/widget/FrameLayout;Landroid/widget/FrameLayout;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "wasMainPlaying", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Z)V", "b", "()V", "c", "f", "host", "d", "(Landroid/widget/FrameLayout;)V", "g", "Landroid/widget/FrameLayout;", "Lkotlin/jvm/functions/Function0;", "e", "Lkotlin/jvm/functions/Function1;", CmcdData.STREAMING_FORMAT_HLS, "Z", "overlayExportRestoreMainPlaying", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "savedAutoSyncMiddleLayer", "value", "j", "()Z", "isExportSessionActive", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class gm5 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final FrameLayout betweenHost;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final FrameLayout topHost;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> pauseMainDecoder;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> resumeMainDecoder;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function1<Boolean, Unit> setAutoSyncMiddleLayer;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Function0<Boolean> getAutoSyncMiddleLayer;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> requestMiddleLayerSync;

    /* renamed from: h, reason: from kotlin metadata */
    public boolean overlayExportRestoreMainPlaying;

    /* renamed from: i, reason: from kotlin metadata */
    public boolean savedAutoSyncMiddleLayer;

    /* renamed from: j, reason: from kotlin metadata */
    public boolean isExportSessionActive;

    /* JADX WARN: Multi-variable type inference failed */
    public gm5(@NotNull FrameLayout betweenHost, @NotNull FrameLayout topHost, @NotNull Function0<Unit> pauseMainDecoder, @NotNull Function0<Unit> resumeMainDecoder, @NotNull Function1<? super Boolean, Unit> setAutoSyncMiddleLayer, @NotNull Function0<Boolean> getAutoSyncMiddleLayer, @NotNull Function0<Unit> requestMiddleLayerSync) {
        Intrinsics.checkNotNullParameter(betweenHost, "betweenHost");
        Intrinsics.checkNotNullParameter(topHost, "topHost");
        Intrinsics.checkNotNullParameter(pauseMainDecoder, "pauseMainDecoder");
        Intrinsics.checkNotNullParameter(resumeMainDecoder, "resumeMainDecoder");
        Intrinsics.checkNotNullParameter(setAutoSyncMiddleLayer, "setAutoSyncMiddleLayer");
        Intrinsics.checkNotNullParameter(getAutoSyncMiddleLayer, "getAutoSyncMiddleLayer");
        Intrinsics.checkNotNullParameter(requestMiddleLayerSync, "requestMiddleLayerSync");
        this.betweenHost = betweenHost;
        this.topHost = topHost;
        this.pauseMainDecoder = pauseMainDecoder;
        this.resumeMainDecoder = resumeMainDecoder;
        this.setAutoSyncMiddleLayer = setAutoSyncMiddleLayer;
        this.getAutoSyncMiddleLayer = getAutoSyncMiddleLayer;
        this.requestMiddleLayerSync = requestMiddleLayerSync;
        this.savedAutoSyncMiddleLayer = true;
    }

    public final void a(boolean wasMainPlaying) {
        this.isExportSessionActive = true;
        this.overlayExportRestoreMainPlaying = wasMainPlaying;
        this.savedAutoSyncMiddleLayer = this.getAutoSyncMiddleLayer.invoke().booleanValue();
        this.setAutoSyncMiddleLayer.invoke(Boolean.FALSE);
        this.pauseMainDecoder.invoke();
        c();
    }

    public final void b() {
        if (this.overlayExportRestoreMainPlaying) {
            this.resumeMainDecoder.invoke();
        }
        f();
        this.setAutoSyncMiddleLayer.invoke(Boolean.valueOf(this.savedAutoSyncMiddleLayer));
        this.overlayExportRestoreMainPlaying = false;
        this.isExportSessionActive = false;
        this.requestMiddleLayerSync.invoke();
    }

    public final void c() {
        d(this.betweenHost);
        d(this.topHost);
    }

    public final void d(FrameLayout host) {
        int childCount = host.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = host.getChildAt(i);
            ExoOverlayVideoView exoOverlayVideoView = childAt instanceof ExoOverlayVideoView ? (ExoOverlayVideoView) childAt : null;
            if (exoOverlayVideoView != null) {
                exoOverlayVideoView.q();
            }
        }
    }

    /* renamed from: e, reason: from getter */
    public final boolean getIsExportSessionActive() {
        return this.isExportSessionActive;
    }

    public final void f() {
        g(this.betweenHost);
        g(this.topHost);
    }

    public final void g(FrameLayout host) {
        int childCount = host.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = host.getChildAt(i);
            ExoOverlayVideoView exoOverlayVideoView = childAt instanceof ExoOverlayVideoView ? (ExoOverlayVideoView) childAt : null;
            if (exoOverlayVideoView != null) {
                exoOverlayVideoView.C();
            }
        }
    }
}
