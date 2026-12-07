package com.oplus.aiunit.vision;

import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import androidx.compose.foundation.BasicTooltipDefaults;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.companion.notification.handler.ExtraNotificationData;
import com.google.android.libraries.wear.companion.notification.handler.NotificationBridgeBehavior;
import com.google.android.libraries.wear.companion.notification.handler.NotificationHandler;
import com.google.android.libraries.wear.companion.notification.handler.NotificationMetadata;
import com.google.android.libraries.wear.companion.notification.handler.NotificationProcessor;
import com.google.android.libraries.wear.companion.notification.offloading.NotificationOffloadingModel;
import com.google.android.libraries.wear.companion.notification.parser.ParsedNotification;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.ntf.proto.ActionReplyProto;
import com.heytap.health.ntf.proto.SimpleNotificationProto;
import com.heytap.health.ntf.proto.WatchReplyProto;
import com.heytap.health.watch.notification.HealthNotificationBean;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\u0003J\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0017¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010!\u001a\u00020 2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u001aH\u0016¢\u0006\u0004\b!\u0010\"J\u001b\u0010&\u001a\u00020\u00042\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#¢\u0006\u0004\b&\u0010'J\u0015\u0010*\u001a\u00020\u00042\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\u0015\u0010.\u001a\u00020\u00042\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/J)\u00103\u001a\u00020\u00042\u0006\u00100\u001a\u00020(2\b\u00101\u001a\u0004\u0018\u00010(2\b\u00102\u001a\u0004\u0018\u00010(¢\u0006\u0004\b3\u00104J\u0015\u00105\u001a\u00020\u00042\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b5\u0010+J\u001b\u00108\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001407\u0018\u000106¢\u0006\u0004\b8\u00109J\u0015\u0010:\u001a\u00020\u00042\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b:\u0010+J\r\u0010;\u001a\u00020\u0004¢\u0006\u0004\b;\u0010\u0003J\u0015\u0010>\u001a\u00020\u00042\u0006\u0010=\u001a\u00020<¢\u0006\u0004\b>\u0010?J\u000f\u0010A\u001a\u00020@H\u0002¢\u0006\u0004\bA\u0010BR\u0018\u0010E\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u001c\u0010I\u001a\b\u0012\u0004\u0012\u00020(0F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010L\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010K¨\u0006M"}, d2 = {"Lcom/oplus/aiunit/vision/b2d;", "Lcom/google/android/libraries/wear/companion/notification/handler/NotificationHandler;", "<init>", "()V", "", "onCreate", "onDestroy", "Lcom/google/android/libraries/wear/companion/notification/handler/NotificationProcessor;", "processor", "onListenerConnected", "(Lcom/google/android/libraries/wear/companion/notification/handler/NotificationProcessor;)V", "onListenerDisconnected", "", "hints", "onListenerHintsChanged", "(I)V", "Lcom/google/android/libraries/wear/companion/notification/parser/ParsedNotification;", "parsedNotification", "onNotificationParsed", "(Lcom/google/android/libraries/wear/companion/notification/parser/ParsedNotification;)V", "Landroid/service/notification/StatusBarNotification;", "sbn", "Landroid/service/notification/NotificationListenerService$RankingMap;", "rankingMap", "Lcom/google/android/libraries/wear/companion/notification/handler/NotificationMetadata;", "metadata", "Lcom/google/android/libraries/wear/companion/notification/handler/NotificationBridgeBehavior;", "onNotificationPosted", "(Landroid/service/notification/StatusBarNotification;Landroid/service/notification/NotificationListenerService$RankingMap;Lcom/google/android/libraries/wear/companion/notification/handler/NotificationMetadata;)Lcom/google/android/libraries/wear/companion/notification/handler/NotificationBridgeBehavior;", "onNotificationRemoved", "(Landroid/service/notification/StatusBarNotification;)V", "notificationBridgeBehavior", "Lcom/google/android/libraries/wear/companion/notification/handler/ExtraNotificationData;", "onNotificationSend", "(Landroid/service/notification/StatusBarNotification;Landroid/service/notification/NotificationListenerService$RankingMap;Lcom/google/android/libraries/wear/companion/notification/handler/NotificationBridgeBehavior;)Lcom/google/android/libraries/wear/companion/notification/handler/ExtraNotificationData;", "", "Lcom/heytap/health/ntf/proto/SimpleNotificationProto;", "list", "q", "(Ljava/util/List;)V", "", "key", TtmlNode.TAG_P, "(Ljava/lang/String;)V", "Lcom/heytap/health/ntf/proto/ActionReplyProto;", "it", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/health/ntf/proto/ActionReplyProto;)V", "intentId", "resultKey", "reply", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "r", "Lcom/google/android/libraries/wear/common/stream/SingleValueStream;", "", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/google/android/libraries/wear/common/stream/SingleValueStream;", "g", "t", "", "postTime", "f", "(J)V", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Z", "b", "Lcom/google/android/libraries/wear/companion/notification/handler/NotificationProcessor;", "mProcessor", "", "c", "Ljava/util/Set;", "mMuteKeys", "d", "J", "mLastSyncTime", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class b2d implements NotificationHandler {

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public static NotificationProcessor mProcessor;

    /* renamed from: d, reason: from kotlin metadata */
    public static long mLastSyncTime;

    @NotNull
    public static final b2d a = new b2d();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static Set<String> mMuteKeys = new LinkedHashSet();

    public static final void j() {
        com.heytap.health.watch.notification.impl.whitelist.a.a.w();
    }

    public static final void k() {
        com.heytap.health.watch.notification.impl.whitelist.a.a.w();
    }

    public static final Unit n(SuccessOrFailure it) {
        Intrinsics.checkNotNullParameter(it, "it");
        f2b.o("NTF_WuyiHandler", "onNotificationActionReply2: reply, " + it.isSuccess());
        return Unit.INSTANCE;
    }

    public static final Unit o(SuccessOrFailure it) {
        Intrinsics.checkNotNullParameter(it, "it");
        f2b.o("NTF_WuyiHandler", "onNotificationActionReply2: " + it.isSuccess());
        return Unit.INSTANCE;
    }

    public static final Unit s(SuccessOrFailure it) {
        Intrinsics.checkNotNullParameter(it, "it");
        f2b.o("NTF_WuyiHandler", "openOnPhone: " + it.isSuccess());
        return Unit.INSTANCE;
    }

    public final void f(long postTime) {
        mLastSyncTime = postTime;
    }

    public final void g(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        mMuteKeys.add(key);
    }

    @Nullable
    public final SingleValueStream<StatusBarNotification[]> h() {
        NotificationProcessor notificationProcessor = mProcessor;
        if (notificationProcessor != null) {
            return notificationProcessor.getActiveNotifications();
        }
        return null;
    }

    public final boolean i() {
        return rwc.a(lo4.managerApi.getCurrActiveMac()).T1();
    }

    public final void l(@NotNull ActionReplyProto it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ArrayList arrayList = new ArrayList();
        for (WatchReplyProto watchReplyProto : it.getReplyList()) {
            String resultKey = watchReplyProto.getResultKey();
            Intrinsics.checkNotNullExpressionValue(resultKey, "getResultKey(...)");
            String reply = watchReplyProto.getReply();
            Intrinsics.checkNotNullExpressionValue(reply, "getReply(...)");
            arrayList.add(new NotificationProcessor.WatchReply(resultKey, reply));
        }
        NotificationProcessor notificationProcessor = mProcessor;
        if (notificationProcessor != null) {
            String intentId = it.getIntentId();
            Intrinsics.checkNotNullExpressionValue(intentId, "getIntentId(...)");
            notificationProcessor.triggerNotificationAction(intentId, arrayList);
        }
    }

    public final void m(@NotNull String intentId, @Nullable String resultKey, @Nullable String reply) {
        SingleValueStream<SuccessOrFailure> singleValueStreamTriggerNotificationAction;
        SingleValueStream<SuccessOrFailure> singleValueStreamTriggerNotificationAction2;
        Intrinsics.checkNotNullParameter(intentId, "intentId");
        if (resultKey == null || reply == null) {
            NotificationProcessor notificationProcessor = mProcessor;
            if (notificationProcessor == null || (singleValueStreamTriggerNotificationAction = notificationProcessor.triggerNotificationAction(intentId, new ArrayList())) == null) {
                return;
            }
            singleValueStreamTriggerNotificationAction.subscribe(new Function1() { // from class: com.oplus.aiunit.vision.a2d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return b2d.o((SuccessOrFailure) obj);
                }
            });
            return;
        }
        NotificationProcessor notificationProcessor2 = mProcessor;
        if (notificationProcessor2 == null || (singleValueStreamTriggerNotificationAction2 = notificationProcessor2.triggerNotificationAction(intentId, CollectionsKt.mutableListOf(new NotificationProcessor.WatchReply(resultKey, reply)))) == null) {
            return;
        }
        singleValueStreamTriggerNotificationAction2.subscribe(new Function1() { // from class: com.oplus.aiunit.vision.z1d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return b2d.n((SuccessOrFailure) obj);
            }
        });
    }

    @Override // com.google.android.libraries.wear.companion.notification.handler.NotificationHandler
    public void onCreate() {
        f2b.o("NTF_WuyiHandler", "[onCreate] --> " + hashCode());
        imc.a().c();
    }

    @Override // com.google.android.libraries.wear.companion.notification.handler.NotificationHandler
    public void onDestroy() {
        f2b.o("NTF_WuyiHandler", "[onDestroy] --> " + this);
        imc.a().d();
    }

    @Override // com.google.android.libraries.wear.companion.notification.handler.NotificationHandler
    public void onListenerConnected(@NotNull NotificationProcessor processor) {
        Intrinsics.checkNotNullParameter(processor, "processor");
        f2b.o("NTF_WuyiHandler", "[onListenerConnected] --> notificationProcessor=" + processor);
        mProcessor = processor;
        if (processor != null) {
            processor.shouldOffloadNotification(true);
        }
        com.heytap.health.watch.notification.impl.whitelist.a.a.t();
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.w1d
            @Override // java.lang.Runnable
            public final void run() {
                b2d.j();
            }
        }, BasicTooltipDefaults.TooltipDuration);
    }

    @Override // com.google.android.libraries.wear.companion.notification.handler.NotificationHandler
    public void onListenerDisconnected() {
        f2b.o("NTF_WuyiHandler", "[onListenerDisconnected] --> " + this);
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.x1d
            @Override // java.lang.Runnable
            public final void run() {
                b2d.k();
            }
        }, BasicTooltipDefaults.TooltipDuration);
    }

    @Override // com.google.android.libraries.wear.companion.notification.handler.NotificationHandler
    public void onListenerHintsChanged(int hints) {
        f2b.o("NTF_WuyiHandler", "[onListenerHintsChanged] --> " + hints);
    }

    @Override // com.google.android.libraries.wear.companion.notification.handler.NotificationHandler
    @Deprecated(message = "Use NotificationProcessor::offloadingModel.attachHandler")
    public void onNotificationParsed(@NotNull ParsedNotification parsedNotification) {
        Intrinsics.checkNotNullParameter(parsedNotification, "parsedNotification");
        if (!axc.INSTANCE.a().contains(parsedNotification.getPackageName()) && i()) {
            f2b.o("NTF_WuyiHandler", "onNotificationParsed: " + parsedNotification.getKey() + Consistents.SPLIT_DOS + parsedNotification.getFlags() + Consistents.SPLIT_DOS + parsedNotification.getPostTimeMillis());
            HealthNotificationBean healthNotificationBeanB = HealthNotificationBean.INSTANCE.b(parsedNotification);
            if (mMuteKeys.contains(parsedNotification.getKey())) {
                healthNotificationBeanB.setFlags(healthNotificationBeanB.getFlags() | 268435456);
                mMuteKeys.remove(parsedNotification.getKey());
                if (healthNotificationBeanB.getPostTimeMillis() <= mLastSyncTime) {
                    f2b.o("NTF_WuyiHandler", "onNotificationParsed: time same or smaller than watch");
                    return;
                }
            }
            mxc.a.c(healthNotificationBeanB);
        }
    }

    @Override // com.google.android.libraries.wear.companion.notification.handler.NotificationHandler
    @NotNull
    public NotificationBridgeBehavior onNotificationPosted(@NotNull StatusBarNotification sbn, @NotNull NotificationListenerService.RankingMap rankingMap, @NotNull NotificationMetadata metadata) {
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        Intrinsics.checkNotNullParameter(rankingMap, "rankingMap");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        if (i()) {
            i38.INSTANCE.a(sbn);
        }
        return NotificationBridgeBehavior.DEFAULT;
    }

    @Override // com.google.android.libraries.wear.companion.notification.handler.NotificationHandler
    public void onNotificationRemoved(@NotNull StatusBarNotification sbn) {
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        if (i()) {
            f2b.o("NTF_WuyiHandler", "onNotificationRemoved: " + sbn.getKey());
            mxc.a.d(HealthNotificationBean.INSTANCE.a(sbn));
        }
    }

    @Override // com.google.android.libraries.wear.companion.notification.handler.NotificationHandler
    @NotNull
    public ExtraNotificationData onNotificationSend(@NotNull StatusBarNotification sbn, @NotNull NotificationListenerService.RankingMap rankingMap, @NotNull NotificationBridgeBehavior notificationBridgeBehavior) {
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        Intrinsics.checkNotNullParameter(rankingMap, "rankingMap");
        Intrinsics.checkNotNullParameter(notificationBridgeBehavior, "notificationBridgeBehavior");
        return new ExtraNotificationData(null, null, 3, null);
    }

    public final void p(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        f2b.o("NTF_WuyiHandler", "[onNotificationRemovedFromWatch] --> key=" + key);
        NotificationProcessor notificationProcessor = mProcessor;
        if (notificationProcessor != null) {
            notificationProcessor.cancelNotification(key);
        }
    }

    public final void q(@NotNull List<SimpleNotificationProto> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        f2b.o("NTF_WuyiHandler", "[onNotificationRemovedFromWatch] --> keys=" + list);
        for (SimpleNotificationProto simpleNotificationProto : list) {
            NotificationProcessor notificationProcessor = mProcessor;
            if (notificationProcessor != null) {
                String key = simpleNotificationProto.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "getKey(...)");
                notificationProcessor.cancelNotification(key);
            }
        }
    }

    public final void r(@NotNull String key) {
        SingleValueStream<SuccessOrFailure> singleValueStreamTriggerNotificationAction;
        Intrinsics.checkNotNullParameter(key, "key");
        NotificationProcessor notificationProcessor = mProcessor;
        if (notificationProcessor == null || (singleValueStreamTriggerNotificationAction = notificationProcessor.triggerNotificationAction(key, new ArrayList())) == null) {
            return;
        }
        singleValueStreamTriggerNotificationAction.subscribe(new Function1() { // from class: com.oplus.aiunit.vision.y1d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return b2d.s((SuccessOrFailure) obj);
            }
        });
    }

    public final void t() {
        NotificationOffloadingModel offloadingModel;
        NotificationProcessor notificationProcessor = mProcessor;
        if (notificationProcessor == null || (offloadingModel = notificationProcessor.getOffloadingModel()) == null) {
            return;
        }
        offloadingModel.refreshActiveNotifications();
    }
}
