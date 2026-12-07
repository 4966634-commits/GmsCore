package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.preview.session.VpBindMode;
import com.heytap.health.watchface.business.creation.category.template.preview.vp.TemplatePreviewViewHolder;
import com.heytap.health.watchface.business.creation.category.template.preview.vp.p003static.TemplateVpStaticTrackHolder;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\t\n\u0002\b\u0018\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ)\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J?\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ/\u0010$\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010 \u001a\u00020\f2\u0006\u0010!\u001a\u00020\f2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%J)\u0010'\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010&\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b'\u0010\u0012J'\u0010)\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010&\u001a\u00020\f2\u0006\u0010(\u001a\u00020\"H\u0016¢\u0006\u0004\b)\u0010*J'\u0010+\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b+\u0010,J\u001f\u0010-\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b-\u0010.J)\u0010/\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010(\u001a\u00020\"H\u0016¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b3\u00102J\u0017\u00104\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b4\u00102J\u001f\u00106\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u00105\u001a\u00020\fH\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\fH\u0016¢\u0006\u0004\b8\u00109J\u0018\u0010<\u001a\u00020\f2\u0006\u0010;\u001a\u00020:H\u0096@¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\fH\u0016¢\u0006\u0004\b>\u00109J\u000f\u0010?\u001a\u00020\fH\u0016¢\u0006\u0004\b?\u00109J\u000f\u0010@\u001a\u00020\fH\u0016¢\u0006\u0004\b@\u00109J\u000f\u0010A\u001a\u00020\fH\u0016¢\u0006\u0004\bA\u00109J\u001f\u0010C\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010B\u001a\u00020\fH\u0016¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\u0010H\u0016¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\u0010H\u0016¢\u0006\u0004\bG\u0010FJ\u000f\u0010H\u001a\u00020\u0010H\u0016¢\u0006\u0004\bH\u0010FJ\u000f\u0010I\u001a\u00020\u0010H\u0016¢\u0006\u0004\bI\u0010FJ\u000f\u0010J\u001a\u00020\u0010H\u0016¢\u0006\u0004\bJ\u0010FJ\u000f\u0010K\u001a\u00020\u0010H\u0016¢\u0006\u0004\bK\u0010FJ\u000f\u0010L\u001a\u00020\u0010H\u0016¢\u0006\u0004\bL\u0010FJ\u000f\u0010M\u001a\u00020\u0010H\u0016¢\u0006\u0004\bM\u0010FJ\u0017\u0010N\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bN\u00102R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010OR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010PR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010Q¨\u0006R"}, d2 = {"Lcom/oplus/aiunit/vision/q4n;", "Lcom/oplus/aiunit/vision/n4n;", "Lcom/oplus/aiunit/vision/k4n;", "binding", "Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/static/TemplateVpStaticTrackHolder;", "staticTrack", "", "logTag", "<init>", "(Lcom/oplus/aiunit/vision/k4n;Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/static/TemplateVpStaticTrackHolder;Ljava/lang/String;)V", "Lcom/oplus/aiunit/vision/azm;", TypedValues.AttributesType.S_FRAME, "", "isSelected", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "", "u", "(Lcom/oplus/aiunit/vision/azm;ZLcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)V", "Lcom/oplus/aiunit/vision/p4n;", "host", "", "position", "Lcom/oplus/aiunit/vision/oqo;", "plan", "reason", "Lcom/oplus/aiunit/vision/mqo;", "callbacks", "j", "(Lcom/oplus/aiunit/vision/p4n;ILcom/oplus/aiunit/vision/azm;Lcom/oplus/aiunit/vision/oqo;Ljava/lang/String;Lcom/oplus/aiunit/vision/mqo;)V", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/p4n;ILcom/oplus/aiunit/vision/azm;)V", "maskChanged", "pathChanged", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;", "mode", "q", "(Lcom/oplus/aiunit/vision/azm;ZZLcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;)Z", "shouldPlay", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "trackMode", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/oplus/aiunit/vision/azm;ZLcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;)V", "x", "(Lcom/oplus/aiunit/vision/azm;Lcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;Ljava/lang/String;)V", "r", "(Lcom/oplus/aiunit/vision/azm;Lcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;)V", CmcdData.STREAMING_FORMAT_SS, "(Lcom/oplus/aiunit/vision/azm;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;Lcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;)V", "z", "(Lcom/oplus/aiunit/vision/azm;)V", ExifInterface.GPS_DIRECTION_TRUE, "I", "suppressResumeCompose", CmcdData.STREAM_TYPE_LIVE, "(ZZ)V", "f", "()Z", "", "timeoutMs", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "R", ExifInterface.LONGITUDE_EAST, "n", "v", "videoSave", "k", "(Lcom/oplus/aiunit/vision/azm;Z)V", "o", "()V", "b", "c", TtmlNode.TAG_P, "g", UserInfo.SEX_FEMALE, "y", "w", "e", "Lcom/oplus/aiunit/vision/k4n;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/static/TemplateVpStaticTrackHolder;", "Ljava/lang/String;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateVpStaticPreview.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateVpStaticPreview.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/vp/static/TemplateVpStaticPreview\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,225:1\n1869#2,2:226\n*S KotlinDebug\n*F\n+ 1 TemplateVpStaticPreview.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/vp/static/TemplateVpStaticPreview\n*L\n53#1:226,2\n*E\n"})
/* loaded from: classes2.dex */
public final class q4n implements n4n {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final k4n binding;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final TemplateVpStaticTrackHolder staticTrack;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String logTag;

