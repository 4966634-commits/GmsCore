package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplatePackExportSnapshot;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.session.VpBindMode;
import com.heytap.health.watchface.business.creation.category.template.preview.session.VpLiveRecomposeTracker;
import com.heytap.health.watchface.business.creation.category.template.preview.vp.TemplatePreviewViewHolder;
import com.heytap.health.watchface.business.creation.category.template.preview.vp.video.TemplateVpVideoTrackHolder;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\t\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u001b\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00152\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ?\u0010$\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%J'\u0010&\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b&\u0010'J/\u0010+\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\u00152\u0006\u0010)\u001a\u00020\u00152\u0006\u0010*\u001a\u00020\rH\u0016¢\u0006\u0004\b+\u0010,J)\u0010.\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020\u00152\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b.\u0010\u001cJ'\u00100\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020\u00152\u0006\u0010/\u001a\u00020\rH\u0016¢\u0006\u0004\b0\u00101J'\u00102\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\r2\u0006\u0010!\u001a\u00020\u0007H\u0016¢\u0006\u0004\b2\u00103J\u001f\u00104\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\rH\u0016¢\u0006\u0004\b4\u00105J)\u00106\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010/\u001a\u00020\rH\u0016¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b:\u00109J\u0017\u0010;\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b;\u00109J\u001f\u0010=\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00152\u0006\u0010<\u001a\u00020\u0015H\u0016¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u0015H\u0016¢\u0006\u0004\b?\u0010\u0017J\u0018\u0010B\u001a\u00020\u00152\u0006\u0010A\u001a\u00020@H\u0096@¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\u0015H\u0016¢\u0006\u0004\bD\u0010\u0017J\u000f\u0010E\u001a\u00020\u0015H\u0016¢\u0006\u0004\bE\u0010\u0017J\u000f\u0010F\u001a\u00020\u0015H\u0016¢\u0006\u0004\bF\u0010\u0017J\u000f\u0010G\u001a\u00020\u0015H\u0016¢\u0006\u0004\bG\u0010\u0017J\u001f\u0010I\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010H\u001a\u00020\u0015H\u0016¢\u0006\u0004\bI\u0010JJ\u0017\u0010K\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\bK\u00109J\u000f\u0010L\u001a\u00020\u0012H\u0016¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020\u0012H\u0016¢\u0006\u0004\bN\u0010MJ\u000f\u0010O\u001a\u00020\u0012H\u0016¢\u0006\u0004\bO\u0010MJ\u000f\u0010P\u001a\u00020\u0012H\u0016¢\u0006\u0004\bP\u0010MJ\u000f\u0010Q\u001a\u00020\u0012H\u0016¢\u0006\u0004\bQ\u0010MJ\u000f\u0010R\u001a\u00020\u0012H\u0016¢\u0006\u0004\bR\u0010MJ\u000f\u0010S\u001a\u00020\u0012H\u0016¢\u0006\u0004\bS\u0010MJ\u000f\u0010T\u001a\u00020\u0012H\u0016¢\u0006\u0004\bT\u0010MJ\u0017\u0010U\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\bU\u00109J\u001d\u0010V\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020\r¢\u0006\u0004\bV\u0010WJ\u0015\u0010X\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\bX\u00109J\u0011\u0010Z\u001a\u0004\u0018\u00010YH\u0016¢\u0006\u0004\bZ\u0010[R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010\\R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010]R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010^¨\u0006_"}, d2 = {"Lcom/oplus/aiunit/vision/s4n;", "Lcom/oplus/aiunit/vision/n4n;", "Lcom/oplus/aiunit/vision/e4n;", "Lcom/oplus/aiunit/vision/k4n;", "binding", "Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpVideoTrackHolder;", "videoTrack", "", "logTag", "<init>", "(Lcom/oplus/aiunit/vision/k4n;Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpVideoTrackHolder;Ljava/lang/String;)V", "Lcom/oplus/aiunit/vision/azm;", TypedValues.AttributesType.S_FRAME, "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;", "D", "(Lcom/oplus/aiunit/vision/azm;)Lcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;", "Lcom/oplus/aiunit/vision/oqo;", "plan", "", "w", "(Lcom/oplus/aiunit/vision/azm;Lcom/oplus/aiunit/vision/oqo;)V", "", "y", "()Z", "isSelected", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "u", "(Lcom/oplus/aiunit/vision/azm;ZLcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)V", "Lcom/oplus/aiunit/vision/p4n;", "host", "", "position", "reason", "Lcom/oplus/aiunit/vision/mqo;", "callbacks", "j", "(Lcom/oplus/aiunit/vision/p4n;ILcom/oplus/aiunit/vision/azm;Lcom/oplus/aiunit/vision/oqo;Ljava/lang/String;Lcom/oplus/aiunit/vision/mqo;)V", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/p4n;ILcom/oplus/aiunit/vision/azm;)V", "maskChanged", "pathChanged", "mode", "q", "(Lcom/oplus/aiunit/vision/azm;ZZLcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;)Z", "shouldPlay", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "trackMode", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/oplus/aiunit/vision/azm;ZLcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;)V", "B", "(Lcom/oplus/aiunit/vision/azm;Lcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;Ljava/lang/String;)V", "r", "(Lcom/oplus/aiunit/vision/azm;Lcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;)V", CmcdData.STREAMING_FORMAT_SS, "(Lcom/oplus/aiunit/vision/azm;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;Lcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;)V", "G", "(Lcom/oplus/aiunit/vision/azm;)V", ExifInterface.GPS_DIRECTION_TRUE, "I", "suppressResumeCompose", CmcdData.STREAM_TYPE_LIVE, "(ZZ)V", "f", "", "timeoutMs", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "R", ExifInterface.LONGITUDE_EAST, "n", "v", "videoSave", "k", "(Lcom/oplus/aiunit/vision/azm;Z)V", "U", "o", "()V", "b", "c", TtmlNode.TAG_P, "g", UserInfo.SEX_FEMALE, "C", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "z", "x", "(Lcom/oplus/aiunit/vision/azm;Lcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;)Z", "H", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/h;", "e", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/h;", "Lcom/oplus/aiunit/vision/k4n;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpVideoTrackHolder;", "Ljava/lang/String;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateVpVideoPreview.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateVpVideoPreview.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpVideoPreview\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,453:1\n1869#2,2:454\n1869#2,2:456\n*S KotlinDebug\n*F\n+ 1 TemplateVpVideoPreview.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpVideoPreview\n*L\n83#1:454,2\n161#1:456,2\n*E\n"})
/* loaded from: classes2.dex */
public final class s4n implements n4n, e4n {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final k4n binding;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final TemplateVpVideoTrackHolder videoTrack;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String logTag;

