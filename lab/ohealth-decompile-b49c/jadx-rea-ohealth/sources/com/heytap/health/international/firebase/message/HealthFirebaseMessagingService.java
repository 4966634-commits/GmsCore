package com.heytap.health.international.firebase.message;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import com.google.firebase.messaging.c;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gw8;
import com.oplus.aiunit.vision.v2b;
import com.oplus.aiunit.vision.wg0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\tJ#\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00062\n\u0010\u0013\u001a\u00060\u0011j\u0002`\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001d\u0010\rJ\u0017\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001e\u0010\rJ\u0019\u0010 \u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b \u0010\tJ\u000f\u0010!\u001a\u00020\u0004H\u0002¢\u0006\u0004\b!\u0010\u0003¨\u0006\""}, d2 = {"Lcom/heytap/health/international/firebase/message/HealthFirebaseMessagingService;", "Lcom/google/firebase/messaging/FirebaseMessagingService;", "<init>", "()V", "", "onCreate", "", zzfjs.zzad, "onNewToken", "(Ljava/lang/String;)V", "Lcom/google/firebase/messaging/RemoteMessage;", "message", "onMessageReceived", "(Lcom/google/firebase/messaging/RemoteMessage;)V", "onDeletedMessages", "msgId", "onMessageSent", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "onSendError", "(Ljava/lang/String;Ljava/lang/Exception;)V", "Landroid/content/Intent;", "intent", "handleIntent", "(Landroid/content/Intent;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "f", "remoteMessage", "c", "d", DataCollection.CONTENT, "j", "e", "firebase_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class HealthFirebaseMessagingService extends FirebaseMessagingService {
    public static final boolean g(HealthFirebaseMessagingService healthFirebaseMessagingService, String str) {
        if (str != null && str.length() != 0) {
            if (healthFirebaseMessagingService.getPackageManager().resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)), 65536) != null) {
                return true;
            }
        }
        return false;
    }

    public static final void h(Intent intent, HealthFirebaseMessagingService healthFirebaseMessagingService, String str) {
        String stringExtra = intent.getStringExtra(str);
        if (stringExtra == null || stringExtra.length() == 0 || g(healthFirebaseMessagingService, stringExtra)) {
            return;
        }
        intent.removeExtra(str);
    }

    public final void c(RemoteMessage remoteMessage) throws JSONException {
        Bundle extras = remoteMessage.toIntent().getExtras();
        if (c.t(extras)) {
            Intrinsics.checkNotNull(extras);
            new gw8(this, new c(extras)).b();
        }
    }

    public final void d(RemoteMessage message) {
        f2b.c("FcmService", "handleDataMsg " + message.getData());
        if (Intrinsics.areEqual("log", message.getData().get("o.health.description"))) {
            e();
            return;
        }
        String str = message.getData().get("o.health.content");
        if (str == null || str.length() == 0) {
            str = "";
        }
        j(str);
    }

    public final void e() {
        f2b.c("FcmService", "logPush() called");
        wg0.d();
        v2b.h();
    }

    public final void f(Intent intent) {
        String stringExtra = intent.getStringExtra("o.health.link");
        if (stringExtra != null) {
            boolean zG = g(this, stringExtra);
            f2b.c("FcmService", "handleIntent hasActivity is " + zG + Consistents.SPLIT_DOS + stringExtra);
            if (zG) {
                intent.putExtra("gcm.n.link_android", stringExtra);
            }
        }
        String stringExtra2 = intent.getStringExtra("o.health.action");
        if (stringExtra2 != null) {
            intent.putExtra("gcm.n.click_action", stringExtra2);
        }
        h(intent, this, "gcm.n.link_android");
        h(intent, this, "gcm.n.link");
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService, com.google.firebase.messaging.EnhancedIntentService
    public void handleIntent(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        String action = intent.getAction();
        String stringExtra = intent.getStringExtra("o.health.type");
        if (Intrinsics.areEqual("o.health.type.app", stringExtra)) {
            f(intent);
        } else if (Intrinsics.areEqual("o.health.type.data", stringExtra)) {
            i(intent);
        }
        f2b.c("FcmService", "handleIntent " + action + ", bundle " + intent.getExtras() + Consistents.SPLIT_DOS + stringExtra);
        super.handleIntent(intent);
    }

    public final void i(Intent intent) {
        intent.removeExtra("gcm.n.e");
        intent.removeExtra("gcm.notification.e");
        if (intent.hasExtra("o.health.content")) {
            return;
        }
        String stringExtra = intent.getStringExtra("gcm.notification.body");
        if (stringExtra == null || stringExtra.length() == 0) {
            stringExtra = intent.getStringExtra("gcm.n.body");
        }
        intent.putExtra("o.health.content", stringExtra);
    }

    public final void j(String content) {
        f2b.c("FcmService", "sendPushBroadcast() called with: content = " + content);
        Intent intent = new Intent("action_broadcast_spt_push_msg");
        intent.putExtra(DataCollection.CONTENT, content);
        intent.setPackage(getPackageName());
        sendBroadcast(intent);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        f2b.c("FcmService", "HealthFirebaseMessagingService onCreate");
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onDeletedMessages() {
        super.onDeletedMessages();
        f2b.c("FcmService", "onDeletedMessages() called");
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onMessageReceived(@NotNull RemoteMessage message) throws JSONException {
        Intrinsics.checkNotNullParameter(message, "message");
        super.onMessageReceived(message);
        f2b.c("FcmService", "onMessageReceived " + message.getData() + Consistents.SPLIT_DOS + message.getNotification());
        String str = message.getData().get("o.health.type");
        if (Intrinsics.areEqual("o.health.type.app", str)) {
            c(message);
        } else if (Intrinsics.areEqual("o.health.type.data", str)) {
            d(message);
        }
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onMessageSent(@NotNull String msgId) {
        Intrinsics.checkNotNullParameter(msgId, "msgId");
        super.onMessageSent(msgId);
        f2b.c("FcmService", "onMessageSent() called with: msgId = " + msgId);
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onNewToken(@NotNull String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        super.onNewToken(token);
        f2b.c("FcmService", "onNewToken " + token);
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onSendError(@NotNull String msgId, @NotNull Exception exception) {
        Intrinsics.checkNotNullParameter(msgId, "msgId");
        Intrinsics.checkNotNullParameter(exception, "exception");
        super.onSendError(msgId, exception);
        f2b.c("FcmService", "onSendError() called with: msgId = " + msgId + ", exception = " + exception);
    }
}
