package com.heytap.health.watchface.business.creation.category.template.preview.vp.p003static;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.session.VpBindMode;
import com.heytap.health.watchface.business.creation.category.template.preview.session.a;
import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.dzm;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.l4n;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u00126\u0010\u0013\u001a2\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\u000b¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\t¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0012¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0012¢\u0006\u0004\b\u001a\u0010\u0019J\r\u0010\u001b\u001a\u00020\u0012¢\u0006\u0004\b\u001b\u0010\u0019J\r\u0010\u001c\u001a\u00020\u0012¢\u0006\u0004\b\u001c\u0010\u0019J\u0015\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u001f\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'RD\u0010\u0013\u001a2\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010(R\u0018\u0010+\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010*R\u0016\u0010-\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010,R\u0016\u00100\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010/¨\u00061"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/static/TemplateVpStaticTrackHolder;", "", "Lcom/oplus/aiunit/vision/l4n;", "chromeHost", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;", "previewSession", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlin/Function0;", "", "isBoundVideoTrack", "Lkotlin/Function2;", "Lcom/oplus/aiunit/vision/azm;", "Lkotlin/ParameterName;", "name", TypedValues.AttributesType.S_FRAME, "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;", "trackMode", "", "onVideoPageRejected", "<init>", "(Lcom/oplus/aiunit/vision/l4n;Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)V", "g", "()Z", "f", "()V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.STREAMING_FORMAT_HLS, "k", "e", "(Lcom/oplus/aiunit/vision/azm;)V", "j", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/l4n;", "b", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;", "c", "Lkotlinx/coroutines/CoroutineScope;", "d", "Lkotlin/jvm/functions/Function0;", "Lkotlin/jvm/functions/Function2;", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/Job;", "staticComposeJob", "Z", "staticComposeReady", "", "I", "staticComposeGeneration", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class TemplateVpStaticTrackHolder {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final l4n chromeHost;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final a previewSession;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope scope;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function0<Boolean> isBoundVideoTrack;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function2<TemplatePreviewFrame, VpBindMode, Unit> onVideoPageRejected;

    /* renamed from: f, reason: from kotlin metadata */
    @Nullable
    public Job staticComposeJob;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean staticComposeReady;

    /* renamed from: h, reason: from kotlin metadata */
    public int staticComposeGeneration;

    /* JADX WARN: Multi-variable type inference failed */
    public TemplateVpStaticTrackHolder(@NotNull l4n chromeHost, @NotNull a previewSession, @NotNull CoroutineScope scope, @NotNull Function0<Boolean> isBoundVideoTrack, @NotNull Function2<? super TemplatePreviewFrame, ? super VpBindMode, Unit> onVideoPageRejected) {
        Intrinsics.checkNotNullParameter(chromeHost, "chromeHost");
        Intrinsics.checkNotNullParameter(previewSession, "previewSession");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(isBoundVideoTrack, "isBoundVideoTrack");
        Intrinsics.checkNotNullParameter(onVideoPageRejected, "onVideoPageRejected");
        this.chromeHost = chromeHost;
        this.previewSession = previewSession;
        this.scope = scope;
        this.isBoundVideoTrack = isBoundVideoTrack;
        this.onVideoPageRejected = onVideoPageRejected;
    }

    public final void e(@NotNull TemplatePreviewFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        if (!dzm.a(frame)) {
            int i = this.staticComposeGeneration + 1;
            this.staticComposeGeneration = i;
            int liveTintEpoch = this.chromeHost.getLiveTintEpoch();
            Job job = this.staticComposeJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.staticComposeReady = false;
            this.staticComposeJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new TemplateVpStaticTrackHolder$bindStaticComposer$1(frame, i, this, liveTintEpoch, null), 3, null);
            return;
        }
        String pageId = frame.getPageId();
        TemplateImageItem templateImageItem = (TemplateImageItem) CollectionsKt.firstOrNull((List) frame.e());
        hnp.g("TemplateEditActivity", "vp_preview reject staticCompose for video page=" + pageId + " widgetId=" + (templateImageItem != null ? templateImageItem.getWidgetId() : null));
        this.onVideoPageRejected.invoke(frame, VpBindMode.BAKED_PATH);
    }

    public final void f() {
        Job job = this.staticComposeJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.staticComposeJob = null;
        this.staticComposeGeneration++;
        this.staticComposeReady = false;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getStaticComposeReady() {
        return this.staticComposeReady;
    }

    public final void h() {
        this.chromeHost.getPreviewHost().setVisibility(4);
        this.previewSession.b();
        this.previewSession.J0(true);
    }

    public final void i() {
        f();
    }

    public final void j(@NotNull TemplatePreviewFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        this.chromeHost.getPreviewHost().setVisibility(4);
        this.previewSession.b();
        e(frame);
    }

    public final void k() {
        if (!this.isBoundVideoTrack.invoke().booleanValue() && this.chromeHost.getPreviewImage().getWidth() > 0 && this.chromeHost.getPreviewImage().getHeight() > 0) {
            this.chromeHost.v(this.chromeHost.b());
        }
    }
}
