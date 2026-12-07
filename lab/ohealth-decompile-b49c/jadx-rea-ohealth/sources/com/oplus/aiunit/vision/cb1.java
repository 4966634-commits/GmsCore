package com.oplus.aiunit.vision;

import android.app.Notification;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.device_data_sync.data_sync.IDeviceWearStatusService;
import com.heytap.health.devicemanager.processor.bean.OobeStatusBean;
import com.heytap.health.watch.notification.HealthNotificationBean;
import com.heytap.health.watch.notification.impl.module.NotificationModule;
import com.oplus.aiunit.vision.ryc;
import com.oplus.aiunit.vision.tq5;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \r2\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0003R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/cb1;", "", "<init>", "()V", "", "macAddress", "", "g", "(Ljava/lang/String;)V", "Lcom/heytap/health/watch/notification/HealthNotificationBean;", "sbn", "", "fromReceive", "c", "(Lcom/heytap/health/watch/notification/HealthNotificationBean;Z)Z", "d", "(Lcom/heytap/health/watch/notification/HealthNotificationBean;)Z", "e", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/watch/notification/HealthNotificationBean;", "lastSbn", "Lcom/oplus/aiunit/vision/kwc;", "Lcom/oplus/aiunit/vision/kwc;", "ability", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNotificationIntercept.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationIntercept.kt\ncom/heytap/health/watch/notification/impl/transceiver/BaseInterceptWorker\n+ 2 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n*L\n1#1,638:1\n38#2,5:639\n*S KotlinDebug\n*F\n+ 1 NotificationIntercept.kt\ncom/heytap/health/watch/notification/impl/transceiver/BaseInterceptWorker\n*L\n480#1:639,5\n*E\n"})
/* loaded from: classes2.dex */
public final class cb1 {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public HealthNotificationBean lastSbn;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public kwc ability;

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b!\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\bJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\bJ!\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\bJ\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u0013J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\bJ\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001b\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\bJ\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\bJ3\u0010!\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b#\u0010\bR\u0014\u0010%\u001a\u00020$8\u0006X\u0086T¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010'\u001a\u00020$8\u0002X\u0082T¢\u0006\u0006\n\u0004\b'\u0010&R\u0014\u0010(\u001a\u00020$8\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010&R\u0014\u0010)\u001a\u00020$8\u0002X\u0082T¢\u0006\u0006\n\u0004\b)\u0010&R\u0014\u0010*\u001a\u00020$8\u0002X\u0082T¢\u0006\u0006\n\u0004\b*\u0010&R\u0014\u0010+\u001a\u00020$8\u0002X\u0082T¢\u0006\u0006\n\u0004\b+\u0010&R\u0014\u0010,\u001a\u00020$8\u0002X\u0082T¢\u0006\u0006\n\u0004\b,\u0010&R\u0014\u0010-\u001a\u00020$8\u0002X\u0082T¢\u0006\u0006\n\u0004\b-\u0010&R\u0014\u0010.\u001a\u00020$8\u0002X\u0082T¢\u0006\u0006\n\u0004\b.\u0010&R\u0014\u0010/\u001a\u00020$8\u0006X\u0086T¢\u0006\u0006\n\u0004\b/\u0010&R\u0014\u00100\u001a\u00020$8\u0006X\u0086T¢\u0006\u0006\n\u0004\b0\u0010&R\u0014\u00101\u001a\u00020$8\u0006X\u0086T¢\u0006\u0006\n\u0004\b1\u0010&R\u0014\u00102\u001a\u00020$8\u0006X\u0086T¢\u0006\u0006\n\u0004\b2\u0010&R\u0014\u00103\u001a\u00020$8\u0006X\u0086T¢\u0006\u0006\n\u0004\b3\u0010&R\u0014\u00104\u001a\u00020$8\u0006X\u0086T¢\u0006\u0006\n\u0004\b4\u0010&R\u0014\u00105\u001a\u00020$8\u0006X\u0086T¢\u0006\u0006\n\u0004\b5\u0010&R\u0014\u00106\u001a\u00020$8\u0006X\u0086T¢\u0006\u0006\n\u0004\b6\u0010&R\u0014\u00107\u001a\u00020$8\u0002X\u0082T¢\u0006\u0006\n\u0004\b7\u0010&R\u0014\u00108\u001a\u00020$8\u0002X\u0082T¢\u0006\u0006\n\u0004\b8\u0010&R\u0014\u00109\u001a\u00020$8\u0002X\u0082T¢\u0006\u0006\n\u0004\b9\u0010&R\u0014\u0010:\u001a\u00020$8\u0002X\u0082T¢\u0006\u0006\n\u0004\b:\u0010&R\u0014\u0010;\u001a\u00020$8\u0002X\u0082T¢\u0006\u0006\n\u0004\b;\u0010&R\u0014\u0010<\u001a\u00020$8\u0002X\u0082T¢\u0006\u0006\n\u0004\b<\u0010&R\u0014\u0010=\u001a\u00020$8\u0002X\u0082T¢\u0006\u0006\n\u0004\b=\u0010&R\u0014\u0010>\u001a\u00020$8\u0002X\u0082T¢\u0006\u0006\n\u0004\b>\u0010&R\u0014\u0010?\u001a\u00020$8\u0002X\u0082T¢\u0006\u0006\n\u0004\b?\u0010&R\u0014\u0010@\u001a\u00020$8\u0002X\u0082T¢\u0006\u0006\n\u0004\b@\u0010&R\u0014\u0010A\u001a\u00020$8\u0002X\u0082T¢\u0006\u0006\n\u0004\bA\u0010&R\u0014\u0010B\u001a\u00020$8\u0002X\u0082T¢\u0006\u0006\n\u0004\bB\u0010&R\u0014\u0010C\u001a\u00020$8\u0002X\u0082T¢\u0006\u0006\n\u0004\bC\u0010&R\u0014\u0010D\u001a\u00020$8\u0006X\u0086T¢\u0006\u0006\n\u0004\bD\u0010&¨\u0006E"}, d2 = {"Lcom/oplus/aiunit/vision/cb1$a;", "", "<init>", "()V", "Lcom/heytap/health/watch/notification/HealthNotificationBean;", "sbn", "", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/health/watch/notification/HealthNotificationBean;)Z", TtmlNode.TAG_P, "j", "", "flags", "g", "(I)Z", "hbn", "q", "lastSbn", "c", "(Lcom/heytap/health/watch/notification/HealthNotificationBean;Lcom/heytap/health/watch/notification/HealthNotificationBean;)Z", "k", "Landroid/app/Notification;", "notification", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/app/Notification;)Z", "o", "n", "e", CmcdData.STREAMING_FORMAT_HLS, "f", "", DBHealthReviewPlan.TITLE, DataCollection.CONTENT, CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/heytap/health/watch/notification/HealthNotificationBean;Lcom/heytap/health/watch/notification/HealthNotificationBean;Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z", "d", "", "TAG", "Ljava/lang/String;", "RANKER_GROUP", "OPPO_TT_PUSH_CHANNEL_ID", "OPPO_TT_PUSH_CHANNEL_ID_2", "PKG_TEAM_TALK", "PKG_CHANNEL_OPPO_TT_REPLY", "PKG_CHANNEL_WX_DOWNLOAD", "SKYPE_PKG_NAME", "PKG_CHALLEGRAM", "WHATSAPP_CALL_GROUP", "PKG_LINE", "PKG_WECHAT", "PKG_WHATSAPP", "PKG_MESSENGER", "PKG_DING_TALK", "PKG_VIBER", "PKG_ZALO", "PKG_KIKI", "PKG_BEECHAT", "PKG_BEECHAT_2", "MANUFACTURER_DAISY", "DAISY_REDUNDANT_MISSED_CALL_STR", "PKG_QQ", "PKG_QQ_LITE", "PKG_QQ_TIM", "PKG_OASISFENG_NEVO", "PKG_WINTHESHOW_QUICKREPLY", "PKG_NOTIFICATION_PLUGIN", "PKG_YT_MUSIC", "PKG_WYNK_MUSIC", "PKG_CLOCK", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.cb1$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean c(HealthNotificationBean sbn, HealthNotificationBean lastSbn) {
            if (sbn.getOrigin() instanceof StatusBarNotification) {
                Object origin = sbn.getOrigin();
                Intrinsics.checkNotNull(origin, "null cannot be cast to non-null type android.service.notification.StatusBarNotification");
                Notification notification = ((StatusBarNotification) origin).getNotification();
                if ((notification != null ? notification.extras : null) == null) {
                    f2b.v("NTF_Intercept", "Note: notification or extras null refuse");
                    return true;
                }
                if (i(notification)) {
                    f2b.v("NTF_Intercept", "Note: extra progress refuse");
                    return true;
                }
                if (e(notification)) {
                    f2b.v("NTF_Intercept", "Note: is music filter and refuse");
                    return true;
                }
                if (k(sbn)) {
                    f2b.v("NTF_Intercept", "Note: is rank group refuse");
                    return true;
                }
                if (o(sbn, lastSbn)) {
                    f2b.v("NTF_Intercept", "Note: is special app  refuse");
                    return true;
                }
            }
            if (g(sbn.getFlags())) {
                f2b.v("NTF_Intercept", "Note: notification on going refuse");
                return true;
            }
            if (!q(sbn)) {
                return false;
            }
            f2b.o("NTF_Intercept", "Note: ytMusic return");
            return true;
        }

        public final boolean d(HealthNotificationBean sbn) {
            if (qyc.a.e(sbn.getPackageName())) {
                f2b.o("NTF_Intercept", "missed call, filter it");
                return true;
            }
            String MANUFACTURER = Build.MANUFACTURER;
            Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
            if (!StringsKt.equals(StringsKt.trim((CharSequence) MANUFACTURER).toString(), "HUAWEI", true) || !TextUtils.equals("未接来电", sbn.getTitle()) || !TextUtils.equals("未接来电", sbn.getContent())) {
                return false;
            }
            f2b.o("NTF_Intercept", "DAISY missed call, filter it");
            return true;
        }

        public final boolean e(Notification notification) {
            return TextUtils.equals(HealthNotificationBean.INSTANCE.e(notification.extras, NotificationCompat.EXTRA_TEMPLATE), Notification.MediaStyle.class.getName());
        }

        public final boolean f(HealthNotificationBean sbn) {
            String channelId = sbn.getChannelId();
            if (TextUtils.equals(sbn.getPackageName(), "com.teamtalk.im") && StringsKt.startsWith$default(channelId, "com.oppo.im_client", false, 2, (Object) null)) {
                return true;
            }
            return TextUtils.equals(sbn.getPackageName(), "com.tencent.mm") && Intrinsics.areEqual(channelId, "reminder_channel_id");
        }

        public final boolean g(int flags) {
            return (flags & 34) != 0;
        }

        public final boolean h(HealthNotificationBean sbn) {
            String channelId = sbn.getChannelId();
            return TextUtils.equals(sbn.getPackageName(), "com.teamtalk.im") && (StringsKt.startsWith$default(channelId, "yzj_notification_channel_update_app", false, 2, (Object) null) || StringsKt.startsWith$default(channelId, "yzj_notification_channel_others", false, 2, (Object) null));
        }

        public final boolean i(Notification notification) {
            Bundle bundle = notification.extras;
            return Intrinsics.areEqual("progress", notification.category) || (bundle != null ? bundle.getInt(NotificationCompat.EXTRA_PROGRESS_MAX, 0) : 0) > 0;
        }

        public final boolean j(@NotNull HealthNotificationBean sbn) {
            Intrinsics.checkNotNullParameter(sbn, "sbn");
            return Intrinsics.areEqual(sbn.getPackageName(), "com.tencent.mobileqq") || Intrinsics.areEqual(sbn.getPackageName(), "com.tencent.qqlite") || Intrinsics.areEqual(sbn.getPackageName(), "com.tencent.tim");
        }

        public final boolean k(HealthNotificationBean sbn) {
            return TextUtils.equals(sbn.getTag(), "ranker_group") || StringsKt.contains$default((CharSequence) sbn.getKey(), (CharSequence) "ranker_group", false, 2, (Object) null) || (sbn.getGroupKey().length() > 0 && (sbn.getFlags() & 512) != 0);
        }

        public final boolean l(@NotNull HealthNotificationBean sbn) {
            Intrinsics.checkNotNullParameter(sbn, "sbn");
            return Intrinsics.areEqual("com.android.systemui", sbn.getPackageName()) && Intrinsics.areEqual("ENVELOPE", sbn.getChannelId()) && StringsKt.contains$default((CharSequence) sbn.getTag(), (CharSequence) "WeChatEnvelopeHandler", false, 2, (Object) null);
        }

        public final boolean m(HealthNotificationBean sbn, HealthNotificationBean lastSbn, CharSequence title, CharSequence content) {
            if (qyc.a.e(lastSbn.getPackageName()) && TextUtils.equals(lastSbn.getPackageName(), sbn.getPackageName()) && TextUtils.equals(lastSbn.getKey(), sbn.getKey()) && TextUtils.equals(lastSbn.getTitle(), title) && TextUtils.equals(lastSbn.getContent(), content) && sbn.getPostTimeMillis() - lastSbn.getPostTimeMillis() < 500) {
                f2b.o("NTF_Intercept", "redundant missed call, filter it");
                return true;
            }
            String MANUFACTURER = Build.MANUFACTURER;
            Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
            if (!StringsKt.equals(StringsKt.trim((CharSequence) MANUFACTURER).toString(), "HUAWEI", true) || !TextUtils.equals("未接来电", title) || !TextUtils.equals("未接来电", content)) {
                return false;
            }
            f2b.o("NTF_Intercept", "DAISY redundant missed call, filter it");
            return true;
        }

        public final boolean n(HealthNotificationBean sbn) {
            String str;
            if (Intrinsics.areEqual("org.thunderdog.challegram", sbn.getPackageName()) && sbn.getId() == 2) {
                f2b.v("NTF_Intercept", "[isSpecialApp] challegram special case,and return.");
                return true;
            }
            if (Intrinsics.areEqual("com.skype.rover", sbn.getPackageName()) && 513 == sbn.getFlags()) {
                f2b.v("NTF_Intercept", "[isSpecialApp] skype special case,and return.");
                return true;
            }
            if (Intrinsics.areEqual("com.whatsapp", sbn.getPackageName()) && TextUtils.isEmpty(sbn.getTag())) {
                if (sbn.getOrigin() instanceof StatusBarNotification) {
                    Object origin = sbn.getOrigin();
                    Intrinsics.checkNotNull(origin, "null cannot be cast to non-null type android.service.notification.StatusBarNotification");
                    str = ((StatusBarNotification) origin).getNotification().category;
                } else {
                    str = null;
                }
                if (!Intrinsics.areEqual(str, NotificationCompat.CATEGORY_MISSED_CALL)) {
                    f2b.v("NTF_Intercept", "[isSpecialApp] whatapp special case,and return.");
                    return true;
                }
            }
            if (Intrinsics.areEqual("kik.android", sbn.getPackageName()) && sbn.getId() == 0) {
                f2b.v("NTF_Intercept", "[isSpecialApp] kiKi special case,and return.");
                return true;
            }
            if (Intrinsics.areEqual("com.google.android.gm", sbn.getPackageName()) && sbn.getId() == 0) {
                f2b.v("NTF_Intercept", "[isSpecialApp] Gmail special case,and return.");
                return true;
            }
            if (Intrinsics.areEqual("jp.naver.line.android", sbn.getPackageName()) && !Intrinsics.areEqual("NOTIFICATION_TAG_MESSAGE", sbn.getTag())) {
                f2b.v("NTF_Intercept", "[isSpecialApp] Line special case,and return.");
                return true;
            }
            if ((!Intrinsics.areEqual("com.beeplabs.beechat", sbn.getPackageName()) && !Intrinsics.areEqual("com.beeplabs.beechat2", sbn.getPackageName())) || sbn.getId() != 1) {
                return false;
            }
            f2b.v("NTF_Intercept", "[isSpecialApp] BeeChat special case,and return.");
            return true;
        }

        public final boolean o(HealthNotificationBean sbn, HealthNotificationBean lastSbn) {
            String title;
            String content;
            if (n(sbn)) {
                return true;
            }
            if (sbn.getOrigin() instanceof StatusBarNotification) {
                HealthNotificationBean.Companion companion = HealthNotificationBean.INSTANCE;
                Object origin = sbn.getOrigin();
                Intrinsics.checkNotNull(origin, "null cannot be cast to non-null type android.service.notification.StatusBarNotification");
                title = companion.e(((StatusBarNotification) origin).getNotification().extras, NotificationCompat.EXTRA_TITLE);
            } else {
                title = sbn.getTitle();
            }
            if (sbn.getOrigin() instanceof StatusBarNotification) {
                HealthNotificationBean.Companion companion2 = HealthNotificationBean.INSTANCE;
                Object origin2 = sbn.getOrigin();
                Intrinsics.checkNotNull(origin2, "null cannot be cast to non-null type android.service.notification.StatusBarNotification");
                content = companion2.e(((StatusBarNotification) origin2).getNotification().extras, NotificationCompat.EXTRA_TEXT);
            } else {
                content = sbn.getContent();
            }
            if (TextUtils.isEmpty(title) && TextUtils.isEmpty(content)) {
                f2b.v("NTF_Intercept", "[isSpecialApp] title&content is  null");
                return true;
            }
            if (qyc.a.g(sbn.getPackageName()) && TextUtils.isEmpty(content)) {
                f2b.v("NTF_Intercept", "[isSpecialApp] MMS special case,and return.");
                return true;
            }
            if (xim.z() && TextUtils.equals(title, "GroupSummary")) {
                f2b.v("NTF_Intercept", "[isSpecialApp] mi,GroupSummary");
                return true;
            }
            if (h(sbn)) {
                f2b.v("NTF_Intercept", "[isSpecialApp] oppo TT download  refuse");
                return true;
            }
            if (f(sbn)) {
                f2b.v("NTF_Intercept", "[isSpecialApp] channel need filter.and refuse");
                return true;
            }
            if (lastSbn == null || !cb1.INSTANCE.m(sbn, lastSbn, title, content)) {
                return false;
            }
            f2b.v("NTF_Intercept", "[isSpecialApp] isRedundantMissedCall filter.and refuse");
            return true;
        }

        public final boolean p(@NotNull HealthNotificationBean sbn) {
            Intrinsics.checkNotNullParameter(sbn, "sbn");
            return Intrinsics.areEqual(sbn.getPackageName(), "com.oasisfeng.nevo") || Intrinsics.areEqual(sbn.getPackageName(), "com.wintheshow.quickreply") || Intrinsics.areEqual(sbn.getPackageName(), "com.vincentw.notificationplugin") || Intrinsics.areEqual(sbn.getPackageName(), "com.tencent.mm");
        }

        public final boolean q(@NotNull HealthNotificationBean hbn) {
            Intrinsics.checkNotNullParameter(hbn, "hbn");
            if ((!Intrinsics.areEqual(hbn.getPackageName(), "com.google.android.apps.youtube.music") && !Intrinsics.areEqual(hbn.getPackageName(), "com.bsbportal.music")) || !(hbn.getOrigin() instanceof StatusBarNotification)) {
                return false;
            }
            Object origin = hbn.getOrigin();
            Intrinsics.checkNotNull(origin, "null cannot be cast to non-null type android.service.notification.StatusBarNotification");
            return ((StatusBarNotification) origin).getNotification().audioAttributes.getContentType() == 4;
        }

        public Companion() {
        }
    }

    public static final void f(cb1 cb1Var, Integer num) {
        if (num != null && num.intValue() == 1) {
            cb1Var.b();
        }
    }

    public final void b() {
        f2b.o("NTF_Intercept", "doSend");
        hnh.m("ntf_service").D("has_send_intercept", true);
        Context contextA = jf8.a();
        int i = com.heytap.health.watch.notification.impl.R$string.notification_intercept_tips_title;
        String string = contextA.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = contextA.getString(com.heytap.health.watch.notification.impl.R$string.notification_intercept_tips_content_phone_2);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        ryc.Companion aVar = ryc.INSTANCE;
        aVar.c(string, string2, 321234);
        String string3 = contextA.getString(i);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String string4 = contextA.getString(com.heytap.health.watch.notification.impl.R$string.notification_intercept_tips_content_watch_2);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        aVar.e(string3, string4, 321234);
        aVar.f(true);
    }

    public final boolean c(@NotNull HealthNotificationBean sbn, boolean fromReceive) {
        Boolean boolValueOf;
        HealthNotificationBean healthNotificationBean;
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        if (fromReceive) {
            f2b.c("NTF_Intercept", "intercept: ignore connect status");
        } else {
            if (!lo4.managerApi.isCurrentConnected()) {
                f2b.v("NTF_Intercept", "node is null");
                return true;
            }
            OobeStatusBean value = lo4.deviceMultiple.nodeApi.j(tq5.a.c).getValue();
            if (value != null && !value.isOobeFinish()) {
                f2b.v("NTF_Intercept", "oobe not finish");
                return true;
            }
        }
        Object obj = this.ability;
        if (obj == null) {
            boolValueOf = null;
        } else {
            if (!(obj instanceof uv5)) {
                throw new RuntimeException(obj + " not is " + uv5.class.getCanonicalName());
            }
            uv5 uv5Var = (uv5) obj;
            boolValueOf = Boolean.valueOf(uv5Var.B4() && !uv5Var.a9());
        }
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolValueOf, bool)) {
            f2b.o("NTF_Intercept", "intercept: wearos 1 ,return ");
            return true;
        }
        com.heytap.health.watch.notification.impl.whitelist.a aVar = com.heytap.health.watch.notification.impl.whitelist.a.a;
        boolean zL = aVar.l("main_switch");
        f2b.o("NTF_Intercept", "intercept: mainSwitch=" + zL);
        if (!zL) {
            return true;
        }
        boolean zL2 = aVar.l("screen_on_push");
        d0d d0dVar = d0d.a;
        Context contextA = jf8.a();
        Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
        boolean zB = d0dVar.b(contextA);
        f2b.o("NTF_Intercept", "intercept: screenOnSwitch=" + zL2 + ", screenOffOrLocked=" + zB);
        if (!zB) {
            kwc kwcVar = this.ability;
            if (kwcVar == null || !kwcVar.t6()) {
                if (!zL2) {
                    e();
                    return true;
                }
            } else if (!qyc.a.e(sbn.getPackageName())) {
                return true;
            }
        }
        kwc kwcVar2 = this.ability;
        if (kwcVar2 != null && kwcVar2.L3() && !aVar.l("wrist_off_push")) {
            NotificationModule notificationModule = NotificationModule.a;
            if (notificationModule.r() != 1) {
                f2b.o("NTF_Intercept", "intercept: wearStatus=" + notificationModule.r());
                return true;
            }
        }
        if (!fromReceive) {
            kwc kwcVar3 = this.ability;
            Boolean boolValueOf2 = kwcVar3 != null ? Boolean.valueOf(kwcVar3.t6()) : null;
            if ((sbn.getOrigin() instanceof StatusBarNotification) && (healthNotificationBean = this.lastSbn) != null && healthNotificationBean.repeat(sbn) && !Intrinsics.areEqual(boolValueOf2, bool)) {
                f2b.o("NTF_Intercept", "intercept: repeat with last sbn");
                return true;
            }
        }
        if (d(sbn)) {
            f2b.o("NTF_Intercept", "intercept: repeated gmail ");
            return true;
        }
        kwc kwcVar4 = this.ability;
        if (kwcVar4 != null && kwcVar4.Z2()) {
            Companion companion = INSTANCE;
            if (companion.g(sbn.getFlags())) {
                f2b.o("NTF_Intercept", "WearOSWuyiStub intercept: ongoing return");
                return true;
            }
            if (companion.q(sbn)) {
                f2b.o("NTF_Intercept", "WearOSWuyiStub intercept: ytMusic return");
                return true;
            }
        } else if (INSTANCE.c(sbn, this.lastSbn)) {
            return true;
        }
        kwc kwcVar5 = this.ability;
        if (kwcVar5 != null && kwcVar5.A3() && INSTANCE.d(sbn)) {
            f2b.o("NTF_Intercept", "intercept:  watch bt mode,  ignore miss call");
            return true;
        }
        if (INSTANCE.l(sbn)) {
            kwc kwcVar6 = this.ability;
            if (kwcVar6 == null || !kwcVar6.K3()) {
                this.lastSbn = sbn;
                return false;
            }
            f2b.o("NTF_Intercept", "intercept: rx watch ignore redPackage");
            return true;
        }
        kwc kwcVar7 = this.ability;
        if (kwcVar7 == null || !kwcVar7.o6()) {
            kwc kwcVar8 = this.ability;
            if (kwcVar8 != null && kwcVar8.P1()) {
                this.lastSbn = sbn;
                return false;
            }
            boolean zL3 = aVar.l(sbn.getPackageName());
            f2b.o("NTF_Intercept", "intercept: packageSwitch=" + zL3);
            if (!zL3) {
                return true;
            }
        }
        this.lastSbn = sbn;
        return false;
    }

    public final boolean d(HealthNotificationBean sbn) {
        return sbn.repeatGmail(mxc.a.p(sbn.getKey()));
    }

    public final void e() {
        ryc.Companion aVar = ryc.INSTANCE;
        if (aVar.b()) {
            return;
        }
        if (hnh.m("ntf_service").h("has_send_intercept", false)) {
            f2b.o("NTF_Intercept", "sendInterceptMessage: already send");
            aVar.f(true);
            return;
        }
        OobeStatusBean value = lo4.deviceMultiple.nodeApi.j(lo4.managerApi.m()).getValue();
        if (value == null || !value.isOobeFinish()) {
            return;
        }
        if (com.heytap.health.watch.notification.impl.whitelist.a.a.l("wrist_off_push")) {
            b();
            return;
        }
        Object objNavigation = u1.c().a("/wearing/watch/DeviceWearStatusService").navigation();
        Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.device_data_sync.data_sync.IDeviceWearStatusService");
        ((IDeviceWearStatusService) objNavigation).n0(new ci3() { // from class: com.oplus.aiunit.vision.bb1
            @Override // com.oplus.aiunit.vision.ci3
            public final void onResult(Object obj) {
                cb1.f(this.a, (Integer) obj);
            }
        });
    }

    public final void g(@NotNull String macAddress) {
        Intrinsics.checkNotNullParameter(macAddress, "macAddress");
        f2b.c("NTF_Intercept", "updateWorker: " + macAddress);
        this.ability = mwc.a(macAddress);
    }
}
