package com.oplus.aiunit.vision;

import android.app.Notification;
import android.app.RemoteInput;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.service.notification.StatusBarNotification;
import androidx.core.app.NotificationCompat;
import androidx.core.app.Person;
import androidx.core.graphics.drawable.DrawableKt;
import androidx.core.graphics.drawable.IconCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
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
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\tR\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, d2 = {"Lcom/oplus/aiunit/vision/nso;", "Lcom/oplus/aiunit/vision/sh1;", "<init>", "()V", "Lcom/heytap/health/watch/notification/HealthNotificationBean;", "hnb", "", "Lcom/heytap/health/ntf/proto/ParsedNotificationActionProto;", "J", "(Lcom/heytap/health/watch/notification/HealthNotificationBean;)Ljava/util/List;", "Lcom/heytap/health/ntf/proto/NotificationStyleProto;", "r", "(Lcom/heytap/health/watch/notification/HealthNotificationBean;)Lcom/heytap/health/ntf/proto/NotificationStyleProto;", "Lcom/heytap/health/ntf/proto/ParsedNotificationProto$Builder;", "build", "", TtmlNode.TAG_P, "(Lcom/heytap/health/watch/notification/HealthNotificationBean;Lcom/heytap/health/ntf/proto/ParsedNotificationProto$Builder;)V", "Landroid/os/Bundle;", "extras", "Lcom/heytap/health/ntf/proto/MessagingStyleProto$Builder;", "proto", "K", "(Landroid/os/Bundle;Lcom/heytap/health/ntf/proto/MessagingStyleProto$Builder;)V", "I", "", "d", "Ljava/lang/String;", "tag", "e", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWatch4ProtocolConverterWorker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Watch4ProtocolConverterWorker.kt\ncom/heytap/health/watch/notification/impl/transceiver/convert/Watch4ProtocolConverterWorker\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,259:1\n13472#2,2:260\n13537#2,2:266\n13537#2,3:268\n13539#2:271\n13537#2,2:273\n13537#2,2:275\n13537#2,3:277\n13539#2:280\n13539#2:281\n1869#3,2:262\n1878#3,2:264\n1880#3:272\n*S KotlinDebug\n*F\n+ 1 Watch4ProtocolConverterWorker.kt\ncom/heytap/health/watch/notification/impl/transceiver/convert/Watch4ProtocolConverterWorker\n*L\n79#1:260,2\n201#1:266,2\n206#1:268,3\n201#1:271\n230#1:273,2\n234#1:275,2\n239#1:277,3\n234#1:280\n230#1:281\n131#1:262,2\n197#1:264,2\n197#1:272\n*E\n"})
/* loaded from: classes2.dex */
public final class nso extends sh1 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String tag = "NTF_Watch4Proto";

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/oplus/aiunit/vision/nso$a;", "", "<init>", "()V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.nso$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a() {
            f2b.o("NTF_Converter", "syncWearOSSwitchesStatusToStub: start");
            com.heytap.health.watch.notification.b.a.d();
        }

        public Companion() {
        }
    }

    private final List<ParsedNotificationActionProto> J(HealthNotificationBean hnb) {
        ArrayList parcelableArrayList;
        String str;
        ArrayList arrayList = new ArrayList();
        Object origin = hnb.getOrigin();
        Intrinsics.checkNotNull(origin, "null cannot be cast to non-null type android.service.notification.StatusBarNotification");
        Bundle bundle = ((StatusBarNotification) origin).getNotification().extras.getBundle("android.wearable.EXTENSIONS");
        if (bundle != null && (parcelableArrayList = bundle.getParcelableArrayList(DBWristTemperatureStat.ACTIONS)) != null) {
            Iterator it = parcelableArrayList.iterator();
            int i = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Notification.Action action = (Notification.Action) next;
                RemoteInput[] remoteInputs = action.getRemoteInputs();
                ParsedNotificationActionProto.Builder builderNewBuilder = ParsedNotificationActionProto.newBuilder();
                ArrayList arrayList2 = new ArrayList();
                String str2 = "";
                if (remoteInputs != null) {
                    int length = remoteInputs.length;
                    int i3 = 0;
                    int i4 = 0;
                    while (i3 < length) {
                        RemoteInput remoteInput = remoteInputs[i3];
                        int i5 = i4 + 1;
                        ParsedRemoteInputProto.Builder builderNewBuilder2 = ParsedRemoteInputProto.newBuilder();
                        Iterator it2 = it;
                        Intrinsics.checkNotNullExpressionValue(builderNewBuilder2, "newBuilder(...)");
                        CharSequence label = remoteInput.getLabel();
                        builderNewBuilder2.setLabel((label == null || label.length() != 0) ? remoteInput.getLabel().toString() : str2);
                        builderNewBuilder2.setResultKey(remoteInput.getResultKey());
                        ArrayList arrayList3 = new ArrayList();
                        int i6 = i2;
                        CharSequence[] choices = remoteInput.getChoices();
                        RemoteInput[] remoteInputArr = remoteInputs;
                        if (choices != null) {
                            int length2 = choices.length;
                            str = str2;
                            int i7 = 0;
                            int i8 = 0;
                            while (i7 < length2) {
                                arrayList3.add(i8, choices[i7].toString());
                                i7++;
                                i8++;
                            }
                        } else {
                            str = str2;
                        }
                        builderNewBuilder2.addAllChoices(arrayList3);
                        builderNewBuilder2.setAllowFreeFormInput(remoteInput.getAllowFreeFormInput());
                        GeneratedMessageLite generatedMessageLiteBuild = builderNewBuilder2.build();
                        Intrinsics.checkNotNullExpressionValue(generatedMessageLiteBuild, "build(...)");
                        arrayList2.add(i4, generatedMessageLiteBuild);
                        i3++;
                        i4 = i5;
                        it = it2;
                        i2 = i6;
                        remoteInputs = remoteInputArr;
                        str2 = str;
                    }
                }
                Iterator it3 = it;
                int i9 = i2;
                String str3 = str2;
                builderNewBuilder.addAllRemoteInputs(arrayList2);
                builderNewBuilder.setAllowGeneratedReplies(false);
                builderNewBuilder.setIntentId(hnb.getKey() + "^~^" + (i + 100));
                CharSequence title = action.title;
                Intrinsics.checkNotNullExpressionValue(title, "title");
                builderNewBuilder.setTitle(title.length() == 0 ? str3 : action.title.toString());
                GeneratedMessageLite generatedMessageLiteBuild2 = builderNewBuilder.build();
                Intrinsics.checkNotNullExpressionValue(generatedMessageLiteBuild2, "build(...)");
                arrayList.add(i, generatedMessageLiteBuild2);
                it = it3;
                i = i9;
            }
        }
        return arrayList;
    }

    public final List<ParsedNotificationActionProto> I(HealthNotificationBean hnb) {
        int i;
        ArrayList arrayList = new ArrayList();
        Object origin = hnb.getOrigin();
        Intrinsics.checkNotNull(origin, "null cannot be cast to non-null type android.service.notification.StatusBarNotification");
        Notification.Action[] actionArr = ((StatusBarNotification) origin).getNotification().actions;
        if (actionArr != null) {
            int length = actionArr.length;
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                Notification.Action action = actionArr[i2];
                int i4 = i3 + 1;
                RemoteInput[] remoteInputs = action.getRemoteInputs();
                ParsedNotificationActionProto.Builder builderNewBuilder = ParsedNotificationActionProto.newBuilder();
                ArrayList arrayList2 = new ArrayList();
                String string = "";
                if (remoteInputs != null) {
                    int length2 = remoteInputs.length;
                    int i5 = 0;
                    int i6 = 0;
                    while (i5 < length2) {
                        RemoteInput remoteInput = remoteInputs[i5];
                        int i7 = i6 + 1;
                        ParsedRemoteInputProto.Builder builderNewBuilder2 = ParsedRemoteInputProto.newBuilder();
                        Notification.Action[] actionArr2 = actionArr;
                        Intrinsics.checkNotNullExpressionValue(builderNewBuilder2, "newBuilder(...)");
                        CharSequence label = remoteInput.getLabel();
                        builderNewBuilder2.setLabel((label == null || label.length() != 0) ? remoteInput.getLabel().toString() : "");
                        builderNewBuilder2.setResultKey(remoteInput.getResultKey());
                        ArrayList arrayList3 = new ArrayList();
                        int i8 = length;
                        CharSequence[] choices = remoteInput.getChoices();
                        int i9 = i2;
                        if (choices != null) {
                            int length3 = choices.length;
                            i = i4;
                            int i10 = 0;
                            int i11 = 0;
                            while (i10 < length3) {
                                arrayList3.add(i11, choices[i10].toString());
                                i10++;
                                i11++;
                            }
                        } else {
                            i = i4;
                        }
                        builderNewBuilder2.addAllChoices(arrayList3);
                        builderNewBuilder2.setAllowFreeFormInput(remoteInput.getAllowFreeFormInput());
                        GeneratedMessageLite generatedMessageLiteBuild = builderNewBuilder2.build();
                        Intrinsics.checkNotNullExpressionValue(generatedMessageLiteBuild, "build(...)");
                        arrayList2.add(i6, generatedMessageLiteBuild);
                        i5++;
                        i6 = i7;
                        actionArr = actionArr2;
                        length = i8;
                        i2 = i9;
                        i4 = i;
                    }
                }
                Notification.Action[] actionArr3 = actionArr;
                int i12 = length;
                int i13 = i2;
                int i14 = i4;
                builderNewBuilder.addAllRemoteInputs(arrayList2);
                builderNewBuilder.setAllowGeneratedReplies(false);
                builderNewBuilder.setIntentId(hnb.getKey() + "^~^" + i3);
                CharSequence title = action.title;
                Intrinsics.checkNotNullExpressionValue(title, "title");
                if (title.length() != 0) {
                    string = action.title.toString();
                }
                builderNewBuilder.setTitle(string);
                GeneratedMessageLite generatedMessageLiteBuild2 = builderNewBuilder.build();
                Intrinsics.checkNotNullExpressionValue(generatedMessageLiteBuild2, "build(...)");
                arrayList.add(i3, generatedMessageLiteBuild2);
                i2 = i13 + 1;
                actionArr = actionArr3;
                length = i12;
                i3 = i14;
            }
        }
        return arrayList;
    }

    public final void K(Bundle extras, MessagingStyleProto.Builder proto) {
        String strG = g(extras.getCharSequence(NotificationCompat.EXTRA_SELF_DISPLAY_NAME));
        if (strG.length() == 0) {
            strG = "place_holder";
        }
        proto.setDeviceUser(strG);
        proto.setDeviceUserKey(strG);
    }

    @Override // com.oplus.aiunit.vision.sh1
    public void p(@NotNull HealthNotificationBean hnb, @NotNull ParsedNotificationProto.Builder build) {
        Intrinsics.checkNotNullParameter(hnb, "hnb");
        Intrinsics.checkNotNullParameter(build, "build");
        if (qyc.a.e(hnb.getPackageName())) {
            f2b.o(this.tag, "convertActions: call notification ignore");
            return;
        }
        List<ParsedNotificationActionProto> listJ = J(hnb);
        if (!listJ.isEmpty()) {
            build.addAllWearableActions(listJ);
            return;
        }
        List<ParsedNotificationActionProto> listI = I(hnb);
        if (listI.isEmpty()) {
            return;
        }
        build.addAllActions(listI);
    }

    @Override // com.oplus.aiunit.vision.sh1
    @NotNull
    public NotificationStyleProto r(@NotNull HealthNotificationBean hnb) throws IOException {
        IconCompat icon;
        Person person;
        CharSequence name;
        String dataMimeType;
        android.app.Person person2;
        Intrinsics.checkNotNullParameter(hnb, "hnb");
        NotificationStyleProto.Builder builderNewBuilder = NotificationStyleProto.newBuilder();
        int value = hnb.getStyle().getValue();
        builderNewBuilder.setStyleType(String.valueOf(value));
        if (value == MessageStyle.STYLE_BIG_PICTURE.getValue()) {
            Object origin = hnb.getOrigin();
            Intrinsics.checkNotNull(origin, "null cannot be cast to non-null type android.service.notification.StatusBarNotification");
            builderNewBuilder.setBigPictureStyle(BigPictureStyleProto.newBuilder().setBody(g(hnb.getContent())).setPicture(BigPictureProto.newBuilder().setPicKey(hnb.getKey() + "_big_picture").setPicType("_big_picture").build()).build());
            Bitmap bitmap = (Bitmap) ((StatusBarNotification) origin).getNotification().extras.getParcelable(NotificationCompat.EXTRA_PICTURE);
            if (bitmap != null) {
                z(bitmap, hnb);
            }
        } else {
            if (value == MessageStyle.STYLE_INBOX.getValue()) {
                Object origin2 = hnb.getOrigin();
                Intrinsics.checkNotNull(origin2, "null cannot be cast to non-null type android.service.notification.StatusBarNotification");
                StatusBarNotification statusBarNotification = (StatusBarNotification) origin2;
                CharSequence[] charSequenceArray = statusBarNotification.getNotification().extras.getCharSequenceArray(NotificationCompat.EXTRA_TEXT_LINES);
                ArrayList arrayList = new ArrayList();
                if (charSequenceArray != null) {
                    for (CharSequence charSequence : charSequenceArray) {
                        arrayList.add(g(charSequence));
                    }
                }
                builderNewBuilder.setInboxStyle(InboxStyleProto.newBuilder().setBody(g(hnb.getContent())).setBigTitle(g(statusBarNotification.getNotification().extras.getCharSequence(NotificationCompat.EXTRA_BIG_TEXT))).addAllTexts(arrayList).build());
            } else if (value == MessageStyle.STYLE_BIG_TEXT.getValue()) {
                Object origin3 = hnb.getOrigin();
                Intrinsics.checkNotNull(origin3, "null cannot be cast to non-null type android.service.notification.StatusBarNotification");
                builderNewBuilder.setBigTextStyle(BigTextStyleProto.newBuilder().setBody(g(hnb.getContent())).setBigText(g(((StatusBarNotification) origin3).getNotification().extras.getCharSequence(NotificationCompat.EXTRA_BIG_TEXT))).setBigTitle(g(hnb.getTitle())).build());
            } else if (value == MessageStyle.STYLE_MESSAGING.getValue()) {
                Object origin4 = hnb.getOrigin();
                Intrinsics.checkNotNull(origin4, "null cannot be cast to non-null type android.service.notification.StatusBarNotification");
                StatusBarNotification statusBarNotification2 = (StatusBarNotification) origin4;
                Bundle bundle = statusBarNotification2.getNotification().extras;
                MessagingStyleProto.Builder builderNewBuilder2 = MessagingStyleProto.newBuilder();
                builderNewBuilder2.setTitle(g(bundle.getCharSequence(NotificationCompat.EXTRA_CONVERSATION_TITLE)));
                builderNewBuilder2.setIsGroupConversation(bundle.getBoolean(NotificationCompat.EXTRA_IS_GROUP_CONVERSATION));
                if (Build.VERSION.SDK_INT < 33 || (person2 = (android.app.Person) bundle.getParcelable("android.messagingUser", android.app.Person.class)) == null || person2.getName() == null) {
                    Intrinsics.checkNotNull(bundle);
                    Intrinsics.checkNotNull(builderNewBuilder2);
                    K(bundle, builderNewBuilder2);
                } else {
                    CharSequence name2 = person2.getName();
                    if (name2 != null) {
                        builderNewBuilder2.setDeviceUser(name2.toString());
                        builderNewBuilder2.setDeviceUserKey(name2.toString());
                    }
                }
                String strG = g(bundle.getCharSequence(NotificationCompat.EXTRA_TEXT));
                if (strG.length() == 0) {
                    strG = "place_holder";
                }
                builderNewBuilder2.setBody(strG);
                NotificationCompat.MessagingStyle messagingStyleExtractMessagingStyleFromNotification = NotificationCompat.MessagingStyle.extractMessagingStyleFromNotification(statusBarNotification2.getNotification());
                List<NotificationCompat.MessagingStyle.Message> messages = messagingStyleExtractMessagingStyleFromNotification != null ? messagingStyleExtractMessagingStyleFromNotification.getMessages() : null;
                ArrayList arrayList2 = new ArrayList();
                if (messages != null) {
                    for (NotificationCompat.MessagingStyle.Message message : messages) {
                        ChatMessageProto.Builder builderNewBuilder3 = ChatMessageProto.newBuilder();
                        Uri dataUri = message.getDataUri();
                        if (dataUri != null && (dataMimeType = message.getDataMimeType()) != null) {
                            String lowerCase = dataMimeType.toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                            if (lowerCase != null && StringsKt.startsWith$default(lowerCase, "image/", false, 2, (Object) null)) {
                                f2b.o(this.tag, "convertStyle: " + message.getDataMimeType());
                                Bitmap bitmap2 = MediaStore.Images.Media.getBitmap(jf8.a().getContentResolver(), dataUri);
                                Intrinsics.checkNotNull(builderNewBuilder3);
                                F(bitmap2, builderNewBuilder3);
                            }
                        }
                        Person person3 = message.getPerson();
                        if (person3 != null && (icon = person3.getIcon()) != null && (person = message.getPerson()) != null && (name = person.getName()) != null) {
                            Drawable drawableLoadDrawable = icon.loadDrawable(jf8.a());
                            Bitmap bitmap$default = drawableLoadDrawable != null ? DrawableKt.toBitmap$default(drawableLoadDrawable, 0, 0, null, 7, null) : null;
                            String strG2 = g(name);
                            String strG3 = g(name);
                            Intrinsics.checkNotNull(builderNewBuilder3);
                            E(bitmap$default, strG2, strG3, builderNewBuilder3);
                        }
                        Person person4 = message.getPerson();
                        builderNewBuilder3.setSenderName(g(person4 != null ? person4.getName() : null));
                        builderNewBuilder3.setText(g(message.getText()));
                        builderNewBuilder3.setTimestampMillis(message.getTimestamp());
                        ChatMessageProto chatMessageProtoBuild = builderNewBuilder3.build();
                        Intrinsics.checkNotNullExpressionValue(chatMessageProtoBuild, "build(...)");
                        arrayList2.add(chatMessageProtoBuild);
                    }
                }
                builderNewBuilder2.addAllMessages(arrayList2);
                builderNewBuilder.setMessagingStyle((MessagingStyleProto) builderNewBuilder2.build());
            } else {
                builderNewBuilder.setStandardStyle(StandardStyleProto.newBuilder().setBody(g(hnb.getContent())).build());
            }
        }
        NotificationStyleProto notificationStyleProtoBuild = builderNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(notificationStyleProtoBuild, "build(...)");
        return notificationStyleProtoBuild;
    }
}
