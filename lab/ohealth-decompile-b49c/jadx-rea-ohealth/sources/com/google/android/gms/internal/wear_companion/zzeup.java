package com.google.android.gms.internal.wear_companion;

import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import com.google.android.libraries.wear.companion.notification.parser.BigPictureStyle;
import com.google.android.libraries.wear.companion.notification.parser.BigTextStyle;
import com.google.android.libraries.wear.companion.notification.parser.CustomStyle;
import com.google.android.libraries.wear.companion.notification.parser.InboxStyle;
import com.google.android.libraries.wear.companion.notification.parser.MessagingStyle;
import com.google.android.libraries.wear.companion.notification.parser.NotificationStyle;
import com.google.android.libraries.wear.companion.notification.parser.ParsedNotification;
import com.google.android.libraries.wear.companion.notification.parser.ProgressStyle;
import com.google.android.libraries.wear.companion.notification.parser.StandardStyle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzeup extends zzeuz {
    public static final zzeup zza = new zzeup();

    private zzeup() {
        super(null);
    }

    private final boolean zzd(ParsedNotification parsedNotification) {
        CharSequence title = parsedNotification.getTitle();
        return !(title == null || StringsKt.isBlank(title)) || zze(parsedNotification.getStyle());
    }

    private final boolean zze(NotificationStyle notificationStyle) {
        if ((notificationStyle instanceof BigPictureStyle) || (notificationStyle instanceof ProgressStyle)) {
            return true;
        }
        if (notificationStyle instanceof StandardStyle) {
            return !StringsKt.isBlank(((StandardStyle) notificationStyle).getBody());
        }
        if (notificationStyle instanceof MessagingStyle) {
            return !((MessagingStyle) notificationStyle).getMessages().isEmpty();
        }
        if (notificationStyle instanceof BigTextStyle) {
            BigTextStyle bigTextStyle = (BigTextStyle) notificationStyle;
            CharSequence bigText = bigTextStyle.getBigText();
            if (bigText != null && !StringsKt.isBlank(bigText)) {
                return true;
            }
            CharSequence bigTitle = bigTextStyle.getBigTitle();
            return (bigTitle == null || StringsKt.isBlank(bigTitle)) ? false : true;
        }
        if (notificationStyle instanceof InboxStyle) {
            CharSequence bigTitle2 = ((InboxStyle) notificationStyle).getBigTitle();
            return (bigTitle2 == null || StringsKt.isBlank(bigTitle2)) ? false : true;
        }
        if (!(notificationStyle instanceof CustomStyle)) {
            throw new NoWhenBranchMatchedException();
        }
        CustomStyle customStyle = (CustomStyle) notificationStyle;
        CharSequence title = customStyle.getTitle();
        if (title != null && !StringsKt.isBlank(title)) {
            return true;
        }
        CharSequence body = customStyle.getBody();
        return ((body == null || StringsKt.isBlank(body)) && customStyle.getImage() == null) ? false : true;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzeuz
    public final String zzb() {
        return "FilterEmptyNotifications";
    }

    @Override // com.google.android.gms.internal.wear_companion.zzeuz
    public final zzeuu zzc(StatusBarNotification notification, NotificationListenerService.RankingMap rankingMap, ParsedNotification parsedNotification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        Intrinsics.checkNotNullParameter(parsedNotification, "parsedNotification");
        if (zzd(parsedNotification)) {
            return null;
        }
        return zzeuu.zzg;
    }
}
