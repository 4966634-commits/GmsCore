package com.google.android.gms.internal.wear_companion;

import android.graphics.Bitmap;
import com.google.android.libraries.wear.companion.notification.parser.BigPictureImage;
import com.google.android.libraries.wear.companion.notification.parser.BigPictureStyle;
import com.google.android.libraries.wear.companion.notification.parser.BigTextStyle;
import com.google.android.libraries.wear.companion.notification.parser.CustomStyle;
import com.google.android.libraries.wear.companion.notification.parser.InboxStyle;
import com.google.android.libraries.wear.companion.notification.parser.Message;
import com.google.android.libraries.wear.companion.notification.parser.MessageImage;
import com.google.android.libraries.wear.companion.notification.parser.MessagingStyle;
import com.google.android.libraries.wear.companion.notification.parser.NotificationStyle;
import com.google.android.libraries.wear.companion.notification.parser.ParsedChannel;
import com.google.android.libraries.wear.companion.notification.parser.ParsedContentIntent;
import com.google.android.libraries.wear.companion.notification.parser.ParsedNotification;
import com.google.android.libraries.wear.companion.notification.parser.ParsedNotificationAction;
import com.google.android.libraries.wear.companion.notification.parser.ProgressStyle;
import com.google.android.libraries.wear.companion.notification.parser.StandardStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes3.dex */
public final class zzesm {
    private zzesm() {
        throw null;
    }