    public q4n(@NotNull k4n binding, @NotNull TemplateVpStaticTrackHolder staticTrack, @NotNull String logTag) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(staticTrack, "staticTrack");
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        this.binding = binding;
        this.staticTrack = staticTrack;
        this.logTag = logTag;
    }

    @Override // com.oplus.aiunit.vision.n4n
    public boolean E() {
        return this.binding.getPreviewSession().E();
    }

    @Override // com.oplus.aiunit.vision.n4n
    public void F() {
        this.binding.getPreviewSession().F();
    }

    @Override // com.oplus.aiunit.vision.n4n
    public void I(@NotNull TemplatePreviewFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
    }

    @Override // com.oplus.aiunit.vision.n4n
    public boolean R() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.n4n
    public void T(@NotNull TemplatePreviewFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        this.binding.getTrackSwitcher().c(frame, this.binding.w() == this.binding.k(), VpBindMode.BAKED_PATH);
        this.staticTrack.e(frame);
    }

    @Override // com.oplus.aiunit.vision.n4n
    public void U(@NotNull TemplatePreviewFrame templatePreviewFrame) {
        super.U(templatePreviewFrame);
    }

    @Override // com.oplus.aiunit.vision.n4n
    @Nullable
    public Object a(long j, @NotNull Continuation<? super Boolean> continuation) {
        return Boxing.boxBoolean(f());
    }

    @Override // com.oplus.aiunit.vision.n4n
    public void b() {
        this.binding.getPreviewSession().b();
    }

    @Override // com.oplus.aiunit.vision.n4n
    public void c() {
        this.binding.getPreviewSession().J0(true);
    }

    public void e(@NotNull TemplatePreviewFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        n4n.t(this, frame, this.binding.w() == this.binding.k(), null, 4, null);
    }

    @Override // com.oplus.aiunit.vision.n4n
    public boolean f() {
        return this.staticTrack.getStaticComposeReady();
    }

    @Override // com.oplus.aiunit.vision.n4n
    public void g() {
        this.binding.getPreviewSession().c();
    }

    @Override // com.oplus.aiunit.vision.n4n
    public void h(@NotNull p4n host, int position, @NotNull TemplatePreviewFrame frame) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(frame, "frame");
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
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(plan, "plan");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        if (position != host.getSelectedPageInternal()) {
            callbacks.a().invoke(Integer.valueOf(position), frame, plan);
        } else if (f()) {
            x(frame, VpBindMode.BAKED_PATH, reason);
        } else {
            callbacks.b().invoke(Integer.valueOf(position), plan);
            m(frame, true, plan.getMode());
        }
        for (TemplatePreviewViewHolder templatePreviewViewHolder : host.e()) {
            n4n.d(templatePreviewViewHolder.l0(), templatePreviewViewHolder.getBindingAdapterPosition() == host.getSelectedPageInternal(), false, 2, null);
        }
    }

    @Override // com.oplus.aiunit.vision.n4n
    public void k(@NotNull TemplatePreviewFrame frame, boolean videoSave) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        m(frame, this.binding.w() == this.binding.k(), VpBindMode.BAKED_PATH);
    }

    @Override // com.oplus.aiunit.vision.n4n
    public void l(boolean isSelected, boolean suppressResumeCompose) {
    }

    @Override // com.oplus.aiunit.vision.n4n
    public void m(@NotNull TemplatePreviewFrame frame, boolean shouldPlay, @NotNull VpBindMode trackMode) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(trackMode, "trackMode");
        this.binding.getTrackSwitcher().c(frame, shouldPlay, VpBindMode.BAKED_PATH);
        this.binding.getPreviewSession().b();
        this.binding.getPreviewSession().J0(true);
        this.staticTrack.e(frame);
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
        this.binding.getTrackSwitcher().c(frame, this.binding.w() == this.binding.k(), VpBindMode.BAKED_PATH);
        this.staticTrack.e(frame);
    }

    @Override // com.oplus.aiunit.vision.n4n
    public void s(@NotNull TemplatePreviewFrame frame, @Nullable Proto.DeviceInfo deviceInfo, @NotNull VpBindMode trackMode) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(trackMode, "trackMode");
        this.binding.n(deviceInfo);
        this.binding.e(deviceInfo);
        m(frame, this.binding.w() == this.binding.k(), trackMode);
    }

    @Override // com.oplus.aiunit.vision.n4n
    public void u(@NotNull TemplatePreviewFrame frame, boolean isSelected, @Nullable Proto.DeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        if (isSelected) {
            z(frame);
        }
    }

    @Override // com.oplus.aiunit.vision.n4n
    public boolean v() {
        return this.binding.getPreviewSession().v();
    }

    public void w() {
        this.staticTrack.f();
    }

    public void x(@NotNull TemplatePreviewFrame frame, @NotNull VpBindMode mode, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.binding.getTrackSwitcher().c(frame, this.binding.w() == this.binding.k(), VpBindMode.BAKED_PATH);
        this.staticTrack.e(frame);
    }

    public void y() {
        this.staticTrack.i();
    }

    public void z(@NotNull TemplatePreviewFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        this.staticTrack.j(frame);
    }
}
