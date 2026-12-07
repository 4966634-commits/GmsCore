package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.preview.session.VpBindMode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\t\n\u0002\b\u001a\b\u0001\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u001b\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ?\u0010'\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J'\u0010)\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b)\u0010*J/\u0010/\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u00072\u0006\u0010,\u001a\u00020\u00072\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b/\u00100J)\u00102\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b2\u0010\u001cJ'\u00104\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u00072\u0006\u00103\u001a\u00020-H\u0016¢\u0006\u0004\b4\u00105J\u001f\u00106\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b6\u00107J)\u00108\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u00103\u001a\u00020-H\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b<\u0010;J\u001f\u0010>\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010=\u001a\u00020\u0007H\u0016¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\u0007H\u0016¢\u0006\u0004\b@\u0010AJ\u0018\u0010D\u001a\u00020\u00072\u0006\u0010C\u001a\u00020BH\u0096@¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020\u0007H\u0016¢\u0006\u0004\bF\u0010AJ\u000f\u0010G\u001a\u00020\u0007H\u0016¢\u0006\u0004\bG\u0010AJ\u000f\u0010H\u001a\u00020\u0007H\u0016¢\u0006\u0004\bH\u0010AJ\u000f\u0010I\u001a\u00020\u0007H\u0016¢\u0006\u0004\bI\u0010AJ\u001f\u0010K\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010J\u001a\u00020\u0007H\u0016¢\u0006\u0004\bK\u0010LJ\u0017\u0010M\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\bM\u0010;J\u000f\u0010N\u001a\u00020\u0012H\u0016¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020\u0012H\u0016¢\u0006\u0004\bP\u0010OJ\u000f\u0010Q\u001a\u00020\u0012H\u0016¢\u0006\u0004\bQ\u0010OJ\u000f\u0010R\u001a\u00020\u0012H\u0016¢\u0006\u0004\bR\u0010OJ\u000f\u0010S\u001a\u00020\u0012H\u0016¢\u0006\u0004\bS\u0010OJ\u000f\u0010T\u001a\u00020\u0012H\u0016¢\u0006\u0004\bT\u0010OJ\u000f\u0010U\u001a\u00020\u0012H\u0016¢\u0006\u0004\bU\u0010OR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010VR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010WR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010XR\u0018\u0010[\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010Z¨\u0006\\"}, d2 = {"Lcom/oplus/aiunit/vision/m4n;", "Lcom/oplus/aiunit/vision/n4n;", "Lcom/oplus/aiunit/vision/q4n;", "staticTrack", "Lcom/oplus/aiunit/vision/s4n;", "videoTrack", "Lkotlin/Function0;", "", "boundRequiresLibVideo", "<init>", "(Lcom/oplus/aiunit/vision/q4n;Lcom/oplus/aiunit/vision/s4n;Lkotlin/jvm/functions/Function0;)V", "Lcom/oplus/aiunit/vision/azm;", TypedValues.AttributesType.S_FRAME, "z", "(Lcom/oplus/aiunit/vision/azm;)Lcom/oplus/aiunit/vision/n4n;", "e", "()Lcom/oplus/aiunit/vision/n4n;", "isVideo", "", "w", "(ZLcom/oplus/aiunit/vision/azm;)V", "Lcom/oplus/aiunit/vision/e4n;", "x", "()Lcom/oplus/aiunit/vision/e4n;", "isSelected", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "u", "(Lcom/oplus/aiunit/vision/azm;ZLcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)V", "Lcom/oplus/aiunit/vision/p4n;", "host", "", "position", "Lcom/oplus/aiunit/vision/oqo;", "plan", "", "reason", "Lcom/oplus/aiunit/vision/mqo;", "callbacks", "j", "(Lcom/oplus/aiunit/vision/p4n;ILcom/oplus/aiunit/vision/azm;Lcom/oplus/aiunit/vision/oqo;Ljava/lang/String;Lcom/oplus/aiunit/vision/mqo;)V", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/p4n;ILcom/oplus/aiunit/vision/azm;)V", "maskChanged", "pathChanged", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;", "mode", "q", "(Lcom/oplus/aiunit/vision/azm;ZZLcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;)Z", "shouldPlay", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "trackMode", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/oplus/aiunit/vision/azm;ZLcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;)V", "r", "(Lcom/oplus/aiunit/vision/azm;Lcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;)V", CmcdData.STREAMING_FORMAT_SS, "(Lcom/oplus/aiunit/vision/azm;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;Lcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;)V", ExifInterface.GPS_DIRECTION_TRUE, "(Lcom/oplus/aiunit/vision/azm;)V", "I", "suppressResumeCompose", CmcdData.STREAM_TYPE_LIVE, "(ZZ)V", "f", "()Z", "", "timeoutMs", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "R", ExifInterface.LONGITUDE_EAST, "n", "v", "videoSave", "k", "(Lcom/oplus/aiunit/vision/azm;Z)V", "U", "o", "()V", "b", "c", TtmlNode.TAG_P, "g", UserInfo.SEX_FEMALE, "y", "Lcom/oplus/aiunit/vision/q4n;", "Lcom/oplus/aiunit/vision/s4n;", "Lkotlin/jvm/functions/Function0;", "d", "Ljava/lang/Boolean;", "lastResolvedIsVideo", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class m4n implements n4n {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final q4n staticTrack;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final s4n videoTrack;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function0<Boolean> boundRequiresLibVideo;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public Boolean lastResolvedIsVideo;

    public m4n(@NotNull q4n staticTrack, @NotNull s4n videoTrack, @NotNull Function0<Boolean> boundRequiresLibVideo) {
        Intrinsics.checkNotNullParameter(staticTrack, "staticTrack");
        Intrinsics.checkNotNullParameter(videoTrack, "videoTrack");
        Intrinsics.checkNotNullParameter(boundRequiresLibVideo, "boundRequiresLibVideo");
        this.staticTrack = staticTrack;
        this.videoTrack = videoTrack;
        this.boundRequiresLibVideo = boundRequiresLibVideo;
    }

    @Override // com.oplus.aiunit.vision.n4n
    public boolean E() {
        return e().E();
    }

    @Override // com.oplus.aiunit.vision.n4n
    public void F() {
        e().F();
    }

    @Override // com.oplus.aiunit.vision.n4n
    public void I(@NotNull TemplatePreviewFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        z(frame).I(frame);
    }

    @Override // com.oplus.aiunit.vision.n4n
    public boolean R() {
        return e().R();
    }

    @Override // com.oplus.aiunit.vision.n4n
    public void T(@NotNull TemplatePreviewFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        z(frame).T(frame);
    }

    @Override // com.oplus.aiunit.vision.n4n
    public void U(@NotNull TemplatePreviewFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        e().U(frame);
    }

    @Override // com.oplus.aiunit.vision.n4n
    @Nullable
    public Object a(long j, @NotNull Continuation<? super Boolean> continuation) {
        return e().a(j, continuation);
    }

    @Override // com.oplus.aiunit.vision.n4n
    public void b() {
        e().b();
    }

    @Override // com.oplus.aiunit.vision.n4n
    public void c() {
        e().c();
    }

    public final n4n e() {
        return this.boundRequiresLibVideo.invoke().booleanValue() ? this.videoTrack : this.staticTrack;
    }

    @Override // com.oplus.aiunit.vision.n4n
    public boolean f() {
        return e().f();
    }

    @Override // com.oplus.aiunit.vision.n4n
    public void g() {
        e().g();
    }

    @Override // com.oplus.aiunit.vision.n4n
    public void h(@NotNull p4n host, int position, @NotNull TemplatePreviewFrame frame) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(frame, "frame");
        z(frame).h(host, position, frame);
    }

    @Override // com.oplus.aiunit.vision.n4n
    public void i(@NotNull TemplatePreviewFrame frame, boolean shouldPlay, @Nullable Proto.DeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        z(frame).i(frame, shouldPlay, deviceInfo);
    }

    @Override // com.oplus.aiunit.vision.n4n
    public void j(@NotNull p4n host, int position, @NotNull TemplatePreviewFrame frame, @NotNull VpRefreshPlan plan, @NotNull String reason, @NotNull VpPreviewRefreshCallbacks callbacks) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(plan, "plan");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        z(frame).j(host, position, frame, plan, reason, callbacks);
    }

    @Override // com.oplus.aiunit.vision.n4n
    public void k(@NotNull TemplatePreviewFrame frame, boolean videoSave) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        z(frame).k(frame, videoSave);
    }

    @Override // com.oplus.aiunit.vision.n4n
    public void l(boolean isSelected, boolean suppressResumeCompose) {
        e().l(isSelected, suppressResumeCompose);
    }

    @Override // com.oplus.aiunit.vision.n4n
    public void m(@NotNull TemplatePreviewFrame frame, boolean shouldPlay, @NotNull VpBindMode trackMode) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(trackMode, "trackMode");
        z(frame).m(frame, shouldPlay, trackMode);
    }

    @Override // com.oplus.aiunit.vision.n4n
    public boolean n() {
        return e().n();
    }

    @Override // com.oplus.aiunit.vision.n4n
    public void o() {
        e().o();
    }

    @Override // com.oplus.aiunit.vision.n4n
    public void p() {
        e().p();
    }

    @Override // com.oplus.aiunit.vision.n4n
    public boolean q(@NotNull TemplatePreviewFrame frame, boolean maskChanged, boolean pathChanged, @NotNull VpBindMode mode) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(mode, "mode");
        return z(frame).q(frame, maskChanged, pathChanged, mode);
    }

    @Override // com.oplus.aiunit.vision.n4n
    public void r(@NotNull TemplatePreviewFrame frame, @NotNull VpBindMode mode) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(mode, "mode");
        z(frame).r(frame, mode);
    }

    @Override // com.oplus.aiunit.vision.n4n
    public void s(@NotNull TemplatePreviewFrame frame, @Nullable Proto.DeviceInfo deviceInfo, @NotNull VpBindMode trackMode) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(trackMode, "trackMode");
        z(frame).s(frame, deviceInfo, trackMode);
    }

    @Override // com.oplus.aiunit.vision.n4n
    public void u(@NotNull TemplatePreviewFrame frame, boolean isSelected, @Nullable Proto.DeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        z(frame).u(frame, isSelected, deviceInfo);
    }

    @Override // com.oplus.aiunit.vision.n4n
    public boolean v() {
        return e().v();
    }

    public final void w(boolean isVideo, TemplatePreviewFrame frame) {
        Boolean bool = this.lastResolvedIsVideo;
        if (bool != null && !Intrinsics.areEqual(bool, Boolean.valueOf(isVideo))) {
            if (bool.booleanValue()) {
                this.videoTrack.A();
            } else {
                this.staticTrack.w();
            }
            if (isVideo) {
                this.videoTrack.z(frame);
            } else {
                this.staticTrack.e(frame);
            }
        }
        this.lastResolvedIsVideo = Boolean.valueOf(isVideo);
    }

    @Nullable
    public final e4n x() {
        if (this.boundRequiresLibVideo.invoke().booleanValue()) {
            return this.videoTrack;
        }
        return null;
    }

    public void y() {
        this.staticTrack.y();
        this.videoTrack.C();
    }

    public final n4n z(TemplatePreviewFrame frame) {
        boolean zA = dzm.a(frame);
        w(zA, frame);
        return zA ? this.videoTrack : this.staticTrack;
    }
}
