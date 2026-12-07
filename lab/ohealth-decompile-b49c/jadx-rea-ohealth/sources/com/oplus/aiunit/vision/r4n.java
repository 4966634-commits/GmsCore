package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.session.VpBindMode;
import com.heytap.health.watchface.business.creation.category.template.preview.vp.p003static.TemplateVpStaticTrackHolder;
import com.heytap.health.watchface.business.creation.category.template.preview.vp.video.TemplateVpVideoTrackHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0019R\"\u0010\u001e\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0016\u0010\u001c\"\u0004\b\u001d\u0010\u000e¨\u0006\u001f"}, d2 = {"Lcom/oplus/aiunit/vision/r4n;", "", "Lcom/oplus/aiunit/vision/l4n;", "chromeHost", "Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/static/TemplateVpStaticTrackHolder;", "staticTrack", "Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpVideoTrackHolder;", "videoTrack", "<init>", "(Lcom/oplus/aiunit/vision/l4n;Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/static/TemplateVpStaticTrackHolder;Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpVideoTrackHolder;)V", "", "requiresVideo", "", "b", "(Z)V", "Lcom/oplus/aiunit/vision/azm;", TypedValues.AttributesType.S_FRAME, "shouldPlay", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;", "trackMode", "c", "(Lcom/oplus/aiunit/vision/azm;ZLcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/l4n;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/static/TemplateVpStaticTrackHolder;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpVideoTrackHolder;", "d", "Z", "()Z", "setBoundRequiresLibVideo", "boundRequiresLibVideo", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateVpTrackKindSwitcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateVpTrackKindSwitcher.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplateVpTrackKindSwitcher\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,54:1\n256#2,2:55\n*S KotlinDebug\n*F\n+ 1 TemplateVpTrackKindSwitcher.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplateVpTrackKindSwitcher\n*L\n47#1:55,2\n*E\n"})
/* loaded from: classes2.dex */
public final class r4n {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final l4n chromeHost;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final TemplateVpStaticTrackHolder staticTrack;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final TemplateVpVideoTrackHolder videoTrack;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean boundRequiresLibVideo;

    public r4n(@NotNull l4n chromeHost, @NotNull TemplateVpStaticTrackHolder staticTrack, @NotNull TemplateVpVideoTrackHolder videoTrack) {
        Intrinsics.checkNotNullParameter(chromeHost, "chromeHost");
        Intrinsics.checkNotNullParameter(staticTrack, "staticTrack");
        Intrinsics.checkNotNullParameter(videoTrack, "videoTrack");
        this.chromeHost = chromeHost;
        this.staticTrack = staticTrack;
        this.videoTrack = videoTrack;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getBoundRequiresLibVideo() {
        return this.boundRequiresLibVideo;
    }

    public final void b(boolean requiresVideo) {
        if (this.boundRequiresLibVideo == requiresVideo) {
            return;
        }
        this.boundRequiresLibVideo = requiresVideo;
    }

    public final boolean c(@NotNull TemplatePreviewFrame frame, boolean shouldPlay, @NotNull VpBindMode trackMode) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(trackMode, "trackMode");
        boolean zA = dzm.a(frame);
        if (zA == this.boundRequiresLibVideo) {
            return false;
        }
        this.boundRequiresLibVideo = zA;
        if (zA) {
            this.staticTrack.f();
            this.videoTrack.R();
            return true;
        }
        this.videoTrack.c();
        this.videoTrack.v();
        this.chromeHost.getPreviewImage().setVisibility(0);
        this.chromeHost.getPreviewImage().bringToFront();
        this.staticTrack.h();
        return true;
    }
}
