package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.service.notification.StatusBarNotification;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.libraries.wear.companion.notification.parser.BigPictureImage;
import com.google.android.libraries.wear.companion.notification.parser.BigPictureStyle;
import com.google.android.libraries.wear.companion.notification.parser.BigTextStyle;
import com.google.android.libraries.wear.companion.notification.parser.CustomStyle;
import com.google.android.libraries.wear.companion.notification.parser.InboxStyle;
import com.google.android.libraries.wear.companion.notification.parser.Message;
import com.google.android.libraries.wear.companion.notification.parser.MessageImage;
import com.google.android.libraries.wear.companion.notification.parser.MessagingStyle;
import com.google.android.libraries.wear.companion.notification.parser.NotificationStyle;
import com.google.android.libraries.wear.companion.notification.parser.ParsedNotification;
import com.google.android.libraries.wear.companion.notification.parser.ParsedNotificationAction;
import com.google.android.libraries.wear.companion.notification.parser.ParsedRemoteInput;
import com.google.android.libraries.wear.companion.notification.parser.StandardStyle;
import com.google.protobuf.GeneratedMessageLite;
import com.heytap.databaseengineservice.db.table.wristtemperature.DBWristTemperatureStat;
import com.heytap.health.ntf.proto.BigPictureProto;
import com.heytap.health.ntf.proto.BigPictureStyleProto;
import com.heytap.health.ntf.proto.BigTextStyleProto;
import com.heytap.health.ntf.proto.ChatMessageProto;
import com.heytap.health.ntf.proto.InboxStyleProto;
import com.heytap.health.ntf.proto.MessagingStyleProto;
import com.heytap.health.ntf.proto.NotificationStyleProto;
import com.heytap.health.ntf.proto.ParsedNotificationActionProto;
import com.heytap.health.ntf.proto.ParsedNotificationProto;
import com.heytap.health.ntf.proto.ParsedRemoteInputProto;
import com.heytap.health.ntf.proto.StandardStyleProto;
import com.heytap.health.watch.notification.HealthNotificationBean;
import com.heytap.health.watch.notification.MessageStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/a0q;", "Lcom/oplus/aiunit/vision/sh1;", "<init>", "()V", "Lcom/heytap/health/watch/notification/HealthNotificationBean;", "hnb", "Lcom/heytap/health/ntf/proto/NotificationStyleProto;", "r", "(Lcom/heytap/health/watch/notification/HealthNotificationBean;)Lcom/heytap/health/ntf/proto/NotificationStyleProto;", "Lcom/heytap/health/ntf/proto/ParsedNotificationProto$Builder;", "build", "", TtmlNode.TAG_P, "(Lcom/heytap/health/watch/notification/HealthNotificationBean;Lcom/heytap/health/ntf/proto/ParsedNotificationProto$Builder;)V", "", "Lcom/google/android/libraries/wear/companion/notification/parser/ParsedNotificationAction;", DBWristTemperatureStat.ACTIONS, "", "Lcom/heytap/health/ntf/proto/ParsedNotificationActionProto;", "I", "(Ljava/util/List;)Ljava/util/List;", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWuyiConverterWorker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WuyiConverterWorker.kt\ncom/heytap/health/watch/notification/impl/transceiver/convert/WuyiConverterWorker\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,207:1\n1869#2,2:208\n1869#2,2:210\n1878#2,2:212\n1878#2,2:214\n1878#2,3:216\n1880#2:219\n1880#2:220\n*S KotlinDebug\n*F\n+ 1 WuyiConverterWorker.kt\ncom/heytap/health/watch/notification/impl/transceiver/convert/WuyiConverterWorker\n*L\n78#1:208,2\n113#1:210,2\n179#1:212,2\n183#1:214,2\n188#1:216,3\n183#1:219\n179#1:220\n*E\n"})
/* loaded from: classes2.dex */
public final class a0q extends sh1 {
    public final List<ParsedNotificationActionProto> I(List<? extends ParsedNotificationAction> actions) {
        String string;
        ArrayList arrayList = new ArrayList();
        Iterator it = actions.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ParsedNotificationAction parsedNotificationAction = (ParsedNotificationAction) next;
            List<ParsedRemoteInput> remoteInputs = parsedNotificationAction.getRemoteInputs();
            ParsedNotificationActionProto.Builder builderNewBuilder = ParsedNotificationActionProto.newBuilder();
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it2 = remoteInputs.iterator();
            int i3 = 0;
            while (true) {
                string = "";
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                ParsedRemoteInput parsedRemoteInput = (ParsedRemoteInput) next2;
                ParsedRemoteInputProto.Builder builderNewBuilder2 = ParsedRemoteInputProto.newBuilder();
                Intrinsics.checkNotNullExpressionValue(builderNewBuilder2, "newBuilder(...)");
                CharSequence label = parsedRemoteInput.getLabel();
                builderNewBuilder2.setLabel((label == null || label.length() != 0) ? String.valueOf(parsedRemoteInput.getLabel()) : "");
                builderNewBuilder2.setResultKey(parsedRemoteInput.getResultKey());
                ArrayList arrayList3 = new ArrayList();
                int i5 = 0;
                for (Object obj : parsedRemoteInput.getChoices()) {
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    arrayList3.add(i5, ((CharSequence) obj).toString());
                    it = it;
                    i5 = i6;
                }
                Iterator it3 = it;
                builderNewBuilder2.addAllChoices(arrayList3);
                builderNewBuilder2.setAllowFreeFormInput(parsedRemoteInput.getAllowFreeFormInput());
                GeneratedMessageLite generatedMessageLiteBuild = builderNewBuilder2.build();
                Intrinsics.checkNotNullExpressionValue(generatedMessageLiteBuild, "build(...)");
                arrayList2.add(i3, generatedMessageLiteBuild);
                it = it3;
                i3 = i4;
            }
            Iterator it4 = it;
            builderNewBuilder.addAllRemoteInputs(arrayList2);
            builderNewBuilder.setAllowGeneratedReplies(parsedNotificationAction.getAllowGeneratedReplies());
            builderNewBuilder.setIntentId(parsedNotificationAction.getIntentId());
            if (parsedNotificationAction.getTitle().length() != 0) {
                string = parsedNotificationAction.getTitle().toString();
            }
            builderNewBuilder.setTitle(string);
            GeneratedMessageLite generatedMessageLiteBuild2 = builderNewBuilder.build();
            Intrinsics.checkNotNullExpressionValue(generatedMessageLiteBuild2, "build(...)");
            arrayList.add(i, generatedMessageLiteBuild2);
            it = it4;
            i = i2;
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.sh1
    public void p(@NotNull HealthNotificationBean hnb, @NotNull ParsedNotificationProto.Builder build) {
        Intrinsics.checkNotNullParameter(hnb, "hnb");
        Intrinsics.checkNotNullParameter(build, "build");
        if (hnb.getOrigin() instanceof StatusBarNotification) {
            return;
        }
        Object origin = hnb.getOrigin();
        Intrinsics.checkNotNull(origin, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.notification.parser.ParsedNotification");
        ParsedNotification parsedNotification = (ParsedNotification) origin;
        List<ParsedNotificationActionProto> listI = I(parsedNotification.getWearableActions());
        if (!listI.isEmpty()) {
            build.addAllWearableActions(listI);
            return;
        }
        List<ParsedNotificationActionProto> listI2 = I(parsedNotification.getActions());
        if (listI2.isEmpty()) {
            return;
        }
        build.addAllActions(listI2);
    }

    @Override // com.oplus.aiunit.vision.sh1
    @NotNull
    public NotificationStyleProto r(@NotNull HealthNotificationBean hnb) {
        Bitmap bitmapDecodeByteArray;
        Intrinsics.checkNotNullParameter(hnb, "hnb");
        NotificationStyleProto.Builder builderNewBuilder = NotificationStyleProto.newBuilder();
        if (hnb.getOrigin() instanceof StatusBarNotification) {
            builderNewBuilder.setStandardStyle(StandardStyleProto.newBuilder().setBody(g(hnb.getContent())).build());
            NotificationStyleProto notificationStyleProtoBuild = builderNewBuilder.build();
            Intrinsics.checkNotNullExpressionValue(notificationStyleProtoBuild, "build(...)");
            return notificationStyleProtoBuild;
        }
        int value = hnb.getStyle().getValue();
        builderNewBuilder.setStyleType(String.valueOf(value));
        if (value == MessageStyle.STYLE_BIG_PICTURE.getValue()) {
            Object origin = hnb.getOrigin();
            Intrinsics.checkNotNull(origin, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.notification.parser.ParsedNotification");
            NotificationStyle style = ((ParsedNotification) origin).getStyle();
            Intrinsics.checkNotNull(style, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.notification.parser.BigPictureStyle");
            BigPictureStyle bigPictureStyle = (BigPictureStyle) style;
            builderNewBuilder.setBigPictureStyle(BigPictureStyleProto.newBuilder().setBody(g(bigPictureStyle.getBody())).setPicture(BigPictureProto.newBuilder().setPicKey(hnb.getKey() + "_big_picture").setPicType("_big_picture").build()).build());
            if (bigPictureStyle.getBigPicture() instanceof BigPictureImage.BitmapImage) {
                BigPictureImage bigPicture = bigPictureStyle.getBigPicture();
                Intrinsics.checkNotNull(bigPicture, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.notification.parser.BigPictureImage.BitmapImage");
                z(((BigPictureImage.BitmapImage) bigPicture).getZza(), hnb);
            } else if (bigPictureStyle.getBigPicture() instanceof BigPictureImage.BytesImage) {
                BigPictureImage bigPicture2 = bigPictureStyle.getBigPicture();
                Intrinsics.checkNotNull(bigPicture2, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.notification.parser.BigPictureImage.BytesImage");
                BigPictureImage.BytesImage bytesImage = (BigPictureImage.BytesImage) bigPicture2;
                Bitmap bitmapDecodeByteArray2 = BitmapFactory.decodeByteArray(bytesImage.getZza(), 0, bytesImage.getZza().length);
                Intrinsics.checkNotNull(bitmapDecodeByteArray2);
                z(bitmapDecodeByteArray2, hnb);
            }
        } else if (value == MessageStyle.STYLE_INBOX.getValue()) {
            Object origin2 = hnb.getOrigin();
            Intrinsics.checkNotNull(origin2, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.notification.parser.ParsedNotification");
            NotificationStyle style2 = ((ParsedNotification) origin2).getStyle();
            Intrinsics.checkNotNull(style2, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.notification.parser.InboxStyle");
            InboxStyle inboxStyle = (InboxStyle) style2;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = inboxStyle.getTexts().iterator();
            while (it.hasNext()) {
                arrayList.add(g((CharSequence) it.next()));
            }
            builderNewBuilder.setInboxStyle(InboxStyleProto.newBuilder().setBody(g(inboxStyle.getBody())).setBigTitle(g(inboxStyle.getBigTitle())).addAllTexts(arrayList).build());
        } else if (value == MessageStyle.STYLE_BIG_TEXT.getValue()) {
            Object origin3 = hnb.getOrigin();
            Intrinsics.checkNotNull(origin3, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.notification.parser.ParsedNotification");
            NotificationStyle style3 = ((ParsedNotification) origin3).getStyle();
            Intrinsics.checkNotNull(style3, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.notification.parser.BigTextStyle");
            BigTextStyle bigTextStyle = (BigTextStyle) style3;
            builderNewBuilder.setBigTextStyle(BigTextStyleProto.newBuilder().setBody(g(bigTextStyle.getBody())).setBigText(g(bigTextStyle.getBigText())).setBigTitle(g(bigTextStyle.getBigTitle())).build());
        } else if (value == MessageStyle.STYLE_MESSAGING.getValue()) {
            Object origin4 = hnb.getOrigin();
            Intrinsics.checkNotNull(origin4, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.notification.parser.ParsedNotification");
            NotificationStyle style4 = ((ParsedNotification) origin4).getStyle();
            Intrinsics.checkNotNull(style4, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.notification.parser.MessagingStyle");
            MessagingStyle messagingStyle = (MessagingStyle) style4;
            MessagingStyleProto.Builder builderNewBuilder2 = MessagingStyleProto.newBuilder();
            builderNewBuilder2.setBody("");
            builderNewBuilder2.setDeviceUserKey(g(messagingStyle.getDeviceUserKey()));
            builderNewBuilder2.setTitle(g(messagingStyle.getTitle()));
            builderNewBuilder2.setDeviceUser(g(messagingStyle.getDeviceUser()));
            builderNewBuilder2.setIsGroupConversation(messagingStyle.isGroupConversation());
            List<Message> messages = messagingStyle.getMessages();
            ArrayList arrayList2 = new ArrayList();
            for (Message message : messages) {
                ChatMessageProto.Builder builderNewBuilder3 = ChatMessageProto.newBuilder();
                MessageImage image = message.getImage();
                if (image instanceof MessageImage.BitmapImage) {
                    bitmapDecodeByteArray = ((MessageImage.BitmapImage) image).getZza();
                } else if (image instanceof MessageImage.BytesImage) {
                    MessageImage.BytesImage bytesImage2 = (MessageImage.BytesImage) image;
                    bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bytesImage2.getZza(), 0, bytesImage2.getZza().length);
                } else {
                    bitmapDecodeByteArray = null;
                }
                Intrinsics.checkNotNull(builderNewBuilder3);
                F(bitmapDecodeByteArray, builderNewBuilder3);
                E(message.getSenderAvatar(), message.getSenderKey(), g(message.getSenderName()), builderNewBuilder3);
                builderNewBuilder3.setSenderName(g(message.getSenderName()));
                builderNewBuilder3.setText(g(message.getText()));
                builderNewBuilder3.setTimestampMillis(message.getTimestampMillis());
                ChatMessageProto chatMessageProtoBuild = builderNewBuilder3.build();
                Intrinsics.checkNotNullExpressionValue(chatMessageProtoBuild, "build(...)");
                arrayList2.add(chatMessageProtoBuild);
            }
            builderNewBuilder2.addAllMessages(arrayList2);
            builderNewBuilder.setMessagingStyle((MessagingStyleProto) builderNewBuilder2.build());
        } else if (value == MessageStyle.STYLE_CUSTOM.getValue()) {
            Object origin5 = hnb.getOrigin();
            Intrinsics.checkNotNull(origin5, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.notification.parser.ParsedNotification");
            NotificationStyle style5 = ((ParsedNotification) origin5).getStyle();
            Intrinsics.checkNotNull(style5, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.notification.parser.CustomStyle");
            StandardStyleProto standardStyleProtoBuild = StandardStyleProto.newBuilder().setBody(g(((CustomStyle) style5).getBody())).build();
            builderNewBuilder.setStyleType(String.valueOf(MessageStyle.STYLE_STANDARD.getValue()));
            builderNewBuilder.setStandardStyle(standardStyleProtoBuild);
        } else {
            Object origin6 = hnb.getOrigin();
            Intrinsics.checkNotNull(origin6, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.notification.parser.ParsedNotification");
            NotificationStyle style6 = ((ParsedNotification) origin6).getStyle();
            Intrinsics.checkNotNull(style6, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.notification.parser.StandardStyle");
            StandardStyleProto standardStyleProtoBuild2 = StandardStyleProto.newBuilder().setBody(g(((StandardStyle) style6).getBody())).build();
            builderNewBuilder.setStyleType(String.valueOf(MessageStyle.STYLE_STANDARD.getValue()));
            builderNewBuilder.setStandardStyle(standardStyleProtoBuild2);
        }
        NotificationStyleProto notificationStyleProtoBuild2 = builderNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(notificationStyleProtoBuild2, "build(...)");
        return notificationStyleProtoBuild2;
    }
}
