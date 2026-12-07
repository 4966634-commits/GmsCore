package com.google.android.gms.internal.wear_companion;

import android.app.Notification;
import android.content.Context;
import android.content.pm.ShortcutInfo;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.WorkerThread;
import androidx.core.app.NotificationCompat;
import androidx.core.app.Person;
import androidx.core.graphics.drawable.IconCompat;
import com.google.android.libraries.wear.companion.notification.parser.BigPictureImage;
import com.google.android.libraries.wear.companion.notification.parser.InboxStyle;
import com.google.android.libraries.wear.companion.notification.parser.Message;
import com.google.android.libraries.wear.companion.notification.parser.NotificationStyle;
import com.google.android.libraries.wear.companion.notification.parser.Point;
import com.google.android.libraries.wear.companion.notification.parser.ProgressStyle;
import com.google.android.libraries.wear.companion.notification.parser.Segment;
import com.oplus.aiunit.vision.efr;
import com.oplus.aiunit.vision.ffr;
import com.oplus.aiunit.vision.kfr;
import com.oplus.aiunit.vision.ofr;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.simpleframework.xml.strategy.Name;

/* loaded from: classes3.dex */
public final class zzexy implements zzeps {
    private static final zzexx zza = new zzexx(null);
    private static final String zzf;
    private final zzeoi zzb;
    private final zzeoj zzc;
    private final Context zzd;
    private final zzete zze;
    private final zzeww zzg;

    static {
        String strZzb = zzbne.zzb("NotifStyleExtractor");
        zzbni.zzb(strZzb);
        zzf = strZzb;
    }

    public zzexy(zzeww messageImageExtractor, zzeoi bigPictureImageExtractor, zzeoj customNotificationExtractor, Context context, zzete notificationImageProcessor) {
        Intrinsics.checkNotNullParameter(messageImageExtractor, "messageImageExtractor");
        Intrinsics.checkNotNullParameter(bigPictureImageExtractor, "bigPictureImageExtractor");
        Intrinsics.checkNotNullParameter(customNotificationExtractor, "customNotificationExtractor");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(notificationImageProcessor, "notificationImageProcessor");
        this.zzg = messageImageExtractor;
        this.zzb = bigPictureImageExtractor;
        this.zzc = customNotificationExtractor;
        this.zzd = context;
        this.zze = notificationImageProcessor;
    }

    @WorkerThread
    private final NotificationStyle zzc(StatusBarNotification statusBarNotification) {
        return this.zzc.zza(statusBarNotification);
    }

    private final CharSequence zzd(StatusBarNotification statusBarNotification) {
        return statusBarNotification.getNotification().extras.getCharSequence(NotificationCompat.EXTRA_TEXT);
    }

