package com.google.android.libraries.wear.companion.settings.notifications;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@PublicApi
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/google/android/libraries/wear/companion/settings/notifications/NotificationPermissionStateType;", "", "<init>", "(Ljava/lang/String;I)V", "UNKNOWN", "FIXED_DENIED", "FIXED_GRANTED", "MUTABLE_DENIED", "MUTABLE_GRANTED", "java.com.google.android.libraries.wear.companion.settings.notifications_notifications"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class NotificationPermissionStateType {
    public static final NotificationPermissionStateType FIXED_DENIED;
    public static final NotificationPermissionStateType FIXED_GRANTED;
    public static final NotificationPermissionStateType MUTABLE_DENIED;
    public static final NotificationPermissionStateType MUTABLE_GRANTED;
    public static final NotificationPermissionStateType UNKNOWN;
    private static final /* synthetic */ NotificationPermissionStateType[] zza;
    private static final /* synthetic */ EnumEntries zzb;

    static {
        NotificationPermissionStateType notificationPermissionStateType = new NotificationPermissionStateType("UNKNOWN", 0);
        UNKNOWN = notificationPermissionStateType;
        NotificationPermissionStateType notificationPermissionStateType2 = new NotificationPermissionStateType("FIXED_DENIED", 1);
        FIXED_DENIED = notificationPermissionStateType2;
        NotificationPermissionStateType notificationPermissionStateType3 = new NotificationPermissionStateType("FIXED_GRANTED", 2);
        FIXED_GRANTED = notificationPermissionStateType3;
        NotificationPermissionStateType notificationPermissionStateType4 = new NotificationPermissionStateType("MUTABLE_DENIED", 3);
        MUTABLE_DENIED = notificationPermissionStateType4;
        NotificationPermissionStateType notificationPermissionStateType5 = new NotificationPermissionStateType("MUTABLE_GRANTED", 4);
        MUTABLE_GRANTED = notificationPermissionStateType5;
        NotificationPermissionStateType[] notificationPermissionStateTypeArr = {notificationPermissionStateType, notificationPermissionStateType2, notificationPermissionStateType3, notificationPermissionStateType4, notificationPermissionStateType5};
        zza = notificationPermissionStateTypeArr;
        zzb = EnumEntriesKt.enumEntries(notificationPermissionStateTypeArr);
    }

    private NotificationPermissionStateType(String str, int i) {
    }

    public static EnumEntries<NotificationPermissionStateType> getEntries() {
        return zzb;
    }

    public static NotificationPermissionStateType valueOf(String str) {
        return (NotificationPermissionStateType) Enum.valueOf(NotificationPermissionStateType.class, str);
    }

    public static NotificationPermissionStateType[] values() {
        return (NotificationPermissionStateType[]) zza.clone();
    }
}
