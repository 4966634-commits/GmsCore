package com.oplus.aiunit.vision;

import android.bluetooth.BluetoothManager;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import androidx.core.app.NotificationCompat;
import androidx.core.content.PermissionChecker;
import androidx.core.graphics.drawable.DrawableKt;
import androidx.core.view.ViewCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.protobuf.ByteString;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.dataShare.StravaActivity;
import com.heytap.health.ntf.proto.ChatMessageProto;
import com.heytap.health.ntf.proto.DismissNotificationProto;
import com.heytap.health.ntf.proto.Extend;
import com.heytap.health.ntf.proto.ExtendCommon;
import com.heytap.health.ntf.proto.ImagesElement;
import com.heytap.health.ntf.proto.MsgPictureProto;
import com.heytap.health.ntf.proto.NotificationStyleProto;
import com.heytap.health.ntf.proto.ParsedNotificationProto;
import com.heytap.health.ntf.proto.ProcessInfo;
import com.heytap.health.ntf.proto.SeedingCardStyleProto;
import com.heytap.health.ntf.proto.SimpleNotificationProto;
import com.heytap.health.ntf.proto.TextElement;
import com.heytap.health.ntf.proto.WechatMessage;
import com.heytap.health.watch.notification.HealthNotificationBean;
import com.heytap.health.watch.notification.MessageStyle;
import com.heytap.health.watch.notification.impl.fluid.ImageBean;
import com.heytap.health.watch.notification.impl.fluid.TextBean;
import com.heytap.health.watch.notification.impl.module.NotificationModule;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.a84;
import com.oplus.aiunit.vision.i38;
import com.oplus.aiunit.vision.jp4;
import com.oplus.aiunit.vision.sh1;
import com.oplus.aiunit.vision.tq5;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.ArrayList;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\f\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0000¢\u0006\u0004\b\u0015\u0010\u0016J1\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001f\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001f\u0010 J!\u0010#\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J!\u0010'\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u0019\u0010)\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b)\u0010\u001dJ\u0015\u0010*\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b*\u0010+J=\u00104\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u00042\u0006\u00101\u001a\u0002002\u0006\u00102\u001a\u0002002\u0006\u00103\u001a\u000200¢\u0006\u0004\b4\u00105J?\u00106\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u00042\u0006\u00102\u001a\u0002002\u0006\u00101\u001a\u0002002\u0006\u00103\u001a\u000200H\u0000¢\u0006\u0004\b6\u00105J3\u0010=\u001a\u00020\u000e2\b\u00108\u001a\u0004\u0018\u0001072\b\u00109\u001a\u0004\u0018\u00010\u00042\b\u0010:\u001a\u0004\u0018\u00010\u00042\u0006\u0010<\u001a\u00020;¢\u0006\u0004\b=\u0010>J\u001f\u0010?\u001a\u00020\u000e2\b\u0010#\u001a\u0004\u0018\u0001072\u0006\u0010<\u001a\u00020;¢\u0006\u0004\b?\u0010@J\u001d\u0010B\u001a\u00020\u000e2\u0006\u0010A\u001a\u0002072\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\bB\u0010CJ)\u0010E\u001a\u00020\u00142\u0006\u0010D\u001a\u00020\u00042\u0006\u0010A\u001a\u0002072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\bE\u0010FJ/\u0010G\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\bG\u0010HJ'\u0010I\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\bI\u0010JJ\u001f\u0010K\u001a\u00020\u001b2\u0006\u0010&\u001a\u00020%2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\bK\u0010LJ\u001f\u0010O\u001a\u00020\u000e2\u0006\u0010N\u001a\u00020M2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\bO\u0010PJ\u001f\u0010Q\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020%2\u0006\u0010N\u001a\u00020MH\u0002¢\u0006\u0004\bQ\u0010RJ\u001f\u0010S\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020%2\u0006\u0010N\u001a\u00020MH\u0002¢\u0006\u0004\bS\u0010RJ'\u0010T\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\bT\u0010JJ\u0017\u0010U\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\bU\u0010VR\u0014\u0010X\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010W¨\u0006Y"}, d2 = {"Lcom/oplus/aiunit/vision/sh1;", "Lcom/oplus/aiunit/vision/a84;", "<init>", "()V", "", "t", "()Ljava/lang/String;", "Lcom/heytap/health/watch/notification/HealthNotificationBean;", "hnb", "Lcom/heytap/health/ntf/proto/NotificationStyleProto;", "r", "(Lcom/heytap/health/watch/notification/HealthNotificationBean;)Lcom/heytap/health/ntf/proto/NotificationStyleProto;", "Lcom/heytap/health/ntf/proto/ParsedNotificationProto$Builder;", "build", "", TtmlNode.TAG_P, "(Lcom/heytap/health/watch/notification/HealthNotificationBean;Lcom/heytap/health/ntf/proto/ParsedNotificationProto$Builder;)V", "cacheKey", "Lcom/oplus/aiunit/vision/z74;", "callback", "Lcom/google/protobuf/ByteString;", "u", "(Ljava/lang/String;Lcom/heytap/health/watch/notification/HealthNotificationBean;Lcom/oplus/aiunit/vision/z74;)Lcom/google/protobuf/ByteString;", "", "forceLarge", "v", "(Ljava/lang/String;ZLcom/heytap/health/watch/notification/HealthNotificationBean;Lcom/oplus/aiunit/vision/z74;)Lcom/google/protobuf/ByteString;", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watch/notification/HealthNotificationBean;)Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", StravaActivity.FORCE, "c", "(Lcom/heytap/health/watch/notification/HealthNotificationBean;Z)Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "Lcom/oplus/aiunit/vision/no2;", DBTableConstants.BreathRateTable.CONFIG, "b", "(Lcom/heytap/health/watch/notification/HealthNotificationBean;Lcom/oplus/aiunit/vision/no2;)Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "Landroid/os/Bundle;", "watchPush", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/health/watch/notification/HealthNotificationBean;Landroid/os/Bundle;)Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "w", "(Lcom/heytap/health/watch/notification/HealthNotificationBean;)Lcom/heytap/health/ntf/proto/ParsedNotificationProto$Builder;", "", "bytes", "picKey", "picType", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, CmcdConfiguration.KEY_CONTENT_ID, "C", "([BLjava/lang/String;Ljava/lang/String;III)V", "G", "Landroid/graphics/Bitmap;", "senderAvatar", "senderKey", "senderName", "Lcom/heytap/health/ntf/proto/ChatMessageProto$Builder;", "messageProto", ExifInterface.LONGITUDE_EAST, "(Landroid/graphics/Bitmap;Ljava/lang/String;Ljava/lang/String;Lcom/heytap/health/ntf/proto/ChatMessageProto$Builder;)V", UserInfo.SEX_FEMALE, "(Landroid/graphics/Bitmap;Lcom/heytap/health/ntf/proto/ChatMessageProto$Builder;)V", "bitmap", "z", "(Landroid/graphics/Bitmap;Lcom/heytap/health/watch/notification/HealthNotificationBean;)V", "key", CmcdData.STREAMING_FORMAT_SS, "(Ljava/lang/String;Landroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/z74;)Lcom/google/protobuf/ByteString;", "H", "(ZLcom/heytap/health/watch/notification/HealthNotificationBean;Ljava/lang/String;Lcom/heytap/health/ntf/proto/ParsedNotificationProto$Builder;)V", "D", "(Lcom/heytap/health/watch/notification/HealthNotificationBean;Ljava/lang/String;Lcom/heytap/health/ntf/proto/ParsedNotificationProto$Builder;)V", "q", "(Landroid/os/Bundle;Lcom/heytap/health/ntf/proto/ParsedNotificationProto$Builder;)Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "Lcom/heytap/health/ntf/proto/SeedingCardStyleProto$Builder;", "seedingBuilder", "o", "(Lcom/heytap/health/ntf/proto/SeedingCardStyleProto$Builder;Landroid/os/Bundle;)V", "y", "(Landroid/os/Bundle;Lcom/heytap/health/ntf/proto/SeedingCardStyleProto$Builder;)V", "x", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "B", "(Landroid/os/Bundle;)V", "Ljava/lang/String;", "tag", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseWuyiConverter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseWuyiConverter.kt\ncom/heytap/health/watch/notification/impl/transceiver/convert/BaseWuyiConverter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,664:1\n1869#2,2:665\n1869#2,2:667\n1869#2,2:669\n*S KotlinDebug\n*F\n+ 1 BaseWuyiConverter.kt\ncom/heytap/health/watch/notification/impl/transceiver/convert/BaseWuyiConverter\n*L\n434#1:665,2\n441#1:667,2\n515#1:669,2\n*E\n"})
/* loaded from: classes2.dex */
public abstract class sh1 extends a84 {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String tag = "NTF_BaseWuyi";

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/oplus/aiunit/vision/sh1$a", "Lcom/oplus/aiunit/vision/jp4$b;", "", "success", "", "code", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ZI)V", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements jp4.b {
        public final /* synthetic */ int a;
        public final /* synthetic */ MessageEvent b;
        public final /* synthetic */ MsgPictureProto.Builder c;
        public final /* synthetic */ int d;
        public final /* synthetic */ int e;
        public final /* synthetic */ String f;

        public a(int i, MessageEvent messageEvent, MsgPictureProto.Builder builder, int i2, int i3, String str) {
            this.a = i;
            this.b = messageEvent;
            this.c = builder;
            this.d = i2;
            this.e = i3;
            this.f = str;
        }

        @Override // com.oplus.aiunit.vision.jp4.b
        public void a(boolean success, int code) {
            f2b.o("NTF_Converter", "sendIndexPicture=" + success + ", cid=" + this.a + " part size=" + this.b.getData().length + ", picKey=" + this.c.getPicKey());
            if (success && this.a == 216 && this.d == this.e) {
                a1d.a.n(this.f);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/oplus/aiunit/vision/sh1$b", "Lcom/oplus/aiunit/vision/z74;", "", "bytes", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "([BII)V", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements z74 {
        public final /* synthetic */ String b;

        public b(String str) {
            this.b = str;
        }

        @Override // com.oplus.aiunit.vision.z74
        public void a(byte[] bytes, int width, int height) {
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            f2b.o(sh1.this.tag, "getIcon onResult: " + bytes.length + Consistents.SPLIT_DOS + width + Consistents.SPLIT_DOS + height);
            sh1.this.G(bytes, this.b, "_large", height, width, 202);
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/oplus/aiunit/vision/sh1$c", "Lcom/oplus/aiunit/vision/z74;", "", "bytes", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "([BII)V", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements z74 {
        public final /* synthetic */ String b;
        public final /* synthetic */ ChatMessageProto.Builder c;

        public c(String str, ChatMessageProto.Builder builder) {
            this.b = str;
            this.c = builder;
        }

        @Override // com.oplus.aiunit.vision.z74
        public void a(byte[] bytes, int width, int height) {
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            f2b.o(sh1.this.tag, "getAvatar onResult: " + bytes.length);
            if (!(bytes.length == 0)) {
                sh1.this.C(bytes, this.b, "_avatar", width, height, 202);
            }
            this.c.setSenderAvatar(MsgPictureProto.newBuilder().setPicKey(this.b).setPicType("_avatar").build());
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/oplus/aiunit/vision/sh1$d", "Lcom/oplus/aiunit/vision/jp4$b;", "", "success", "", "code", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ZI)V", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements jp4.b {
        public final /* synthetic */ int a;
        public final /* synthetic */ String b;

        public d(int i, String str) {
            this.a = i;
            this.b = str;
        }

        public static final void c(boolean z, int i, String str) {
            if (z && i == 216) {
                a1d.a.n(str);
            }
        }

        @Override // com.oplus.aiunit.vision.jp4.b
        public void a(final boolean success, int code) {
            NotificationModule notificationModule = NotificationModule.a;
            final int i = this.a;
            final String str = this.b;
            notificationModule.n(new Runnable() { // from class: com.oplus.aiunit.vision.th1
                @Override // java.lang.Runnable
                public final void run() {
                    sh1.d.c(success, i, str);
                }
            });
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/oplus/aiunit/vision/sh1$e", "Lcom/oplus/aiunit/vision/z74;", "", "bytes", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "([BII)V", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e implements z74 {
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;

        public e(String str, String str2) {
            this.b = str;
            this.c = str2;
        }

        @Override // com.oplus.aiunit.vision.z74
        public void a(byte[] bytes, int width, int height) {
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            f2b.o(sh1.this.tag, "getSmallIcon onResult: " + bytes.length + Consistents.SPLIT_DOS + width + Consistents.SPLIT_DOS + height);
            sh1.this.G(bytes, this.b, this.c, width, height, 202);
        }
    }

    public final void A(HealthNotificationBean hnb, String picKey, ParsedNotificationProto.Builder build) {
        kwc kwcVarC = a84.INSTANCE.c();
        if (kwcVarC == null) {
            return;
        }
        byte[] bArrG = kwcVarC.G(a1d.a.j(hnb, true));
        int iZ3 = kwcVarC.Z3();
        build.setLargeIconBitmap(MsgPictureProto.newBuilder().setPicKey(picKey).setPicType("_large").build());
        C(bArrG, picKey, "_large", iZ3, iZ3, 216);
    }

    public final void B(Bundle watchPush) {
        sh1 sh1Var;
        Bitmap bitmapL1;
        ArrayList<ImageBean> parcelableArrayList = watchPush.getParcelableArrayList("KEY_IMAGES");
        if (parcelableArrayList != null) {
            for (ImageBean imageBean : parcelableArrayList) {
                String str = "_" + imageBean.getLevel();
                String md5 = imageBean.getMd5();
                if (a1d.a.b(md5)) {
                    sh1Var = this;
                    f2b.o(sh1Var.tag, "sendImages: already send " + md5);
                } else {
                    kwc kwcVarC = a84.INSTANCE.c();
                    if (kwcVarC == null || (bitmapL1 = kwcVarC.L1(imageBean)) == null) {
                        sh1Var = this;
                    } else {
                        byte[] bArrE = swc.a.e(bitmapL1);
                        f2b.o(this.tag, "sendFluidImage: " + imageBean.getLevel() + Consistents.CONTACT_DOS + bitmapL1.getWidth() + " " + bitmapL1.getHeight());
                        sh1Var = this;
                        sh1Var.C(bArrE, md5, str, bitmapL1.getWidth(), bitmapL1.getHeight(), 216);
                    }
                }
                this = sh1Var;
            }
        }
    }

    public final void C(@NotNull byte[] bytes, @NotNull String picKey, @NotNull String picType, int width, int height, int cid) {
        ByteString byteStringCopyFrom;
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        Intrinsics.checkNotNullParameter(picKey, "picKey");
        Intrinsics.checkNotNullParameter(picType, "picType");
        int length = bytes.length;
        if (length <= 8192) {
            G(bytes, picKey, picType, height, width, cid);
            return;
        }
        int iCeil = (int) Math.ceil(length / 8192.0d);
        if (1 > iCeil) {
            return;
        }
        int i = 1;
        while (true) {
            if (i < iCeil) {
                byteStringCopyFrom = ByteString.copyFrom(ArraysKt.copyOfRange(bytes, (i - 1) * 8192, i * 8192));
                Intrinsics.checkNotNull(byteStringCopyFrom);
            } else {
                byteStringCopyFrom = ByteString.copyFrom(ArraysKt.copyOfRange(bytes, (i - 1) * 8192, bytes.length));
                Intrinsics.checkNotNull(byteStringCopyFrom);
            }
            MsgPictureProto.Builder picKey2 = MsgPictureProto.newBuilder().setData(byteStringCopyFrom).setIndex(i == iCeil ? 999 : i).setHeight(height).setWidth(width).setPicType(picType).setPicKey(picKey);
            MessageEvent messageEvent = new MessageEvent(2, cid, picKey2.build().toByteArray());
            lo4.devicePrimary.messageApi.d(messageEvent, new a(cid, messageEvent, picKey2, i, iCeil, picKey));
            if (i == iCeil) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void D(HealthNotificationBean hnb, String cacheKey, ParsedNotificationProto.Builder build) {
        u(cacheKey, hnb, new b(cacheKey));
        build.setLargeIconBitmap(MsgPictureProto.newBuilder().setPicKey(cacheKey).setPicType("_large").build());
    }

    public final void E(@Nullable Bitmap senderAvatar, @Nullable String senderKey, @Nullable String senderName, @NotNull ChatMessageProto.Builder messageProto) {
        Intrinsics.checkNotNullParameter(messageProto, "messageProto");
        if (senderAvatar != null) {
            String str = o6b.g(senderKey + senderName) + "_avatar";
            s(str, senderAvatar, new c(str, messageProto));
        }
    }

    public final void F(@Nullable Bitmap b2, @NotNull ChatMessageProto.Builder messageProto) {
        Intrinsics.checkNotNullParameter(messageProto, "messageProto");
        if (b2 != null) {
            String str = UUID.randomUUID() + "_messaging_msg";
            if (b2.getWidth() > 180) {
                b2 = swc.a.v(b2, 180, (int) (b2.getHeight() / (b2.getWidth() / 180.0f)));
            }
            byte[] bArrC = swc.a.c(b2);
            if (!(bArrC.length == 0)) {
                C(bArrC, str, "_messaging_msg", b2.getWidth(), b2.getHeight(), 202);
            }
            messageProto.setBitmap(MsgPictureProto.newBuilder().setPicKey(str).setPicType("_messaging_msg").build());
        }
    }

    public final void G(@NotNull byte[] bytes, @NotNull String picKey, @NotNull String picType, int height, int width, int cid) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        Intrinsics.checkNotNullParameter(picKey, "picKey");
        Intrinsics.checkNotNullParameter(picType, "picType");
        lo4.devicePrimary.messageApi.d(new MessageEvent(2, cid, MsgPictureProto.newBuilder().setData(ByteString.copyFrom(bytes)).setHeight(height).setWidth(width).setPicType(picType).setPicKey(picKey).build().toByteArray()), new d(cid, picKey));
    }

    public final void H(boolean forceLarge, HealthNotificationBean hnb, String cacheKey, ParsedNotificationProto.Builder build) {
        String str = forceLarge ? "_force_large_icon" : "_small_icon";
        v(cacheKey, forceLarge, hnb, new e(cacheKey, str));
        build.setSmallIconBitmap(MsgPictureProto.newBuilder().setPicKey(cacheKey).setPicType(str).build());
    }

    @Override // com.oplus.aiunit.vision.lq9
    @NotNull
    public MessageEvent a(@NotNull HealthNotificationBean hnb) {
        Intrinsics.checkNotNullParameter(hnb, "hnb");
        ParsedNotificationProto.Builder builderNewBuilder = ParsedNotificationProto.newBuilder();
        boolean z = hnb.getLargeIconBitmap() != null;
        boolean zIsWorkProfile = hnb.isWorkProfile();
        a84.Companion companion = a84.INSTANCE;
        kwc kwcVarC = companion.c();
        if (kwcVarC != null && kwcVarC.B0()) {
            String str = a1d.a.g(hnb) + "_large";
            Intrinsics.checkNotNull(builderNewBuilder);
            D(hnb, str, builderNewBuilder);
        } else if (!z) {
            String str2 = a1d.a.g(hnb) + "_force_large_icon";
            Intrinsics.checkNotNull(builderNewBuilder);
            H(true, hnb, str2, builderNewBuilder);
        } else if (zIsWorkProfile) {
            String str3 = a1d.a.g(hnb) + "_large";
            Intrinsics.checkNotNull(builderNewBuilder);
            D(hnb, str3, builderNewBuilder);
        } else if (hnb.getStyle().getValue() == MessageStyle.STYLE_MESSAGING.getValue() || hnb.getStyle().getValue() == MessageStyle.STYLE_INBOX.getValue()) {
            a1d a1dVar = a1d.a;
            String str4 = a1dVar.g(hnb) + "_large";
            Intrinsics.checkNotNull(builderNewBuilder);
            D(hnb, str4, builderNewBuilder);
            H(false, hnb, a1dVar.g(hnb) + "_small_icon", builderNewBuilder);
        } else {
            String str5 = a1d.a.g(hnb) + "_force_large_icon";
            Intrinsics.checkNotNull(builderNewBuilder);
            H(true, hnb, str5, builderNewBuilder);
        }
        builderNewBuilder.setId(hnb.getId()).setFlags(hnb.getFlags()).setTag(hnb.getTag()).setKey(hnb.getKey()).setGroup(hnb.getGroup()).setGroupKey(hnb.getGroupKey()).setPackageName(hnb.getPackageName()).setSubText(hnb.getSubText()).setAppName(f(hnb)).setBridgeTag(hnb.getBridgeTag()).setPostTimeMillis(hnb.getPostTimeMillis()).setWhenTimeMillis(hnb.getWhenTimeMillis()).setTitle(companion.b(hnb)).setIsWorkProfile(hnb.isWorkProfile()).setGroupAlertBehavior(hnb.getGroupAlertBehavior()).setIsEmergency(hnb.isEmergency()).setShouldOnlyAlertOnce(hnb.getShouldOnlyAlertOnce());
        ip4 ip4Var = lo4.managerApi;
        String strP = ip4Var.p(tq5.a.c);
        builderNewBuilder.setExt(Extend.newBuilder().setExtCommon(ExtendCommon.newBuilder().setDeviceFrom(t()).setDeviceFlag(mwc.a(strP).Q5()).setDeviceMac(lo4.businessApi.getDeviceBindPhoneMac(strP)).setMultipleLink(ip4Var.u(strP))));
        if (hnb.getOrigin() instanceof StatusBarNotification) {
            Object origin = hnb.getOrigin();
            Intrinsics.checkNotNull(origin, "null cannot be cast to non-null type android.service.notification.StatusBarNotification");
            builderNewBuilder.setIsGroupSummary(NotificationCompat.isGroupSummary(((StatusBarNotification) origin).getNotification()));
            builderNewBuilder.setIsInterruptible(true);
        } else if (Intrinsics.areEqual(hnb.getPackageName(), "com.whatsapp") && Intrinsics.areEqual(hnb.getGroup(), "call_notification_group")) {
            builderNewBuilder.setIsGroupSummary(false);
            builderNewBuilder.setIsInterruptible(true);
        } else {
            builderNewBuilder.setIsGroupSummary(hnb.isGroupSummary());
            builderNewBuilder.setIsInterruptible(hnb.isInterruptible());
        }
        builderNewBuilder.setContentIntentId(hnb.getContentIntentId());
        builderNewBuilder.setStyle(r(hnb));
        p(hnb, builderNewBuilder);
        ParsedNotificationProto parsedNotificationProtoBuild = builderNewBuilder.build();
        f2b.c(this.tag, "WuyiConverterWorker convertPost: " + parsedNotificationProtoBuild);
        return new MessageEvent(2, 200, parsedNotificationProtoBuild.toByteArray());
    }

    @Override // com.oplus.aiunit.vision.lq9
    @Nullable
    public MessageEvent b(@NotNull HealthNotificationBean hnb, @NotNull CallConfig config) {
        Intrinsics.checkNotNullParameter(hnb, "hnb");
        Intrinsics.checkNotNullParameter(config, "config");
        ip4 ip4Var = lo4.managerApi;
        tq5.a aVar = tq5.a.c;
        if (!mwc.a(ip4Var.p(aVar)).s()) {
            return null;
        }
        WechatMessage.Builder builderNewBuilder = WechatMessage.newBuilder();
        f2b.c("NTF_Converter", "convertWechatVoice--> " + hnb.getPackageName() + " title: " + hnb.getTitle() + ", content: " + hnb.getContent());
        if (Intrinsics.areEqual(hnb.getPackageName(), "com.tencent.mm")) {
            builderNewBuilder.setTitle(hnb.getContent());
        } else {
            builderNewBuilder.setTitle(hnb.getTitle() + "\n" + hnb.getContent());
        }
        builderNewBuilder.setContent(jf8.a().getString(com.heytap.health.watch.notification.impl.R$string.notification_wechat_voice_content));
        builderNewBuilder.setVibrateDuration(config.getVibrateDuration());
        builderNewBuilder.setCanSlideOut(config.getCanSlideOut());
        builderNewBuilder.setPackageName(hnb.getPackageName());
        String strP = ip4Var.p(aVar);
        builderNewBuilder.setExt(Extend.newBuilder().setExtCommon(ExtendCommon.newBuilder().setDeviceFrom(t()).setDeviceFlag(mwc.a(strP).Q5()).setDeviceMac(lo4.businessApi.getDeviceBindPhoneMac(strP)).setMultipleLink(ip4Var.u(strP))));
        WechatMessage wechatMessageBuild = builderNewBuilder.build();
        f2b.c("NTF_Converter", "convertWechatVoice: " + wechatMessageBuild);
        MessageEvent messageEvent = new MessageEvent(2, 213, wechatMessageBuild.toByteArray());
        messageEvent.setEncryptOption(2);
        return messageEvent;
    }

    @Override // com.oplus.aiunit.vision.lq9
    @Nullable
    public MessageEvent c(@NotNull HealthNotificationBean hnb, boolean force) {
        int i;
        Intrinsics.checkNotNullParameter(hnb, "hnb");
        if (!force && !Intrinsics.areEqual(hnb.getPackageName(), "com.google.android.gm") && mxc.a.p(hnb.getKey()) == null) {
            f2b.v(this.tag, "convertRemoved: do not post before");
            return null;
        }
        DismissNotificationProto.Builder builderNewBuilder = DismissNotificationProto.newBuilder();
        SimpleNotificationProto.Builder builderNewBuilder2 = SimpleNotificationProto.newBuilder();
        builderNewBuilder2.setId(hnb.getId());
        builderNewBuilder2.setKey(hnb.getKey());
        builderNewBuilder2.setPkgName(hnb.getPackageName());
        builderNewBuilder2.setTag(hnb.getTag());
        ArrayList arrayList = new ArrayList();
        arrayList.add(builderNewBuilder2.build());
        builderNewBuilder.addAllNtfs(arrayList);
        DismissNotificationProto dismissNotificationProto = (DismissNotificationProto) builderNewBuilder.build();
        i38.Companion companion = i38.INSTANCE;
        if (companion.b().contains(hnb.getKey())) {
            companion.b().remove(hnb.getKey());
            i = 215;
        } else {
            i = 201;
        }
        f2b.c(this.tag, "WuyiConverterWorker convertRemoved:" + i + Consistents.SPLIT_DOS + dismissNotificationProto);
        return new MessageEvent(2, i, dismissNotificationProto.toByteArray());
    }

    @Override // com.oplus.aiunit.vision.a84
    @Nullable
    public MessageEvent h(@NotNull HealthNotificationBean hnb, @NotNull Bundle watchPush) {
        Intrinsics.checkNotNullParameter(hnb, "hnb");
        Intrinsics.checkNotNullParameter(watchPush, "watchPush");
        if (!mwc.a(lo4.managerApi.getCurrActiveMac()).j3()) {
            return null;
        }
        String strG = a1d.a.g(hnb);
        ParsedNotificationProto.Builder builderW = w(hnb);
        kwc kwcVarC = a84.INSTANCE.c();
        if (kwcVarC == null || !kwcVarC.F2()) {
            A(hnb, strG + "_large", builderW);
        } else {
            B(watchPush);
        }
        return q(watchPush, builderW);
    }

    @Override // com.oplus.aiunit.vision.a84
    @Nullable
    public MessageEvent i(@NotNull HealthNotificationBean hnb) {
        Intrinsics.checkNotNullParameter(hnb, "hnb");
        if (!mwc.a(lo4.managerApi.getCurrActiveMac()).j3()) {
            return null;
        }
        DismissNotificationProto.Builder builderNewBuilder = DismissNotificationProto.newBuilder();
        SimpleNotificationProto.Builder builderNewBuilder2 = SimpleNotificationProto.newBuilder();
        builderNewBuilder2.setId(hnb.getId());
        builderNewBuilder2.setKey(hnb.getKey());
        builderNewBuilder2.setPkgName(hnb.getPackageName());
        builderNewBuilder2.setTag(hnb.getTag());
        ArrayList arrayList = new ArrayList();
        arrayList.add(builderNewBuilder2.build());
        builderNewBuilder.addAllNtfs(arrayList);
        DismissNotificationProto dismissNotificationProto = (DismissNotificationProto) builderNewBuilder.build();
        f2b.c(this.tag, "Watch4Gen convertFluidRemoved: " + dismissNotificationProto);
        return new MessageEvent(2, 215, dismissNotificationProto.toByteArray());
    }

    public final void o(SeedingCardStyleProto.Builder seedingBuilder, Bundle watchPush) {
        SeedingCardStyleProto.Builder forceShow = seedingBuilder.setNotifyLevel(watchPush.getInt("KEY_NOTIFY_LEVEL", 0)).setBgColor(watchPush.getInt("F1_COLOR", ViewCompat.MEASURED_STATE_MASK)).setForceShow(watchPush.getBoolean("KEY_NOTIFY_FORCE_SHOW", false));
        String string = watchPush.getString("ALL_STEPS", "");
        if (string != null && string.length() != 0) {
            ProcessInfo.Builder builderNewBuilder = ProcessInfo.newBuilder();
            String string2 = watchPush.getString("BG_COLOR", "0");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            ProcessInfo.Builder bgColor = builderNewBuilder.setBgColor(Integer.parseInt(string2));
            String string3 = watchPush.getString("F_COLOR", "0");
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            ProcessInfo.Builder allSteps = bgColor.setForeColor(Integer.parseInt(string3)).setAllSteps(Integer.parseInt(string));
            String string4 = watchPush.getString("CURRENT_STEP", "0");
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            ProcessInfo.Builder currentStep = allSteps.setCurrentStep(Integer.parseInt(string4));
            String string5 = watchPush.getString("PERCENT", "0");
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            forceShow.setProcess(currentStep.setPercent(Integer.parseInt(string5)));
        }
        long j = watchPush.getLong("KEY_COUNT_TIME", 0L);
        if (j > 0) {
            forceShow.setCountDownTarget(j);
            forceShow.setStartText(watchPush.getBoolean("KEY_COUNT_TIME_START", false));
            forceShow.setStep(1);
        }
    }

    public abstract void p(@NotNull HealthNotificationBean hnb, @NotNull ParsedNotificationProto.Builder build);

    public final MessageEvent q(Bundle watchPush, ParsedNotificationProto.Builder build) {
        boolean zF2 = mwc.a(lo4.managerApi.getCurrActiveMac()).F2();
        NotificationStyleProto.Builder builderNewBuilder = NotificationStyleProto.newBuilder();
        builderNewBuilder.setStyleType(String.valueOf(MessageStyle.STYLE_SEEDING_CARD.getValue()));
        SeedingCardStyleProto.Builder builderNewBuilder2 = SeedingCardStyleProto.newBuilder();
        if (zF2) {
            Intrinsics.checkNotNull(builderNewBuilder2);
            x(watchPush, builderNewBuilder2);
        } else {
            Intrinsics.checkNotNull(builderNewBuilder2);
            y(watchPush, builderNewBuilder2);
        }
        o(builderNewBuilder2, watchPush);
        builderNewBuilder.setSeedingCard(builderNewBuilder2.build());
        build.setStyle(builderNewBuilder.build());
        ParsedNotificationProto parsedNotificationProtoBuild = build.build();
        f2b.c(this.tag, "Watch4Gen convertFluid: " + parsedNotificationProtoBuild);
        MessageEvent messageEvent = new MessageEvent(2, 214, parsedNotificationProtoBuild.toByteArray());
        messageEvent.setEncryptOption(2);
        return messageEvent;
    }

    @NotNull
    public abstract NotificationStyleProto r(@NotNull HealthNotificationBean hnb);

    public final ByteString s(String key, Bitmap bitmap, z74 callback) {
        a1d a1dVar = a1d.a;
        if (a1dVar.d(key) != null) {
            ByteString EMPTY = ByteString.EMPTY;
            Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
            return EMPTY;
        }
        kwc kwcVarC = a84.INSTANCE.c();
        byte[] bArrJ6 = kwcVarC != null ? kwcVarC.j6(bitmap) : null;
        if (bArrJ6 == null) {
            ByteString EMPTY2 = ByteString.EMPTY;
            Intrinsics.checkNotNullExpressionValue(EMPTY2, "EMPTY");
            return EMPTY2;
        }
        if (callback != null) {
            callback.a(bArrJ6, 48, 48);
        }
        ByteString byteStringCopyFrom = ByteString.copyFrom(bArrJ6);
        Intrinsics.checkNotNull(byteStringCopyFrom);
        a1dVar.m(key, byteStringCopyFrom);
        return byteStringCopyFrom;
    }

    @NotNull
    public final String t() {
        String name;
        if ((Build.VERSION.SDK_INT >= 31 ? PermissionChecker.checkSelfPermission(jf8.a(), "android.permission.BLUETOOTH_CONNECT") : 0) == 0) {
            Object systemService = jf8.a().getSystemService("bluetooth");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.bluetooth.BluetoothManager");
            name = ((BluetoothManager) systemService).getAdapter().getName();
        } else {
            name = null;
        }
        if (name != null) {
            return name;
        }
        return Build.MANUFACTURER + " " + Build.MODEL;
    }

    @NotNull
    public final ByteString u(@NotNull String cacheKey, @NotNull HealthNotificationBean hnb, @Nullable z74 callback) {
        Drawable drawableLoadDrawable;
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        Intrinsics.checkNotNullParameter(hnb, "hnb");
        a1d a1dVar = a1d.a;
        if (a1d.i(a1dVar, cacheKey, 0, 2, null) != null) {
            ByteString EMPTY = ByteString.EMPTY;
            Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
            return EMPTY;
        }
        Icon largeIconBitmap = hnb.getLargeIconBitmap();
        Bitmap bitmap$default = (largeIconBitmap == null || (drawableLoadDrawable = largeIconBitmap.loadDrawable(jf8.a())) == null) ? null : DrawableKt.toBitmap$default(drawableLoadDrawable, 0, 0, null, 7, null);
        if (bitmap$default != null) {
            kwc kwcVarC = a84.INSTANCE.c();
            byte[] bArrJ6 = kwcVarC != null ? kwcVarC.j6(bitmap$default) : null;
            if (bArrJ6 != null) {
                if (callback != null) {
                    callback.a(bArrJ6, 48, 48);
                }
                ByteString byteStringCopyFrom = ByteString.copyFrom(bArrJ6);
                Intrinsics.checkNotNull(byteStringCopyFrom);
                a1dVar.o(cacheKey, byteStringCopyFrom);
                return byteStringCopyFrom;
            }
        }
        ByteString EMPTY2 = ByteString.EMPTY;
        Intrinsics.checkNotNullExpressionValue(EMPTY2, "EMPTY");
        return EMPTY2;
    }

    @NotNull
    public final ByteString v(@NotNull String cacheKey, boolean forceLarge, @NotNull HealthNotificationBean hnb, @Nullable z74 callback) {
        Drawable drawableLoadDrawable;
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        Intrinsics.checkNotNullParameter(hnb, "hnb");
        a1d a1dVar = a1d.a;
        byte[] bArrJ6 = null;
        if (a1d.l(a1dVar, cacheKey, 0, 2, null) != null) {
            ByteString EMPTY = ByteString.EMPTY;
            Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
            return EMPTY;
        }
        Icon smallIconBitmap = hnb.getSmallIconBitmap();
        Bitmap bitmap$default = (smallIconBitmap == null || (drawableLoadDrawable = smallIconBitmap.loadDrawable(jf8.a())) == null) ? null : DrawableKt.toBitmap$default(drawableLoadDrawable, 0, 0, null, 7, null);
        if (bitmap$default != null) {
            if (hnb.getSmallIconBitmap() != null) {
                kwc kwcVarC = a84.INSTANCE.c();
                if (kwcVarC != null) {
                    bArrJ6 = kwcVarC.t5(forceLarge, bitmap$default, hnb.getColor());
                }
            } else {
                kwc kwcVarC2 = a84.INSTANCE.c();
                if (kwcVarC2 != null) {
                    bArrJ6 = kwcVarC2.j6(bitmap$default);
                }
            }
            if (bArrJ6 != null) {
                int i = forceLarge ? 48 : 32;
                if (callback != null) {
                    callback.a(bArrJ6, i, i);
                }
                ByteString byteStringCopyFrom = ByteString.copyFrom(bArrJ6);
                Intrinsics.checkNotNull(byteStringCopyFrom);
                a1dVar.p(cacheKey, byteStringCopyFrom);
                return byteStringCopyFrom;
            }
        }
        ByteString EMPTY2 = ByteString.EMPTY;
        Intrinsics.checkNotNullExpressionValue(EMPTY2, "EMPTY");
        return EMPTY2;
    }

    @NotNull
    public final ParsedNotificationProto.Builder w(@NotNull HealthNotificationBean hnb) {
        Intrinsics.checkNotNullParameter(hnb, "hnb");
        ParsedNotificationProto.Builder title = ParsedNotificationProto.newBuilder().setId(hnb.getId()).setFlags(hnb.getFlags()).setTag(hnb.getTag()).setKey(hnb.getKey()).setGroupKey(hnb.getGroupKey()).setPackageName(hnb.getPackageName()).setSubText(hnb.getSubText()).setAppName(f(hnb)).setBridgeTag(hnb.getBridgeTag()).setPostTimeMillis(hnb.getPostTimeMillis()).setTitle(a84.INSTANCE.b(hnb));
        Intrinsics.checkNotNull(title);
        return title;
    }

    public final void x(Bundle watchPush, SeedingCardStyleProto.Builder seedingBuilder) {
        ArrayList<ImageBean> parcelableArrayList = watchPush.getParcelableArrayList("KEY_IMAGES");
        if (parcelableArrayList != null) {
            for (ImageBean imageBean : parcelableArrayList) {
                seedingBuilder.addImages(ImagesElement.newBuilder().setLevel(imageBean.getLevel()).setImageKey(imageBean.getMd5()).build());
            }
        }
        ArrayList<TextBean> parcelableArrayList2 = watchPush.getParcelableArrayList("KEY_TEXTS");
        ArrayList arrayList = new ArrayList();
        if (parcelableArrayList2 != null) {
            for (TextBean textBean : parcelableArrayList2) {
                TextElement textElementBuild = TextElement.newBuilder().setLevel(textBean.getLevel()).setColor(textBean.getColor()).setText(textBean.getText()).setCountDownTarget(textBean.getTargetCountDownTime()).setStep(textBean.getStep()).setStartText(textBean.getStartText()).build();
                Intrinsics.checkNotNullExpressionValue(textElementBuild, "build(...)");
                arrayList.add(textElementBuild);
            }
        }
        if (!arrayList.isEmpty()) {
            seedingBuilder.addAllTexts(arrayList);
        }
        seedingBuilder.setType("center:compat");
    }

    public final void y(Bundle watchPush, SeedingCardStyleProto.Builder seedingBuilder) {
        String string = watchPush.getString("C1", "");
        String string2 = watchPush.getString("C2", "");
        String string3 = watchPush.getString("C3", "");
        Intrinsics.checkNotNull(string);
        if (string.length() == 0) {
            Intrinsics.checkNotNull(string2);
            if (string2.length() == 0) {
                Intrinsics.checkNotNull(string3);
                if (string3.length() == 0) {
                    string = watchPush.getString("DEFAULT_C", "");
                }
            }
        }
        seedingBuilder.setB(watchPush.getString("B", "")).setB0(watchPush.getString("B0", "")).setB1(watchPush.getString("B1", "")).setC1(string).setC2(string2).setC3(string3).setBColor(watchPush.getInt("B_COLOR", -1)).setB0Color(watchPush.getInt("B0_COLOR", -1)).setB1Color(watchPush.getInt("B1_COLOR", -1)).setC1Color(watchPush.getInt("C1_COLOR", -1)).setC2Color(watchPush.getInt("C2_COLOR", -1)).setC3Color(watchPush.getInt("C3_COLOR", -1));
    }

    public final void z(@NotNull Bitmap bitmap, @NotNull HealthNotificationBean hnb) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(hnb, "hnb");
        if (bitmap.getWidth() > 180) {
            bitmap = swc.a.v(bitmap, 180, (int) (bitmap.getHeight() / (bitmap.getWidth() / 180.0f)));
        }
        C(swc.a.c(bitmap), hnb.getKey() + "_big_picture", "_big_picture", bitmap.getWidth(), bitmap.getHeight(), 202);
    }
}
