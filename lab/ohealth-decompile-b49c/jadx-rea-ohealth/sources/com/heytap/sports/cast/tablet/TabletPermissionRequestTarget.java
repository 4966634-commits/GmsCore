package com.heytap.sports.cast.tablet;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/heytap/sports/cast/tablet/TabletPermissionRequestTarget;", "", "<init>", "(Ljava/lang/String;I)V", "TABLET_LOCAL", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class TabletPermissionRequestTarget {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TabletPermissionRequestTarget[] $VALUES;
    public static final TabletPermissionRequestTarget TABLET_LOCAL = new TabletPermissionRequestTarget("TABLET_LOCAL", 0);

    private static final /* synthetic */ TabletPermissionRequestTarget[] $values() {
        return new TabletPermissionRequestTarget[]{TABLET_LOCAL};
    }

    static {
        TabletPermissionRequestTarget[] tabletPermissionRequestTargetArr$values = $values();
        $VALUES = tabletPermissionRequestTargetArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(tabletPermissionRequestTargetArr$values);
    }

    private TabletPermissionRequestTarget(String str, int i) {
    }

    @NotNull
    public static EnumEntries<TabletPermissionRequestTarget> getEntries() {
        return $ENTRIES;
    }

    public static TabletPermissionRequestTarget valueOf(String str) {
        return (TabletPermissionRequestTarget) Enum.valueOf(TabletPermissionRequestTarget.class, str);
    }

    public static TabletPermissionRequestTarget[] values() {
        return (TabletPermissionRequestTarget[]) $VALUES.clone();
    }
}
