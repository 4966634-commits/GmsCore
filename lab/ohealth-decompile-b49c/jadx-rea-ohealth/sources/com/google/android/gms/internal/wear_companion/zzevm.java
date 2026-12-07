package com.google.android.gms.internal.wear_companion;

import android.app.Notification;
import android.app.Person;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.mer;
import com.oplus.aiunit.vision.ner;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzevm {
    public static final zzevm zza = new zzevm();

    private zzevm() {
    }

    private final boolean zzb(Notification notification, Class cls) {
        return Intrinsics.areEqual(notification.extras.getString(NotificationCompat.EXTRA_TEMPLATE), cls.getName());
    }

    public final boolean zza(Notification notification) {
        Notification notification2;
        int i;
        int i2;
        Object obj;
        Person person;
        Intrinsics.checkNotNullParameter(notification, "notification");
        if ((notification.flags & 2) != 0 && !NotificationCompat.isGroupSummary(notification)) {
            Intrinsics.checkNotNullParameter(notification, "notification");
            if (notification.contentView == null && notification.bigContentView == null && notification.headsUpContentView == null && ((notification2 = notification.publicVersion) == null || (notification2.contentView == null && notification2.bigContentView == null && notification2.headsUpContentView == null))) {
                Intrinsics.checkNotNullParameter(notification, "notification");
                if (notification.extras != null && ((i = Build.VERSION.SDK_INT) < 31 || !zzb(notification, mer.a()) ? !TextUtils.isEmpty(notification.extras.getCharSequence(NotificationCompat.EXTRA_TITLE)) || (zzb(notification, Notification.BigTextStyle.class) && !TextUtils.isEmpty(notification.extras.getCharSequence(NotificationCompat.EXTRA_TITLE_BIG))) : i < 33 ? !((obj = notification.extras.get(NotificationCompat.EXTRA_CALL_PERSON)) == null || !(obj instanceof Person) || TextUtils.isEmpty(((Person) obj).getName())) : !((person = (Person) notification.extras.getParcelable(NotificationCompat.EXTRA_CALL_PERSON, Person.class)) == null || TextUtils.isEmpty(person.getName())))) {
                    if (i >= 34 && zzb(notification, mer.a()) && notification.extras.getInt(NotificationCompat.EXTRA_CALL_TYPE, 0) == 2) {
                        return true;
                    }
                    if (notification.extras.getBoolean(NotificationCompat.EXTRA_COLORIZED)) {
                        Intrinsics.checkNotNullParameter(notification, "notification");
                        Intrinsics.checkNotNullParameter(notification, "notification");
                        String string = notification.extras.getString(NotificationCompat.EXTRA_TEMPLATE);
                        Class clsA = null;
                        if (!TextUtils.isEmpty(string)) {
                            Intrinsics.checkNotNull(string);
                            Iterator it = zzevn.zza.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    Class cls = (Class) it.next();
                                    if (string.equals(cls.getName())) {
                                        clsA = cls;
                                        break;
                                    }
                                } else {
                                    int i3 = Build.VERSION.SDK_INT;
                                    if (i3 >= 31 && string.equals(mer.a().getName())) {
                                        clsA = mer.a();
                                    } else if (i3 >= 36 && string.equals(ner.a().getName())) {
                                        clsA = ner.a();
                                    }
                                }
                            }
                        }
                        if (clsA == null || Notification.BigTextStyle.class.equals(clsA) || (((i2 = Build.VERSION.SDK_INT) >= 31 && mer.a().equals(clsA)) || (i2 >= 36 && ner.a().equals(clsA)))) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
