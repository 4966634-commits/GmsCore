package com.heytap.sports.cast.tablet;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/sports/cast/tablet/TabletProjectionBlockReason;", "", "<init>", "(Ljava/lang/String;I)V", "LINKAGE_PRECONDITION_FAILED", "NOTIFICATION_PERMISSION_MISSING", "FLOAT_WINDOW_PERMISSION_MISSING", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class TabletProjectionBlockReason {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TabletProjectionBlockReason[] $VALUES;
    public static final TabletProjectionBlockReason LINKAGE_PRECONDITION_FAILED = new TabletProjectionBlockReason("LINKAGE_PRECONDITION_FAILED", 0);
    public static final TabletProjectionBlockReason NOTIFICATION_PERMISSION_MISSING = new TabletProjectionBlockReason("NOTIFICATION_PERMISSION_MISSING", 1);
    public static final TabletProjectionBlockReason FLOAT_WINDOW_PERMISSION_MISSING = new TabletProjectionBlockReason("FLOAT_WINDOW_PERMISSION_MISSING", 2);

    private static final /* synthetic */ TabletProjectionBlockReason[] $values() {
        return new TabletProjectionBlockReason[]{LINKAGE_PRECONDITION_FAILED, NOTIFICATION_PERMISSION_MISSING, FLOAT_WINDOW_PERMISSION_MISSING};
    }

    static {
        TabletProjectionBlockReason[] tabletProjectionBlockReasonArr$values = $values();
        $VALUES = tabletProjectionBlockReasonArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(tabletProjectionBlockReasonArr$values);
    }

    private TabletProjectionBlockReason(String str, int i) {
    }

    @NotNull
    public static EnumEntries<TabletProjectionBlockReason> getEntries() {
        return $ENTRIES;
    }

    public static TabletProjectionBlockReason valueOf(String str) {
        return (TabletProjectionBlockReason) Enum.valueOf(TabletProjectionBlockReason.class, str);
    }

    public static TabletProjectionBlockReason[] values() {
        return (TabletProjectionBlockReason[]) $VALUES.clone();
    }
}
