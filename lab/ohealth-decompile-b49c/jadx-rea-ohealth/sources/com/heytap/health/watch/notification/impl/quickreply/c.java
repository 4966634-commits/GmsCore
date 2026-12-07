package com.heytap.health.watch.notification.impl.quickreply;

import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.ntf.proto.QuickReplyItemProto;
import com.heytap.health.ntf.proto.QuickReplyListProto;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jp4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u000b2\u00020\u0001:\u0002\r\u000bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/heytap/health/watch/notification/impl/quickreply/c;", "", "Lcom/heytap/health/watch/notification/impl/quickreply/QuickReplyRepository;", "repository", "<init>", "(Lcom/heytap/health/watch/notification/impl/quickreply/QuickReplyRepository;)V", "", "deviceMac", "Lcom/heytap/health/watch/notification/impl/quickreply/c$b;", "callback", "", "b", "(Ljava/lang/String;Lcom/heytap/health/watch/notification/impl/quickreply/c$b;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/watch/notification/impl/quickreply/QuickReplyRepository;", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final QuickReplyRepository repository;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/heytap/health/watch/notification/impl/quickreply/c$b;", "", "", "onSyncSuccess", "()V", "", NotificationCompat.CATEGORY_MESSAGE, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)V", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void a(@Nullable String msg);

        void onSyncSuccess();
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/heytap/health/watch/notification/impl/quickreply/c$c", "Lcom/oplus/aiunit/vision/jp4$b;", "", "success", "", "code", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ZI)V", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watch.notification.impl.quickreply.c$c, reason: collision with other inner class name */
    public static final class C0416c implements jp4.b {
        public C0416c(b bVar) {
        }

        @Override // com.oplus.aiunit.vision.jp4.b
        public void a(boolean success, int code) {
            if (!success) {
                f2b.v("NTF_QRSyncManager", "syncToWatch: failed, code=" + code);
                return;
            }
            f2b.c("NTF_QRSyncManager", "syncToWatch: success, code=" + code);
            c.this.repository.o();
        }
    }

    public c(@NotNull QuickReplyRepository repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.repository = repository;
    }

    public static /* synthetic */ void c(c cVar, String str, b bVar, int i, Object obj) {
        if ((i & 2) != 0) {
            bVar = null;
        }
        cVar.b(str, bVar);
    }

    public final void b(@NotNull String deviceMac, @Nullable b callback) {
        Intrinsics.checkNotNullParameter(deviceMac, "deviceMac");
        if (!this.repository.k()) {
            f2b.c("NTF_QRSyncManager", "syncToWatch: no changes, skip");
            if (callback != null) {
                callback.onSyncSuccess();
                return;
            }
            return;
        }
        if (!lo4.managerApi.isConnected(deviceMac)) {
            f2b.c("NTF_QRSyncManager", "syncToWatch: device disconnect, skip");
            if (callback != null) {
                callback.a("device not connected");
                return;
            }
            return;
        }
        List<QuickReplyItem> listC = this.repository.c();
        long jF = this.repository.f();
        QuickReplyListProto.Builder builderNewBuilder = QuickReplyListProto.newBuilder();
        builderNewBuilder.setVersion(jF);
        for (QuickReplyItem quickReplyItem : listC) {
            QuickReplyItemProto.Builder type = QuickReplyItemProto.newBuilder().setType(quickReplyItem.getType());
            if (quickReplyItem.getType() == 0) {
                type.setTermId(quickReplyItem.getTermId());
            } else {
                type.setContent(quickReplyItem.getContent());
            }
            builderNewBuilder.addItems(type.build());
        }
        MessageEvent messageEvent = new MessageEvent(2, 218, builderNewBuilder.build().toByteArray());
        f2b.c("NTF_QRSyncManager", "syncToWatch: sending " + listC.size() + " items, version=" + jF);
        try {
            lo4.devicePrimary.messageApi.g(deviceMac, messageEvent, new C0416c(callback));
        } catch (Exception e) {
            f2b.g("NTF_QRSyncManager", "syncToWatch: exception " + e.getMessage());
        }
    }
}