    public final zzesn zza(ParsedNotification parsedNotification) {
        String string;
        String string2;
        String str;
        String str2;
        String str3;
        String str4;
        ArrayList arrayList;
        Boolean boolValueOf;
        String str5;
        Boolean bool;
        ArrayList arrayList2;
        ArrayList arrayList3;
        Integer num;
        String str6;
        String str7;
        String strZzi;
        String str8;
        String string3;
        String str9;
        ArrayList arrayList4;
        String str10;
        String strZzj;
        String string4;
        String strZzj2;
        String strZzj3;
        Intrinsics.checkNotNullParameter(parsedNotification, "<this>");
        NotificationStyle style = parsedNotification.getStyle();
        if (style instanceof StandardStyle) {
            string = ((StandardStyle) style).getBody().toString();
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            arrayList = null;
            boolValueOf = null;
            str5 = null;
            string2 = null;
            bool = null;
            arrayList2 = null;
            arrayList3 = null;
            num = null;
            str6 = null;
            str7 = null;
            strZzi = null;
            arrayList4 = null;
            str8 = null;
            string3 = null;
            str9 = null;
        } else if (style instanceof BigTextStyle) {
            BigTextStyle bigTextStyle = (BigTextStyle) style;
            CharSequence bigText = bigTextStyle.getBigText();
            String string5 = bigText != null ? bigText.toString() : null;
            CharSequence body = bigTextStyle.getBody();
            String string6 = body != null ? body.toString() : null;
            CharSequence bigTitle = bigTextStyle.getBigTitle();
            string2 = bigTitle != null ? bigTitle.toString() : null;
            str5 = string5;
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            arrayList = null;
            boolValueOf = null;
            bool = null;
            arrayList2 = null;
            arrayList3 = null;
            num = null;
            str6 = null;
            str7 = null;
            strZzi = null;
            arrayList4 = null;
            str8 = null;
            string3 = null;
            str9 = null;
            string = string6;
        } else {
            if (style instanceof BigPictureStyle) {
                BigPictureStyle bigPictureStyle = (BigPictureStyle) style;
                BigPictureImage bigPicture = bigPictureStyle.getBigPicture();
                if (bigPicture instanceof BigPictureImage.BitmapImage) {
                    strZzj3 = zzche.zzi(zzche.zza, ((BigPictureImage.BitmapImage) bigPicture).getZza(), 0, null, 3, null);
                } else {
                    if (!(bigPicture instanceof BigPictureImage.BytesImage)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    strZzj3 = zzche.zza.zzj(((BigPictureImage.BytesImage) bigPicture).getZza(), MessageDigestAlgorithms.SHA_1);
                }
                CharSequence bigTitle2 = bigPictureStyle.getBigTitle();
                String string7 = bigTitle2 != null ? bigTitle2.toString() : null;
                CharSequence body2 = bigPictureStyle.getBody();
                string4 = body2 != null ? body2.toString() : null;
                CharSequence summary = bigPictureStyle.getSummary();
                string3 = summary != null ? summary.toString() : null;
                str8 = strZzj3;
                str = null;
                str2 = null;
                str3 = null;
                str4 = null;
                arrayList = null;
                boolValueOf = null;
                str5 = null;
                bool = null;
                arrayList2 = null;
                arrayList3 = null;
                num = null;
                str6 = null;
                str7 = null;
                strZzi = null;
                arrayList4 = null;
                str9 = null;
                string2 = string7;
            } else if (style instanceof CustomStyle) {
                CustomStyle customStyle = (CustomStyle) style;
                CharSequence title = customStyle.getTitle();
                String string8 = title != null ? title.toString() : null;
                CharSequence body3 = customStyle.getBody();
                string4 = body3 != null ? body3.toString() : null;
                BigPictureImage image = customStyle.getImage();
                if (image == null) {
                    strZzj2 = null;
                } else if (image instanceof BigPictureImage.BitmapImage) {
                    strZzj2 = zzche.zzi(zzche.zza, ((BigPictureImage.BitmapImage) image).getZza(), 0, null, 3, null);
                } else {
                    if (!(image instanceof BigPictureImage.BytesImage)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    strZzj2 = zzche.zza.zzj(((BigPictureImage.BytesImage) image).getZza(), MessageDigestAlgorithms.SHA_1);
                }
                str9 = strZzj2;
                str = string8;
                str2 = null;
                str3 = null;
                str4 = null;
                arrayList = null;
                boolValueOf = null;
                str5 = null;
                string2 = null;
                bool = null;
                arrayList2 = null;
                arrayList3 = null;
                num = null;
                str6 = null;
                str7 = null;
                strZzi = null;
                arrayList4 = null;
                str8 = null;
                string3 = null;
            } else if (style instanceof MessagingStyle) {
                MessagingStyle messagingStyle = (MessagingStyle) style;
                CharSequence title2 = messagingStyle.getTitle();
                String string9 = title2 != null ? title2.toString() : null;
                CharSequence deviceUser = messagingStyle.getDeviceUser();
                String string10 = deviceUser != null ? deviceUser.toString() : null;
                String deviceUserKey = messagingStyle.getDeviceUserKey();
                Bitmap deviceUserAvatar = messagingStyle.getDeviceUserAvatar();
                String strZzi2 = deviceUserAvatar != null ? zzche.zzi(zzche.zza, deviceUserAvatar, 0, null, 3, null) : null;
                List<Message> messages = messagingStyle.getMessages();
                ArrayList arrayList5 = new ArrayList();
                for (Message message : messages) {
                    CharSequence senderName = message.getSenderName();
                    String senderKey = message.getSenderKey();
                    Bitmap senderAvatar = message.getSenderAvatar();
                    String strZzi3 = senderAvatar != null ? zzche.zzi(zzche.zza, senderAvatar, 0, null, 3, null) : null;
                    CharSequence text = message.getText();
                    long timestampMillis = message.getTimestampMillis();
                    MessageImage image2 = message.getImage();
                    if (image2 != null) {
                        if (image2 instanceof MessageImage.BitmapImage) {
                            strZzj = zzche.zzi(zzche.zza, ((MessageImage.BitmapImage) image2).getZza(), 0, null, 3, null);
                        } else {
                            if (!(image2 instanceof MessageImage.BytesImage)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            strZzj = zzche.zza.zzj(((MessageImage.BytesImage) image2).getZza(), MessageDigestAlgorithms.SHA_1);
                        }
                        str10 = strZzj;
                    } else {
                        str10 = null;
                    }
                    arrayList5.add(new zzesl(senderName, senderKey, strZzi3, text, timestampMillis, str10));
                }
                boolValueOf = Boolean.valueOf(messagingStyle.isGroupConversation());
                str = string9;
                string = null;
                str5 = null;
                string2 = null;
                bool = null;
                arrayList2 = null;
                arrayList3 = null;
                num = null;
                str6 = null;
                str7 = null;
                strZzi = null;
                arrayList4 = null;
                str8 = null;
                string3 = null;
                str9 = null;
                str2 = string10;
                str3 = deviceUserKey;
                str4 = strZzi2;
                arrayList = arrayList5;
            } else if (style instanceof ProgressStyle) {
                ProgressStyle progressStyle = (ProgressStyle) style;
                Boolean boolValueOf2 = Boolean.valueOf(progressStyle.isProgressIndeterminate());
                ArrayList arrayList6 = new ArrayList(progressStyle.getProgressSegments());
                ArrayList arrayList7 = new ArrayList(progressStyle.getProgressPoints());
                Integer numValueOf = Integer.valueOf(progressStyle.getProgress());
                Bitmap progressTrackerIconBitmap = progressStyle.getProgressTrackerIconBitmap();
                String strZzi4 = progressTrackerIconBitmap != null ? zzche.zzi(zzche.zza, progressTrackerIconBitmap, 0, null, 3, null) : null;
                Bitmap progressStartIconBitmap = progressStyle.getProgressStartIconBitmap();
                String strZzi5 = progressStartIconBitmap != null ? zzche.zzi(zzche.zza, progressStartIconBitmap, 0, null, 3, null) : null;
                Bitmap progressEndIconBitmap = progressStyle.getProgressEndIconBitmap();
                strZzi = progressEndIconBitmap != null ? zzche.zzi(zzche.zza, progressEndIconBitmap, 0, null, 3, null) : null;
                bool = boolValueOf2;
                string = null;
                str = null;
                str2 = null;
                str3 = null;
                str4 = null;
                arrayList = null;
                boolValueOf = null;
                str5 = null;
                string2 = null;
                arrayList4 = null;
                str8 = null;
                string3 = null;
                str9 = null;
                arrayList2 = arrayList6;
                arrayList3 = arrayList7;
                num = numValueOf;
                str6 = strZzi4;
                str7 = strZzi5;
            } else {
                if (!(style instanceof InboxStyle)) {
                    throw new NoWhenBranchMatchedException();
                }
                InboxStyle inboxStyle = (InboxStyle) style;
                List<CharSequence> texts = inboxStyle.getTexts();
                ArrayList arrayList8 = new ArrayList();
                Iterator<T> it = texts.iterator();
                while (it.hasNext()) {
                    arrayList8.add(((CharSequence) it.next()).toString());
                }
                CharSequence bigTitle3 = inboxStyle.getBigTitle();
                String string11 = bigTitle3 != null ? bigTitle3.toString() : null;
                CharSequence body4 = inboxStyle.getBody();
                string = body4 != null ? body4.toString() : null;
                string2 = string11;
                str = null;
                str2 = null;
                str3 = null;
                str4 = null;
                arrayList = null;
                boolValueOf = null;
                str5 = null;
                bool = null;
                arrayList2 = null;
                arrayList3 = null;
                num = null;
                str6 = null;
                str7 = null;
                strZzi = null;
                str8 = null;
                string3 = null;
                str9 = null;
                arrayList4 = arrayList8;
            }
            string = string4;
        }
        int id = parsedNotification.getId();
        String key = parsedNotification.getKey();
        String groupKey = parsedNotification.getGroupKey();
        boolean zIsGroupSummary = parsedNotification.isGroupSummary();
        String tag = parsedNotification.getTag();
        CharSequence title3 = parsedNotification.getTitle();
        String string12 = title3 != null ? title3.toString() : null;
        String packageName = parsedNotification.getPackageName();
        String appName = parsedNotification.getAppName();
        int flags = parsedNotification.getFlags();
        int userId = parsedNotification.getUserId();
        String group = parsedNotification.getGroup();
        boolean zIsWorkProfile = parsedNotification.isWorkProfile();
        Bitmap appIconBitmap = parsedNotification.getAppIconBitmap();
        String strZzi6 = appIconBitmap != null ? zzche.zzi(zzche.zza, appIconBitmap, 0, null, 3, null) : null;
        Bitmap smallIconBitmap = parsedNotification.getSmallIconBitmap();
        String strZzi7 = smallIconBitmap != null ? zzche.zzi(zzche.zza, smallIconBitmap, 0, null, 3, null) : null;
        boolean zIsSmallIconVectorDrawable = parsedNotification.isSmallIconVectorDrawable();
        Bitmap largeIconBitmap = parsedNotification.getLargeIconBitmap();
        String strZzi8 = largeIconBitmap != null ? zzche.zzi(zzche.zza, largeIconBitmap, 0, null, 3, null) : null;
        int color = parsedNotification.getColor();
        boolean zIsInterruptible = parsedNotification.isInterruptible();
        boolean shouldOnlyAlertOnce = parsedNotification.getShouldOnlyAlertOnce();
        Integer groupAlertBehavior = parsedNotification.getGroupAlertBehavior();
        String bridgeTag = parsedNotification.getBridgeTag();
        CharSequence subText = parsedNotification.getSubText();
        String string13 = subText != null ? subText.toString() : null;
        ParsedContentIntent contentIntent = parsedNotification.getContentIntent();
        String id2 = contentIntent != null ? contentIntent.getId() : null;
        List<ParsedNotificationAction> actions = parsedNotification.getActions();
        ArrayList arrayList9 = new ArrayList();
        Iterator<T> it2 = actions.iterator();
        while (it2.hasNext()) {
            arrayList9.add(((ParsedNotificationAction) it2.next()).getIntentId());
        }
        List<ParsedNotificationAction> wearableActions = parsedNotification.getWearableActions();
        ArrayList arrayList10 = new ArrayList();
        Iterator<T> it3 = wearableActions.iterator();
        while (it3.hasNext()) {
            arrayList10.add(((ParsedNotificationAction) it3.next()).getIntentId());
        }
        boolean zIsEmergency = parsedNotification.isEmergency();
        boolean wasSuspended = parsedNotification.getWasSuspended();
        String category = parsedNotification.getCategory();
        boolean showWhen = parsedNotification.getShowWhen();
        int defaults = parsedNotification.getDefaults();
        ParsedChannel channel = parsedNotification.getChannel();
        String id3 = channel != null ? channel.getId() : null;
        ParsedChannel channel2 = parsedNotification.getChannel();
        Integer numValueOf2 = channel2 != null ? Integer.valueOf(channel2.getImportance()) : null;
        ParsedChannel channel3 = parsedNotification.getChannel();
        Boolean boolValueOf3 = channel3 != null ? Boolean.valueOf(channel3.getHasSound()) : null;
        ParsedChannel channel4 = parsedNotification.getChannel();
        Boolean boolValueOf4 = channel4 != null ? Boolean.valueOf(channel4.getShouldVibrate()) : null;
        ParsedChannel channel5 = parsedNotification.getChannel();
        return new zzesn(id, key, groupKey, zIsGroupSummary, tag, string12, packageName, appName, flags, userId, group, zIsWorkProfile, strZzi6, strZzi7, zIsSmallIconVectorDrawable, strZzi8, color, zIsInterruptible, shouldOnlyAlertOnce, groupAlertBehavior, bridgeTag, string13, id2, arrayList9, arrayList10, zIsEmergency, wasSuspended, category, showWhen, defaults, id3, numValueOf2, boolValueOf3, boolValueOf4, channel5 != null ? channel5.getVibrationPattern() : null, string, str, str2, str3, str4, arrayList, boolValueOf, str5, string2, bool, arrayList2, arrayList3, num, str6, str7, strZzi, arrayList4, str8, string3, str9);
    }

    public /* synthetic */ zzesm(DefaultConstructorMarker defaultConstructorMarker) {
    }
}
