package com.heytap.health.watchface.business.creation.category.template.trim;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.video.model.VideoEditorMode;
import com.oplus.aiunit.vision.PlaybackSpec;
import com.oplus.aiunit.vision.TimelineSpec;
import com.oplus.aiunit.vision.TrimRange;
import com.oplus.aiunit.vision.VideoEditorConfig;
import com.oplus.aiunit.vision.VideoEditorSpec;
import com.oplus.aiunit.vision.cpe;
import com.oplus.aiunit.vision.hcn;
import com.oplus.aiunit.vision.jhn;
import com.oplus.aiunit.vision.khn;
import com.oplus.aiunit.vision.rio;
import com.oplus.aiunit.vision.xgo;
import com.oplus.aiunit.vision.ygn;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u0017\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010\"\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\u001c¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u001c¢\u0006\u0004\b%\u0010&J-\u0010+\u001a\u00020\u00142\u0006\u0010'\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020\u001a¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\u0014¢\u0006\u0004\b-\u0010\u0019J\r\u0010.\u001a\u00020\u0014¢\u0006\u0004\b.\u0010\u0019J\r\u0010/\u001a\u00020\u0014¢\u0006\u0004\b/\u0010\u0019J\r\u00100\u001a\u00020\u0014¢\u0006\u0004\b0\u0010\u0019J\u0010\u00101\u001a\u00020\u0014H\u0086@¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020\u0014¢\u0006\u0004\b3\u0010\u0019J\r\u00104\u001a\u00020\u0014¢\u0006\u0004\b4\u0010\u0019J\r\u00106\u001a\u000205¢\u0006\u0004\b6\u00107J\r\u00108\u001a\u00020\u0014¢\u0006\u0004\b8\u0010\u0019J\u000f\u00109\u001a\u00020\u0014H\u0002¢\u0006\u0004\b9\u0010\u0019J\u001f\u0010;\u001a\u00020\u00142\u0006\u0010:\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b;\u0010<R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010@\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010?R\u0018\u0010B\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010AR\u0016\u0010D\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010CR\u0016\u0010E\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010CR\u0018\u0010G\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010FR\u0016\u0010H\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010CR\u0016\u0010I\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010C¨\u0006J"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/trim/VideoLibTrimSession;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/oplus/aiunit/vision/xgo;", "f", "()Lcom/oplus/aiunit/vision/xgo;", "Lcom/oplus/aiunit/vision/jhn;", "u", "()Lcom/oplus/aiunit/vision/jhn;", "Landroid/widget/FrameLayout;", "host", "Landroid/net/Uri;", "videoUri", "Lcom/heytap/health/watchface/business/creation/category/template/trim/VideoEditTrimConfig;", DBTableConstants.BreathRateTable.CONFIG, "Lcom/oplus/aiunit/vision/cpe;", "listener", "", "c", "(Landroid/widget/FrameLayout;Landroid/net/Uri;Lcom/heytap/health/watchface/business/creation/category/template/trim/VideoEditTrimConfig;Lcom/oplus/aiunit/vision/cpe;)V", TtmlNode.TAG_P, "d", "()V", "", "thumbPx", "", "stepMs", "j", "(Landroid/net/Uri;IJ)V", "trimInMs", "trimOutMs", "t", "(JJ)V", "timeMs", CmcdData.STREAMING_FORMAT_SS, "(J)V", "hostWidth", "hostHeight", "videoWidth", "videoHeight", CmcdData.STREAMING_FORMAT_HLS, "(IIII)V", "g", CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_MANIFEST, "n", "o", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "r", "k", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Z", "q", "e", "ed", "b", "(Lcom/oplus/aiunit/vision/xgo;Lcom/heytap/health/watchface/business/creation/category/template/trim/VideoEditTrimConfig;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "Lcom/oplus/aiunit/vision/xgo;", "editor", "Lcom/oplus/aiunit/vision/jhn;", "timeline", "Z", "previewAttached", "playbackPrepared", "Landroid/widget/FrameLayout;", "previewHost", "playheadScrubActive", "exportInFlight", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class VideoLibTrimSession {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public xgo editor;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public jhn timeline;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean previewAttached;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean playbackPrepared;

    /* renamed from: f, reason: from kotlin metadata */
    @Nullable
    public FrameLayout previewHost;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean playheadScrubActive;

    /* renamed from: h, reason: from kotlin metadata */
    public volatile boolean exportInFlight;

    public VideoLibTrimSession(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final void b(xgo ed, VideoEditTrimConfig config) {
        if (config.getHasCrop()) {
            ed.j(config.getCropWidthPx(), config.getCropHeightPx());
            e();
        }
    }

    public final void c(@NotNull FrameLayout host, @NotNull Uri videoUri, @NotNull VideoEditTrimConfig config, @NotNull cpe listener) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(videoUri, "videoUri");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.previewHost = host;
        xgo xgoVarF = f();
        if (!this.previewAttached) {
            xgoVarF.E(host);
            xgoVarF.L0(new VideoEditorSpec(videoUri, null, 2, null));
            this.previewAttached = true;
        }
        b(xgoVarF, config);
        if (this.playbackPrepared) {
            return;
        }
        xgoVarF.F0(new PlaybackSpec(videoUri, null, false, 6, null), listener);
        this.playbackPrepared = true;
        xgoVarF.d();
        xgoVarF.pause();
    }

    public final void d() {
        u().d(f().j0());
    }

    public final void e() {
        FrameLayout frameLayout = this.previewHost;
        if (frameLayout != null && frameLayout.getChildCount() > 0) {
            View childAt = frameLayout.getChildAt(0);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 == null) {
                layoutParams2 = new FrameLayout.LayoutParams(childAt.getLayoutParams());
            }
            layoutParams2.gravity = 17;
            childAt.setLayoutParams(layoutParams2);
        }
    }

    @NotNull
    public final xgo f() {
        if (this.editor == null) {
            this.editor = rio.a.b(this.context, new VideoEditorConfig(VideoEditorMode.STANDARD));
        }
        xgo xgoVar = this.editor;
        Intrinsics.checkNotNull(xgoVar);
        return xgoVar;
    }

    public final void g() {
        if (this.playheadScrubActive) {
            f().g();
            this.playheadScrubActive = false;
        }
    }

    public final void h(int hostWidth, int hostHeight, int videoWidth, int videoHeight) {
        Pair pair;
        if (hostWidth <= 0 || hostHeight <= 0 || videoWidth <= 0 || videoHeight <= 0) {
            return;
        }
        float f = videoWidth / videoHeight;
        if (videoHeight > videoWidth) {
            int i = (int) (hostHeight * f);
            if (i > hostWidth) {
                hostHeight = (int) (hostWidth / f);
            } else {
                hostWidth = i;
            }
            pair = TuplesKt.to(Integer.valueOf(hostWidth), Integer.valueOf(hostHeight));
        } else {
            int i2 = (int) (hostWidth / f);
            if (i2 > hostHeight) {
                hostWidth = (int) (hostHeight * f);
            } else {
                hostHeight = i2;
            }
            pair = TuplesKt.to(Integer.valueOf(hostWidth), Integer.valueOf(hostHeight));
        }
        f().j(RangesKt.coerceAtLeast(((Number) pair.component1()).intValue(), 1), RangesKt.coerceAtLeast(((Number) pair.component2()).intValue(), 1));
        e();
    }

    /* renamed from: i, reason: from getter */
    public final boolean getExportInFlight() {
        return this.exportInFlight;
    }

    public final void j(@NotNull Uri videoUri, int thumbPx, long stepMs) {
        Intrinsics.checkNotNullParameter(videoUri, "videoUri");
        u().a(new TimelineSpec(videoUri, RangesKt.coerceAtLeast(stepMs, 200L), thumbPx, thumbPx));
        d();
    }

    public final void k() {
        this.exportInFlight = false;
    }

    public final void l() {
        jhn jhnVar = this.timeline;
        if (jhnVar != null) {
            jhnVar.b();
        }
        xgo xgoVar = this.editor;
        if (xgoVar != null) {
            xgoVar.b();
        }
    }

    public final void m() {
        jhn jhnVar;
        if (this.exportInFlight || (jhnVar = this.timeline) == null) {
            return;
        }
        jhnVar.c();
    }

    public final void n() {
        xgo xgoVar = this.editor;
        if (xgoVar != null) {
            xgoVar.d();
        }
    }

    @Nullable
    public final Object o(@NotNull Continuation<? super Unit> continuation) {
        this.exportInFlight = true;
        g();
        xgo xgoVar = this.editor;
        if (xgoVar != null) {
            xgoVar.pause();
        }
        jhn jhnVar = this.timeline;
        if (jhnVar != null) {
            jhnVar.b();
        }
        return BuildersKt.withContext(Dispatchers.getIO(), new VideoLibTrimSession$prepareForExport$2(this, null), continuation);
    }

    public final void p(@NotNull FrameLayout host, @NotNull Uri videoUri, @NotNull VideoEditTrimConfig config, @NotNull cpe listener) {
        xgo xgoVar;
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(videoUri, "videoUri");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.playheadScrubActive && (xgoVar = this.editor) != null) {
            xgoVar.g();
        }
        jhn jhnVar = this.timeline;
        if (jhnVar != null) {
            jhnVar.d(null);
        }
        xgo xgoVar2 = this.editor;
        if (xgoVar2 != null) {
            xgoVar2.release();
        }
        this.editor = null;
        this.previewAttached = false;
        this.playbackPrepared = false;
        this.playheadScrubActive = false;
        this.exportInFlight = false;
        host.removeAllViews();
        c(host, videoUri, config, listener);
    }

    public final void q() {
        this.exportInFlight = false;
        g();
        jhn jhnVar = this.timeline;
        if (jhnVar != null) {
            jhnVar.release();
        }
        this.timeline = null;
        xgo xgoVar = this.editor;
        if (xgoVar != null) {
            xgoVar.release();
        }
        this.editor = null;
        this.previewAttached = false;
        this.playbackPrepared = false;
        this.previewHost = null;
    }

    public final void r() {
        this.exportInFlight = false;
        jhn jhnVar = this.timeline;
        if (jhnVar != null) {
            jhnVar.c();
        }
        xgo xgoVar = this.editor;
        if (xgoVar != null) {
            xgoVar.s();
        }
    }

    public final void s(long timeMs) {
        u().e(new ygn.SetIndicator(timeMs));
    }

    public final void t(long trimInMs, long trimOutMs) {
        u().e(new ygn.SetTrim(new TrimRange(trimInMs, trimOutMs)));
    }

    @NotNull
    public final jhn u() {
        if (this.timeline == null) {
            khn khnVar = khn.a;
            Context context = this.context;
            this.timeline = khnVar.a(context, new khn.Config(hcn.a.b(context, false)));
        }
        jhn jhnVar = this.timeline;
        Intrinsics.checkNotNull(jhnVar);
        return jhnVar;
    }
}
