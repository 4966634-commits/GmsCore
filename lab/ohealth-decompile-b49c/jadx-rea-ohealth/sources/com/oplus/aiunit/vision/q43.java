package com.oplus.aiunit.vision;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import androidx.core.internal.view.SupportMenu;
import androidx.media3.common.C;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.R$mipmap;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.wearable.devicemanager.bean.ChargeEvent;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u0003J\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0015\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/q43;", "", "<init>", "()V", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "", "b", "(Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "d", "c", "Lcom/heytap/wearable/devicemanager/bean/ChargeEvent$charge;", "charge", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/wearable/devicemanager/bean/ChargeEvent$charge;)Z", "", DBHealthReviewPlan.TITLE, DataCollection.CONTENT, "", "id", "e", "(Ljava/lang/String;Ljava/lang/String;I)V", "commonsync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class q43 {
    public final boolean a(ChargeEvent.charge charge) {
        String deviceName;
        boolean vooc = charge.getVooc();
        int chargeTime = (charge.getChargeTime() / 60) + 1;
        String quantityString = (!vooc || chargeTime > 60) ? null : zwc.a.g().getResources().getQuantityString(com.heytap.health.watch.commonsync.R$plurals.charge_full_content, chargeTime, Integer.valueOf(chargeTime));
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        if (userDeviceInfoH == null || (deviceName = userDeviceInfoH.getDeviceName()) == null) {
            deviceName = charge.getDeviceName();
        }
        zwc zwcVar = zwc.a;
        String string = zwcVar.g().getString(com.heytap.health.watch.commonsync.R$string.charge_full_title, deviceName);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        e(string, quantityString, zwcVar.f().getNotifyIds()[0].intValue());
        f2b.o("ChargeHandler", "[handleChargeFullEvent] --> time=" + charge.getChargeTime() + " vooc=" + vooc + " duration=" + chargeTime);
        return false;
    }

    public final void b(@Nullable MessageEvent event) {
        if (event == null) {
            p75.b("ChargeHandler", "[handleChargeFullEvent] --> event is null");
            return;
        }
        try {
            ChargeEvent.charge from = ChargeEvent.charge.parseFrom(event.getData());
            if (from == null) {
                f2b.v("ChargeHandler", "[handleChargeFullEvent] --> charge = null");
                return;
            }
            int finishStatus = from.getFinishStatus();
            if (finishStatus == 0) {
                a(from);
            } else if (finishStatus == 1) {
                c();
            } else {
                if (finishStatus != 2) {
                    return;
                }
                d();
            }
        } catch (InvalidProtocolBufferException e) {
            p75.b("ChargeHandler", "[handleChargeFullEvent] --> " + e.getMessage());
        }
    }

    public final void c() {
    }

    public final void d() {
        f2b.o("ChargeHandler", "[handleChargeFullEvent] --> handleChargePortPoor");
        zwc zwcVar = zwc.a;
        e(zwcVar.g().getString(com.heytap.health.watch.commonsync.R$string.watch_interconnection_charge_port_t), zwcVar.g().getString(com.heytap.health.watch.commonsync.R$string.watch_interconnection_charge_port_c), zwcVar.f().getNotifyIds()[1].intValue());
    }

    public final void e(String title, String content, int id) {
        if (title == null && content == null) {
            p75.b("ChargeHandler", "[showNotification] --> title&content all null");
            return;
        }
        Context contextA = jf8.a();
        NotificationManager notificationManager = (NotificationManager) contextA.getSystemService(NotificationManager.class);
        if (notificationManager == null) {
            p75.b("ChargeHandler", "[showNotification] --> NotificationManager is null");
            return;
        }
        zwc zwcVar = zwc.a;
        String channelId = zwcVar.f().getChannelId();
        String channelName = zwcVar.f().getChannelName();
        NotificationChannel notificationChannel = new NotificationChannel(channelId, channelName, 3);
        notificationChannel.enableLights(true);
        notificationChannel.setLightColor(SupportMenu.CATEGORY_MASK);
        notificationChannel.setShowBadge(true);
        notificationChannel.setLockscreenVisibility(1);
        notificationChannel.setDescription(channelName);
        notificationChannel.setBypassDnd(true);
        notificationManager.createNotificationChannel(notificationChannel);
        NotificationCompat.Builder builder = new NotificationCompat.Builder(contextA, channelId);
        builder.setSmallIcon(R$mipmap.lib_base_ic_launcher).setAutoCancel(true);
        if (title != null) {
            builder.setContentTitle(title);
        }
        if (content != null) {
            builder.setContentText(content);
        }
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(contextA, "com.heytap.health.main.MainActivity"));
        intent.putExtra("tab", "3");
        Notification notificationBuild = builder.setPriority(1).setCategory(NotificationCompat.CATEGORY_ALARM).setContentIntent(PendingIntent.getActivity(contextA, 0, intent, Build.VERSION.SDK_INT >= 31 ? 167772160 : C.BUFFER_FLAG_FIRST_SAMPLE)).build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        notificationManager.notify(id, notificationBuild);
    }
}