    @WorkerThread
    private final NotificationStyle zze(StatusBarNotification statusBarNotification, NotificationListenerService.Ranking ranking) {
        NotificationCompat.MessagingStyle messagingStyleExtractMessagingStyleFromNotification;
        CharSequence name;
        ShortcutInfo conversationShortcutInfo;
        try {
            messagingStyleExtractMessagingStyleFromNotification = NotificationCompat.MessagingStyle.extractMessagingStyleFromNotification(statusBarNotification.getNotification());
        } catch (Exception e) {
            String str = zzf;
            if (Log.isLoggable(str, 6)) {
                Iterator<String> it = StringsKt.chunked("Failed to extract messaging style from notification", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str, it.next(), e);
                }
            }
            messagingStyleExtractMessagingStyleFromNotification = null;
        }
        if (messagingStyleExtractMessagingStyleFromNotification == null) {
            return null;
        }
        CharSequence shortLabel = (Build.VERSION.SDK_INT < 31 || ranking == null || (conversationShortcutInfo = ranking.getConversationShortcutInfo()) == null) ? null : TextUtils.isEmpty(conversationShortcutInfo.getLongLabel()) ? conversationShortcutInfo.getShortLabel() : conversationShortcutInfo.getLongLabel();
        CharSequence conversationTitle = messagingStyleExtractMessagingStyleFromNotification.getConversationTitle();
        CharSequence conversationTitle2 = shortLabel != null ? shortLabel : (conversationTitle == null || conversationTitle.length() == 0) ? null : messagingStyleExtractMessagingStyleFromNotification.getConversationTitle();
        ArrayList arrayList = new ArrayList();
        Person user = messagingStyleExtractMessagingStyleFromNotification.getUser();
        Intrinsics.checkNotNullExpressionValue(user, "getUser(...)");
        String key = user.getKey();
        Bitmap bitmapZzf = zzf(user, zzetf.zzg);
        for (NotificationCompat.MessagingStyle.Message message : messagingStyleExtractMessagingStyleFromNotification.getMessages()) {
            Person person = message.getPerson();
            if (person == null || (name = person.getName()) == null) {
                name = user.getName();
            }
            CharSequence charSequence = name;
            String key2 = (person != null ? person.getName() : null) == null ? user.getKey() : person.getKey();
            Bitmap bitmapZzf2 = zzf(person, zzetf.zzf);
            CharSequence text = message.getText();
            long timestamp = message.getTimestamp();
            zzeww zzewwVar = this.zzg;
            Intrinsics.checkNotNull(message);
            arrayList.add(new Message(charSequence, key2, bitmapZzf2, text, timestamp, zzewwVar.zza(message)));
        }
        return new zzfbb(conversationTitle2, user.getName(), key, bitmapZzf, arrayList, messagingStyleExtractMessagingStyleFromNotification.isGroupConversation());
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Bitmap zzf(Person person, zzetf zzetfVar) {
        IconCompat icon;
        Drawable drawableLoadDrawable;
        if (person != null) {
            try {
                icon = person.getIcon();
            } catch (NullPointerException e) {
                String str = zzf;
                if (Log.isLoggable(str, 6)) {
                    Iterator<String> it = StringsKt.chunked("Failed to load avatar drawable", 4064 - str.length()).iterator();
                    while (it.hasNext()) {
                        Log.e(str, it.next(), e);
                    }
                }
            }
            drawableLoadDrawable = icon != null ? icon.loadDrawable(this.zzd) : null;
        }
        if (drawableLoadDrawable == null) {
            return null;
        }
        return this.zze.zzc(drawableLoadDrawable, zzetfVar);
    }

