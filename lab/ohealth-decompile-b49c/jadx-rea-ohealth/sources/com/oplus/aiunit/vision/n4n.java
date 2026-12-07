package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.preview.session.VpBindMode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\t\n\u0002\b\u0013\b`\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\t\u0010\nJ?\u0010\u0015\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0017\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0017\u0010\u0018J/\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bH&¢\u0006\u0004\b\u001d\u0010\u001eJ)\u0010 \u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b \u0010\nJ)\u0010\"\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u00042\b\b\u0002\u0010!\u001a\u00020\u001bH&¢\u0006\u0004\b\"\u0010#J\u001f\u0010$\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001bH&¢\u0006\u0004\b$\u0010%J+\u0010&\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010!\u001a\u00020\u001bH&¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b*\u0010)J!\u0010,\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010+\u001a\u00020\u0004H&¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0004H&¢\u0006\u0004\b.\u0010/J\u0018\u00102\u001a\u00020\u00042\u0006\u00101\u001a\u000200H¦@¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0004H&¢\u0006\u0004\b4\u0010/J\u000f\u00105\u001a\u00020\u0004H&¢\u0006\u0004\b5\u0010/J\u000f\u00106\u001a\u00020\u0004H&¢\u0006\u0004\b6\u0010/J\u000f\u00107\u001a\u00020\u0004H&¢\u0006\u0004\b7\u0010/J\u001f\u00109\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u00108\u001a\u00020\u0004H&¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b;\u0010)J\u000f\u0010<\u001a\u00020\bH&¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\bH&¢\u0006\u0004\b>\u0010=J\u000f\u0010?\u001a\u00020\bH&¢\u0006\u0004\b?\u0010=J\u000f\u0010@\u001a\u00020\bH&¢\u0006\u0004\b@\u0010=J\u000f\u0010A\u001a\u00020\bH&¢\u0006\u0004\bA\u0010=J\u000f\u0010B\u001a\u00020\bH&¢\u0006\u0004\bB\u0010=¨\u0006CÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/n4n;", "", "Lcom/oplus/aiunit/vision/azm;", TypedValues.AttributesType.S_FRAME, "", "isSelected", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "", "u", "(Lcom/oplus/aiunit/vision/azm;ZLcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)V", "Lcom/oplus/aiunit/vision/p4n;", "host", "", "position", "Lcom/oplus/aiunit/vision/oqo;", "plan", "", "reason", "Lcom/oplus/aiunit/vision/mqo;", "callbacks", "j", "(Lcom/oplus/aiunit/vision/p4n;ILcom/oplus/aiunit/vision/azm;Lcom/oplus/aiunit/vision/oqo;Ljava/lang/String;Lcom/oplus/aiunit/vision/mqo;)V", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/p4n;ILcom/oplus/aiunit/vision/azm;)V", "maskChanged", "pathChanged", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;", "mode", "q", "(Lcom/oplus/aiunit/vision/azm;ZZLcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;)Z", "shouldPlay", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "trackMode", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/oplus/aiunit/vision/azm;ZLcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;)V", "r", "(Lcom/oplus/aiunit/vision/azm;Lcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;)V", CmcdData.STREAMING_FORMAT_SS, "(Lcom/oplus/aiunit/vision/azm;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;Lcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;)V", ExifInterface.GPS_DIRECTION_TRUE, "(Lcom/oplus/aiunit/vision/azm;)V", "I", "suppressResumeCompose", CmcdData.STREAM_TYPE_LIVE, "(ZZ)V", "f", "()Z", "", "timeoutMs", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "R", ExifInterface.LONGITUDE_EAST, "n", "v", "videoSave", "k", "(Lcom/oplus/aiunit/vision/azm;Z)V", "U", "o", "()V", "b", "c", TtmlNode.TAG_P, "g", UserInfo.SEX_FEMALE, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public interface n4n {
    static /* synthetic */ void d(n4n n4nVar, boolean z, boolean z2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateActive");
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        n4nVar.l(z, z2);
    }

    static /* synthetic */ void t(n4n n4nVar, TemplatePreviewFrame templatePreviewFrame, boolean z, VpBindMode vpBindMode, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: bindPage");
        }
        if ((i & 4) != 0) {
            vpBindMode = VpBindMode.BAKED_PATH;
        }
        n4nVar.m(templatePreviewFrame, z, vpBindMode);
    }

    boolean E();

    void F();

    void I(@NotNull TemplatePreviewFrame frame);

    boolean R();

    void T(@NotNull TemplatePreviewFrame frame);

    default void U(@NotNull TemplatePreviewFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
    }

    @Nullable
    Object a(long j, @NotNull Continuation<? super Boolean> continuation);

    void b();

    void c();

    boolean f();

    void g();

    void h(@NotNull p4n host, int position, @NotNull TemplatePreviewFrame frame);

    void i(@NotNull TemplatePreviewFrame frame, boolean shouldPlay, @Nullable Proto.DeviceInfo deviceInfo);

    void j(@NotNull p4n host, int position, @NotNull TemplatePreviewFrame frame, @NotNull VpRefreshPlan plan, @NotNull String reason, @NotNull VpPreviewRefreshCallbacks callbacks);

    void k(@NotNull TemplatePreviewFrame frame, boolean videoSave);

    void l(boolean isSelected, boolean suppressResumeCompose);

    void m(@NotNull TemplatePreviewFrame frame, boolean shouldPlay, @NotNull VpBindMode trackMode);

    boolean n();

    void o();

    void p();

    boolean q(@NotNull TemplatePreviewFrame frame, boolean maskChanged, boolean pathChanged, @NotNull VpBindMode mode);

    void r(@NotNull TemplatePreviewFrame frame, @NotNull VpBindMode mode);

    void s(@NotNull TemplatePreviewFrame frame, @Nullable Proto.DeviceInfo deviceInfo, @NotNull VpBindMode trackMode);

    void u(@NotNull TemplatePreviewFrame frame, boolean isSelected, @Nullable Proto.DeviceInfo deviceInfo);

    boolean v();
}
