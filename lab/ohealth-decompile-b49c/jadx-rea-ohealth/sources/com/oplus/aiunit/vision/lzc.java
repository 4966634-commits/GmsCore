package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.health.ntf.proto.ActionReplyProto;
import com.heytap.health.ntf.proto.DismissNotificationProto;
import com.heytap.health.ntf.proto.IWatchActionProto;
import com.heytap.health.ntf.proto.ParsedNotificationActionProto;
import com.heytap.health.ntf.proto.ParsedNotificationProto;
import com.heytap.health.ntf.proto.ReSyncNotificationProto;
import com.heytap.health.ntf.proto.SimpleNotificationProto;
import com.heytap.health.watch.commonnotification.BleNotificationNeedIcon;
import com.heytap.health.watch.commonnotification.BleNotificationRemoved;
import com.heytap.health.watch.commonnotification.BleNotificationReply;
import com.heytap.health.watch.commonnotification.NotificationRemoved;
import com.heytap.health.watch.commonnotification.NotificationReply;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u0015\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b \u0010!J\u0019\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b#\u0010$J\u0019\u0010&\u001a\u0004\u0018\u00010%2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b&\u0010'J\u0019\u0010)\u001a\u0004\u0018\u00010(2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lcom/oplus/aiunit/vision/lzc;", "", "<init>", "()V", "", "data", "Lcom/heytap/health/watch/commonnotification/NotificationRemoved;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "([B)Lcom/heytap/health/watch/commonnotification/NotificationRemoved;", "Lcom/heytap/health/watch/commonnotification/BleNotificationRemoved;", "j", "([B)Lcom/heytap/health/watch/commonnotification/BleNotificationRemoved;", "Lcom/heytap/health/watch/commonnotification/NotificationReply;", "k", "([B)Lcom/heytap/health/watch/commonnotification/NotificationReply;", "Lcom/heytap/health/ntf/proto/ActionReplyProto;", "b", "([B)Lcom/heytap/health/ntf/proto/ActionReplyProto;", "Lcom/heytap/health/watch/commonnotification/BleNotificationReply;", CmcdData.STREAM_TYPE_LIVE, "([B)Lcom/heytap/health/watch/commonnotification/BleNotificationReply;", "value", "Lcom/heytap/health/watch/commonnotification/BleNotificationNeedIcon;", "e", "([B)Lcom/heytap/health/watch/commonnotification/BleNotificationNeedIcon;", "Lcom/heytap/health/ntf/proto/DismissNotificationProto;", "c", "([B)Lcom/heytap/health/ntf/proto/DismissNotificationProto;", "Lcom/heytap/health/ntf/proto/ReSyncNotificationProto;", CmcdData.STREAMING_FORMAT_HLS, "([B)Lcom/heytap/health/ntf/proto/ReSyncNotificationProto;", "Lcom/heytap/health/ntf/proto/SimpleNotificationProto;", "f", "([B)Lcom/heytap/health/ntf/proto/SimpleNotificationProto;", "", "g", "([B)Ljava/lang/String;", "Lcom/heytap/health/ntf/proto/ParsedNotificationActionProto;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "([B)Lcom/heytap/health/ntf/proto/ParsedNotificationActionProto;", "Lcom/heytap/health/ntf/proto/IWatchActionProto;", "d", "([B)Lcom/heytap/health/ntf/proto/IWatchActionProto;", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class lzc {

    @NotNull
    public static final lzc a = new lzc();

    @Nullable
    public final ParsedNotificationActionProto a(@Nullable byte[] value) {
        try {
            return ParsedNotificationActionProto.parseFrom(value);
        } catch (InvalidProtocolBufferException e) {
            f2b.g("NTF_NotificationPbParser", "[parseActionIntent] --> " + e.getMessage());
            return null;
        }
    }

    @Nullable
    public final ActionReplyProto b(@Nullable byte[] data) {
        try {
            return ActionReplyProto.parseFrom(data);
        } catch (InvalidProtocolBufferException e) {
            f2b.g("NTF_NotificationPbParser", "[parseActionReply] --> " + e.getMessage());
            return ActionReplyProto.newBuilder().build();
        }
    }

    @Nullable
    public final DismissNotificationProto c(@Nullable byte[] value) {
        try {
            return DismissNotificationProto.parseFrom(value);
        } catch (InvalidProtocolBufferException e) {
            f2b.g("NTF_NotificationPbParser", "[onMessageReceived] --> " + e.getMessage());
            return null;
        }
    }

    @Nullable
    public final IWatchActionProto d(@Nullable byte[] value) {
        try {
            return IWatchActionProto.parseFrom(value);
        } catch (InvalidProtocolBufferException e) {
            f2b.g("NTF_NotificationPbParser", "[parseIWatchActionProto] --> " + e.getMessage());
            return null;
        }
    }

    @Nullable
    public final BleNotificationNeedIcon e(@Nullable byte[] value) {
        try {
            return BleNotificationNeedIcon.parseFrom(value);
        } catch (InvalidProtocolBufferException unused) {
            f2b.g("NTF_NotificationPbParser", "note: protocol buffer parse exception");
            return null;
        }
    }

    @Nullable
    public final SimpleNotificationProto f(@Nullable byte[] value) {
        try {
            return SimpleNotificationProto.parseFrom(value);
        } catch (InvalidProtocolBufferException e) {
            f2b.g("NTF_NotificationPbParser", "[parseIconDelete] --> " + e.getMessage());
            return null;
        }
    }

    @Nullable
    public final String g(@Nullable byte[] value) {
        try {
            return ParsedNotificationProto.parseFrom(value).getContentIntentId();
        } catch (InvalidProtocolBufferException e) {
            f2b.g("NTF_NotificationPbParser", "[parseOpenOnPhone] --> " + e.getMessage());
            return null;
        }
    }

    @Nullable
    public final ReSyncNotificationProto h(@Nullable byte[] value) {
        try {
            return ReSyncNotificationProto.parseFrom(value);
        } catch (InvalidProtocolBufferException e) {
            f2b.g("NTF_NotificationPbParser", "[parseReSync] --> " + e.getMessage());
            return null;
        }
    }

    @Nullable
    public final NotificationRemoved i(@Nullable byte[] data) {
        try {
            return NotificationRemoved.parseFrom(data);
        } catch (InvalidProtocolBufferException unused) {
            f2b.g("NTF_NotificationPbParser", "note: protocol buffer parse exception!");
            return null;
        }
    }

    @Nullable
    public final BleNotificationRemoved j(@Nullable byte[] data) {
        try {
            return BleNotificationRemoved.parseFrom(data);
        } catch (InvalidProtocolBufferException unused) {
            f2b.g("NTF_NotificationPbParser", "note: protocol buffer parse exception!");
            return null;
        }
    }

    @Nullable
    public final NotificationReply k(@Nullable byte[] data) {
        try {
            return NotificationReply.parseFrom(data);
        } catch (InvalidProtocolBufferException unused) {
            f2b.g("NTF_NotificationPbParser", "note: protocol buffer parse exception");
            return null;
        }
    }

    @Nullable
    public final BleNotificationReply l(@Nullable byte[] data) {
        try {
            return BleNotificationReply.parseFrom(data);
        } catch (InvalidProtocolBufferException unused) {
            f2b.g("NTF_NotificationPbParser", "note: protocol buffer parse exception");
            return null;
        }
    }
}
