package com.heytap.health.core.router.notification;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/heytap/health/core/router/notification/NotifyType;", "", "<init>", "(Ljava/lang/String;I)V", "NOTIFY_SPORT", "NOTIFY_SLEEP", "NOTIFY_WEEKLY", "NOTIFY_MEDAL", "NOTIFY_ECG", "NOTIFY_HEART_RATE", "NOTIFY_CARDIOVASCULAR", "operations_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class NotifyType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ NotifyType[] $VALUES;
    public static final NotifyType NOTIFY_SPORT = new NotifyType("NOTIFY_SPORT", 0);
    public static final NotifyType NOTIFY_SLEEP = new NotifyType("NOTIFY_SLEEP", 1);
    public static final NotifyType NOTIFY_WEEKLY = new NotifyType("NOTIFY_WEEKLY", 2);
    public static final NotifyType NOTIFY_MEDAL = new NotifyType("NOTIFY_MEDAL", 3);
    public static final NotifyType NOTIFY_ECG = new NotifyType("NOTIFY_ECG", 4);
    public static final NotifyType NOTIFY_HEART_RATE = new NotifyType("NOTIFY_HEART_RATE", 5);
    public static final NotifyType NOTIFY_CARDIOVASCULAR = new NotifyType("NOTIFY_CARDIOVASCULAR", 6);

    private static final /* synthetic */ NotifyType[] $values() {
        return new NotifyType[]{NOTIFY_SPORT, NOTIFY_SLEEP, NOTIFY_WEEKLY, NOTIFY_MEDAL, NOTIFY_ECG, NOTIFY_HEART_RATE, NOTIFY_CARDIOVASCULAR};
    }

    static {
        NotifyType[] notifyTypeArr$values = $values();
        $VALUES = notifyTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(notifyTypeArr$values);
    }

    private NotifyType(String str, int i) {
    }

    @NotNull
    public static EnumEntries<NotifyType> getEntries() {
        return $ENTRIES;
    }

    public static NotifyType valueOf(String str) {
        return (NotifyType) Enum.valueOf(NotifyType.class, str);
    }

    public static NotifyType[] values() {
        return (NotifyType[]) $VALUES.clone();
    }
}