    private final ProgressStyle zzg(StatusBarNotification statusBarNotification) {
        Bundle bundle = statusBarNotification.getNotification().extras;
        String string = bundle.getString(NotificationCompat.EXTRA_TEMPLATE);
        if (string != null && StringsKt.contains$default((CharSequence) string, (CharSequence) "ProgressStyle", false, 2, (Object) null)) {
            if (Build.VERSION.SDK_INT >= 36) {
                boolean z = bundle.getBoolean(NotificationCompat.EXTRA_PROGRESS_INDETERMINATE);
                ArrayList<Bundle> parcelableArrayList = bundle.getParcelableArrayList("android.progressSegments", Bundle.class);
                ArrayList arrayList = new ArrayList();
                if (parcelableArrayList != null) {
                    for (Bundle bundle2 : parcelableArrayList) {
                        int i = bundle2.getInt(Name.LENGTH);
                        if (i > 0) {
                            Notification.ProgressStyle.Segment color = efr.a(i).setId(bundle2.getInt("id")).setColor(bundle2.getInt("colorInt", 0));
                            Intrinsics.checkNotNullExpressionValue(color, "setColor(...)");
                            arrayList.add(color);
                        }
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Notification.ProgressStyle.Segment segmentA = kfr.a(it.next());
                    arrayList2.add(new Segment(segmentA.getLength(), segmentA.getId(), segmentA.getColor()));
                }
                ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("android.progressPoints", Bundle.class);
                ArrayList arrayList3 = new ArrayList();
                if (parcelableArrayList2 != null) {
                    int size = parcelableArrayList2.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        Bundle bundle3 = (Bundle) parcelableArrayList2.get(i2);
                        int i3 = bundle3.getInt("position");
                        if (i3 >= 0) {
                            Notification.ProgressStyle.Point color2 = ffr.a(i3).setId(bundle3.getInt("id")).setColor(bundle3.getInt("colorInt", 0));
                            Intrinsics.checkNotNullExpressionValue(color2, "setColor(...)");
                            arrayList3.add(color2);
                        }
                    }
                }
                ArrayList arrayList4 = new ArrayList();
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    Notification.ProgressStyle.Point pointA = ofr.a(it2.next());
                    arrayList4.add(new Point(pointA.getPosition(), pointA.getId(), pointA.getColor()));
                }
                return new zzfbq(arrayList2, arrayList4, bundle.getInt(NotificationCompat.EXTRA_PROGRESS, 0), bundle.getInt(NotificationCompat.EXTRA_PROGRESS_MAX, 0), z, bundle.getBoolean("android.styledByProgress"), zzh((Icon) bundle.getParcelable("android.progressTrackerIcon", Icon.class)), zzh((Icon) bundle.getParcelable("android.progressStartIcon", Icon.class)), zzh((Icon) bundle.getParcelable("android.progressEndIcon", Icon.class)), zzd(statusBarNotification));
            }
            String str = zzf;
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it3 = StringsKt.chunked("Received ProgressStyle on Android SDK < 36, ignoring", 4064 - str.length()).iterator();
                while (it3.hasNext()) {
                    Log.w(str, it3.next());
                }
            }
        }
        return null;
    }

    @WorkerThread
    private final Bitmap zzh(Icon icon) {
        Drawable drawableLoadDrawable;
        if (icon == null || (drawableLoadDrawable = icon.loadDrawable(this.zzd)) == null) {
            return null;
        }
        return this.zze.zzc(drawableLoadDrawable, zzetf.zzb);
    }

    private final InboxStyle zzi(StatusBarNotification statusBarNotification) {
        Bundle bundle = statusBarNotification.getNotification().extras;
        CharSequence[] charSequenceArray = bundle.getCharSequenceArray(NotificationCompat.EXTRA_TEXT_LINES);
        List listFilterNotNull = charSequenceArray != null ? ArraysKt.filterNotNull(charSequenceArray) : null;
        List list = listFilterNotNull;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return new zzfaz(listFilterNotNull, bundle.getCharSequence(NotificationCompat.EXTRA_TITLE_BIG), zzd(statusBarNotification));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzeps
    @WorkerThread
    public final NotificationStyle zza(StatusBarNotification sbn, NotificationListenerService.Ranking ranking) {
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        if (this.zzc.zzb(sbn)) {
            return zzc(sbn);
        }
        NotificationStyle notificationStyleZze = zze(sbn, ranking);
        if (notificationStyleZze != null) {
            return notificationStyleZze;
        }
        InboxStyle inboxStyleZzi = zzi(sbn);
        if (inboxStyleZzi != null) {
            return inboxStyleZzi;
        }
        Bundle bundle = sbn.getNotification().extras;
        zzeoi zzeoiVar = this.zzb;
        Intrinsics.checkNotNull(bundle);
        BigPictureImage bigPictureImageZza = zzeoiVar.zza(bundle, this.zzd);
        zzfar zzfarVar = bigPictureImageZza == null ? null : new zzfar(bigPictureImageZza, bundle.getCharSequence(NotificationCompat.EXTRA_TITLE_BIG), zzd(sbn), bundle.getCharSequence(NotificationCompat.EXTRA_SUMMARY_TEXT));
        if (zzfarVar != null) {
            return zzfarVar;
        }
        Bundle bundle2 = sbn.getNotification().extras;
        CharSequence charSequence = bundle2.getCharSequence(NotificationCompat.EXTRA_BIG_TEXT);
        CharSequence charSequence2 = bundle2.getCharSequence(NotificationCompat.EXTRA_TITLE_BIG);
        zzfat zzfatVar = ((charSequence == null || charSequence.length() == 0) && (charSequence2 == null || charSequence2.length() == 0)) ? null : new zzfat(charSequence, zzd(sbn), charSequence2);
        if (zzfatVar != null) {
            return zzfatVar;
        }
        ProgressStyle progressStyleZzg = zzg(sbn);
        if (progressStyleZzg != null) {
            return progressStyleZzg;
        }
        CharSequence charSequenceZzd = zzd(sbn);
        zzfce zzfceVar = charSequenceZzd != null ? new zzfce(charSequenceZzd) : null;
        return zzfceVar != null ? zzfceVar : zzc(sbn);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzeps
    public final String zzb(Notification notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        NotificationCompat.Style styleExtractStyleFromNotification = NotificationCompat.Style.extractStyleFromNotification(notification);
        if (styleExtractStyleFromNotification == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        try {
            styleExtractStyleFromNotification.addCompatExtras(bundle);
        } catch (NullPointerException e) {
            String str = zzf;
            if (Log.isLoggable(str, 4)) {
                Iterator<String> it = StringsKt.chunked("Failed to extract additional extra fields.", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next(), e);
                }
            }
        }
        return bundle.getString(NotificationCompat.EXTRA_COMPAT_TEMPLATE);
    }
}
