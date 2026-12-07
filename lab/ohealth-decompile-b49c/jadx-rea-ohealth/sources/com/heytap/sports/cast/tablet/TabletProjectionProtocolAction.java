package com.heytap.sports.cast.tablet;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/heytap/sports/cast/tablet/TabletProjectionProtocolAction;", "", "<init>", "(Ljava/lang/String;I)V", "COMMAND_3_UNREGISTER", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class TabletProjectionProtocolAction {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TabletProjectionProtocolAction[] $VALUES;
    public static final TabletProjectionProtocolAction COMMAND_3_UNREGISTER = new TabletProjectionProtocolAction("COMMAND_3_UNREGISTER", 0);

    private static final /* synthetic */ TabletProjectionProtocolAction[] $values() {
        return new TabletProjectionProtocolAction[]{COMMAND_3_UNREGISTER};
    }

    static {
        TabletProjectionProtocolAction[] tabletProjectionProtocolActionArr$values = $values();
        $VALUES = tabletProjectionProtocolActionArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(tabletProjectionProtocolActionArr$values);
    }

    private TabletProjectionProtocolAction(String str, int i) {
    }

    @NotNull
    public static EnumEntries<TabletProjectionProtocolAction> getEntries() {
        return $ENTRIES;
    }

    public static TabletProjectionProtocolAction valueOf(String str) {
        return (TabletProjectionProtocolAction) Enum.valueOf(TabletProjectionProtocolAction.class, str);
    }

    public static TabletProjectionProtocolAction[] values() {
        return (TabletProjectionProtocolAction[]) $VALUES.clone();
    }
}
