package com.heytap.health.watch.notification.impl.transceiver;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler;
import com.heytap.health.ntf.proto.SimpleNotificationProto;
import com.heytap.health.watch.commonnotification.BleNotificationNeedIcon;
import com.heytap.health.watch.commonnotification.CacheIcons;
import com.heytap.health.watch.notification.impl.module.NotificationModule;
import com.heytap.health.watch.notification.impl.transceiver.NotificationTransceiverManager;
import com.oplus.aiunit.vision.a1d;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hy9;
import com.oplus.aiunit.vision.lzc;
import com.oplus.aiunit.vision.p0d;
import com.oplus.aiunit.vision.tq5;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/ntf/TransceiverManager")
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/watch/notification/impl/transceiver/NotificationTransceiverManager;", "Lcom/heytap/health/devicemanager/client/impl/arouter/DMIMessageHandler;", "<init>", "()V", "Landroid/content/Context;", "context", "", "init", "(Landroid/content/Context;)V", "Lcom/oplus/aiunit/vision/tq5;", "role", "", "nodeId", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "messageEvent", "B3", "(Lcom/oplus/aiunit/vision/tq5;Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class NotificationTransceiverManager extends DMIMessageHandler {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final p0d j = new p0d();

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/heytap/health/watch/notification/impl/transceiver/NotificationTransceiverManager$a;", "", "<init>", "()V", "", "macAddress", "", "b", "(Ljava/lang/String;)V", "TAG", "Ljava/lang/String;", "Lcom/oplus/aiunit/vision/p0d;", "mTransceiverConverter", "Lcom/oplus/aiunit/vision/p0d;", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watch.notification.impl.transceiver.NotificationTransceiverManager$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final void c(String str) {
            NotificationTransceiverManager.j.f(str);
        }

        public final void b(@NotNull final String macAddress) {
            Intrinsics.checkNotNullParameter(macAddress, "macAddress");
            NotificationModule.a.n(new Runnable() { // from class: com.oplus.aiunit.vision.r0d
                @Override // java.lang.Runnable
                public final void run() {
                    NotificationTransceiverManager.Companion.c(macAddress);
                }
            });
        }

        public Companion() {
        }
    }

    public static final void k4(MessageEvent messageEvent) {
        String strKey;
        if (2 != messageEvent.getServiceId()) {
            f2b.v("NTF_TransceiverManager", "onMessageReceived: not notification module message");
        }
        int commandId = messageEvent.getCommandId();
        byte[] data = messageEvent.getData();
        f2b.v("NTF_TransceiverManager", "onMessageReceived: cid=" + commandId);
        if (commandId == 3 || commandId == 4) {
            j.d(commandId, data);
            return;
        }
        if (commandId == 7 || commandId == 64) {
            j.e(data);
            return;
        }
        if (commandId == 150) {
            try {
                hy9 hy9Var = hy9.a;
                CacheIcons from = CacheIcons.parseFrom(data);
                Intrinsics.checkNotNullExpressionValue(from, "parseFrom(...)");
                hy9Var.b(from);
                return;
            } catch (InvalidProtocolBufferException unused) {
                return;
            }
        }
        if (commandId == 201) {
            j.d(commandId, data);
            return;
        }
        if (commandId == 144) {
            BleNotificationNeedIcon bleNotificationNeedIconE = lzc.a.e(data);
            if (bleNotificationNeedIconE == null || (strKey = bleNotificationNeedIconE.getStrKey()) == null) {
                return;
            }
            a1d.a.c(strKey);
            return;
        }
        if (commandId == 145) {
            a1d.a.a();
            return;
        }
        switch (commandId) {
            case 203:
                j.a(data);
                break;
            case 204:
                a1d.a.a();
                break;
            case 205:
                SimpleNotificationProto simpleNotificationProtoF = lzc.a.f(data);
                if (simpleNotificationProtoF != null) {
                    a1d a1dVar = a1d.a;
                    String key = simpleNotificationProtoF.getKey();
                    Intrinsics.checkNotNullExpressionValue(key, "getKey(...)");
                    a1dVar.c(key);
                    break;
                }
                break;
            case 206:
                j.c(data);
                break;
            case 207:
                String strG = lzc.a.g(data);
                if (strG != null) {
                    j.b(strG);
                    break;
                }
                break;
        }
    }

    @Override // com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler
    public void B3(@NotNull tq5 role, @NotNull String nodeId, @NotNull final MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        NotificationModule.a.n(new Runnable() { // from class: com.oplus.aiunit.vision.q0d
            @Override // java.lang.Runnable
            public final void run() {
                NotificationTransceiverManager.k4(messageEvent);
            }
        });
    }

    @Override // com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler, com.alibaba.android.arouter.facade.template.IProvider
    public void init(@Nullable Context context) {
        J2(context);
    }
}