    public s4n(@NotNull k4n binding, @NotNull TemplateVpVideoTrackHolder videoTrack, @NotNull String logTag) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(videoTrack, "videoTrack");
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        this.binding = binding;
        this.videoTrack = videoTrack;
        this.logTag = logTag;
    }

    public void A() {
        this.binding.getPreviewSession().N0();
    }

    public void B(@NotNull TemplatePreviewFrame frame, @NotNull VpBindMode mode, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.binding.getTrackSwitcher().c(frame, this.binding.w() == this.binding.k(), mode);
        this.binding.getPreviewSession().a1(frame, mode, reason);
    }

    public void C() {
    }

    public final VpBindMode D(TemplatePreviewFrame frame) {
        boolean zD = VpLiveRecomposeTracker.a.d();
        VpRefreshPlan vpRefreshPlanE = pqo.e(frame, zD);
        return nqo.a.a(zD, v(), vpRefreshPlanE != null ? vpRefreshPlanE.getMode() : null);
    }

    @Override // com.oplus.aiunit.vision.n4n
    public boolean E() {
        return this.binding.getPreviewSession().E();
    }

    @Override // com.oplus.aiunit.vision.n4n
    public void F() {
        this.binding.getPreviewSession().F();
    }

    public void G(@NotNull TemplatePreviewFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        this.binding.getPreviewSession().n0(frame);
    }

    public final void H(@NotNull TemplatePreviewFrame frame) {
        VpBindMode mode;
        Intrinsics.checkNotNullParameter(frame, "frame");
        boolean zD = VpLiveRecomposeTracker.a.d();
        VpRefreshPlan vpRefreshPlanE = pqo.e(frame, zD);
        nqo nqoVar = nqo.a;
        boolean zV = v();
        if (vpRefreshPlanE == null || (mode = vpRefreshPlanE.getMode()) == null) {
            mode = VpBindMode.LIVE_MASK;
        }
        VpBindMode vpBindModeA = nqoVar.a(zD, zV, mode);
        boolean zC = this.binding.getTrackSwitcher().c(frame, true, vpBindModeA);
        if (dzm.a(frame)) {
            if (zC || y() || !f()) {
                this.binding.getPreviewSession().I0(frame, vpBindModeA);
            } else {
                G(frame);
            }
            n4n.d(this, true, false, 2, null);
        }
    }

    @Override // com.oplus.aiunit.vision.n4n
    public void I(@NotNull TemplatePreviewFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        this.binding.getPreviewSession().I(frame);
    }

    @Override // com.oplus.aiunit.vision.n4n
    public boolean R() {
        return this.videoTrack.L();
    }

    @Override // com.oplus.aiunit.vision.n4n
    public void T(@NotNull TemplatePreviewFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        this.binding.getTrackSwitcher().c(frame, this.binding.w() == this.binding.k(), VpBindMode.BAKED_PATH);
        this.binding.getPreviewSession().T(frame);
    }

    @Override // com.oplus.aiunit.vision.n4n
    public void U(@NotNull TemplatePreviewFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        if (dzm.a(frame)) {
            this.binding.getPreviewSession().U(frame);
        }
    }

    @Override // com.oplus.aiunit.vision.n4n
    @Nullable
    public Object a(long j, @NotNull Continuation<? super Boolean> continuation) {
        return this.binding.getPreviewSession().X0(j, continuation);
    }

    @Override // com.oplus.aiunit.vision.n4n
    public void b() {
        this.binding.getPreviewSession().b();
    }

    @Override // com.oplus.aiunit.vision.n4n
    public void c() {
        this.binding.getPreviewSession().J0(true);
    }

    @Override // com.oplus.aiunit.vision.e4n
    @Nullable
    public TemplatePackExportSnapshot e() {
        return this.videoTrack.s(f());
    }

    @Override // com.oplus.aiunit.vision.n4n
    public boolean f() {
        return this.binding.getPreviewSession().K0();
    }

    @Override // com.oplus.aiunit.vision.n4n
    public void g() {
        this.binding.getPreviewSession().c();
        this.binding.getPreviewSession().play();
    }

    @Override // com.oplus.aiunit.vision.n4n
    public void h(@NotNull p4n host, int position, @NotNull TemplatePreviewFrame frame) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(frame, "frame");
        if (position == host.getSelectedPageInternal() && dzm.a(frame)) {
            H(frame);
        }
    }

    @Override // com.oplus.aiunit.vision.n4n
    public void i(@NotNull TemplatePreviewFrame frame, boolean shouldPlay, @Nullable Proto.DeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        this.binding.n(deviceInfo);
        this.binding.e(deviceInfo);
        n4n.t(this, frame, shouldPlay, null, 4, null);
    }

    @Override // com.oplus.aiunit.vision.n4n
    public void j(@NotNull p4n host, int position, @NotNull TemplatePreviewFrame frame, @NotNull VpRefreshPlan plan, @NotNull String reason, @NotNull VpPreviewRefreshCallbacks callbacks) {
        TemplateImageItem templateImageItem;
        TemplateImageItem templateImageItem2;
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(plan, "plan");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        boolean z = position == host.getSelectedPageInternal();
        if (z) {
            l(true, true);
            if (!x(frame, plan.getMode())) {
                callbacks.b().invoke(Integer.valueOf(position), plan);
                m(frame, true, plan.getMode());
                return;
            }
        }
        if (Intrinsics.areEqual(reason, "videoSave") && z) {
            callbacks.b().invoke(Integer.valueOf(position), plan);
            w(frame, plan);
            for (TemplatePreviewViewHolder templatePreviewViewHolder : host.e()) {
                templatePreviewViewHolder.l0().l(templatePreviewViewHolder.getBindingAdapterPosition() == host.getSelectedPageInternal(), true);
            }
            return;
        }
        if (plan.getMode() == VpBindMode.LIVE_MASK) {
            if (!z) {
                callbacks.a().invoke(Integer.valueOf(position), frame, plan);
            } else if (R()) {
                callbacks.b().invoke(Integer.valueOf(position), plan);
                s(frame, host.getDeviceInfo(), plan.getMode());
            } else if (!f()) {
                callbacks.b().invoke(Integer.valueOf(position), plan);
                m(frame, true, plan.getMode());
            } else if (q(frame, plan.getMaskRevisionChanged(), plan.getPathRevisionChanged(), plan.getMode())) {
                hnp.a(this.logTag, "vp_preview skip redundant liveMask recompose pos=" + position + " pageId=" + frame.getPageId() + " reason=" + reason);
                U(frame);
            } else {
                r(frame, plan.getMode());
            }
        } else if (!z) {
            callbacks.a().invoke(Integer.valueOf(position), frame, plan);
        } else if (R()) {
            callbacks.b().invoke(Integer.valueOf(position), plan);
            s(frame, host.getDeviceInfo(), plan.getMode());
        } else if (f()) {
            VpBindMode mode = plan.getMode();
            VpBindMode vpBindMode = VpBindMode.BAKED_PATH;
            if (mode == vpBindMode && v() && (templateImageItem2 = (TemplateImageItem) CollectionsKt.firstOrNull((List) frame.e())) != null && templateImageItem2.isVideoSlot()) {
                hnp.a(this.logTag, "vp_preview keep live video track overlay pos=" + position + " pageId=" + frame.getPageId() + " reason=" + reason);
                U(frame);
            } else if (plan.getMode() != vpBindMode || !Intrinsics.areEqual(reason, "trackRefresh") || plan.getMaskRevisionChanged() || plan.getPathRevisionChanged() || (templateImageItem = (TemplateImageItem) CollectionsKt.firstOrNull((List) frame.e())) == null || !templateImageItem.isVideoSlot()) {
                B(frame, plan.getMode(), reason);
            } else {
                hnp.a(this.logTag, "vp_preview skip redundant BAKED refresh pos=" + position + " pageId=" + frame.getPageId());
            }
        } else {
            callbacks.b().invoke(Integer.valueOf(position), plan);
            m(frame, true, plan.getMode());
        }
        for (TemplatePreviewViewHolder templatePreviewViewHolder2 : host.e()) {
            n4n.d(templatePreviewViewHolder2.l0(), templatePreviewViewHolder2.getBindingAdapterPosition() == host.getSelectedPageInternal(), false, 2, null);
        }
    }

    @Override // com.oplus.aiunit.vision.n4n
    public void k(@NotNull TemplatePreviewFrame frame, boolean videoSave) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        VpBindMode vpBindModeD = D(frame);
        boolean z = this.binding.w() == this.binding.k();
        if (videoSave || y() || R()) {
            s(frame, this.binding.getBoundDeviceInfo(), vpBindModeD);
        } else {
            m(frame, z, vpBindModeD);
        }
    }

    @Override // com.oplus.aiunit.vision.n4n
    public void l(boolean isSelected, boolean suppressResumeCompose) {
        this.binding.getPreviewSession().W(isSelected, suppressResumeCompose);
    }

    @Override // com.oplus.aiunit.vision.n4n
    public void m(@NotNull TemplatePreviewFrame frame, boolean shouldPlay, @NotNull VpBindMode trackMode) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(trackMode, "trackMode");
        this.binding.getTrackSwitcher().c(frame, shouldPlay, trackMode);
        this.binding.getPreviewSession().m(frame, shouldPlay, trackMode);
    }

    @Override // com.oplus.aiunit.vision.n4n
    public boolean n() {
        return this.binding.getPreviewSession().n();
    }

    @Override // com.oplus.aiunit.vision.n4n
    public void o() {
        this.binding.getPreviewSession().D0();
    }

    @Override // com.oplus.aiunit.vision.n4n
    public void p() {
        this.binding.getPreviewSession().pause();
    }

    @Override // com.oplus.aiunit.vision.n4n
    public boolean q(@NotNull TemplatePreviewFrame frame, boolean maskChanged, boolean pathChanged, @NotNull VpBindMode mode) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(mode, "mode");
        return false;
    }

    @Override // com.oplus.aiunit.vision.n4n
    public void r(@NotNull TemplatePreviewFrame frame, @NotNull VpBindMode mode) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.binding.getTrackSwitcher().c(frame, this.binding.w() == this.binding.k(), mode);
        this.binding.getPreviewSession().r(frame, mode);
    }

    @Override // com.oplus.aiunit.vision.n4n
    public void s(@NotNull TemplatePreviewFrame frame, @Nullable Proto.DeviceInfo deviceInfo, @NotNull VpBindMode trackMode) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(trackMode, "trackMode");
        this.binding.n(deviceInfo);
        this.binding.e(deviceInfo);
        this.binding.getTrackSwitcher().c(frame, this.binding.w() == this.binding.k(), trackMode);
        this.binding.getPreviewSession().I0(frame, trackMode);
    }

    @Override // com.oplus.aiunit.vision.n4n
    public void u(@NotNull TemplatePreviewFrame frame, boolean isSelected, @Nullable Proto.DeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        if (isSelected && dzm.a(frame)) {
            if (R()) {
                s(frame, deviceInfo, D(frame));
            } else {
                G(frame);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.n4n
    public boolean v() {
        return this.binding.getPreviewSession().v();
    }

    public final void w(TemplatePreviewFrame frame, VpRefreshPlan plan) {
        boolean zC = this.binding.getTrackSwitcher().c(frame, this.binding.w() == this.binding.k(), plan.getMode());
        String strU0 = this.binding.getPreviewSession().U0(frame);
        if (strU0 != null) {
            hnp.a(this.logTag, "vp_preview presentationIntent=ColdStart page=" + frame.getPageId() + " mode=" + plan.getMode() + " flipped=" + zC + " reason=" + strU0);
            hnp.a(this.logTag, "fact vp_preview videoSave recreate page=" + frame.getPageId() + " mode=" + plan.getMode() + " flipped=" + zC + " reason=" + strU0 + " (≠pixels)");
            this.binding.getPreviewSession().I0(frame, plan.getMode());
            return;
        }
        hnp.a(this.logTag, "vp_preview presentationIntent=WarmInPlace page=" + frame.getPageId() + " mode=" + plan.getMode() + " flipped=" + zC);
        if (!this.binding.getPreviewSession().o0(frame)) {
            hnp.b(this.logTag, "fact vp_preview videoSave WarmInPlace failed page=" + frame.getPageId() + " (no ColdStart bypass)");
            return;
        }
        hnp.a(this.logTag, "fact vp_preview videoSave WarmInPlace page=" + frame.getPageId() + " mode=" + plan.getMode());
    }

    public final boolean x(@NotNull TemplatePreviewFrame frame, @NotNull VpBindMode trackMode) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(trackMode, "trackMode");
        if (!dzm.a(frame)) {
            return true;
        }
        this.binding.getTrackSwitcher().c(frame, true, trackMode);
        return this.videoTrack.R();
    }

    public final boolean y() {
        return this.videoTrack.Z();
    }

    public void z(@NotNull TemplatePreviewFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        this.videoTrack.S();
    }
}
