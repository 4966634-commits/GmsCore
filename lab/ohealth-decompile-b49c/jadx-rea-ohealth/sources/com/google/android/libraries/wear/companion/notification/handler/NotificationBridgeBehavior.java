package com.google.android.libraries.wear.companion.notification.handler;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@PublicApi
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/google/android/libraries/wear/companion/notification/handler/NotificationBridgeBehavior;", "", "<init>", "(Ljava/lang/String;I)V", "DEFAULT", "DISCARD", "QUEUE", "SEND", "java.com.google.android.libraries.wear.companion.notification.handler_handler"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class NotificationBridgeBehavior {
    public static final NotificationBridgeBehavior DEFAULT;
    public static final NotificationBridgeBehavior DISCARD;
    public static final NotificationBridgeBehavior QUEUE;
    public static final NotificationBridgeBehavior SEND;
    private static final /* synthetic */ NotificationBridgeBehavior[] zza;
    private static final /* synthetic */ EnumEntries zzb;

    static {
        NotificationBridgeBehavior notificationBridgeBehavior = new NotificationBridgeBehavior("DEFAULT", 0);
        DEFAULT = notificationBridgeBehavior;
        NotificationBridgeBehavior notificationBridgeBehavior2 = new NotificationBridgeBehavior("DISCARD", 1);
        DISCARD = notificationBridgeBehavior2;
        NotificationBridgeBehavior notificationBridgeBehavior3 = new NotificationBridgeBehavior("QUEUE", 2);
        QUEUE = notificationBridgeBehavior3;
        NotificationBridgeBehavior notificationBridgeBehavior4 = new NotificationBridgeBehavior("SEND", 3);
        SEND = notificationBridgeBehavior4;
        NotificationBridgeBehavior[] notificationBridgeBehaviorArr = {notificationBridgeBehavior, notificationBridgeBehavior2, notificationBridgeBehavior3, notificationBridgeBehavior4};
        zza = notificationBridgeBehaviorArr;
        zzb = EnumEntriesKt.enumEntries(notificationBridgeBehaviorArr);
    }

    private NotificationBridgeBehavior(String str, int i) {
    }

    public static EnumEntries<NotificationBridgeBehavior> getEntries() {
        return zzb;
    }

    public static NotificationBridgeBehavior valueOf(String str) {
        return (NotificationBridgeBehavior) Enum.valueOf(NotificationBridgeBehavior.class, str);
    }

    public static NotificationBridgeBehavior[] values() {
        return (NotificationBridgeBehavior[]) zza.clone();
    }
}
