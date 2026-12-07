package com.heytap.sports.cast.tablet;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/sports/cast/tablet/TabletRuntimePermission;", "", "<init>", "(Ljava/lang/String;I)V", "POST_NOTIFICATIONS", "SYSTEM_ALERT_WINDOW", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class TabletRuntimePermission {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TabletRuntimePermission[] $VALUES;
    public static final TabletRuntimePermission POST_NOTIFICATIONS = new TabletRuntimePermission("POST_NOTIFICATIONS", 0);
    public static final TabletRuntimePermission SYSTEM_ALERT_WINDOW = new TabletRuntimePermission("SYSTEM_ALERT_WINDOW", 1);

    private static final /* synthetic */ TabletRuntimePermission[] $values() {
        return new TabletRuntimePermission[]{POST_NOTIFICATIONS, SYSTEM_ALERT_WINDOW};
    }

    static {
        TabletRuntimePermission[] tabletRuntimePermissionArr$values = $values();
        $VALUES = tabletRuntimePermissionArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(tabletRuntimePermissionArr$values);
    }

    private TabletRuntimePermission(String str, int i) {
    }

    @NotNull
    public static EnumEntries<TabletRuntimePermission> getEntries() {
        return $ENTRIES;
    }

    public static TabletRuntimePermission valueOf(String str) {
        return (TabletRuntimePermission) Enum.valueOf(TabletRuntimePermission.class, str);
    }

    public static TabletRuntimePermission[] values() {
        return (TabletRuntimePermission[]) $VALUES.clone();
    }
}
