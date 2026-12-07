package com.oplus.aiunit.vision;

import android.app.ActivityOptions;
import android.app.Notification;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.service.notification.StatusBarNotification;
import androidx.media3.common.C;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.wristtemperature.DBWristTemperatureStat;
import com.heytap.health.watch.commonnotification.HeytapNotificationListenerService;
import com.heytap.health.watch.notification.HealthNotificationBean;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0019\u001a\u00020\t2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0013\u001a\u00020\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\fH\u0002¢\u0006\u0004\b \u0010!J5\u0010%\u001a\u00020\t2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u00162\u0006\u0010$\u001a\u00020\"2\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0017H\u0002¢\u0006\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/oplus/aiunit/vision/wsn;", "Lcom/oplus/aiunit/vision/ox9;", "<init>", "()V", "Lcom/oplus/aiunit/vision/kwc;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lcom/oplus/aiunit/vision/kwc;", "", "key", "", CmcdData.STREAMING_FORMAT_SS, "(Ljava/lang/String;)V", "Landroid/app/PendingIntent;", com.google.android.gms.common.internal.a.KEY_PENDING_INTENT, "r", "(Landroid/app/PendingIntent;)V", "Landroid/app/Notification;", "notification", "", "replyText", "o", "(Landroid/app/Notification;Ljava/lang/CharSequence;)V", "", "Landroid/app/Notification$Action;", DBWristTemperatureStat.ACTIONS, "n", "([Landroid/app/Notification$Action;Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, CmcdData.OBJECT_TYPE_MANIFEST, "(Landroid/app/Notification$Action;Ljava/lang/String;)V", "pi", "Landroid/content/Intent;", CmcdData.STREAM_TYPE_LIVE, "(Landroid/app/PendingIntent;)Landroid/content/Intent;", "Landroid/app/RemoteInput;", "inputs", "input", "u", "([Landroid/app/RemoteInput;Landroid/app/RemoteInput;Ljava/lang/String;Landroid/app/Notification$Action;)V", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public abstract class wsn implements ox9 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public static kwc b;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\nR\u0014\u0010\u0010\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/wsn$a;", "", "<init>", "()V", "", "macAddress", "Lcom/oplus/aiunit/vision/wsn;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/wsn;", "TAG", "Ljava/lang/String;", "Lcom/oplus/aiunit/vision/kwc;", "ability", "Lcom/oplus/aiunit/vision/kwc;", "DELIMITER", "", "DELIMITER_INDEX", "I", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.wsn$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final wsn a(@NotNull String macAddress) {
            Intrinsics.checkNotNullParameter(macAddress, "macAddress");
            wsn.b = mwc.a(macAddress);
            kwc kwcVar = wsn.b;
            if (kwcVar != null && kwcVar.t6()) {
                f2b.o("NTF_Converter", "updateWorker: IWatchTransceiverConvert");
                return new wy9();
            }
            kwc kwcVar2 = wsn.b;
            if (kwcVar2 != null && kwcVar2.h1()) {
                f2b.o("NTF_Converter", "updateWorker: Watch4ProtocolTransceiverConvert");
                return new pso();
            }
            kwc kwcVar3 = wsn.b;
            if (kwcVar3 != null && kwcVar3.P1()) {
                f2b.o("NTF_Converter", "updateWorker: WuyiTransceiverConvert");
                return new c0q();
            }
            kwc kwcVar4 = wsn.b;
            if (kwcVar4 == null || !kwcVar4.N5()) {
                f2b.o("NTF_Converter", "updateWorker: NormalTransceiverConvert");
                return new hwc();
            }
            f2b.o("NTF_Converter", "updateWorker: BleTransceiverConvert");
            return new co1();
        }

        public Companion() {
        }
    }

    public static final void p(PendingIntent pendingIntent, Intent intent, int i, String str, Bundle bundle) {
    }

    public static final void q(PendingIntent pendingIntent, Intent intent, int i, String str, Bundle bundle) {
    }

    public static final void t(PendingIntent pendingIntent, HeytapNotificationListenerService heytapNotificationListenerService, PendingIntent pendingIntent2, Intent intent, int i, String str, Bundle bundle) {
        f2b.o("NTF_Converter", "onSendFinished: " + pendingIntent2 + " " + intent + " " + i + " " + str + " " + bundle);
        if (pendingIntent.isActivity()) {
            heytapNotificationListenerService.startActivity(intent);
        }
    }

    @Nullable
    public final kwc i() {
        return b;
    }

    public final Intent l(PendingIntent pi) {
        Intent intent = new Intent().addFlags(32).setPackage(pi.getCreatorPackage());
        Intrinsics.checkNotNullExpressionValue(intent, "setPackage(...)");
        return intent;
    }

    public final void m(@NotNull Notification.Action a, @NotNull String replyText) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(replyText, "replyText");
        f2b.c("NTF_Converter", "findRemoteInputAndSend");
        RemoteInput[] remoteInputs = a.getRemoteInputs();
        Iterator it = ArrayIteratorKt.iterator(remoteInputs);
        RemoteInput remoteInput = null;
        while (it.hasNext()) {
            RemoteInput remoteInput2 = (RemoteInput) it.next();
            if (remoteInput2.getAllowFreeFormInput()) {
                remoteInput = remoteInput2;
            }
        }
        if (remoteInput != null) {
            Intrinsics.checkNotNull(remoteInputs);
            u(remoteInputs, remoteInput, replyText, a);
        }
    }

    public final void n(@NotNull Notification.Action[] actions, @NotNull String replyText) {
        Intrinsics.checkNotNullParameter(actions, "actions");
        Intrinsics.checkNotNullParameter(replyText, "replyText");
        f2b.c("NTF_Converter", "findRemoteInputAndSend");
        for (Notification.Action action : actions) {
            RemoteInput[] remoteInputs = action.getRemoteInputs();
            if (action.actionIntent != null && remoteInputs != null) {
                Iterator it = ArrayIteratorKt.iterator(remoteInputs);
                RemoteInput remoteInput = null;
                while (it.hasNext()) {
                    RemoteInput remoteInput2 = (RemoteInput) it.next();
                    if (remoteInput2.getAllowFreeFormInput()) {
                        remoteInput = remoteInput2;
                    }
                }
                if (remoteInput != null) {
                    u(remoteInputs, remoteInput, replyText, action);
                    return;
                }
            }
        }
    }

    public final void o(@NotNull Notification notification, @NotNull CharSequence replyText) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        Intrinsics.checkNotNullParameter(replyText, "replyText");
        Notification.CarExtender.UnreadConversation unreadConversation = new Notification.CarExtender(notification).getUnreadConversation();
        if (unreadConversation != null) {
            PendingIntent replyPendingIntent = unreadConversation.getReplyPendingIntent();
            PendingIntent readPendingIntent = unreadConversation.getReadPendingIntent();
            Intrinsics.checkNotNull(replyPendingIntent);
            Intent intentL = l(replyPendingIntent);
            Intrinsics.checkNotNull(readPendingIntent);
            Intent intentL2 = l(readPendingIntent);
            String resultKey = unreadConversation.getRemoteInput().getResultKey();
            Bundle bundle = new Bundle();
            bundle.putString(resultKey, replyText.toString());
            RemoteInput.addResultsToIntent(new RemoteInput[]{new RemoteInput.Builder(resultKey).build()}, intentL, bundle);
            try {
                HeytapNotificationListenerService heytapNotificationListenerServiceG = com.heytap.health.watch.notification.a.a.g();
                if (Build.VERSION.SDK_INT >= 34) {
                    Bundle bundle2 = ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle();
                    replyPendingIntent.send(heytapNotificationListenerServiceG, 0, intentL, null, null, null, bundle2);
                    readPendingIntent.send(heytapNotificationListenerServiceG, 1, intentL2, null, null, null, bundle2);
                } else {
                    replyPendingIntent.send(heytapNotificationListenerServiceG, 0, intentL, new PendingIntent.OnFinished() { // from class: com.oplus.aiunit.vision.tsn
                        @Override // android.app.PendingIntent.OnFinished
                        public final void onSendFinished(PendingIntent pendingIntent, Intent intent, int i, String str, Bundle bundle3) {
                            wsn.p(pendingIntent, intent, i, str, bundle3);
                        }
                    }, null);
                    readPendingIntent.send(heytapNotificationListenerServiceG, 1, intentL2, new PendingIntent.OnFinished() { // from class: com.oplus.aiunit.vision.usn
                        @Override // android.app.PendingIntent.OnFinished
                        public final void onSendFinished(PendingIntent pendingIntent, Intent intent, int i, String str, Bundle bundle3) {
                            wsn.q(pendingIntent, intent, i, str, bundle3);
                        }
                    }, null);
                }
            } catch (Exception e) {
                f2b.g("NTF_Converter", "replyWeChat: " + e.getMessage());
            }
        }
    }

    public final void r(@Nullable final PendingIntent pendingIntent) {
        try {
            final HeytapNotificationListenerService heytapNotificationListenerServiceG = com.heytap.health.watch.notification.a.a.g();
            if (Build.VERSION.SDK_INT >= 34 && pendingIntent != null && heytapNotificationListenerServiceG != null) {
                Bundle bundle = ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle();
                Intent intent = new Intent().addFlags(32).setPackage(pendingIntent.getCreatorPackage());
                Intrinsics.checkNotNullExpressionValue(intent, "setPackage(...)");
                pendingIntent.send(heytapNotificationListenerServiceG, 0, intent, new PendingIntent.OnFinished() { // from class: com.oplus.aiunit.vision.vsn
                    @Override // android.app.PendingIntent.OnFinished
                    public final void onSendFinished(PendingIntent pendingIntent2, Intent intent2, int i, String str, Bundle bundle2) {
                        wsn.t(pendingIntent, heytapNotificationListenerServiceG, pendingIntent2, intent2, i, str, bundle2);
                    }
                }, null, null, bundle);
            } else if (pendingIntent != null) {
                pendingIntent.send();
            }
            d0d d0dVar = d0d.a;
            Context contextA = jf8.a();
            Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
            if (d0dVar.c(contextA)) {
                return;
            }
            Object systemService = jf8.a().getSystemService("power");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.PowerManager");
            PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) systemService).newWakeLock(268435462, "connect:notification");
            Intrinsics.checkNotNullExpressionValue(wakeLockNewWakeLock, "newWakeLock(...)");
            wakeLockNewWakeLock.setReferenceCounted(false);
            wakeLockNewWakeLock.acquire(C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
        } catch (PendingIntent.CanceledException e) {
            f2b.g("NTF_Converter", "sendPendingIntent: " + e.getMessage());
        }
    }

    public final void s(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        f2b.o("NTF_Converter", "sendPendingIntent: " + key);
        mxc mxcVar = mxc.a;
        HealthNotificationBean healthNotificationBeanP = mxcVar.p(key);
        if (healthNotificationBeanP != null) {
            Object origin = healthNotificationBeanP.getOrigin();
            Intrinsics.checkNotNull(origin, "null cannot be cast to non-null type android.service.notification.StatusBarNotification");
            StatusBarNotification statusBarNotification = (StatusBarNotification) origin;
            r(statusBarNotification.getNotification().contentIntent);
            String key2 = statusBarNotification.getKey();
            Intrinsics.checkNotNullExpressionValue(key2, "getKey(...)");
            mxcVar.D(key2);
        }
    }

    public final void u(RemoteInput[] inputs, RemoteInput input, String replyText, Notification.Action a) throws PendingIntent.CanceledException {
        Intent intentAddFlags = new Intent().addFlags(268435456);
        Intrinsics.checkNotNullExpressionValue(intentAddFlags, "addFlags(...)");
        Bundle bundle = new Bundle();
        bundle.putString(input.getResultKey(), replyText);
        RemoteInput.addResultsToIntent(inputs, intentAddFlags, bundle);
        try {
            HeytapNotificationListenerService heytapNotificationListenerServiceG = com.heytap.health.watch.notification.a.a.g();
            if (Build.VERSION.SDK_INT < 34) {
                a.actionIntent.send(heytapNotificationListenerServiceG, 0, intentAddFlags);
            } else {
                a.actionIntent.send(heytapNotificationListenerServiceG, 0, intentAddFlags, null, null, null, ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle());
            }
        } catch (Exception e) {
            f2b.g("NTF_Converter", "sendReply: " + e.getMessage());
        }
    }
}
