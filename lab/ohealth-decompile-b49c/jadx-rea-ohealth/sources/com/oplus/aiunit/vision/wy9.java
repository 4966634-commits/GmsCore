package com.oplus.aiunit.vision;

import android.app.ActivityOptions;
import android.app.Notification;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.wristtemperature.DBWristTemperatureStat;
import com.heytap.health.ntf.proto.IWatchActionProto;
import com.heytap.health.watch.commonnotification.HeytapNotificationListenerService;
import com.heytap.health.watch.notification.HealthNotificationBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/oplus/aiunit/vision/wy9;", "Lcom/oplus/aiunit/vision/pso;", "<init>", "()V", "", "data", "", "c", "([B)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class wy9 extends pso {
    @Override // com.oplus.aiunit.vision.pso, com.oplus.aiunit.vision.ox9
    public void a(@Nullable byte[] data) throws PendingIntent.CanceledException, NumberFormatException {
        Notification.Action[] actionArr;
        ArrayList parcelableArrayList;
        IWatchActionProto iWatchActionProtoD = lzc.a.d(data);
        if (iWatchActionProtoD == null) {
            return;
        }
        f2b.c("NTF_Converter", "actionReply: " + iWatchActionProtoD);
        String intentId = iWatchActionProtoD.getIntentId();
        Intrinsics.checkNotNullExpressionValue(intentId, "getIntentId(...)");
        List listSplit$default = StringsKt.split$default((CharSequence) intentId, new String[]{"^~^"}, false, 0, 6, (Object) null);
        if (listSplit$default.isEmpty() || listSplit$default.size() != 2) {
            return;
        }
        String str = (String) listSplit$default.get(0);
        int i = Integer.parseInt((String) listSplit$default.get(1));
        HealthNotificationBean healthNotificationBeanP = mxc.a.p(str);
        if (healthNotificationBeanP == null || !(healthNotificationBeanP.getOrigin() instanceof StatusBarNotification)) {
            return;
        }
        Object origin = healthNotificationBeanP.getOrigin();
        Intrinsics.checkNotNull(origin, "null cannot be cast to non-null type android.service.notification.StatusBarNotification");
        StatusBarNotification statusBarNotification = (StatusBarNotification) origin;
        Bundle bundle = statusBarNotification.getNotification().extras.getBundle("android.wearable.EXTENSIONS");
        Notification.Action action = (bundle == null || (parcelableArrayList = bundle.getParcelableArrayList(DBWristTemperatureStat.ACTIONS)) == null || parcelableArrayList.size() <= i) ? null : (Notification.Action) parcelableArrayList.get(i);
        if (action == null && (actionArr = statusBarNotification.getNotification().actions) != null && actionArr.length > i) {
            action = actionArr[i];
        }
        if (action == null) {
            f2b.o("NTF_Converter", "actionReply not found action");
            return;
        }
        PendingIntent pendingIntent = action.actionIntent;
        Intent intentAddFlags = new Intent().addFlags(268435456);
        Intrinsics.checkNotNullExpressionValue(intentAddFlags, "addFlags(...)");
        Bundle bundle2 = new Bundle();
        bundle2.putString(iWatchActionProtoD.getRemoteInputs().getResultKey(), iWatchActionProtoD.getReply());
        RemoteInput.addResultsToIntent(action.getRemoteInputs(), intentAddFlags, bundle2);
        try {
            HeytapNotificationListenerService heytapNotificationListenerServiceG = com.heytap.health.watch.notification.a.a.g();
            if (Build.VERSION.SDK_INT >= 34) {
                pendingIntent.send(heytapNotificationListenerServiceG, 0, intentAddFlags, null, null, null, ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle());
            } else {
                pendingIntent.send(heytapNotificationListenerServiceG, 0, intentAddFlags);
            }
        } catch (Exception e) {
            f2b.g("NTF_Converter", "actionReply: " + e.getMessage());
        }
    }

    @Override // com.oplus.aiunit.vision.pso, com.oplus.aiunit.vision.ox9
    public void c(@Nullable byte[] data) {
    }
}
