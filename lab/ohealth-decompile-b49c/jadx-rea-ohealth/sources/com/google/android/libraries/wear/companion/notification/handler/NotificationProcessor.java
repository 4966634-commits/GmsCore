package com.google.android.libraries.wear.companion.notification.handler;

import android.annotation.TargetApi;
import android.service.notification.StatusBarNotification;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.notification.offloading.NotificationOffloadingModel;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001:\u0001#J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\bH'J\b\u0010\u0010\u001a\u00020\u000eH&J\u0014\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0012H&J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u00122\u0006\u0010\u0017\u001a\u00020\u0018H&J&\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u00122\u0006\u0010\u001a\u001a\u00020\u001b2\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH&J\u000e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00160\u0012H'J\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00160\u00122\u0006\u0010!\u001a\u00020\u001bH&J\u000e\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00160\u0012H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078&X§\u0004¢\u0006\f\u0012\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006$À\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/notification/handler/NotificationProcessor;", "", "offloadingModel", "Lcom/google/android/libraries/wear/companion/notification/offloading/NotificationOffloadingModel;", "getOffloadingModel", "()Lcom/google/android/libraries/wear/companion/notification/offloading/NotificationOffloadingModel;", "notificationOffloading", "Lcom/google/android/libraries/wear/common/stream/ValueStream;", "", "getNotificationOffloading$annotations", "()V", "getNotificationOffloading", "()Lcom/google/android/libraries/wear/common/stream/ValueStream;", "shouldOffloadNotification", "", "value", "flushNotificationsQueue", "getActiveNotifications", "Lcom/google/android/libraries/wear/common/stream/SingleValueStream;", "", "Landroid/service/notification/StatusBarNotification;", "requestListenerHints", "Lcom/google/android/libraries/wear/common/result/SuccessOrFailure;", "hints", "", "triggerNotificationAction", "intentId", "", "replies", "", "Lcom/google/android/libraries/wear/companion/notification/handler/NotificationProcessor$WatchReply;", "clearRequestedListenerHints", "cancelNotification", "key", "cancelAllNotifications", "WatchReply", "java.com.google.android.libraries.wear.companion.notification.handler_handler"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface NotificationProcessor {

    @PublicApi
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/google/android/libraries/wear/companion/notification/handler/NotificationProcessor$WatchReply;", "", "key", "", "reply", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getKey", "()Ljava/lang/String;", "getReply", "component1", "component2", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "java.com.google.android.libraries.wear.companion.notification.handler_handler"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class WatchReply {

        /* renamed from: zza, reason: from toString */
        private final String key;

        /* renamed from: zzb, reason: from toString */
        private final String reply;

        public WatchReply(String key, String reply) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(reply, "reply");
            this.key = key;
            this.reply = reply;
        }

        public static /* synthetic */ WatchReply copy$default(WatchReply watchReply, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = watchReply.key;
            }
            if ((i & 2) != 0) {
                str2 = watchReply.reply;
            }
            return watchReply.copy(str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* renamed from: component2, reason: from getter */
        public final String getReply() {
            return this.reply;
        }

        public final WatchReply copy(String key, String reply) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(reply, "reply");
            return new WatchReply(key, reply);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WatchReply)) {
                return false;
            }
            WatchReply watchReply = (WatchReply) other;
            return Intrinsics.areEqual(this.key, watchReply.key) && Intrinsics.areEqual(this.reply, watchReply.reply);
        }

        public final String getKey() {
            return this.key;
        }

        public final String getReply() {
            return this.reply;
        }

        public int hashCode() {
            return (this.key.hashCode() * 31) + this.reply.hashCode();
        }

        public String toString() {
            String str = this.key;
            int length = String.valueOf(str).length();
            String str2 = this.reply;
            StringBuilder sb = new StringBuilder(length + 23 + String.valueOf(str2).length() + 1);
            sb.append("WatchReply(key=");
            sb.append(str);
            sb.append(", reply=");
            sb.append(str2);
            sb.append(")");
            return sb.toString();
        }
    }

    @Deprecated(message = "Use offloadingModel.isOffloading")
    static /* synthetic */ void getNotificationOffloading$annotations() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ SingleValueStream triggerNotificationAction$default(NotificationProcessor notificationProcessor, String str, List list, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: triggerNotificationAction");
        }
        if ((i & 2) != 0) {
            list = CollectionsKt.emptyList();
        }
        return notificationProcessor.triggerNotificationAction(str, list);
    }

    SingleValueStream<SuccessOrFailure> cancelAllNotifications();

    SingleValueStream<SuccessOrFailure> cancelNotification(String key);

    @TargetApi(29)
    SingleValueStream<SuccessOrFailure> clearRequestedListenerHints();

    void flushNotificationsQueue();

    SingleValueStream<StatusBarNotification[]> getActiveNotifications();

    ValueStream<Boolean> getNotificationOffloading();

    NotificationOffloadingModel getOffloadingModel();

    SingleValueStream<SuccessOrFailure> requestListenerHints(int hints);

    @Deprecated(message = "Use offloadingModel.attachHandler")
    void shouldOffloadNotification(boolean value);

    SingleValueStream<SuccessOrFailure> triggerNotificationAction(String intentId, List<WatchReply> replies);
}
