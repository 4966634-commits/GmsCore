package com.oplus.aiunit.vision;

import android.app.Notification;
import android.service.notification.StatusBarNotification;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.commonnotification.BleNotificationRemoved;
import com.heytap.health.watch.commonnotification.BleNotificationReply;
import com.heytap.health.watch.notification.HealthNotificationBean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\fJ\u0019\u0010\u0012\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/co1;", "Lcom/oplus/aiunit/vision/wsn;", "<init>", "()V", "", "commandId", "", "data", "", "d", "(I[B)V", "e", "([B)V", "", "key", "b", "(Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "c", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBleTransceiverConvert.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BleTransceiverConvert.kt\ncom/heytap/health/watch/notification/impl/transceiver/transceiverconvert/BleTransceiverConvert\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,65:1\n1#2:66\n*E\n"})
/* loaded from: classes2.dex */
public final class co1 extends wsn {
    @Override // com.oplus.aiunit.vision.ox9
    public void a(@Nullable byte[] data) {
        f2b.c("NTF_Converter", "actionReply: old devices");
    }

    @Override // com.oplus.aiunit.vision.ox9
    public void b(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        f2b.c("NTF_Converter", "openOnPhone: old devices");
    }

    @Override // com.oplus.aiunit.vision.ox9
    public void c(@Nullable byte[] data) {
    }

    @Override // com.oplus.aiunit.vision.ox9
    public void d(int commandId, @Nullable byte[] data) {
        String strKey;
        String strKey2;
        if (commandId == 3 || commandId == 4) {
            BleNotificationRemoved bleNotificationRemovedJ = lzc.a.j(data);
            f2b.c("NTF_Converter", "BleTransceiverConvert onNotificationRemoved: " + bleNotificationRemovedJ);
            if (bleNotificationRemovedJ != null && bleNotificationRemovedJ.getIsRemoveAll() == 1) {
                mxc.a.C();
                return;
            }
            if (commandId == 4 && bleNotificationRemovedJ != null && (strKey2 = bleNotificationRemovedJ.getStrKey()) != null) {
                s(strKey2);
            }
            if (bleNotificationRemovedJ == null || (strKey = bleNotificationRemovedJ.getStrKey()) == null) {
                return;
            }
            mxc.a.D(strKey);
        }
    }

    @Override // com.oplus.aiunit.vision.ox9
    public void e(@Nullable byte[] data) {
        BleNotificationReply bleNotificationReplyL = lzc.a.l(data);
        f2b.c("NTF_Converter", "BleTransceiverConvert onNotificationReply: " + bleNotificationReplyL);
        if (bleNotificationReplyL != null) {
            mxc mxcVar = mxc.a;
            String strKey = bleNotificationReplyL.getStrKey();
            Intrinsics.checkNotNullExpressionValue(strKey, "getStrKey(...)");
            HealthNotificationBean healthNotificationBeanP = mxcVar.p(strKey);
            if (healthNotificationBeanP == null || !(healthNotificationBeanP.getOrigin() instanceof StatusBarNotification)) {
                return;
            }
            Object origin = healthNotificationBeanP.getOrigin();
            Intrinsics.checkNotNull(origin, "null cannot be cast to non-null type android.service.notification.StatusBarNotification");
            StatusBarNotification statusBarNotification = (StatusBarNotification) origin;
            if (Intrinsics.areEqual("com.tencent.mm", healthNotificationBeanP.getPackageName())) {
                Notification notification = statusBarNotification.getNotification();
                Intrinsics.checkNotNullExpressionValue(notification, "getNotification(...)");
                String replyText = bleNotificationReplyL.getReplyText();
                Intrinsics.checkNotNullExpressionValue(replyText, "getReplyText(...)");
                o(notification, replyText);
                return;
            }
            Notification.Action[] actionArr = statusBarNotification.getNotification().actions;
            if (actionArr != null) {
                String replyText2 = bleNotificationReplyL.getReplyText();
                Intrinsics.checkNotNullExpressionValue(replyText2, "getReplyText(...)");
                n(actionArr, replyText2);
            }
        }
    }
}
