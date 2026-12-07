package com.oplus.aiunit.vision;

import android.app.Notification;
import android.app.RemoteInput;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.protobuf.ByteString;
import com.heytap.health.watch.notification.HealthNotificationBean;
import com.heytap.health.watch.notification.NotificationRoomBean;
import com.oplus.aiunit.vision.cb1;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0005\b&\u0018\u0000 $2\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J1\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u0003J\u0015\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u001d2\b\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/oplus/aiunit/vision/a84;", "Lcom/oplus/aiunit/vision/lq9;", "<init>", "()V", "Lcom/heytap/health/watch/notification/HealthNotificationBean;", "hnb", "Landroid/os/Bundle;", "watchPush", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/health/watch/notification/HealthNotificationBean;Landroid/os/Bundle;)Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/heytap/health/watch/notification/HealthNotificationBean;)Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "sbn", "", "k", "(Lcom/heytap/health/watch/notification/HealthNotificationBean;)I", "", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/health/watch/notification/HealthNotificationBean;)Z", "forceGetLarge", "ignoreCache", "Lcom/oplus/aiunit/vision/z74;", "callback", "Lcom/google/protobuf/ByteString;", "j", "(ZZLcom/heytap/health/watch/notification/HealthNotificationBean;Lcom/oplus/aiunit/vision/z74;)Lcom/google/protobuf/ByteString;", "", CmcdData.OBJECT_TYPE_MANIFEST, "", "f", "(Lcom/heytap/health/watch/notification/HealthNotificationBean;)Ljava/lang/String;", "", "char", "g", "(Ljava/lang/CharSequence;)Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public abstract class a84 implements lq9 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public static kwc b;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\r\u0010\fR$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0016R\u0014\u0010\u001c\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0016R\u0014\u0010\u001d\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0016R\u0014\u0010\u001e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0016R\u0014\u0010\u001f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\u0016R\u0014\u0010 \u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\u0016R\u0014\u0010!\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b!\u0010\u0016R\u0014\u0010\"\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010\u0016R\u0014\u0010#\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b#\u0010\u0016R\u0014\u0010$\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b$\u0010\u0016R\u0014\u0010%\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b%\u0010\u0016R\u0014\u0010&\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b&\u0010\u0016R\u0014\u0010'\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b'\u0010\u0016R\u0014\u0010(\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b(\u0010\u0016R\u0014\u0010)\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b)\u0010\u0016R\u0014\u0010*\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b*\u0010\u0016R\u0014\u0010+\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b+\u0010\u0016R\u0014\u0010,\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b,\u0010\u0016R\u0014\u0010-\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b-\u0010\u0016R\u0014\u0010.\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b.\u0010\u0016R\u0014\u0010/\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b/\u0010\u0016R\u0014\u00100\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b0\u0010\u0016R\u0014\u00101\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b1\u0010\u0016R\u0014\u00102\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b2\u0010\u0016R\u0014\u00103\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b3\u0010\u0016R\u0014\u00104\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b4\u0010\u0016R\u0014\u00105\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b5\u0010\u0016R\u0014\u00106\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b6\u0010\u0016R\u0014\u00107\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b7\u0010\u0016R\u0014\u00108\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b8\u0010\u0016R\u0014\u00109\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b9\u0010\u0016R\u0014\u0010:\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b:\u0010\u0016R\u0014\u0010;\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b;\u0010\u0016R\u0014\u0010=\u001a\u00020<8\u0006X\u0086T¢\u0006\u0006\n\u0004\b=\u0010>¨\u0006?"}, d2 = {"Lcom/oplus/aiunit/vision/a84$a;", "", "<init>", "()V", "", "macAddress", "Lcom/oplus/aiunit/vision/a84;", "e", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/a84;", "Lcom/heytap/health/watch/notification/HealthNotificationBean;", "sbn", "b", "(Lcom/heytap/health/watch/notification/HealthNotificationBean;)Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/kwc;", "ability", "Lcom/oplus/aiunit/vision/kwc;", "c", "()Lcom/oplus/aiunit/vision/kwc;", "d", "(Lcom/oplus/aiunit/vision/kwc;)V", "TAG", "Ljava/lang/String;", "PLACE_HOLDER", "KEY_DEFAULT_C", "KEY_F1_COLOR", "KEY_C1", "KEY_C1_COLOR", "KEY_C2", "KEY_C2_COLOR", "KEY_C3", "KEY_C3_COLOR", "KEY_A0", "KEY_ICON", "KEY_EXTERNAL_ICON", "KEY_COMPAT_LEFT_ICON", "KEY_COMPAT_RIGHT_ICON", "KEY_A", "KEY_A1", "KEY_B", "KEY_B_COLOR", "KEY_B0", "KEY_B0_COLOR", "KEY_B1", "KEY_B1_COLOR", "KEY_D1", "KEY_D12", "KEY_D18", "KEY_NOTIFY_LEVEL", "KEY_NOTIFY_FORCE_SHOW", "KEY_F_COLOR", "KEY_TEXTS", "KEY_IMAGES", "TYPE_CENTER", "KEY_BG_COLOR", "KEY_ALL_STEPS", "KEY_CURRENT_STEP", "KEY_PERCENT", "KEY_COUNT_TIME", "KEY_COUNT_TIME_START", "", "NOTIFY_NORMAL", "I", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNotificationEventConverter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationEventConverter.kt\ncom/heytap/health/watch/notification/impl/transceiver/convert/ConverterWorker$Companion\n+ 2 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n*L\n1#1,326:1\n38#2,5:327\n*S KotlinDebug\n*F\n+ 1 NotificationEventConverter.kt\ncom/heytap/health/watch/notification/impl/transceiver/convert/ConverterWorker$Companion\n*L\n169#1:327,5\n*E\n"})
    /* renamed from: com.oplus.aiunit.vision.a84$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String a(@NotNull HealthNotificationBean sbn) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(sbn, "sbn");
            if (cb1.INSTANCE.p(sbn)) {
                String string = jf8.a().getString(com.heytap.health.watch.notification.impl.R$string.notification_regex_with_wechat_unread_count);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                Matcher matcher = Pattern.compile(string).matcher(sbn.getContent());
                String strReplaceFirst = (matcher.find() && matcher.start() == 0) ? new Regex(string).replaceFirst(sbn.getContent(), "") : null;
                return strReplaceFirst == null ? sbn.getContent() : strReplaceFirst;
            }
            if (!Intrinsics.areEqual("com.coloros.weather.service", sbn.getPackageName())) {
                return sbn.getContent();
            }
            String string2 = jf8.a().getResources().getString(com.heytap.health.watch.notification.impl.R$string.weather_notice);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }

        @NotNull
        public final String b(@NotNull HealthNotificationBean sbn) {
            String strReplace;
            Intrinsics.checkNotNullParameter(sbn, "sbn");
            if (!cb1.INSTANCE.j(sbn)) {
                return sbn.getTitle();
            }
            Context contextA = jf8.a();
            String title = sbn.getTitle();
            String string = contextA.getString(com.heytap.health.watch.notification.impl.R$string.notification_regex_with_qq_unread_count);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            if (Pattern.compile(string).matcher(title).find()) {
                strReplace = new Regex(string).replace(title, "");
            } else {
                String string2 = contextA.getString(com.heytap.health.watch.notification.impl.R$string.notification_regex_with_qq_unread_max_count);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                strReplace = Pattern.compile(string2).matcher(title).find() ? new Regex(string2).replace(title, "") : null;
            }
            return strReplace == null ? title : strReplace;
        }

        @Nullable
        public final kwc c() {
            return a84.b;
        }

        public final void d(@Nullable kwc kwcVar) {
            a84.b = kwcVar;
        }

        @NotNull
        public final a84 e(@NotNull String macAddress) {
            Intrinsics.checkNotNullParameter(macAddress, "macAddress");
            d(mwc.a(macAddress));
            kwc kwcVarC = c();
            if (kwcVarC != null && kwcVarC.t6()) {
                f2b.o("NTF_Converter", "updateWorker: IWatchConverterWorker");
                return new qy9();
            }
            kwc kwcVarC2 = c();
            if (kwcVarC2 != null && kwcVarC2.h1()) {
                f2b.o("NTF_Converter", "updateWorker: Watch4ProtocolConverterWorker");
                return new nso();
            }
            kwc kwcVarC3 = c();
            if (kwcVarC3 != null && kwcVarC3.P1()) {
                f2b.o("NTF_Converter", "updateWorker: WuyiConverterWorker");
                return new a0q();
            }
            kwc kwcVarC4 = c();
            if (kwcVarC4 != null && kwcVarC4.N5()) {
                f2b.o("NTF_Converter", "updateWorker: BleConverterWorker");
                return new tn1();
            }
            Object objC = c();
            if (objC != null) {
                if (!(objC instanceof uv5)) {
                    throw new RuntimeException(objC + " not is " + uv5.class.getCanonicalName());
                }
                uv5 uv5Var = (uv5) objC;
                if (uv5Var.B4() && !uv5Var.a9()) {
                    f2b.o("NTF_Converter", "updateWorker: EmptyConverterWorker");
                    return new zv6();
                }
            }
            f2b.o("NTF_Converter", "updateWorker: NormalConverterWorker");
            return new bwc();
        }

        public Companion() {
        }
    }

    @NotNull
    public final String f(@NotNull HealthNotificationBean sbn) {
        String appName;
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        NotificationRoomBean notificationRoomBeanR = com.heytap.health.watch.notification.impl.whitelist.a.a.r(sbn.getPackageName());
        return (notificationRoomBeanR == null || (appName = notificationRoomBeanR.getAppName()) == null) ? "" : appName;
    }

    @NotNull
    public final String g(@Nullable CharSequence charSequence) {
        return (charSequence == null || charSequence.length() == 0) ? "" : charSequence.toString();
    }

    @Nullable
    public abstract MessageEvent h(@NotNull HealthNotificationBean hnb, @NotNull Bundle watchPush);

    @Nullable
    public abstract MessageEvent i(@NotNull HealthNotificationBean hnb);

    @NotNull
    public ByteString j(boolean forceGetLarge, boolean ignoreCache, @NotNull HealthNotificationBean hnb, @Nullable z74 callback) throws PackageManager.NameNotFoundException {
        Intrinsics.checkNotNullParameter(hnb, "hnb");
        boolean z = false;
        if (!ignoreCache && a1d.i(a1d.a, hnb.getKey(), 0, 2, null) != null) {
            ByteString EMPTY = ByteString.EMPTY;
            Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
            return EMPTY;
        }
        a1d a1dVar = a1d.a;
        Bitmap bitmapJ = a1dVar.j(hnb, forceGetLarge);
        kwc kwcVar = b;
        if (kwcVar != null && kwcVar.O0()) {
            z = true;
        }
        kwc kwcVar2 = b;
        byte[] bArrJ6 = kwcVar2 != null ? kwcVar2.j6(bitmapJ) : null;
        if (bArrJ6 == null) {
            ByteString EMPTY2 = ByteString.EMPTY;
            Intrinsics.checkNotNullExpressionValue(EMPTY2, "EMPTY");
            return EMPTY2;
        }
        if (z && callback != null) {
            callback.a(bArrJ6, bitmapJ.getWidth(), bitmapJ.getHeight());
        }
        ByteString byteStringCopyFrom = ByteString.copyFrom(bArrJ6);
        String key = hnb.getKey();
        Intrinsics.checkNotNull(byteStringCopyFrom);
        a1dVar.o(key, byteStringCopyFrom);
        return byteStringCopyFrom;
    }

    public final int k(@NotNull HealthNotificationBean sbn) {
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        if (Intrinsics.areEqual("com.tencent.mm", sbn.getPackageName())) {
            return 1;
        }
        cb1.Companion companion = cb1.INSTANCE;
        if (companion.j(sbn)) {
            return 2;
        }
        qyc qycVar = qyc.a;
        if (qycVar.e(sbn.getPackageName())) {
            return 3;
        }
        if (qycVar.g(sbn.getPackageName())) {
            return 4;
        }
        return companion.l(sbn) ? 5 : 0;
    }

    public final boolean l(@NotNull HealthNotificationBean sbn) {
        Notification.CarExtender.UnreadConversation unreadConversation;
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        if (sbn.getOrigin() instanceof StatusBarNotification) {
            Object origin = sbn.getOrigin();
            Intrinsics.checkNotNull(origin, "null cannot be cast to non-null type android.service.notification.StatusBarNotification");
            Notification notification = ((StatusBarNotification) origin).getNotification();
            if (Intrinsics.areEqual("com.tencent.mm", sbn.getPackageName()) && (unreadConversation = new Notification.CarExtender(notification).getUnreadConversation()) != null && unreadConversation.getReplyPendingIntent() != null) {
                f2b.o("NTF_NotificationListenerUtil", "[isNotificationHasRemoteInput] --> wechat with carExt");
                return true;
            }
            Notification.Action[] actionArr = notification.actions;
            if (actionArr == null) {
                return false;
            }
            for (Notification.Action action : actionArr) {
                RemoteInput[] remoteInputs = action.getRemoteInputs();
                if (action.actionIntent != null && remoteInputs != null) {
                    Iterator it = ArrayIteratorKt.iterator(remoteInputs);
                    boolean z = false;
                    while (it.hasNext()) {
                        if (((RemoteInput) it.next()).getAllowFreeFormInput()) {
                            z = true;
                        }
                    }
                    if (z) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public void m() {
        f2b.o("NTF_Converter", "[reSync] --> ");
        lo4.deviceMultiple.messageApi.j(lo4.managerApi.m(), new MessageEvent(2, 206, null));
    }
}
